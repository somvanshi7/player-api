package com.backendjourney.playerapi;

import java.util.List;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/api/players")
public class PlayerController {
    private final PlayerService playerService;

    PlayerController(PlayerService playerService){
        this.playerService= playerService;
    }
    @GetMapping("/sample")
    public Player getSample(){
        return playerService.getSamplePlayer();
    }
    @GetMapping()
    public List<Player> getAll(){
        return playerService.getAllPlayers();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Player> getPlayerById(@PathVariable int id){
        Optional<Player> player = playerService.getPlayerById(id);
        if(player.isPresent()){
            return ResponseEntity.ok(player.get());
        }
        return ResponseEntity.notFound().build();
    }
    @PostMapping
    public ResponseEntity<Player> createPlayer(@RequestBody Player player){
        Player saved = playerService.addPlayer(player);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Player> updatePlayer(@PathVariable int id, @RequestBody Player updated){
        Optional<Player> player = playerService.updatePlayer(id, updated);
        if(player.isPresent()){
            return ResponseEntity.ok(player.get());
        }
        return ResponseEntity.notFound().build();
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlayer(@PathVariable int id){
        boolean deleted = playerService.deletePlayer(id);
        if(deleted){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
