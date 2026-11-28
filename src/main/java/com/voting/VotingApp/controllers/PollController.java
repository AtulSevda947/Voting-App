package com.voting.VotingApp.controllers;

import com.voting.VotingApp.model.Poll;
import com.voting.VotingApp.request.Vote;
import com.voting.VotingApp.services.PollService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@RestController
@RequestMapping("/api/polls")
@CrossOrigin(origins = "http://localhost:4200/")
public class PollController {
    private PollService pollService;

    public PollController(PollService pollService) {
        this.pollService = pollService;
    }


    @PostMapping
    public Poll createPoll(@RequestBody Poll poll){
        return pollService.createPoll(poll);
    }


    @GetMapping
    public List<Poll> getAllPoll(){
        return pollService.getAllPolls();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Poll> getPoll(@PathVariable  Long id){
        return pollService.getPollById(id).map(ResponseEntity :: ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //POST
    //VOTE
    //-> Service
    @PostMapping("/vote")
    public void vote(@RequestBody Vote vote){
        pollService.vote(vote.getPollId(),vote.getOptionIndex());
    }
}
