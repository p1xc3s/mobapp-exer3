package com.example.finalexer3castaasaries_62;

import org.junit.Test;
import static org.junit.Assert.*;

public class EventTest {
    @Test
    public void testEventCreationAndCompletion() {
        Event event = new Event("Finish Project");
        assertEquals("Finish Project", event.getTitle());
        assertFalse(event.isComplete());
        
        event.setComplete(true);
        assertTrue(event.isComplete());
    }
}