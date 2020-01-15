# CPU Scheduling Simulator (JavaFX)

Course project for ENCS339 Operating Systems at Birzeit University (January 2020). It's a JavaFX desktop app that generates a random workload and simulates two CPU scheduling algorithms on it.

**Team:** Mohammad Ghabin, Ayman Salman, Mohye Ahmad

## What it does

1. **Generate a workload.** You enter a file name, and the app writes a random input file:
   - 20 to 100 processes, each arriving 0 to 4 time units after the previous one
   - each process has 5 to 20 bursts of 2 to 120 time units, alternating CPU and I/O bursts

   Each line is `delay PID burst1 burst2 ...`. [`samples/sample-input.txt`](samples/sample-input.txt) is one generated file.
2. **Simulate.** Pick an algorithm and run it on the generated processes:
   - **SRTF** (shortest remaining time first): at every time unit, runs the arrived process with the least remaining burst.
   - **RR** (round robin): you enter a time quantum. Processes are ordered by PID (which follows arrival order), then each runs for up to one quantum in turn.

   In both, a process that finishes a CPU burst moves to an I/O waiting queue. The simulator runs the ready queue until it is empty, then advances the I/O queue until it is empty, and returns those processes to the ready queue, so CPU and I/O time don't overlap.
3. **Results.** A table shows each process's delay, arrival, start, end, turnaround and waiting time, plus CPU utilization, average waiting time and average turnaround time.

## Code

| File | Role |
|---|---|
| `src/application/Main.java` | JavaFX entry point |
| `src/application/IntroController.java` + `intro.fxml` | Input-file generator screen |
| `src/application/AlgorithmsController.java` + `Algorithms.fxml` | SRTF and RR simulation and the results table |
| `src/application/Process.java` | A process: PID, arrival, bursts, remaining time, timings |

## Running

Import the folder into Eclipse with e(fx)clipse (the `.project`, `.classpath` and `build.fxbuild` files are included), or compile with any Java 8 JDK that includes JavaFX. The main class is `application.Main`. The generated input file is written to the working directory.

## Limits

- The brief asked for three threads (arrivals, scheduler, I/O queue) sharing a clock. This version simulates everything in one loop on the JavaFX thread, without separate threads.
- Context-switch time (1 unit in the brief) is not modelled, and CPU and I/O bursts are simulated in alternating phases rather than in parallel.
- The results field labelled "throughput" in the window actually shows the average turnaround time.
- The background images are plain placeholders; the originals were web images that aren't ours to publish.
