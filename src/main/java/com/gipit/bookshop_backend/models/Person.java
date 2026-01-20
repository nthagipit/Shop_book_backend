package com.gipit.bookshop_backend.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class Person {
    private List<Name> names;
    private List<EmailAddress> emailAddresses;
    private List<Gender> genders;
    private List<PhoneNumber> phoneNumbers;
    public String getPrimaryEmail() {
        return emailAddresses != null && !emailAddresses.isEmpty() ? emailAddresses.get(0).getValue() : null;
    }

    public String getDisplayName() {
        return names != null && !names.isEmpty() ? names.get(0).getDisplayName() : null;
    }

    public String getPrimaryPhone() {
        return phoneNumbers != null && !phoneNumbers.isEmpty() ? phoneNumbers.get(0).getValue() : null;
    }

    public String getPrimaryGender() {
        return genders != null && !genders.isEmpty() ? genders.get(0).getValue() : null;
    }
}

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
class Name {
    private String displayName;
}

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
class EmailAddress {
    private String value;
}

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
class Gender {
    private String value;
}
@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
class PhoneNumber {
    private String value;
}