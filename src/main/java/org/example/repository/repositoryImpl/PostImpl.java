package org.example.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import org.example.config.HibernateConfig;
import org.example.entity.Post;
import org.example.entity.User;
import org.example.repository.PostRepository;

import java.util.List;

public class PostImpl implements PostRepository {
    @Override
    public String savePost(Long userId, Post post) {
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            entityManager.getTransaction().begin();
            User user = entityManager.find(User.class, userId);
            if (user ==  null) return "не найдено пользователь по ID "+userId;
            user.getPosts().add(post);
            post.setUser(user);
            entityManager.persist(post);
            entityManager.getTransaction().commit();
            return "пост успешно добавлен";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Post> getPostByUserId(Long userId) {
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            return entityManager.createQuery("SELECT p FROM User u JOIN u.posts p WHERE u.id=:id",Post.class)
                    .setParameter("id",userId).getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Post> searchPost(String query) {
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            return entityManager.createQuery("SELECT p FROM Post p WHERE p.description ILIKE :query",Post.class)
                    .setParameter("query","%"+query+"%").getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String deletePostById(Long id) {
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            entityManager.getTransaction().begin();
            Post post = entityManager.find(Post.class, id);
            if (post ==  null) return "не найдено пост по ID "+id;
            post.setUser(null);
            entityManager.remove(post);
            entityManager.getTransaction().commit();
            return "Успешно удалён пост";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
