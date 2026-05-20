package com.day1proj2;

public class App {

    public static void main(String[] args) {

        User user1 = new User(1, "Agilan", "agilanagilan444@gmail.com");

        Ticket ticket1 = new Ticket(
                101,
                "Login Issue",
                "Unable to login",
                "Open",
                user1
        );

        // Print details
        System.out.println(user1);

        System.out.println();

        System.out.println(ticket1);
    }
}