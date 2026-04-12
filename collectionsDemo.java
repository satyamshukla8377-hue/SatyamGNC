package Day3.java;

public class collectionsDemo {
    public   static void main(String[] args) {
        // Collections in Java are used to store and manipulate groups of objects.
        // They provide various data structures like List, Set, Map, etc.

        // Example of using a List (ArrayList)
        List<String> names = new ArrayList<>();
        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");

        System.out.println("Names in the list: " + names);

        // Example of using a Set (HashSet)
        Set<Integer> numbers = new HashSet<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(2); // Duplicate element will not be added

        System.out.println("Numbers in the set: " + numbers);

        // Example of using a Map (HashMap)
        Map<String, Integer> ageMap = new HashMap<>();
        ageMap.put("Alice", 30);
        ageMap.put("Bob", 25);
        ageMap.put("Charlie", 35);

        System.out.println("Ages in the map: " + ageMap);
    }
}
