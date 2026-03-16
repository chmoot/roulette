package org.roa.roulette;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
public class BinTest{
    Outcome outcome1;
    Outcome[] outArr1;
    Outcome[] outArr2;
    @BeforeEach
    public void createOutcomes(){
        outcome1=new Outcome("00-0-1-2-3",6);
        outArr1=new Outcome[]{new Outcome("0",35),outcome1};
        outArr2=new Outcome[]{new Outcome("00",35),outcome1};
    }
   @Test
   @DisplayName("Create a bin")
   public void createBin(){
       Bin bin1=new Bin(outArr1);
       Bin bin2=new Bin(outArr2);
       assertTrue(bin1.size()==2);
   }

}
