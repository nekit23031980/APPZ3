package com.example.lab;
import java.util.List;

// DTO - Модель, з якою працює рівень представлення (PL)
// Використовується для прийому даних від клієнта при створенні оголошення
public class CreateAdDto {
    private String title;
    private String content;
    private int categoryId;
    private List<Integer> tagIds;

    // Getters
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public int getCategoryId() { return categoryId; }
    public List<Integer> getTagIds() { return tagIds; }

    // Setters (потрібні для Spring, щоб розпарсити JSON)
    public void setTitle(String title) { this.title = title; }
    public void setContent(String content) { this.content = content; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
    public void setTagIds(List<Integer> tagIds) { this.tagIds = tagIds; }
}