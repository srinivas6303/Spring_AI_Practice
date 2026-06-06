package com.srinivas.spring_ai.firstproject.Entity;


import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Blog {
    private String Title;
    private String Description;
    private String Summary;
    private String author;
    private String created;
}
