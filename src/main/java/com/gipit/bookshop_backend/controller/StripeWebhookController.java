package com.gipit.bookshop_backend.controller;

import com.gipit.bookshop_backend.services.IOrderService;
import com.gipit.bookshop_backend.utils.StatusOrder;
import com.stripe.model.Event;
import com.stripe.model.PaymentIntent;
import com.stripe.net.Webhook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("${api.prefix}/stripe/webhook")
public class StripeWebhookController {

    @Value("${stripe.webhook.secret}")
    private String endpointSecret;

    @Autowired
    private IOrderService orderService;

    @PostMapping
    public ResponseEntity<String> handleStripeEvent(@RequestBody String payload,
                                                    @RequestHeader("Stripe-Signature") String signHeader){
        Event event;

        try {
            event = Webhook.constructEvent(payload,signHeader,endpointSecret);
        }catch (Exception e){
            return ResponseEntity.badRequest().build();
        }

        handleEvent(event);

        return ResponseEntity.ok().build();

    }

    private void handleEvent(Event event){
        switch (event.getType()){
            case "payment_intent.succeeded"->
                updateOrder(event,StatusOrder.PAID);
            case "payment_intent.payment_failed"->
                updateOrder(event,StatusOrder.CANCELED);
            default->
                    System.out.println("Unhandled Stripe event:"+ event.getType());
        }
    }

    private void updateOrder(Event event,StatusOrder statusOrder){
        PaymentIntent intent = (PaymentIntent) event.getDataObjectDeserializer().getObject().orElse(null);
        if(intent == null){
            return ;
        }

        String orderId = intent.getMetadata().get("orderId");
        if(orderId == null){
            return ;
        }
        orderService.updateOrder(Integer.parseInt(orderId), statusOrder);
    }
}
