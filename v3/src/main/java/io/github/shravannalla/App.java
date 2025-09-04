package io.github.shravannalla;

import io.github.shravannalla.service.GreetingService;

public class App {
    public static void main(String[] args) {
        GreetingService service = new GreetingService();
        System.out.println(service.getGreeting("shravan"));
        System.out.println(service.echo("yo ", 3));
    }
}
