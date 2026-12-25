package com.example.todo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity  //jpa entity is used to specify that the class is an entity and is mapped to a database table.
@Table (name = "todo")
public class TodoModel implements Serializable {
    private static final long serialCode = 1L;

    @Id  // non primitive type is used because it can be null and primitive type cannot be null.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto incremented value is generated for the primary key.
    private Long id;//non primitive type is used because it can be null and primitive type cannot be null.
    
    @Column( nullable = false) // column name is specified and it cannot be null.
    private String title;
    @Column(columnDefinition = "TEXT") // column name is specified and it can be null.
    private String description;

    @Column(nullable =  false)
    private boolean completed=false;

    
    private LocalDateTime createAt;

    
    private LocalDateTime updateAt;
    @PrePersist
    protected void createAt(){
        createAt = LocalDateTime.now();
        updateAt = createAt;
    }
    @PreUpdate
    protected void updateAt(){
        updateAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public LocalDateTime getCreatedAt() {
        return createAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updateAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updateAt = updatedAt;
    }


}
