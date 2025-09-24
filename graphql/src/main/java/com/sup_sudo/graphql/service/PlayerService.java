package com.sup_sudo.graphql.service;

import com.sup_sudo.graphql.model.Player;
import com.sup_sudo.graphql.model.Team;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class PlayerService {

    private static final Logger log = LoggerFactory.getLogger(PlayerService.class);
    private List<Player> playerList = new ArrayList<>();

    private AtomicInteger id = new AtomicInteger();

    public List<Player> findAll(){
        return playerList;
    }

    public Optional<Player> findById(Integer id){
        return playerList.stream().filter(predicate->predicate.id() == id).findFirst();
    }

    public Player create(String name, Team team){
        Player player = new Player(id.incrementAndGet(), name, team);
        playerList.add(player);
        return player;
    }

    public Player delete(Integer id){
        Optional<Player> player = playerList.stream().filter(predicate -> predicate.id()==id).findFirst();
        if(player.isPresent()){
            playerList.remove(player.get());
        }
        else throw new IllegalArgumentException("Invalid ID");
        return player.get();
    }

    public Player update(Integer id, String name, Team team){
        Optional<Player> player = playerList.stream().filter(predicate -> predicate.id()==id).findFirst();
        Player updatedPlayer = new Player(id, name, team);
        if(player.isPresent()){
            int index = playerList.indexOf(player.get());
            playerList.set(index, updatedPlayer);
        }
        else throw new IllegalArgumentException("Invalid ID");
        return updatedPlayer;
    }
    public List<Player> findByTeam(Team team){
        return playerList.stream().filter(predicate->predicate.team()==team).toList();
    }

    @PostConstruct
    private void init(){
        playerList.add(new Player(id.incrementAndGet(), "MS Dhoni", Team.CSK));
        playerList.add(new Player(id.incrementAndGet(), "Virat Kohli", Team.RCB));
        playerList.add(new Player(id.incrementAndGet(), "Rishabh Pant", Team.KKR));
        playerList.add(new Player(id.incrementAndGet(), "Jaspreet Bumrah", Team.KKR));
    }

}
