package se.extince;
import java.util.ArrayList;
import java.util.Arrays;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        String SomeWords;
        IO.print("Enter something:");
        SomeWords=IO.readln();
        IO.print("This string contains: " +  countVowels(SomeWords) + " vowels");

    }
    static int countVowels(String words)
    {
        int counter=0;
        char[] vowels={'a','e','i','o','e'};
        for(int i=0;i<=words.length()-1;i++)
        {
            for(int b=0;b< vowels.length;b++)
            {
                if(words.charAt(i)==vowels[b]){
                    counter++;
                    break;
                }
            }
        }
        return counter;
    }
}
