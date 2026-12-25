package com.backendjourney.playerapi;

public class Player {
    private int id;
    private String name;
    private int age;
    private int goals;
    private String clubName;

    public Player(int id, String name, int age, int goals, String clubName){
        this.id=id;
        this.name=name;
        this.age=age;
        this.goals=goals;
        this.clubName=clubName;
    }

    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public int getGoals(){
        return goals;
    }
    public String getClubName(){
        return clubName;
    }
    @Override
    public String toString(){
        return id+ " | " + name+ " | "+ age+" | "+ goals+ " | "+clubName;
    }
}
