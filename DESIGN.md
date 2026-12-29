# Design Specification

## Overview

The program runs from top to bottom:

1. Kruskal's algorithm chooses the pipes, printing each decision.
2. The totals are printed.
3. Every combination of pipes is tried, and the lowest cost found is compared with Kruskal's.

## Parts

| Part | Purpose |
|---|---|
| `Pipe` | A possible pipe: two pubs and a price |
| `Plan` | The pipes bought, and whether they connect every pub |
| `Groups` | Keeps track of which pubs are already connected |
| `kruskal` | Chooses the pipes |
| `cheapestByTryingEverything` | Finds the lowest cost by trying every combination |
| `main` | Runs the two methods and prints the results |

## Decisions

**Groups of connected pubs.** The algorithm has to ask one question repeatedly: are these two pubs already connected? Tracing a route through the pipes each time would work, but it is slow. Instead, each group of connected pubs has a leader, and two pubs are connected if they have the same leader. This is the standard *union-find* structure.

**An independent check.** Trying every combination uses neither sorting nor Kruskal's rule, so a mistake in either would show up as a disagreement. The check does share the `Groups` class with the algorithm, so it is not wholly independent: a mistake in `Groups` could affect both.

**A limit of 20 pipes on the check.** Each pipe doubles the number of combinations. Twenty pipes give 1,048,576, which is still practical.

**Comparing costs, not pipes.** When prices are equal there may be more than one cheapest answer. The check therefore compares the total costs, not the lists of pipes.

**The problem is written into the program.** This keeps it to one file with nothing to parse. The two lists are near the top, where they are easy to find and change.

## Requirements met

| Requirement | Where |
|---|---|
| R1 | `PUBS`, `PIPES` |
| R2, R3, R4 | `kruskal` |
| R5, R7, R8 | `main` |
| R6 | `cheapestByTryingEverything`, `main` |
| R9 | `Groups.indexOf` |
