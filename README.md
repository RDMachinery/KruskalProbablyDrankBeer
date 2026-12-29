# Kruskal's Algorithm: Connecting Six Pubs

A small Java program that finds the cheapest way to connect a set of places, using Kruskal's algorithm. It then checks its own answer by trying every possible combination.

Repository: https://GitHub.com/RDMachinery/KruskalProbablyDrankBeer

I wrote about this problem in an article for non-programmers. This is the same problem, with the same figures, as a working program.

## The problem

Six pubs are to be supplied with beer from a single brewery through underground pipes. A pub doesn't need its own pipe back to the brewery, because beer can pass through one pub on its way to the next. All that matters is that every pub is connected to the rest by some route.

There are eight possible pipes, each with a price. Buying all of them would cost £44,000. Which ones should be bought so that every pub is connected for the least money?

## The method

Joseph Kruskal, an American mathematician, published this method in 1956:

1. Sort the pipes by price, cheapest first.
2. Take the next pipe on the list.
3. If it joins two pubs that aren't already connected, buy it. If they are, skip it.
4. Carry on until every pub is connected.

The result is called a *minimum spanning tree*. It costs the least, it reaches every pub, and it contains no loops.

## Running it

You will need Java 16 or later. There is nothing else to install and nothing to build. Download the file, open a terminal in the same folder and type:

```
java KruskalProbablyDrankBeer.java
```

## What it prints

```
Working through the pipes, cheapest first:

  The Anchor to The Bull     £ 2,000  buy
  The Crown to The Dog       £ 3,000  buy
  The Bull to The Crown      £ 4,000  buy
  The Anchor to The Crown    £ 5,000  skip, already connected
  The Dog to The Eagle       £ 6,000  buy
  The Bull to The Dog        £ 7,000  skip, already connected
  The Eagle to The Fox       £ 8,000  buy

Every pub is connected with 5 pipes.
Cost of these pipes:  £23,000
Cost of every pipe:   £44,000

Checked all 256 combinations. The lowest possible cost is £23,000.
Kruskal's algorithm found the cheapest answer.
```

The eighth pipe, from The Dog to The Fox, is missing from the list. By the time the program would have reached it, every pub was connected, so it stopped.

## Checking the answer

I didn't want the program simply to announce that its answer was the cheapest. Having run Kruskal's algorithm, it goes on to try all 256 combinations of the eight pipes, and finds the lowest cost that connects every pub. The two figures should agree.

This is only possible because the problem is small. Each extra pipe doubles the number of combinations, so the check is left out when there are more than 20 pipes. Kruskal's algorithm has no such difficulty.

## Trying your own problem

Near the top of the program are two lists, `PUBS` and `PIPES`. Change the names and prices and run it again. The places needn't be pubs. The names in `PIPES` must match those in `PUBS` exactly, and prices are in whole pounds.

If the pipes can't connect every place, the program says so.

## What it doesn't do

It finds the lowest total cost and nothing more. It doesn't find the shortest route between two particular places, and it doesn't provide a spare route in case a pipe fails.

## Article

[How To Use Kruskal's Algorithm To Join Up Six Pubs Without Going Bankrupt](https://medium.com/@mariogianota/how-to-use-kruskals-algorithm-to-join-up-six-pubs-without-going-bankrupt-f022adaffbb1)
