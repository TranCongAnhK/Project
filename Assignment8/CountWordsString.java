
package Assignment8;
    import java.util.Scanner;
public class CountWordsString {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter: ");
        String a = sc.nextLine();
        
        String[] words = a.trim().split("\\s+"); 
        // a.trim().split("\\s+") : Loại bỏ khoảng trắng đầu và cuối và ở giữa
        
        int count =0;
       for (String word : words){  // Duyệt qua tất cả các phần tử của Mảng words        
          count++;
           }
        System.out.println(count);
    }
}
