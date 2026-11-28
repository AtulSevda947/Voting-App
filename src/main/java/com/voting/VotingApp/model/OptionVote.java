package com.voting.VotingApp.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.Embeddable;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Embeddable
@JsonPropertyOrder({ "optionText", "voteCount" })
public class OptionVote {
    private String optionText;
    private Long voteCount = 0L;
}