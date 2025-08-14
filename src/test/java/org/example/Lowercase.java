package org.example;

public class Lowercase {
    public static void main(String[] args) {

        String str = "pRaVallika";

        char[] ch = str.toCharArray();
        for (int i = 0; i < ch.length; i++) {
            if(ch[i] >=97 && ch[i] <=122)
            {
                System.out.print(ch[i]);
            }
            else
            {
                continue;
            }
        }
    }
}
