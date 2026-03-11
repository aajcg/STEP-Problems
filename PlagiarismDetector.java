import java.util.*;

public class PlagiarismDetector {

    private Map<String, Set<Integer>> ngramIndex = new HashMap<>();

    public void indexDocument(int docId, String text) {

        String[] words = text.split(" ");

        for (int i = 0; i <= words.length - 5; i++) {

            String ngram = String.join(" ",
                    Arrays.copyOfRange(words, i, i + 5));

            ngramIndex
                    .computeIfAbsent(ngram, k -> new HashSet<>())
                    .add(docId);
        }
    }

    public double computeSimilarity(String text, int docId) {

        String[] words = text.split(" ");
        int matches = 0;

        for (int i = 0; i <= words.length - 5; i++) {

            String ngram = String.join(" ",
                    Arrays.copyOfRange(words, i, i + 5));

            if (ngramIndex.containsKey(ngram) &&
                    ngramIndex.get(ngram).contains(docId)) {
                matches++;
            }
        }

        return (double) matches / (words.length - 4);
    }
}