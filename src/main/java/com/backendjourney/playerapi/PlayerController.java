package com.backendjourney.playerapi;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PlayerController {
    private final PlayerService playerService;

    PlayerController(PlayerService playerService){
        this.playerService= playerService;
    }
    @GetMapping("/api/players/sample")
    public Player getSample(){
        return playerService.getSamplePlayer();
    }
    @GetMapping("/api/players")
    public List<Player> getAll(){
        return playerService.getAllPlayers();
    }
}
