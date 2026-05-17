package com.smashingmods.alchemistry;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AlchemistrySmokeTest {

    @Test
    void modIdConstant() {
        Assertions.assertEquals("alchemistry", Alchemistry.MODID);
    }
}
