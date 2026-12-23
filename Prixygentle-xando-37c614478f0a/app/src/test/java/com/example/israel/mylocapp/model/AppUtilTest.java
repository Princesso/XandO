package com.example.israel.mylocapp.model;

import org.junit.Test;

public class AppUtilTest {

    @Test
    public void logDoesNotThrowForValidMessage() {
        AppUtil.log("game started");
    }

    @Test
    public void logDoesNotThrowForNullMessage() {
        AppUtil.log(null);
    }
}
