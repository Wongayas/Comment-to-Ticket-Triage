package org.example.ibm_project.database.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@Table(name = "comments")
public class CommentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int commentId;
    private String title;
    @Column(columnDefinition = "TEXT")
    private String comment;

    public  CommentEntity(String title,String comment)
    {
        this.title = title;
        this.comment = comment;
    }
}
