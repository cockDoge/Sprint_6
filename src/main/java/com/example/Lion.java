package com.example;

import java.util.List;

public class Lion implements Predator {

    boolean hasMane;
    private Predator predator;

    public Lion(String sex, Predator predator) throws Exception {
        if ("Самец".equals(sex)) {
            hasMane = true;
        } else if ("Самка".equals(sex)) {
            hasMane = false;
        } else {
            throw new Exception("Используйте допустимые значения пола животного - самец или самка");
        }
        this.predator = predator;
    }

    public boolean doesHaveMane() {
        return hasMane;
    }

    public List<String> getFood() throws Exception {
        return predator.getFood();
    }

    @Override
    public List<String> eatMeat() throws Exception {
        return predator.getFood();
    }
}
