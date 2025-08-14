package org.example;

public class CountSpace{

    public static void main(String[] args) {

        int count=0;
        String str = "Hello world how are you";
       char[] ch;
       ch=  str.toCharArray();
        for (int i = 0; i < ch.length-1 ; i++) {
if((ch[i]>=97 && ch[i]<=122) || (ch[i]>=65 && ch[i]<=90))
{
    continue;
}
else {
    count = count+1;


}

        }
        System.out.println(count);
    }

}
