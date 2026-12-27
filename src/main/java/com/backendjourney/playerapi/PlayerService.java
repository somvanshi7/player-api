package com.backendjourney.playerapi;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Objects;
import java.util.ArrayList;
import java.util.Optional;

@Service
public class PlayerService {
    private final List<Player> players;

    PlayerService(){
        this.players= new ArrayList<>();
        this.players.add(new Player(10, "Modric", 38, 40, "Real Madrid"));
        this.players.add(new Player(11, "Gareth Bale", 37, 300, "Real Madrid"));
        this.players.add(new Player(12, "Ze Roberto", 43, 120, "Real Madrid"));
    }

    public Optional<Player> getPlayerById(Integer id){
        for(Player p : players){
            if(Objects.equals(p.getId(),id)){
                return Optional.of(p);
            }
        }
        return Optional.empty();
    }
    public Player addPlayer(Player player){
        players.add(player);
        return player;
    }
    public Optional<Player> updatePlayer(Integer id, Player updated){
        for(Player p : players){
            if(Objects.equals(p.getId(),id)){
                p.setName(updated.getName());
                p.setAge(updated.getAge());
                p.setGoals(updated.getGoals());
                p.setClubName(updated.getClubName());
                return Optional.of(p);
            }
        }
        return Optional.empty();
    }
    public boolean deletePlayer(Integer id){
        return players.removeIf(p->Objects.equals(p.getId(),id));
    }
    public List<Player> getAllPlayers(){
        return players;
    }
    public List<Player> getPlayerByClub(String clubName){
        List<Player> playersByClub = new ArrayList<>();
        for(Player p : players){
            if(p.getClubName().equalsIgnoreCase(clubName)) playersByClub.add(p);
        }
        return playersByClub;
    }
    public Optional<Player> incrementPlayerGoal(Integer id){
        for(Player p : players){
            if(Objects.equals(p.getId(),id)){
                int currGoals = p.getGoals();
                p.setGoals(currGoals+1);
                return Optional.of(p);
            }
        }
        return Optional.empty();
    }
}
