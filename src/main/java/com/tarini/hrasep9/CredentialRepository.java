package com.tarini.hrasep9;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;
import java.util.UUID;

public interface CredentialRepository extends MongoRepository<Credential, String>
{


    Optional<Credential> findByPhone(String phone);
}
