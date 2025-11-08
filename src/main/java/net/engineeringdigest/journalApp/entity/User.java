package net.engineeringdigest.journalApp.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "users") //Tells spring that this entity is mapped with mongodb collection
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {


    @Id //Maps it as primary key
    private ObjectId id;

    @Indexed(unique = true) //Tells that username must be unique
    @NonNull
    private String userName;
    @NonNull
    private String password;

    private String email;
    private boolean sentimentAnalysis;

    // Represents a reference to another document in a different collection similar to a foreign key in
    // relational databases.
    @DBRef
    private List<JournalEntry> journalEntries = new ArrayList<>();
    private List<String> roles;


}

