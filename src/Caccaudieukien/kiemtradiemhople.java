package Caccaudieukien;

import java.util.Scanner;

public class kiemtradiemhople {
    public static void main(String[] args){
        Scanner sd = new Scanner(System.in);
        int  b = sd.nextInt();
        if(b<=10&b>=0){
            System.out.print("The score is valid");
        }
        else{
            System.out.print("The score is not valid");
        }
        sd.close();
    }

}
