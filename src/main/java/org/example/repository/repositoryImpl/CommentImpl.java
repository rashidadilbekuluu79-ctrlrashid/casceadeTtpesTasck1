package org.example.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import org.example.config.HibernateConfig;
import org.example.entity.Comment;
import org.example.entity.Post;
import org.example.entity.User;
import org.example.repository.CommentRepository;

import java.time.LocalDateTime;
import java.util.List;

public class CommentImpl implements CommentRepository {
    @Override
    public String saveComment(Long postId, Long userId, Comment comment) {
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            entityManager.getTransaction().begin();
            Post post = entityManager.find(Post.class, postId);
            if (post ==  null) return "не найдено пост по ID "+postId;
            User user = entityManager.find(User.class, userId);
            if (user ==  null) return "не найдено пользователь по ID "+userId;
            comment.setUser(user);
            post.getComments().add(comment);
            entityManager.persist(comment);
            entityManager.getTransaction().commit();
            return "комментарии добавлено на пост";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Comment> findCommentByPostId(Long postId) {
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            return entityManager.createQuery("SELECT c FROM Post p JOIN p.comments c WHERE p.id=:id",Comment.class)
                    .setParameter("id",postId).getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateComment(Long id, String newText) {
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            entityManager.getTransaction().begin();
            Comment comment = entityManager.find(Comment.class, id);
            if (comment ==  null) throw new RuntimeException("не найдено комментарии по ID "+id);
            comment.setCommentDate(LocalDateTime.now());
            comment.setText(newText);
            entityManager.getTransaction().commit();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String deleteComment(Long id) {
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            entityManager.getTransaction().begin();
            Comment comment = entityManager.find(Comment.class, id);
            if (comment ==  null) throw new RuntimeException("не найдено комментарии по ID "+id);
            entityManager.remove(comment);
            entityManager.getTransaction().commit();
            return "Успешно удалено комментарии";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
