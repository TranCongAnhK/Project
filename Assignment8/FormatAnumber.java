/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Assignment8;
public class FormatAnumber {
    public static void main(String[] args) {
        String number = "1234567890";
        
        StringBuilder sbd = new StringBuilder(number);
        
        for (int i =3; i<sbd.length(); i = i+4){ 
            sbd.insert(sbd.length() - i, ",");
        }
        System.out.println("format number: "+sbd.toString());
    }
}
