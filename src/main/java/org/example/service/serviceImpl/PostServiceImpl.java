package org.example.service.serviceImpl;

import org.example.entity.Post;
import org.example.repository.PostRepository;
import org.example.repository.repositoryImpl.PostImpl;
import org.example.service.PostService;

import java.util.List;

public class PostServiceImpl implements PostService {
    private final PostRepository postRepository = new PostImpl();
    @Override
    public String savePost(Long userId, Post post) {
        return postRepository.savePost(userId, post);
    }

    @Override
    public List<Post> getPostByUserId(Long userId) {
        return postRepository.getPostByUserId(userId);
    }

    @Override
    public List<Post> searchPost(String query) {
        return postRepository.searchPost(query);
    }

    @Override
    public String deletePostById(Long id) {
        return postRepository.deletePostById(id);
    }
}
