
package Assignment8;
import java.util.Scanner;
import java.util.Arrays;
public class ReverseWordsSentence {
    public static void main(String[] args) {
    Scanner A = new Scanner (System.in);
        System.out.print("Nhap chuoi: ");
        String n = A.nextLine();
        
        String[] words = n.trim().split("\\s+"); // Loại bỏ khoáng trắng đầu và cuối, và loại bỏ khoảng trống trong mảng
        StringBuilder sb = new StringBuilder();
        
        for (int i = words.length -1; i>=0; i--){
        sb.append(words[i]);
        if (i>0)
            sb.append(" ");
        }
        System.out.println("Chuoi sau khi hoan doi: "+sb.toString());
        }
    }
    