package com.backendjourney.playerapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PlayerController {
    
    @GetMapping("/api/players/sample")
    public Player getSamplePlayer(){
        return new Player(10, "Modric", 38, 40, "Real Madrid");
    }
}
