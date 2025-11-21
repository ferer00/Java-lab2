package example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TextProcessor {


    public StringBuffer process(StringBuffer text) {
        if (text == null) {
            throw new IllegalArgumentException("Текст не може бути null");
        }

        String[] words = text.toString()
                .replaceAll("[.,!?:;]", "")
                .split("\\s+");

        List<String> wordList = new ArrayList<>();
        for (String w : words) {
            if (!w.isEmpty()) {
                wordList.add(w);
            }
        }

        wordList.sort(Comparator.comparingInt(this::countVowels));

        StringBuffer result = new StringBuffer();
        for (String w : wordList) {
            result.append(w).append(" ");
        }

        return result;
    }


    private int countVowels(String word) {
        int count = 0;
        String vowels = "aeiouAEIOU";

        for (char ch : word.toCharArray()) {
            if (vowels.indexOf(ch) >= 0) {
                count++;
            }
        }
        return count;
    }
}

