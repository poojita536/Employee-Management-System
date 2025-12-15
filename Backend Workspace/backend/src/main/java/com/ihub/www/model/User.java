package com.ihub.www.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data       // Lombok will generate getters, setters, toString, equals, hashCode
public class User {

    @Id
    private int id;
    private String username;
    private String password;
}
