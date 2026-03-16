package org.roa.roulette;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class OutcomeTest{
    Outcome outcome1;
    Outcome outcome2;
    
    @BeforeEach
    public void setupOutcomes(){
        outcome1=new Outcome("Split bet",17);
        outcome2=new Outcome("Split bet",17);
    }
    @Test
    @DisplayName("test equality")
    public void testEquality(){
        assertEquals(outcome1,outcome2,"both outcomes should be equal");
    }
    
    
    @Test
    @DisplayName("Outcome test hash")
    public void testHash() {
        assertEquals(outcome1.hashCode(), outcome2.hashCode(), "both hashes should be equal");
    }

    @Test
    @DisplayName("Outcome test amount")
    public void testAmount() {
        
        assertTrue(outcome1.winAmount(12) > 0, "test winAmount");
    }
    

}
