package org.roa.roulette;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import java.util.logging.Logger;

public class BinBuilderTest {
    Wheel wheel;
    BinBuilder binbuilder;
    Logger logger;
    @BeforeEach
    public void startWheel(){
        wheel=new Wheel();
        binbuilder=new BinBuilder();
        logger=Logger.getLogger(BinBuilderTest.class.getName());
    }

    @Disabled  
    public void checkStraightOutcomesTest(){
        binbuilder.buildBins(wheel);
        for(int i=0;i<37;i++){
            assertTrue(wheel.get(i).contains(
                                             new Outcome(String.valueOf(i),35)));
            logger.info("bin tested: "+wheel.get(i));  
        } 
    }

    // @Test
   @Disabled 
    public void checkStreetBets(){
        binbuilder.buildBins(wheel);
       
        logger.info("bin tested: "+wheel.get(1));  
        assertTrue(wheel.get(1).contains(new Outcome("street bet: 1-2-3",11))); 
        logger.info("bin tested: "+wheel.get(2));  
        assertTrue(wheel.get(2).contains(new Outcome("street bet: 1-2-3",11))); 
       
        logger.info("bin tested: "+wheel.get(5));  
        assertTrue(wheel.get(5).contains(new Outcome("street bet: 4-5-6",11))); 
       
        logger.info("bin tested: "+wheel.get(7));  
        assertTrue(wheel.get(7).contains(new Outcome("street bet: 7-8-9",11))); 
    }
    
    
    // @Test
    @Disabled 
    public void checkSplitBets(){
        binbuilder.buildBins(wheel);
           
        for(int i=0;i<37;i++){
            assertNotNull(wheel.get(i));
            logger.info("bin tested: "+wheel.get(i));  
            // System.out.println(wheel.get(i));
        }
    }
    
    // @Test
   @Disabled 
    public void checkCornerBets(){
        binbuilder.buildBins(wheel);
        
        // logger.info("bin tested: "+wheel.get(1));
        // assertNotNull(wheel.get(1));
        assertTrue(wheel.get(1).contains(new Outcome("corner bet: 1-2-4-5",8)));

        // logger.info("bin tested: "+wheel.get(2));
        assertNotNull(wheel.get(2));
        assertTrue(wheel.get(2).contains(new Outcome("corner bet: 2-3-5-6",8)));
        
        // logger.info("bin tested: "+wheel.get(31));
        assertNotNull(wheel.get(31));
        assertTrue(wheel.get(31).contains(new Outcome("corner bet: 31-32-34-35",8)));
    }
    
    @Disabled
    public void checkLineBets(){
        binbuilder.buildBins(wheel);
        assertNotNull(wheel.get(5));
      
        logger.info("bin tested: "+wheel.get(5));
        assertTrue(wheel.get(5).contains(new Outcome("line bet: 4-5-6-7-8-9",5)));
      
        logger.info("bin tested: "+wheel.get(7));
        assertTrue(wheel.get(7).contains(new Outcome("line bet: 4-5-6-7-8-9",5)));
      
        logger.info("bin tested: "+wheel.get(32));
      assertTrue(wheel.get(32).contains(new Outcome("line bet: 31-32-33-34-35-36",5)));
  }
   @Disabled
   public void checkDozenBets(){
       binbuilder.buildBins(wheel);
       logger.info("bin tested: "+wheel.get(5));
       assertTrue(wheel.get(5).contains(new Outcome("dozen bet: 1-2-3-4-5-6-7-8-9-10-11-12",2)));
       
       logger.info("bin tested: "+wheel.get(13));
       assertTrue(wheel.get(13).contains(new Outcome("dozen bet: 13-14-15-16-17-18-19-20-21-22-23-24",2))); 
   }
    
   @Disabled
   public void checkColumnBets(){
       binbuilder.buildBins(wheel);
       logger.info("bin tested: "+wheel.get(30));
       assertTrue(wheel.get(30).contains(new Outcome("column bet: 3-6-9-12-15-18-21-24-27-30-33-36",2)));
       
       logger.info("bin tested: "+wheel.get(17));
       assertTrue(wheel.get(17).contains(new Outcome("column bet: 2-5-8-11-14-17-20-23-26-29-32-35",2)));
   }
    
   @Test
   public void checkEvenMoneyBets(){
       binbuilder.buildBins(wheel);
       logger.info("bin tested: "+wheel.get(9));
       assertTrue(wheel.get(9).contains(new Outcome("low bet: 9",1))
                  && wheel.get(9).contains(new Outcome("odd bet: 9",1))
                  && wheel.get(9).contains(new Outcome("red bet: 9",1)));
   }
}
