package com.backendjourney.playerapi;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PlayerService {
    private final List<Player> players;

    PlayerService(List<Player> players){
        this.players= new ArrayList<>();
        this.players.add(new Player(10, "Modric", 38, 40, "Real Madrid"));
        this.players.add(new Player(11, "Gareth Bale", 37, 300, "Real Madrid"));
        this.players.add(new Player(12, "Ze Roberto", 43, 120, "Real Madrid"));
    }

    public Player getSamplePlayer(){
        return players.get(0);
    }
    public List<Player> getAllPlayers(){
        return players;
    }
}
