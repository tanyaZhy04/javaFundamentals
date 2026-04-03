package module11.task2;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Map<String, String> personMap = new HashMap<>();
        personMap.put("Red", "Ash");
        personMap.put("Orange", "Jack");
        personMap.put("Yellow", "Den");
        personMap.put("Green", "Ann");
        personMap.put("Cyan", "Alice");
        personMap.put("Blue", "Kate");
        personMap.put("Violet", "Violet");
        personMap.put("White", "Alice");
        personMap.put("Black", "Jack");
        personMap.put("Brown", "Tom");
        System.out.println(printMap(personMap));
        System.out.println("People with the same first name: " + hasTheSameName(personMap));
        System.out.println("Remove person(s) with the name 'Jack': ");
        System.out.println(printMap(removeByName(personMap, "Jack")));
        System.out.println(printMap(personMap));
    }

    public static <K, V> String printMap(Map<K, V> map){
        String s = "[";
        for(K key : map.keySet()){
            s += map.get(key) + " " + key + ", ";
        }
        s = s.replaceAll("(,\\s)$", "]");
        return s;
    }

    public static <K, V> Set<V> hasTheSameName(Map<K, V> list) {
        Set<V> sameFirstName = new HashSet<>();
        Set<V> names = new HashSet<>();
        for(V v : list.values())
            if(!(names.add(v))){
                sameFirstName.add(v);
            }
        return sameFirstName;
    }

    public static <K, V> Map<K, V> removeByName(Map<K, V> map, String name) {
        Map<K, V> removed = new HashMap<>();
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while(it.hasNext()){
            Map.Entry<K, V> el = it.next();
            if(el.getValue().equals(name)) {
                removed.put(el.getKey(), el.getValue());
                it.remove();
            }
        }
        return removed;
    }
}
