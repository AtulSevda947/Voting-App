import { Component, signal } from '@angular/core';

import { PollComponent } from './poll/poll.component';

@Component({
  imports: [PollComponent],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  protected readonly title = signal('poll-app');
}
