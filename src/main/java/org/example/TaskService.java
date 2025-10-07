package org.example;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private List<Task> tasks = new ArrayList<>() ;

    private int nextId = 1 ;

    //ADD task

    public Task addTask(String name){

        Task task = new Task(nextId++ , name) ;

        return task ;

    }

    //GET tasks

    public List<Task> getTasks(){
        return tasks  ;
    }

    //Get Task by ID

    public Optional<Task>getTaskById(int id ){

        for(Task task : tasks){

            if(task.getId()==id){
                return Optional.of(task) ;
            }
        }

        return Optional.empty() ;

    }

    //Update Task

    public Optional<Task> updateTask(int id , String newName){

        Optional<Task>task = getTaskById(id) ;
        task.ifPresent(t->t.setName(newName));
        return task  ;



    }

    //Delete Task

    public boolean deleteTask(int id ){

        return tasks.removeIf(t->t.getId()==id) ;

    }










}
