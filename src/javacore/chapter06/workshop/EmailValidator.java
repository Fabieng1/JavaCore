package javacore.chapter06.workshop;

import java.util.Scanner;

public class EmailValidator {

    public static void main(String[] args) {
//hbknl
        /*Présence d'un @
         * d'un avant et d'un après l'@
         * rien qui ne commence ou se termine à une ponctuation*/

        Scanner scanner = new Scanner(System.in);

        String regex = "^(?!.*\\.\\.)[\\w.+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";

        boolean okEMail = true;
        System.out.println(okEMail);

        do {
            System.out.println("Veuillez entrer votre adresse e-mail");
            String email = scanner.nextLine();

            if (email.matches(regex)) {

                System.out.println("Votre e-mail est valide");
                okEMail = false;
            }
            else {
                System.out.println("Votre e-mail est invalide");
            }
        }while(okEMail);
    }
}
