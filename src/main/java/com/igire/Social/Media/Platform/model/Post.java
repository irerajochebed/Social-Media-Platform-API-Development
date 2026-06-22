package com.igire.Social.Media.Platform.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    
    private String title;
    
    @Column(length = 2000)
    private String content;
    
    private String visibility = "PUBLIC";

    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    private Author createdBy;

    private LocalDateTime createdAt;

}
