package tests;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;

import model.Field;

class FieldTest {
    private Field field;

    @BeforeEach
    void startField() {
        field = new Field(3, 3);
    }

    @Test
    void testNeighborRight() {
        Field neighbor = new Field(3, 4);
        assertTrue(field.addNeighbor(neighbor));
    }

    @Test
    void testNeighborLeft() {
        Field neighbor = new Field(3, 2);
        assertTrue(field.addNeighbor(neighbor));
    }

    @Test
    void testNeighborTop() {
        Field neighbor = new Field(2, 3);
        assertTrue(field.addNeighbor(neighbor));
    }

    @Test
    void testNeighborBottom() {
        Field neighbor = new Field(4, 3);
        assertTrue(field.addNeighbor(neighbor));
    }

    @Test
    void testNeighborTopLeft() {
        Field neighbor = new Field(2, 2);
        assertTrue(field.addNeighbor(neighbor));
    }

    @Test
    void testNeighborTopRight() {
        Field neighbor = new Field(2, 4);
        assertTrue(field.addNeighbor(neighbor));
    }

    @Test
    void testNeighborBottomLeft() {
        Field neighbor = new Field(4, 2);
        assertTrue(field.addNeighbor(neighbor));
    }

    @Test
    void testNeighborBottomRight() {
        Field neighbor = new Field(4, 4);
        assertTrue(field.addNeighbor(neighbor));
    }

    @Test
    void testNotNeighbor() {
        Field notNeighbor = new Field(3, 5);
        assertFalse(field.addNeighbor(notNeighbor));
    }
}
