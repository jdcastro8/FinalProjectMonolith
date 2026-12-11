package org.example;

import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class InputHandlerTest {

    @Test
    void testReadCustomerName() {

        InputHandler input =
                new InputHandler(new Scanner("Julian\n"));

        assertEquals("Julian", input.readCustomerName());
    }

    @Test
    void testRejectBlankName() {

        InputHandler input =
                new InputHandler(new Scanner("\nJulian\n"));

        assertEquals("Julian", input.readCustomerName());
    }

    @Test
    void testValidChoice() {

        InputHandler input =
                new InputHandler(new Scanner("2\n"));

        assertEquals(2, input.readChoice(1, 4));
    }

    @Test
    void testInvalidChoiceThenValidChoice() {

        InputHandler input =
                new InputHandler(new Scanner("9\nabc\n3\n"));

        assertEquals(3, input.readChoice(1, 4));
    }

    @Test
    void testReadPayment() {

        InputHandler input =
                new InputHandler(new Scanner("30.00\n"));

        assertEquals(30.00,
                input.readPaymentAmount(), 0.001);
    }

    @Test
    void testInvalidPaymentThenValidPayment() {

        InputHandler input =
                new InputHandler(new Scanner("abc\n20\n"));

        assertEquals(20.00,
                input.readPaymentAmount(), 0.001);
    }
}