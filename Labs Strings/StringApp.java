import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class StringApp {

  /**
   * Reads the contents of a file and returns it as a String.
   *
   * @param path the path to the file
   * @return the contents of the file as a String, or "file not found!" if an IOException occurs
   */
  public static String readFileAsString(String path) {
    try {
      return Files.readString(Path.of(path));
    } catch (IOException e) {
      return "file not found!";
    }
  }

  // Part 1
  public static String pow(String s, int n) {
    StringBuilder result = new StringBuilder();
    for (int i=0; i<n; i++) {
      result.append(s);
    }
    return result.toString();
  }

// Part 2
  public static int factorCount(String a, String f) {
      int count = 0;
      int index = a.indexOf(f);
      
      while (index != -1) {
          count++;
          index = a.indexOf(f, index + f.length());
      }
      
      return count;
  }

  public static int factorCount(String a, String f, boolean caseSensitive) {
      if (!caseSensitive) {
          a = a.toLowerCase();
          f = f.toLowerCase();
      }
      return factorCount(a, f);
  }

    // Part 3
  public static void main(String[] args) {
      if (args.length < 1) {
          System.out.println("Too few parameters!");
          System.out.println("Usage: java StringApp \"input text\"");
          return;
      }
      String input = args[0].toLowerCase();
      int[] letterCounts = new int[26];

      for (int i = 0; i < input.length(); i++) {
          char c = input.charAt(i);
          if (c >= 'a' && c <= 'z') {
              letterCounts[c - 'a']++;
          }
      }

      for (char letter = 'a'; letter <= 'z'; letter++) {
          System.out.println(letter + ": " + letterCounts[letter - 'a']);
      }
  }
}
