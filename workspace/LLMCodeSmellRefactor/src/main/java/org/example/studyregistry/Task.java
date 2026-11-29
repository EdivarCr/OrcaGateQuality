package org.example.studyregistry;

import java.time.LocalDateTime;
import java.util.Objects;

public class Task extends Registry {
    private String title;
    private String description;
    private String author;
    private LocalDateTime date;

    public Task(String title, String description, String author, LocalDateTime date) {
        this.title = title;
        this.name = title;
        this.description = description;
        this.author = author;
        this.date = date;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public void reschedule(LocalDateTime newDate) {
        if (newDate != null) {
            this.date = newDate;
        }
    }

    public boolean isOverdue(LocalDateTime referenceDate) {
        return this.date != null && referenceDate != null && this.date.isBefore(referenceDate);
    }

    public boolean isAuthoredBy(String candidateAuthor) {
        return this.author != null && this.author.equals(candidateAuthor);
    }

    public void updateDetails(String newTitle, String newDescription) {
        if (newTitle != null) {
            this.title = newTitle;
            this.name = newTitle;
        }
        if (newDescription != null) {
            this.description = newDescription;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Task)) {
            return false;
        }
        Task task = (Task) o;
        return Objects.equals(title, task.title)
                && Objects.equals(description, task.description)
                && Objects.equals(author, task.author)
                && Objects.equals(date, task.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, description, author, date);
    }

    @Override
    public String toString() {
        return "Task{"
                + "title='" + title + '\''
                + ", description='" + description + '\''
                + ", author='" + author + '\''
                + ", date=" + date
                + '}';
    }
}