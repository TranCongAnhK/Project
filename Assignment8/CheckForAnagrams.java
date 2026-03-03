
package Assignment8;
    import java.util.Scanner;
    import java.util.Arrays;
public class CheckForAnagrams {
    public static void main(String[] args) {
        Scanner A = new Scanner (System.in);
        System.out.print("Nhap 2 tu de so sanh: ");
        String n = A.nextLine();
        
        
        
        String[] words = n.split(" "); // Chuyển chuối vừa nhập qua thành Mảng
        
        if (words.length !=2){ // Nếu nhập trên 2 từ thì hủy
            System.out.print("-> Vui long nhap dung 2 tu.");
            return;
        }
        String a1 = words[0].toLowerCase(); // Chuyển từ thứ 1 thành từ viết thường
        String a2 = words[1].toLowerCase(); // Chuyển từ thứ 2 thành từ viết thường
        
        char[] arr1 = a1.toCharArray(); // Chuyển các từ viết thường đó thành chuôi kí tự thứ nhất
        char[] arr2 = a2.toCharArray(); // Chuyển các từ viết thường đó thành chuỗi kí tự thứ hai
        
        Arrays.sort(arr1); // Chuyển chuỗi kí tự thứ 1 theo thứ tự tăng dần
        Arrays.sort(arr2); // Chuyển chuỗi kí tự thứ 2 theo thứ tự tăng dần
        
        if (Arrays.equals(arr1, arr2)){ // Arrays.equals(arr1, arr2) : so sánh xem hai chuỗi kí tự có giống nhau hay kh
            System.out.println("Hai tu la dong am");
        }else{
            System.out.println("Hai tu khong phai la dong am");
        }
    }
}
