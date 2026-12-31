package com.campus.helpboard;

import jakarta.persistence.*;

@Entity
public class Reply {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    public Long postId;
    public String message;
}