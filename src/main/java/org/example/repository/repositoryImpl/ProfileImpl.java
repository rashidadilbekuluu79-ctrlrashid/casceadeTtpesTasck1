package org.example.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import org.example.config.HibernateConfig;
import org.example.entity.Profile;
import org.example.entity.User;
import org.example.repository.ProfileRepository;

public class ProfileImpl implements ProfileRepository {
    @Override
    public String saveProfile(Long id, Profile profile) {
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            entityManager.getTransaction().begin();
            User user = entityManager.find(User.class, id);
            if (user ==  null) throw new RuntimeException("не найдено пользователь по ID "+id);
            user.setProfile(profile);
            entityManager.getTransaction().commit();
            return "Успешно добавлено профиль";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Profile findProfileByUserId(Long userId) {
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            return entityManager.createQuery("SELECT p FROM User u JOIN u.profile p WHERE u.id=:id",Profile.class)
                    .setParameter("id",userId).getSingleResult();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public String deleteProfileByUserId(Long userId) {
        try (EntityManager entityManager = HibernateConfig.getEntityManager()){
            entityManager.getTransaction().begin();
            User user = entityManager.find(User.class, userId);
            if (user ==  null) throw new RuntimeException("не найдено пользователь по ID "+userId);
            Profile profile = user.getProfile();
            user.setProfile(null);
            entityManager.remove(profile);
            entityManager.getTransaction().commit();
            return "Успешно удалено профиль ";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
