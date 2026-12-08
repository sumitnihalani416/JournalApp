package com.mericompany.journalappp.Entity;

import lombok.Data;
import lombok.NonNull;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "users")
@Data //lombok ki annotation se getter setter aur constructor banane ki jarurat nhi
public class User {
        @Id
        private ObjectId id;

        @NonNull
        @Indexed(unique = true)
        private String userName;

        @NonNull
        private String password;

        private List<String> roles;

        @DBRef  //link ho gyi journal entries aur user
        private List<JournalEntry> journalEntries = new ArrayList<>();
}
