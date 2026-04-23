package org.example.service;

import org.example.entity.Comment;

import java.util.List;

public interface CommentService {
    String saveComment(Long postId, Long userId, Comment comment);

    List<Comment> findCommentByPostId(Long postId);

    void updateComment(Long id,String newText);

    String deleteComment(Long id);
}
