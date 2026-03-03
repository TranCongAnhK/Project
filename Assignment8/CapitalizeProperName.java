
package Assignment8;
    import java.util.Scanner;
    import java.util.Arrays;
public class CapitalizeProperName {
    public static void main(String[] args) {
       Scanner A = new Scanner (System.in);
        System.out.print("NHap chuoi: ");
        String n = A.nextLine();
        
        String[] words = n.trim().split("\\s+"); //
        StringBuilder sb = new StringBuilder(); // sử dụng stringBuilder để lưu giá trị
        
        for (int i =0; i< words.length; i++){
        words[i] = words[i].substring(0,1).toUpperCase() + words[i].substring(1).toLowerCase()
        //words[i].substring(0,1).toUpperCase() : dùng để lấy phần tử đầu tiên để viết hoa
        //words[i].substring(1).toLowerCase() : Các phần tử còn lại viết thường
        }
        for (int i =0; i< words.length; i++){
        
            sb.append(words[i]); // thềm từ đã chỉnh sửa vào cuối dòng in
        
        sb.append(" "); // thêm dấu cách vào mỗi từ
        }
        System.out.println("Chuoi sau khi sua chua: "+ sb.toString());
    }
}


