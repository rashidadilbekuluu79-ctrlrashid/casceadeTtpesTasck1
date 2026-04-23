package org.example.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "comments")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "comment_gen")
    @SequenceGenerator(name = "comment_gen",sequenceName = "comment_seq",allocationSize = 1)
    Long id;
    @Column
    String text;
    @Column(name = "comment_date")
    LocalDateTime commentDate = LocalDateTime.now();

    @ManyToOne
    User user;

    @ManyToMany(mappedBy = "comments")
    List<Post> posts;

    public Comment(String text) {
        this.text = text;
    }
}
