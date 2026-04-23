package org.example.service.serviceImpl;

import org.example.entity.Comment;
import org.example.repository.CommentRepository;
import org.example.repository.repositoryImpl.CommentImpl;
import org.example.service.CommentService;

import java.util.List;

public class CommentServiceImpl implements CommentService {
    private final CommentRepository commentRepository = new CommentImpl();
    @Override
    public String saveComment(Long postId, Long userId, Comment comment) {
        return commentRepository.saveComment(postId, userId, comment);
    }

    @Override
    public List<Comment> findCommentByPostId(Long postId) {
        return commentRepository.findCommentByPostId(postId);
    }

    @Override
    public void updateComment(Long id, String newText) {
        commentRepository.updateComment(id, newText);
    }

    @Override
    public String deleteComment(Long id) {
        return commentRepository.deleteComment(id);
    }
}
