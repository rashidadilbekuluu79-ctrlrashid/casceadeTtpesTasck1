package org.example.repository;

import org.example.entity.Post;

import java.util.List;

public interface PostRepository {
    String savePost(Long userId,Post post);
    List<Post> getPostByUserId(Long userId);
    List<Post> searchPost(String query);
    String deletePostById(Long id);
}
