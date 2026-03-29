package org.example;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.Test;

class AppTest {

    @Test
    void mainShouldRunWithoutExceptions() {
        assertDoesNotThrow(() -> App.main(new String[0]));
    }
}
