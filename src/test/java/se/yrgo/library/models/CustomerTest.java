package se.yrgo.library.models;

import org.junit.jupiter.api.Test;
import se.yrgo.library.utilities.GenderType;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CustomerTest {

    //G
    @Test
    void testGetGender() {
        Customer customer = new Customer("Mr", "Kenta", "Kofot",
                "Storskogen 3", "0721234312", "kenta@gmail.com",
                1, GenderType.MALE);

        assertEquals(GenderType.MALE, customer.getGender());
    }

    //G
    @Test
    void testGetMailingName() {
        Customer customer = new Customer("Mr", "Kenta", "Kofot",
                "Storskogen 3", "0721234312", "kenta@gmail.com",
                1, GenderType.MALE);

        assertEquals("Mr K Kofot", customer.getMailingName());
    }


}
