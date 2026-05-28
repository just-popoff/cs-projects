package bomb;

import common.IntList;

public class BombMain {
    public static void main(String[] args) {
        int phase = 2;
        if (args.length > 0) {
            phase = Integer.parseInt(args[0]);
        }
        // TODO: Find the correct passwords to each phase using debugging techniques
        Bomb b = new Bomb();
        if (phase >= 0) {
            b.phase0("39291226");
        }
        if (phase >= 1) {
            b.phase1(IntList.of(0, 9, 3, 0, 8)); // Figure this out too
        }
        if (phase >= 2) {
            /**
             * @source https://stackoverflow.com/questions/2804827/create-a-string-with-n-characters
             * I used Stack Overflow to try and find a more efficient way of making a string of n characters long with spaces in between.
            */
            b.phase2("-81201430 ".repeat(1340));
        }
    }
}
