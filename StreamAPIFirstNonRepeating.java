import java.util.Optional;

public class StreamAPIFirstNonRepeating {

    public static void main(String args[]) {

        // Q1. Find the first non repeating character in the collectiion.
       // String word = "swiss";
       
       // Optional<Character> output = word.chars().mapToObj(c -> (char) c)
       //         .filter(ch -> word.indexOf(ch) == word.lastIndexOf(ch)).findFirst();

       // System.out.println(output.get());

        // Q2. Find the 2nd non-repeating character in the collectiion.

        String word = "Mohammad";

        Optional<Character> output = word.chars().mapToObj(c ->(char) c)
                .filter(ch -> word.indexOf(ch) == word.lastIndexOf(ch)).skip(1).findFirst();

        System.out.println(output.get());

    }

}
