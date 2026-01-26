package com.example.lonelytwitter;

import java.util.Date;

public class HappyMood extends CurrentMood{
    public HappyMood() {
    }

    public HappyMood(Date date) {
        super(date);
    }

    @Override
    public String getMoodString() {
        return "Happy";
    }
}
