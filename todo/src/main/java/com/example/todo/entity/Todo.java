package com.example.todo.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.Data;

/** 
 * Todoエンティティ
 */
@Entity
@Table(name = "todo")
@Data
public class Todo {
	// ID
    @Id
    @GeneratedValue
    private Integer id;
    // タスクの内容
    private String content;
    // タスクの担当者
    @Column(name = "user_name")
    private String userName;
    // タスクの期限
    private LocalDate deadline;
    // タスクの作成日
    private LocalDate createdAt;
}