package module13;

import java.util.function.*;

public class Task1 {

    public static BiFunction<Character,Integer, Character> crypting = (c, n) -> {
        return (char)(((int) c) + n);
    };

    public static void main(String[] args) {
        String str = "abc";
        int n = 23;
        System.out.println(str);
        System.out.println(str = encrypt(str, n));
        System.out.println(decrypt(str, n));
    }

    private static String encrypt(String s, int n){
        return crypt(s, n);
    }

    private static String decrypt(String s, int n){
        return crypt(s, -n);
    }

    private static String crypt(String s, int n){
        StringBuilder res = new StringBuilder();
        for (char c : s.toCharArray()) {
            res.append(crypting.apply(c, n));
        }
        return String.valueOf(res);
    }
}
