package org.example.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import org.example.config.HibernateConfig;
import org.example.entity.Profile;
import org.example.entity.User;
import org.example.repository.UserRepository;

import java.util.List;

public class UserImpl implements UserRepository {
    @Override
    public String saveUser(User user) {
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            entityManager.getTransaction().begin();
            entityManager.persist(user);
            entityManager.getTransaction().commit();
            return "Успешно добавлено пользователь";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public User findUserById(Long id) {
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
           return entityManager.find(User.class, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public List<User> getAllUser() {
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            return entityManager.createQuery("SELECT u FROM User u",User.class).getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public String updateUserProfile(Long userId, Profile profile) {
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            entityManager.getTransaction().begin();
            User user = entityManager.find(User.class, userId);
            if (user ==  null) throw new RuntimeException("не найдено пользователь по ID "+userId);
            Profile profile1 = user.getProfile();
            if (profile1 == null) throw new RuntimeException("У пользователя не найдено профиль");
            profile1.setFullName(profile.getFullName());
            profile1.setDateOfBirth(profile.getDateOfBirth());
            profile1.setGender(profile.getGender());
            profile1.setBio(profile.getBio());
            entityManager.getTransaction().commit();
            return "Успешно обновлён профиль пользователя";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String deleteUser(Long id) {
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            entityManager.getTransaction().begin();
            User user = entityManager.find(User.class, id);
            if (user ==  null) throw new RuntimeException("не найдено пользователь по ID "+id);
            entityManager.remove(user);
            entityManager.getTransaction().commit();
            return "Успешно удалено пользователь";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
