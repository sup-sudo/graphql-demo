package com.sup_sudo.graphql.controller;


import com.sup_sudo.graphql.model.Player;
import com.sup_sudo.graphql.model.Team;
import com.sup_sudo.graphql.service.PlayerService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Optional;

@Controller
public class PlayerController {

    private final PlayerService playerService;

    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    @QueryMapping(value = "findAll") //use name/value args for mapping query
    public List<Player> getAll() {
        return playerService.findAll();
    }

    @QueryMapping(value = "findById")
    public Optional<Player> getById(@Argument Integer id){
        return playerService.findById(id);
    }


    @MutationMapping(value = "createPlayer")
    public Player createNewPlayer(@Argument String name, @Argument Team team){
        return playerService.create(name, team);
    }

    @MutationMapping(value = "deletePlayer")
    public Player deletePlayer(@Argument Integer id){
        return playerService.delete(id);
    }
    @MutationMapping(value = "updatePlayer")
    public Player updatePlayer(@Argument Integer id, @Argument String name, @Argument Team team){
        return playerService.update(id, name, team);
    }
}
