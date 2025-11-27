public class WordFrequency {

    public static void main(String[] args) {

        String sentence = "To be or not to be";
        String[] words = sentence.toLowerCase().split(" ");

        MyHashTable<String, Integer> map = new MyHashTable<>();

        for (String word : words) {
            Integer oldCount = map.get(word);
            if (oldCount == null) {
                map.put(word, 1);
            } else {
                map.put(word, oldCount + 1);
            }
        }

        // Print frequency
        System.out.println("Frequency of words:");
        for (String word : words) {
            System.out.println(word + " → " + map.get(word));
        }
    }
}
