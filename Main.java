class Main {
  public static void main(String[] args) {
    // Use the instructions in Blackboard or instructions.md to complete Lab 6
    // Step 3: Create a map
        MyMap<String, Integer> creditHours = new MyHashMap<>();

        // Step 4: put()
        creditHours.put("IT-1025", 3);
        creditHours.put("IT-1050", 3);
        creditHours.put("IT-1150", 3);
        creditHours.put("IT-2310", 3);
        creditHours.put("IT-2320", 4);
        creditHours.put("IT-2351", 4);
        creditHours.put("IT-2650", 4);
        creditHours.put("IT-2660", 4);
        creditHours.put("IT-2030", 4);

        // Step 5: containsKey()
        System.out.println("Contains IT-1025: " + creditHours.containsKey("IT-1025"));
        System.out.println("Contains IT-2110: " + creditHours.containsKey("IT-2110"));

        // Step 6: Print all entries
        System.out.println("\nAll entries:");
        for (MyMap.Entry<String,Integer> entry : creditHours.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // Step 7: Remove two keys
        creditHours.remove("IT-2030");
        creditHours.remove("IT-1150");

        // Step 8: Print all values only
        System.out.println("\nAll values:");
        for (Integer value : creditHours.values()) {
            System.out.println(value);
        }
    
  }
}