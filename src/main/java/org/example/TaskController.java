package org.example;

import org.springframework.web.bind.annotation.* ;
import java.util.List ;
import java.util.Optional;

@RestController
@RequestMapping("/tasks")

public class TaskController{
    private final TaskService taskService ;

    public TaskController(TaskService taskService){
        this.taskService = taskService ;
    }


    @PostMapping

    public Task addTask(@RequestParam String name){
        return taskService.addTask(name);
    }

    @GetMapping

    public List<Task> getTasks(){
        return taskService.getTasks() ;
    }

    @GetMapping("/{id}")

    public Optional<Task> getTaskById(@PathVariable int id){
        return taskService.getTaskById(id) ;
    }

    @PutMapping("/{id}")

    public Optional<Task> updateTask(@PathVariable int id , @RequestParam String name){
        return taskService.updateTask(id , name) ;
    }

    @DeleteMapping("/{id}")

    public String deleteTask(@PathVariable int id){
        boolean removed = taskService.deleteTask(id) ;
        return removed? "Task deleted" : "Task not found" ;
    }









}


