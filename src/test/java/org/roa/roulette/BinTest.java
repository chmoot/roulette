package org.roa.roulette;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

public class BinTest{
    
    private Outcome straightBet;
    private Outcome splitBet;
    private Outcome cornerBet;
    private Bin<Outcome> bin1;
    private Bin<Outcome> bin2;

  @Test
  @DisplayName("test the Outcomes not to be null")
  public void testNotNullOutcomes(){
      
        straightBet = new Outcome("straight bet 1", 35);
      splitBet = new Outcome("split bet 1-2", 17);
      cornerBet = new Outcome("corner bet 1-2-4-5", 8);
     assertNotNull(straightBet, "straight bet not null"); 
     assertNotNull(splitBet, "split bet not null"); 
     assertNotNull(cornerBet, "corner bet not null"); 
  } 

    @Test
    @DisplayName("prove that a Bin can be made of many Outcomes")
    public void testBin1Creation(){
        straightBet = new Outcome("straight bet 1", 35);
        splitBet = new Outcome("split bet 1-2", 17);
        cornerBet = new Outcome("corner bet 1-2-4-5", 8); 
        
        bin1 = new Bin<Outcome>();        
        bin1.addAll(Arrays.asList(straightBet, splitBet, cornerBet)); 
        
        bin2 = new Bin<Outcome>();
        bin2.addAll(Arrays.asList(splitBet, cornerBet));
        
        assertNotNull(bin1,"bin1 should not be null");
        assertNotNull(bin2,"bin2 should not be null");
        
        System.out.println(bin1); 
        System.out.println(bin2);
    } 
    
}
