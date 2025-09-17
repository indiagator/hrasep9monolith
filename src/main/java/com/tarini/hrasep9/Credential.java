package com.tarini.hrasep9;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.UUID;

@Document(collection = "credentials")
@Data
public class Credential
{
    @Id
    String id;
    String phone;
    String password;
    String type; // CUSTOMER, CONTRACTOR, LABOUR
}
