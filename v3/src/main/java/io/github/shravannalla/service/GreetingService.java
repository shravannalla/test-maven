package io.github.shravannalla.service;

import io.github.shravannalla.utils.StringUtils;

public class GreetingService {

    public String getGreeting(String name) {
        String capitalized = StringUtils.capitalize(name);
        return "Hello, " + capitalized + "!";
    }

    public String echo(String word, int times) {
        return StringUtils.repeat(word, times);
    }
}
