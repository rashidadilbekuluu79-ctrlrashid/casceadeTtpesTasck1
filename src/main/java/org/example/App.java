package org.example;

import org.example.entity.*;
import org.example.enums.Gender;
import org.example.service.*;
import org.example.service.serviceImpl.*;

import java.time.LocalDate;
import java.util.List;

public class App {
    public static void main(String[] args) {
        // 1. Инициализация всех сервисов
        UserService userService = new UserServiceImpl();
        ProfileService profileService = new ProfileServiceImpl();
        PostService postService = new PostServiceImpl();
        CommentService commentService = new CommentServiceImpl();

        System.out.println("======= ЗАПУСК ТЕСТИРОВАНИЯ HIBERNATE TASK =======");

        // --- БЛОК 1: РАБОТА С USER И PROFILE ---
        System.out.println("\n--- [USER & PROFILE] ---");

        User user = new User();
        user.setUserName("rashid_dev");
        user.setEmail("rashid@mail.kg");
        user.setPassword("password123");
        System.out.println(userService.saveUser(user)); // Сохраняем (ID будет 1)

        // Проверяем поиск юзера по ID
        User foundUser = userService.findUserById(1L);
        System.out.println("Найден юзер: " + (foundUser != null ? foundUser.getUserName() : "Не найден"));

        // Создаем и привязываем профиль
        Profile profile = new Profile();
        profile.setFullName("Rashid Asantegin");
        profile.setGender(Gender.MALE);
        profile.setDateOfBirth(LocalDate.of(2004, 1, 1));
        profile.setBio("Learning Java and Hibernate");
        System.out.println(profileService.saveProfile(1L, profile));

        // Проверяем поиск профиля по ID пользователя
        Profile foundProfile = profileService.findProfileByUserId(1L);
        System.out.println("Найден профиль юзера 1: " + (foundProfile != null ? foundProfile.getFullName() : "Нет профиля"));

        // --- БЛОК 2: РАБОТА С POST ---
        System.out.println("\n--- [POSTS] ---");

        Post post = new Post();
        post.setImage("hibernate_schema.png");
        post.setDescription("Изучаю связи OneToOne и OneToMany");
        System.out.println(postService.savePost(1L, post)); // Сохраняем пост для юзера 1

        // Поиск постов пользователя
        List<Post> userPosts = postService.getPostByUserId(1L);
        System.out.println("Количество постов у юзера 1: " + userPosts.size());

        // Поиск постов по описанию (проверка ILIKE)
        System.out.println("Поиск постов со словом 'связи':");
        postService.searchPost("связи").forEach(p -> System.out.println("- " + p.getDescription()));

        // --- БЛОК 3: РАБОТА С COMMENT ---
        System.out.println("\n--- [COMMENTS] ---");

        Comment comment = new Comment();
        comment.setText("Крутой пост, всё понятно!");
        System.out.println(commentService.saveComment(1L, 1L, comment)); // Пост 1, Юзер 1

        // Получаем комментарии под постом
        System.out.println("Комменты под постом ID 1:");
        commentService.findCommentByPostId(1L).forEach(c -> System.out.println(">> " + c.getText()));

        // Обновление комментария
        commentService.updateComment(1L, "Обновил текст: Пост реально крутой!");
        System.out.println("Комментарий успешно обновлен.");

        // --- БЛОК 4: ПОЛУЧЕНИЕ ВСЕХ ДАННЫХ И УДАЛЕНИЕ ---
        System.out.println("\n--- [ALL DATA & DELETE] ---");

        // Вывод всех пользователей
        System.out.println("Все пользователи в системе:");
        userService.getAllUser().forEach(u -> System.out.println("User: " + u.getUserName()));

        // Удаление профиля (проверяем метод, который ты просил)
        System.out.println(profileService.deleteProfileByUserId(1L));

        // Удаление поста
        System.out.println(postService.deletePostById(1L));

        // Удаление комментария
        System.out.println(commentService.deleteComment(1L));

        // Финальное удаление пользователя
        System.out.println(userService.deleteUser(1L));

        System.out.println("\n======= ТЕСТ ЗАВЕРШЕН =======");
    }
}