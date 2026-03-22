package com.example.todo.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.todo.entity.Todo;
import com.example.todo.repository.TodoRepository;

/**
 * Todoアプリの画面遷移と処理を担当するコントローラー
 */
@Controller
public class TodoController {

    // TodoRepositoryを使ってDB操作を行う
    private final TodoRepository todoRepository;

    // コンストラクタインジェクション
    public TodoController(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    // トップ画面を表示
    @GetMapping("/")
    public String index(Model model) {

        // Todoテーブルの全件データを取得
        List<Todo> todoList = todoRepository.findAll();

        // HTMLで使えるようにtodoListという名前で渡す
        model.addAttribute("todoList", todoList);

        // templates/index.html を表示
        return "index";
    }

    // タスク追加画面を表示
    @GetMapping("/add")
    public String addForm(Model model) {

        // フォームにひも付ける空のTodoオブジェクトを作る
        model.addAttribute("todo", new Todo());

        // templates/add.html を表示
        return "add";
    }

    // フォームで入力されたタスクを保存
    @PostMapping("/add")
    public String addTodo(@ModelAttribute Todo todo) {

        // DBに保存する
        todoRepository.save(todo);

        // 保存後はトップ画面へ戻る
        return "redirect:/";
    }

    // 今日が期限のタスクだけを表示
    @GetMapping("/today")
    public String today(Model model) {

        // 今日の日付を取得
        LocalDate today = LocalDate.now();

        // 今日が期限のタスクだけ取得
        List<Todo> todoList = todoRepository.findByDeadline(today);

        // HTMLへ渡す
        model.addAttribute("todoList", todoList);

        // index.html を再利用して表示
        return "index";
    }

    // 期限が近い順にタスクを表示
    @GetMapping("/sort")
    public String sort(Model model) {

        // deadlineの昇順で取得
        List<Todo> todoList = todoRepository.findAllByOrderByDeadlineAsc();

        // HTMLへ渡す
        model.addAttribute("todoList", todoList);

        // index.html を再利用して表示
        return "index";
    }
}