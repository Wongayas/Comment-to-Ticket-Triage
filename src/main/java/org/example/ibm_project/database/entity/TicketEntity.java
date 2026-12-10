package org.example.ibm_project.database.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@NoArgsConstructor
@ToString
@EqualsAndHashCode
@Getter
@Setter
@Table(name = "tickets")
public class TicketEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ticketId;
    private String title;
    private String category;
    private String priority;
    @Column(length = 1000)
    private String summary;

    public TicketEntity(String title, String category, String priority, String summary) {
        this.title = title;
        this.category = category;
        this.priority = priority;
        this.summary = summary;
    }
}

