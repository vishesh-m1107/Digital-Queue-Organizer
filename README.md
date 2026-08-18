# Digital Queue Organizer

A console-based queue management system built in Java that simulates real-world queuing — like hospitals, ticket counters, or service desks — with token generation, priority handling, and estimated wait times.

## Problem

Physical queues are inefficient: people don't know their wait time, and urgent cases (emergencies, senior citizens) often have no fair way to be prioritized without disrupting the whole line.

## What it does

- Generates a unique token number for each person joining the queue
- Supports **priority queuing** — priority cases are served before regular ones, without needing a second physical line
- Calculates **estimated wait time** based on queue position and average service time
- Lets an operator "serve" the next person and view the live queue at any point

## How it works

- `Ticket.java` — represents a single person in the queue (token number, name, priority flag)
- `QueueManager.java` — manages two separate queues (priority and normal) using Java's `Queue` interface (`LinkedList` implementation), handles adding, serving, and wait-time calculation
- `Main.java` — menu-driven console interface to interact with the system

## Tech Used

- Java
- Java Collections Framework (`Queue`, `LinkedList`)
- OOP principles (encapsulation, separation of concerns across classes)

## How to run

1. Clone this repository
2. Compile all files:
   ```
   javac Main.java Ticket.java QueueManager.java
   ```
3. Run:
   ```
   java Main
   ```

## Example

```
===== Digital Queue Organizer =====

1. Add person to queue
2. Serve next person
3. View current queue
4. Exit
Choose an option: 1
Enter name: Rohan
Is this a priority case? (y/n): n
Added: Token #1 - Rohan
Estimated wait time: 5 minutes
```

## Possible Future Improvements

- Persist queue state to a file so it survives restarts
- Add a GUI or web interface
- Track average actual service time dynamically instead of a fixed value
