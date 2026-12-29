# Technical Specification

## Environment

- Source file: `KruskalProbablyDrankBeer.java`
- Java 16 or later (the program uses records)
- Run with `java KruskalProbablyDrankBeer.java`
- No arguments, input files or external libraries

## Data

| Item | Type | Notes |
|---|---|---|
| `PUBS` | `List<String>` | Names must be unique |
| `PIPES` | `List<Pipe>` | Names must match those in `PUBS` |
| `Pipe` | record | `from`, `to`, `cost` in whole pounds |
| `Plan` | record | `pipes` in the order bought, `complete` |
| `MAX_PIPES_TO_CHECK` | `int` | 20 |

Costs are held as `int`, so no total may exceed 2,147,483,647.

## Groups

A union-find structure held in two arrays. `parent[i]` is the next pub on the way to the leader of pub `i`, and a leader is its own parent. `size[i]` is the number of pubs in the group led by `i`.

- `join(a, b)` merges two groups and returns `true`, or returns `false` if the pubs were already connected. The smaller group is attached to the larger (*union by size*).
- `leaderOf(i)` follows parents to the leader, shortening the path as it goes (*path halving*).
- `allConnected()` is true when one group remains.
- `indexOf(pub)` searches the list of names, and throws `IllegalArgumentException` if the name is unknown.

## kruskal

1. Copy the pipes and sort the copy by cost. The sort is stable, so pipes of equal price keep their original order.
2. For each pipe, stop if every pub is connected. Otherwise call `join`, and buy the pipe if it returns `true`.
3. Return the pipes bought and whether every pub was connected.

## cheapestByTryingEverything

Each combination is an `int` from 0 to 2^E - 1, where E is the number of pipes. If bit `i` is set, pipe `i` is in the combination. The method returns the lowest cost that connects every pub, or -1 if none does.

## Running time

With V pubs and E pipes:

| Method | Time |
|---|---|
| `kruskal` | O(E log E) for the sort, plus O(E V) for looking up names in a list |
| `cheapestByTryingEverything` | O(2^E × E V) |

For large problems the name lookup should be replaced by a `HashMap`. The time for Kruskal's algorithm would then be governed by the sort.

## Testing

- The six pubs problem gives five pipes costing £23,000, and the check agrees.
- The algorithm and the check were compared on 2,000 random problems of two to seven places and up to eleven pipes, including 268 that could not be connected. They agreed every time. This test is not part of the repository.
