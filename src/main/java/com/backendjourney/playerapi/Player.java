package com.backendjourney.playerapi;

public class Player {
    private Integer id;
    private String name;
    private int age;
    private int goals;
    private String clubName;

    public Player(Integer id, String name, int age, int goals, String clubName){
        this.id=id;
        this.name=name;
        this.age=age;
        this.goals=goals;
        this.clubName=clubName;
    }
    public Player(){}

    public void setId(Integer id){ this.id=id; }
    public void setName(String name){ this.name=name; }
    public void setAge(int age){ this.age=age; }
    public void setGoals(int goals){ this.goals=goals; }
    public void setClubName(String clubName){ this.clubName=clubName; }
    public Integer getId(){ return id; }
    public String getName(){ return name; }
    public int getAge(){ return age; }
    public int getGoals(){ return goals; }
    public String getClubName(){ return clubName; }
    @Override
    public String toString(){
        return id+ " | " + name+ " | "+ age+" | "+ goals+ " | "+clubName;
    }
}
