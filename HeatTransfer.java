import java.util.*;

public class HeatTransfer {

    public static final int NUM_ITERATIONS = 200;

    public static void main(String[] args) {
        double[][] probs = new double[10][10];
        probs[0][0] = 1;

        for (int i=0; i<NUM_ITERATIONS; i++) {
            iterate(probs);
        }

        printArray(probs);

    }

    public static void printArray(double[][] probs) {
        for (int i=0; i<probs.length; i++) {
            for (int j=0; j<probs[i].length; j++) {
                System.out.printf("%.5f   ", probs[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void iterate(double[][] probs) {
        double[][] newProbs = new double[probs.length][probs[0].length];
        for (int i=0; i<probs.length; i++) {
            for (int j=0; j<probs[0].length; j++) {
                List<Pair> neighbors = getNeighbors(probs, new Pair(i,j));
                for (Pair pair : neighbors) {
                    newProbs[pair.x][pair.y] += 1.0/neighbors.size() * probs[i][j];
                }
            }
        }
        for (int i=0; i<probs.length; i++) {
            for (int j=0; j<probs[0].length; j++) {
                probs[i][j] = newProbs[i][j];
            }
        }
    }

    public static List<Pair> getNeighbors(double[][] probs, Pair pair) {
        List<Pair> ret = new ArrayList<>();
        if (pair.x > 0) {
            ret.add(new Pair(pair.x-1, pair.y));
        }

        if (pair.x < probs.length - 1) {
            ret.add(new Pair(pair.x+1, pair.y));
        }

        if (pair.y > 0) {
            ret.add(new Pair(pair.x, pair.y-1));
        }

        if (pair.y < probs[0].length - 1) {
            ret.add(new Pair(pair.x, pair.y+1));
        }

        return ret;
    }
}
