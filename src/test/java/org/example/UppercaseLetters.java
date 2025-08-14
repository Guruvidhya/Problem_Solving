package org.example;

public class UppercaseLetters {

    public static void main(String[] args) {
        String str = "pRaVallika";
      char[] ch=  str.toCharArray();
        for (int i = 0; i < ch.length-1; i++) {

            if(ch[i] >=65 && ch[i]<=90)
            {
                System.out.println(ch[i]);
            }
            else
            {
                continue;
            }
        }

    }
}
