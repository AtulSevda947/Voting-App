import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { PollService } from '../poll';
import { Poll } from '../poll.models';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  standalone: true,
  imports: [CommonModule, FormsModule],
  selector: 'app-poll',
  styleUrl: './poll.css',
  templateUrl: './poll.html',
})
export class PollComponent implements OnInit {
  newPoll: any = {
    question: '',
    options: [
      { optionText: '', voteCount: 0 },
      { optionText: '', voteCount: 0 },
    ],
  };
  polls: Poll[] = [];

  constructor(
    private pollService: PollService,
    private cdr: ChangeDetectorRef,
  ) {}

  ngOnInit(): void {
    this.loadPolls();
  }

  loadPolls() {
    this.pollService.getPolls().subscribe({
      next: (data) => {
        this.polls = [...data];
        this.cdr.detectChanges(); // Forces Angular to display polls immediately
      },
      error: (error) => {
        console.error('Error fetching polls:', error);
      },
    });
  }

  addOption() {
    this.newPoll.options.push({ optionText: '', voteCount: 0 });
  }

  createPoll() {
    const pollPayload = {
      question: this.newPoll.question,
      options: this.newPoll.options.map((opt: any) => ({
        optionText: opt.optionText,
        voteCount: 0,
      })),
    };

    this.pollService.createPoll(pollPayload as any).subscribe({
      next: (data) => {
        console.log('Poll saved', data);
        // Create a new array reference so Angular detects the change immediately
        this.polls = [...this.polls, data];

        // Reset form without re-introducing an id
        this.newPoll = {
          question: '',
          options: [
            { optionText: '', voteCount: 0 },
            { optionText: '', voteCount: 0 },
          ],
        };

        this.cdr.detectChanges(); // Trigger UI refresh
      },
      error: (error) => {
        console.error('Error creating poll:', error);
      },
    });
  }

  vote(pollId: number, optionIndex: number) {
    this.pollService.vote(pollId, optionIndex).subscribe({
      next: () => {
        const poll = this.polls.find((p) => p.id === pollId);
        if (poll) {
          poll.options[optionIndex].voteCount++;
        }
      },

      error: (error) => {
        console.error('Error voting on a poll:', error);
      },
    });
  }

  trackByIndex(index: number): number {
    return index;
  }
}
