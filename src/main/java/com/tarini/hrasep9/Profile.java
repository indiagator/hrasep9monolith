package com.tarini.hrasep9;


import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.UUID;

@Document(collection = "profiles")
@Data
public class Profile
{
    @Id
    private String userid; // USERID from Credential's Object ID
    private String email;
    private String primaryphone;
    private String role;
    private String firstname;
    private String middlename;
    private String lastname;
    private String country;
    private String region;
    private String city;
    private String bio;
    private String personalMessage;
    private String gender;
}
