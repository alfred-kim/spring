package org.example;

public class Task{

    private int Id ;
    private String name ;

    public Task(int Id ,String name){

        this.Id = Id ;
        this.name= name ;

    }

    //Getters and setters

    public int getId(){

        return Id ;

    }

    public void setId(int Id){

        this.Id = Id;

    }

    public String getName(){
        return name ;
    }

    public void setName(String name){

        this.name = name ;

    }






}