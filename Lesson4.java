package Lesson3;

import java.util.Scanner;

public class Lesson4 {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        String sys_email = "adim@gmail.com";
        String sys_password = "Adim@123";
        Boolean sys_user_is_adim = true;

        String email, password;
        System.out.print("Enter your name: ");
        email = input.nextLine();
        System.out.print("Enter your password: ");
        password = input.nextLine();

        if (sys_email.equals(email) && sys_password.equals(password))
        {
            System.out.print("Login Successfully");
        }

        else{
            System.out.print("Wrong email and password");

        }


    }
}
