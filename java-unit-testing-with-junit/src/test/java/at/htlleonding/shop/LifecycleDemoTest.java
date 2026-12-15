package at.htlleonding.shop;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Prints the lifecycle so that the order and the one-instance-per-test rule become visible. */
@Tag("fast")
class LifecycleDemoTest {

    private static int sInstances = 0;      // static: shared by all instances
    private int mCounter = 0;               // instance: fresh for every test

    @BeforeAll
    static void beforeAll() {
        System.out.println("@BeforeAll   once, static, before any instance exists");
    }

    LifecycleDemoTest() {
        sInstances++;
        System.out.println("constructor  instance number " + sInstances);
    }

    @BeforeEach
    void beforeEach() {
        mCounter++;
        System.out.println("  @BeforeEach counter = " + mCounter);
    }

    @Test
    void firstTest() {
        System.out.println("    @Test     firstTest");
        assertEquals(1, mCounter);
    }

    @Test
    void secondTest() {
        System.out.println("    @Test     secondTest");
        assertEquals(1, mCounter);          // still 1: this is a NEW instance, not the one from firstTest
    }

    @AfterEach
    void afterEach() {
        System.out.println("  @AfterEach  counter = " + mCounter);
    }

    @AfterAll
    static void afterAll() {
        System.out.println("@AfterAll    once, " + sInstances + " instances were created");
        assertEquals(2, sInstances);
    }
}
