package MyHashMap;

public class Main {
    public static void main(String[] args) {
        MySimpleHashMap<String, Integer> map = new MySimpleHashMap<>();

        map.put("apple", 1);
        map.put("banana", 11);
        map.put("orange", 111);

        System.out.println(map.get("apple"));
        System.out.println(map.get("orange"));
        System.out.println(map.get("banana"));

        map.remove("banana");
        System.out.println(map.get("banana"));
    }
}
