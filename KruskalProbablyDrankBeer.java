import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Finds the cheapest set of pipes that connects six pubs, using Kruskal's
 * algorithm, then checks the answer by trying every possible combination.
 *
 * Run with: java KruskalProbablyDrankBeer.java
 */
public class KruskalProbablyDrankBeer {

    /** A possible pipe between two pubs, and its price in pounds. */
    record Pipe(String from, String to, int cost) {
        @Override
        public String toString() {
            return from + " to " + to;
        }
    }

    /** The pipes chosen, and whether they connect every pub. */
    record Plan(List<Pipe> pipes, boolean complete) {
        int cost() {
            return totalCost(pipes);
        }
    }

    // The problem to solve. Change these two lists to try your own.

    static final List<String> PUBS = List.of(
            "The Anchor", "The Bull", "The Crown",
            "The Dog", "The Eagle", "The Fox");

    static final List<Pipe> PIPES = List.of(
            new Pipe("The Anchor", "The Bull", 2000),
            new Pipe("The Crown", "The Dog", 3000),
            new Pipe("The Bull", "The Crown", 4000),
            new Pipe("The Anchor", "The Crown", 5000),
            new Pipe("The Dog", "The Eagle", 6000),
            new Pipe("The Bull", "The Dog", 7000),
            new Pipe("The Eagle", "The Fox", 8000),
            new Pipe("The Dog", "The Fox", 9000));

    /** Above this many pipes there are too many combinations to try them all. */
    static final int MAX_PIPES_TO_CHECK = 20;

    /**
     * Keeps track of which pubs are already connected to one another.
     * Each group of connected pubs has one leader. Two pubs are connected
     * if they have the same leader. This is known as a union-find structure.
     */
    static class Groups {
        private final List<String> pubs;
        private final int[] parent;
        private final int[] size;
        private int count;

        Groups(List<String> pubs) {
            this.pubs = pubs;
            parent = new int[pubs.size()];
            size = new int[pubs.size()];
            count = pubs.size();
            for (int i = 0; i < parent.length; i++) {
                parent[i] = i;      // every pub starts alone, as its own leader
                size[i] = 1;
            }
        }

        /** Joins the groups holding two pubs. Returns false if they were already connected. */
        boolean join(String a, String b) {
            int leaderA = leaderOf(indexOf(a));
            int leaderB = leaderOf(indexOf(b));
            if (leaderA == leaderB) {
                return false;
            }
            if (size[leaderA] < size[leaderB]) {    // attach the smaller group to the larger
                int swap = leaderA;
                leaderA = leaderB;
                leaderB = swap;
            }
            parent[leaderB] = leaderA;
            size[leaderA] += size[leaderB];
            count--;
            return true;
        }

        boolean allConnected() {
            return count <= 1;
        }

        private int leaderOf(int i) {
            while (parent[i] != i) {
                parent[i] = parent[parent[i]];      // shorten the path for next time
                i = parent[i];
            }
            return i;
        }

        private int indexOf(String pub) {
            int i = pubs.indexOf(pub);
            if (i < 0) {
                throw new IllegalArgumentException("Unknown pub: " + pub);
            }
            return i;
        }
    }

    /** Kruskal's algorithm. Prints each decision as it is made. */
    static Plan kruskal(List<String> pubs, List<Pipe> pipes) {
        List<Pipe> sorted = new ArrayList<>(pipes);
        sorted.sort(Comparator.comparingInt(Pipe::cost));

        Groups groups = new Groups(pubs);
        List<Pipe> bought = new ArrayList<>();
        for (Pipe pipe : sorted) {
            if (groups.allConnected()) {
                break;
            }
            boolean needed = groups.join(pipe.from(), pipe.to());
            if (needed) {
                bought.add(pipe);
            }
            System.out.printf("  %-26s £%,6d  %s%n", pipe, pipe.cost(),
                    needed ? "buy" : "skip, already connected");
        }
        return new Plan(bought, groups.allConnected());
    }

    /** Tries every combination of pipes. Returns the lowest cost that connects every pub, or -1. */
    static int cheapestByTryingEverything(List<String> pubs, List<Pipe> pipes) {
        int best = -1;
        for (int combination = 0; combination < (1 << pipes.size()); combination++) {
            Groups groups = new Groups(pubs);
            int cost = 0;
            for (int i = 0; i < pipes.size(); i++) {
                if ((combination & (1 << i)) != 0) {    // is pipe i in this combination?
                    groups.join(pipes.get(i).from(), pipes.get(i).to());
                    cost += pipes.get(i).cost();
                }
            }
            if (groups.allConnected() && (best == -1 || cost < best)) {
                best = cost;
            }
        }
        return best;
    }

    static int totalCost(List<Pipe> pipes) {
        return pipes.stream().mapToInt(Pipe::cost).sum();
    }

    public static void main(String[] args) {
        System.out.println("Working through the pipes, cheapest first:");
        System.out.println();
        Plan plan = kruskal(PUBS, PIPES);
        System.out.println();

        if (!plan.complete()) {
            System.out.println("These pipes cannot connect every pub.");
            return;
        }

        System.out.printf("Every pub is connected with %d pipes.%n", plan.pipes().size());
        System.out.printf("Cost of these pipes:  £%,d%n", plan.cost());
        System.out.printf("Cost of every pipe:   £%,d%n", totalCost(PIPES));
        System.out.println();

        if (PIPES.size() > MAX_PIPES_TO_CHECK) {
            System.out.println("Too many pipes to check by trying every combination.");
            return;
        }
        int best = cheapestByTryingEverything(PUBS, PIPES);
        System.out.printf("Checked all %,d combinations. The lowest possible cost is £%,d.%n",
                1 << PIPES.size(), best);
        System.out.println(best == plan.cost()
                ? "Kruskal's algorithm found the cheapest answer."
                : "Kruskal's algorithm did NOT find the cheapest answer.");
    }
}
