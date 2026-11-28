package com.voting.VotingApp.services;

import com.voting.VotingApp.model.OptionVote;
import com.voting.VotingApp.model.Poll;
import com.voting.VotingApp.repository.PollRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PollService {
private final PollRepository pollRepository;

    public PollService(PollRepository pollRepository) {
        this.pollRepository = pollRepository;
    }

    public Poll createPoll(Poll poll) {
        return pollRepository.save(poll);
    }

    public List<Poll> getAllPolls() {
        return pollRepository.findAll();
    }

    public Optional<Poll> getPollById(Long id) {
        return  pollRepository.findById(id);
    }

    public void vote(Long pollId, int optionIndex) {
        // Get the Poll From DB
        Poll poll = pollRepository.findById(pollId)
                .orElseThrow(()->new RuntimeException("Poll Not Found"));
        // Get All options
        List<OptionVote> options = poll.getOptions();

        // If index for vote is not valid , Throw error
        if (optionIndex < 0|| optionIndex>= options.size()){
            throw new IllegalArgumentException("Invalid Option Index");
        }
        // Get Selected Option
        OptionVote selectedOption = options.get(optionIndex);
        //Increment Vote for Selected Option
        selectedOption.setVoteCount(selectedOption.getVoteCount()+1);
        // Save incremented vote option into the database
        pollRepository.save(poll);
    }
}
