import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class wordscounter {
    public static void main(String[] args)throws Exception {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the text words");
        String text = sc.nextLine();
        FileWriter fw=new FileWriter("text.text");
        fw . write(text);
        fw.close();
       
        BufferedReader br = new BufferedReader(new FileReader("text.text"));

        String line=br.readLine();
        String[] words=line.split("");
        System.out.println(words.length);
        br.close();
    }
}
    

