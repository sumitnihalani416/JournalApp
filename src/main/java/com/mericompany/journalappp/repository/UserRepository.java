package com.mericompany.journalappp.repository;

import com.mericompany.journalappp.Entity.JournalEntry;
import com.mericompany.journalappp.Entity.User;
import lombok.NonNull;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserRepository extends MongoRepository<@NonNull User, @NonNull ObjectId> {

    User findByUserName(String username);

    void deleteByUserName(String userName);
}
