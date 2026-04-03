package module11.task1;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        System.out.println(union(new HashSet<String>(Arrays.asList("apple", "banana", "pineapple")),
                new HashSet<String>(Arrays.asList("orange", "banana", "pineapple"))));
        System.out.println(intersect(new HashSet<String>(Arrays.asList("apple", "banana", "pineapple")),
                new HashSet<String>(Arrays.asList("orange", "banana", "pineapple"))));

        System.out.println(union(new HashSet<Integer>(Arrays.asList(1, 2, 3, 4)),
                new HashSet<Integer>(Arrays.asList(3, 4 , 5 ,6, 1))));
        System.out.println(intersect(new HashSet<Integer>(Arrays.asList(2, 1, 1, 3, 4)),
                new HashSet<Integer>(Arrays.asList(3, 4, 5 ,6, 1))));
    }

    public static <T> Set union(Set<T> set1, Set<T> set2){
        Set<T> set = new HashSet<>(set1);
        set.addAll(set2);
        return set;
    }
    public static <T> Set intersect(Set<T> set1, Set<T> set2){
        Set<T> set = new HashSet<>();
        for(T el1 : set1){
            if(set2.contains(el1)) set.add(el1);
        }
        return set;
    }
}
