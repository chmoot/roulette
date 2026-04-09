package org.roa.roulette;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Disabled;

public class WheelTest {
    Wheel wheel;

    @BeforeEach
    public void createWheel(){
        wheel=new Wheel();
        for(int i=0;i<37;i++){
            wheel.addOutcome(i,new Outcome("test"+i,i));
        }
        wheel.addOutcome(37,new Outcome("test00",37));
    } 
    
    @Disabled    
    @RepeatedTest(5)
    @DisplayName("test addOutcome ")
    public void addOutcomeTest(){
        System.out.println(wheel.choose()); 
  }
 @Test
 @DisplayName("test seed value") 
 public void seedValueTest(){
     wheel.setSeed(1);
     assertTrue(wheel.choose().contains(new Outcome("test1",1)));
     
 }
}
