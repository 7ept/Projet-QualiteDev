package com.santavillage.character;

public class Santa{
    private static final Santa INSTANCE = new Santa();

    public static Santa getInstance() {
        return INSTANCE;
    }
}