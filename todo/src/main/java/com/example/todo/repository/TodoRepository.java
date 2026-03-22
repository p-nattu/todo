package com.example.todo.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.todo.entity.Todo;

/**
 * Todoテーブルに対するDB操作を行うインターフェース
 */
public interface TodoRepository extends JpaRepository<Todo, Integer> {
	
	/**
     * 今日のタスクを取得
     */
    List<Todo> findByDeadline(LocalDate deadline);

    /**
     * 期限が近い順に全件取得
     * Asc は昇順（小さい順、早い日付順）
     */
    List<Todo> findAllByOrderByDeadlineAsc();
}