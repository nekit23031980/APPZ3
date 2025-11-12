package com.example.lab;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Рівень PL: WebAPI контролер
@RestController
@RequestMapping("/api/ads") // Всі запити до /api/ads будуть оброблятися тут
public class AdvertisementController {

    // PL отримує BLL через DI
    private final BusinessLogic bll;

    // Ін'єкція BLL в PL через конструктор
    @Autowired
    public AdvertisementController(BusinessLogic bll) {
        this.bll = bll;
    }

    // --- 1. GET (для "Добре" і "Відмінно") ---
    // Отримати всі активні оголошення
    // GET http://localhost:8080/api/ads
    @GetMapping
    public List<Advertisement> getAllActiveAds() {
        // PL не має бізнес-логіки, він просто викликає BLL
        return bll.getAllActiveAds();
    }

    // Отримати "мої" оголошення
    // GET http://localhost:8080/api/ads/my?userId=1
    @GetMapping("/my")
    public List<Advertisement> getMyAds(@RequestParam int userId) {
        // УВАГА: В реальному житті ID користувача брався б з токена (аутентифікації),
        // але для лаби передача через параметр є припустимим спрощенням.
        return bll.getAdsByAuthor(userId);
    }
    
    // --- 2. POST (для "Відмінно") ---
    // Створити нове оголошення
    // POST http://localhost:8080/api/ads?userId=1
    @PostMapping
    public ResponseEntity<String> createAd(@RequestBody CreateAdDto adDto, @RequestParam int userId) {
        bll.createAd(
            adDto.getTitle(), 
            adDto.getContent(), 
            userId, // Автор
            adDto.getCategoryId(), 
            adDto.getTagIds()
        );
        return ResponseEntity.ok("Оголошення створено");
    }

    // --- 3. PUT (для "Відмінно") ---
    // Деактивувати оголошення
    // PUT http://localhost:8080/api/ads/1/deactivate?userId=1
    @PutMapping("/{id}/deactivate")
    public ResponseEntity<String> deactivateAd(@PathVariable int id, @RequestParam int userId) {
        // Вся бізнес-логіка (перевірка авторства) відбувається в BLL
        boolean success = bll.deactivateAd(id, userId);
        
        if (success) {
            return ResponseEntity.ok("Оголошення деактивовано");
        } else {
            // Повертаємо 403 Forbidden (немає прав) або 404 (не знайдено)
            return ResponseEntity.status(403).body("Помилка: Оголошення не знайдено або ви не є автором");
        }
    }

    // --- 4. DELETE (для "Відмінно") ---
    // Видалити оголошення
    // DELETE http://localhost:8080/api/ads/1?userId=1
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAd(@PathVariable int id, @RequestParam int userId) {
        // Вся бізнес-логіка (перевірка авторства) відбувається в BLL
        boolean success = bll.deleteAd(id, userId);
        
        if (success) {
            return ResponseEntity.ok("Оголошення видалено");
        } else {
            // Повертаємо 403 Forbidden (немає прав) або 404 (не знайдено)
            return ResponseEntity.status(403).body("Помилка: Оголошення не знайдено або ви не є автором");
        }
    }
}