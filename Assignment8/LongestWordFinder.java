/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Assignment8;
    import java.util.Scanner;
public class LongestWordFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Nhap n: ");
        String n = sc.nextLine();
        
        String[] words = n.split(" ");
        
        String WordLonggest = " ";
        
        for (String word : words){
        if (word.length() > WordLonggest.length() ){
        WordLonggest = word;
        }
        }
        System.out.print("Tu dai nhat: "+WordLonggest);
    }
}
