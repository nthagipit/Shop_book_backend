package com.gipit.bookshop_backend.repositories;

import com.gipit.bookshop_backend.models.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CartRepository extends JpaRepository<Cart, Integer> {
    Cart findByUser_UserID(int userID);
    @Query("""
        select distinct c
        from Cart c
        join fetch c.listCartDetails cd
        where c.user.userID=:userID
        and cd.checked = true
    """
    )
  Cart findCartByUserAndChecked(@Param("userID") int userID);
}
