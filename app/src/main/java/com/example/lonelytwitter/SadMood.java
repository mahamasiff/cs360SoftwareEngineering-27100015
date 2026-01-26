package com.example.lonelytwitter;

import java.util.Date;

public class SadMood extends CurrentMood{

    public SadMood() {
    }

    public SadMood(Date date) {
        super(date);
    }

    @Override
    public String getMoodString() {
        return "Sad";
    }
}
