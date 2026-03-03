/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Assignment8;
    import java.util.Scanner;
public class CreateAcronym {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("- Enter: ");
        String a = sc.nextLine();
        
        String[] words = a.split(" ");
        String TuVietTat = " "; // tạo một chuỗi Viết tắt rỗng
        
        for (String word : words){
        String words1 = word.substring(0, 1); // lấy chữ cái đầu tiền của chuỗi
        TuVietTat = TuVietTat + words1; //  cứ như thế lấy chữ cái của từng từ trong chuỗi
        }
        System.out.println("- Create An Acronym: "+ TuVietTat);
    }
}
