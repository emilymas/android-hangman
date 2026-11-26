package com.example.gameaplication;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameConstants {


    // רשימות של מילים מכל קטגוריה
    public static final Map<String, List<String>> categories = new HashMap<>();

    static {
        categories.put("Countries", Arrays.asList("AFGHANISTAN", "ALBANIA", "ZAMBIA", "ZIMBABWE", "RUSSIA", "ITALY", "ROMANIA", "CZECH-REPUBLIC", "AUSTRIA"));
        categories.put("Food", Arrays.asList("SUSHI", "PIZZA", "ICE-CREAM", "HAMBURGER","CHICKEN-NUGGETS","SPRING-ROL","MILKSHAKE","CHEESE","RAMEN","PASTA","COFFEE","FRENCH-FRIES",
                "BUBBLE-TEA","AVOCADO-TOAST","GRILLED-CHEESE","APPLE","BURRITO","SOUP","CAKE","BISCUITS","COOKIE","CROISSANT","BAGEL","CHOCOLATE","DUMPLINGS","DONUTS","POPCORN","CEREAL","BACON",
                "SCRAMBLED-EGGS","ONION-RINGS","CHEESEBURGER"));
        categories.put("Animals", Arrays.asList("CAT", "DOG", "PANDA", "GIRAFFE", "LION", "MONKEY","SCORPION","SPIDER","BEAR","EAGLE","OWL","TIGER","GOAT","WOLF","FOX"
                ,"COYOTE","DOLPHIN","FISH","SHARK","ANT","BUTTERFLY","KANGAROO","KOALA","OPOSSUM","PIGS","RABBIT","LIZARD","SNAKE","HAMSTER","RAT","MICE","SQUIRREL","SNAIL","WHALE","WORM"));
        categories.put("Clothes", Arrays.asList("T-SHIRT", "SCARF", "PANTS", "SOCKS","SHOE","SNEAKERS","VEST","FLIP-FLOPS","TANK-TOP","JUMPER","HOODIE","HIGH-HEELS","HANDBAG","BOOTS","DRESS"
                ,"SWIMSUIT","WINTER-COAT","CAP","SHORTS","UMBRELLA","TRENCH-COAT","GLOVES"));
        categories.put("Jobs", Arrays.asList("ACTOR", "ARCHITECT", "SINGER", "DENTIST", "DETECTIVE",
                "WRITER","FARMER","NURSE","PILOT","ENGINEER","CASHIER","BARBER","LIFEGUARD","TEACHER","DOCTOR","POLICE-MAN","BUS-DRIVER","WAITER","BARTENDER","CHEF","FLIGHT-ATTENDANT"));
        categories.put("Natures", Arrays.asList("SUN", "MOON", "RAIN", "MOUNTAIN","RIVER","LAKE",
                "CLOUDS","WATER","FOREST","OIL","SOIL","AIR","ROCK","TREES","FLOWERS"));
    }
}
