public class RemoveWordFromParagraph {

    public static void main(String[] args) {

        String paragraph = "Paranoids are not paranoid because they are paranoid "
                + "but because they keep putting themselves deliberately into "
                + "paranoid avoidable situations";

        String[] words = paragraph.toLowerCase().split(" ");

        MyHashTable2<String, Integer> map = new MyHashTable2<>();

        
        for (String word : words) {
            Integer count = map.get(word);
            if (count == null) {
                map.put(word, 1);
            } else {
                map.put(word, count + 1);
            }
        }

        
        System.out.println("\n--- REMOVING WORD 'avoidable' ---");
        map.remove("avoidable");

      
        System.out.println("\n--- HASH TABLE AFTER REMOVAL ---");
        map.display();
    }
}
