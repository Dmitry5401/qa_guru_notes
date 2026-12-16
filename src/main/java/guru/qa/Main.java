package guru.qa;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        String username = scanner.nextLine();
        String pasasword = scanner.nextLine();
        if(username.equals("dima") && pasasword.equals("123")){
            System.out.println("Hi, Dima!");
        } else {
            System.out.println("Bad credentials :(");
        }
    }
}
