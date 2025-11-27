public class ParagraphFrequency {

    public static void main(String[] args) {

        String paragraph = "Paranoids are not paranoid because they are paranoid "
                + "but because they keep putting themselves deliberately into "
                + "paranoid avoidable situations";

        
        String[] words = paragraph.toLowerCase().split(" ");

        MyHashTable1<String, Integer> map = new MyHashTable1<>();

        
        for (String word : words) {
            Integer count = map.get(word);

            if (count == null) {
                map.put(word, 1);
            } else {
                map.put(word, count + 1);
            }
        }

        
        System.out.println("WORD FREQUENCY:");
        for (String word : words) {
            System.out.println(word + " → " + map.get(word));
        }

        System.out.println("\nBUCKET STRUCTURE:");
        map.display();
    }
}
