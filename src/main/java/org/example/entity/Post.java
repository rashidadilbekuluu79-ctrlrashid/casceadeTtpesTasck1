package org.example.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "posts")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "post_gen")
    @SequenceGenerator(name = "post_gen",sequenceName = "post_seq",allocationSize = 1)
    Long id;
    @Column
    String image;
    @Column
    String description;
    @Column
    LocalDateTime created = LocalDateTime.now();

    @ManyToOne
    User user;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE,CascadeType.DETACH})
    @ToString.Exclude
    List<Comment> comments;

    public Post(String image, String description) {
        this.image = image;
        this.description = description;
    }
}
