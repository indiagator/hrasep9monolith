package com.tarini.hrasep9;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.UUID;

public interface ProfileRepository extends MongoRepository<Profile, String>
{

}
