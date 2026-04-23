package org.example.repository;

import org.example.entity.Comment;

import java.util.List;

public interface CommentRepository {
    String saveComment(Long postId, Long userId, Comment comment);

    List<Comment> findCommentByPostId(Long postId);

    void updateComment(Long id,String newText);

    String deleteComment(Long id);
}
