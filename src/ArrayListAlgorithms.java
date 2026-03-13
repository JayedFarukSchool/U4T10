import java.util.ArrayList;

public class ArrayListAlgorithms {

    public static void insertAfterI(ArrayList<String> stringList, String str) {
        for (int i = 0; i < stringList.size(); i++) {
            if (stringList.get(i).contains("i")) {
                stringList.add(i + 1, str);
                i++;
            }
        }
    }

    public static void removeThree(ArrayList<String> stringList) {
        for (int i = 0; i < stringList.size(); i++) {
            if (stringList.get(i).length() == 3) {
                stringList.remove(i);
                i--;
            }
        }
    }

    public static ArrayList<Integer> reverseArray(int[] intList) {
        ArrayList<Integer> reversed = new ArrayList<>();
        for (int i = intList.length - 1; i >= 0; i--) {
            reversed.add(intList[i]);
        }
        return reversed;
    }

    public static void duplicateUpperEnd(ArrayList<String> wordList) {
        int indexMax = wordList.size();
        for (int i = 0; i < indexMax; i++) {
            wordList.add(wordList.get(i).toUpperCase());
        }
    }

    public static ArrayList<String> parseSentence(String sentence) {
        String small = "";
        ArrayList<String> str = new ArrayList<>();
        while (sentence.contains(" ")) {
            int i = sentence.indexOf(" ");
            small = sentence.substring(0, i);
            sentence = sentence.substring(i + 1);
            str.add(small);
        }
        small = sentence.substring(0);
        str.add(small);
        return str;
    }

    public static void moveBWords(ArrayList<String> wordList) {
        int index = wordList.size();
        int j = 0;
        for (int i = 0; i < index; i++) {
            if (wordList.get(i).contains("b")){
                String removed = wordList.remove(i);

                wordList.add(j, removed);
                j++;
            }
        }
    }

}