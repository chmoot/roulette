package org.roa.roulette;
import java.util.stream.IntStream;
public class BinBuilder {
    public BinBuilder() {
        
    }
    public void buildBins(Wheel wheel){
        generateZeroCases(wheel); 
        generateStraightBets(wheel);
        generateSplitBets(wheel);
        generateStreetBets(wheel); 
        generateCornerBets(wheel);
        generateLineBets(wheel);
        generateDozenBets(wheel);
        generateColumnBets(wheel);
        generateEvenMoneyBets(wheel);
    }
    public void generateZeroCases(Wheel wheel){
        wheel.addOutcome(0,new Outcome("0",35));
        wheel.addOutcome(37,new Outcome("00",35));
        wheel.addOutcome(0, new Outcome("00-0-1-2-3", 6)); 
        wheel.addOutcome(37, new Outcome("00-0-1-2-3", 6)); 
    } 
    public void generateStraightBets(Wheel wheel){
        for(int i=1;i<37;i++){
            wheel.addOutcome(i,new Outcome(String.valueOf(i),35));
        }
    }
    public void generateStreetBets(Wheel wheel){
        int n;
        for(int i=0;i<12;i++){
            n=3*i+1;
            wheel.addOutcome(n,new Outcome(String.format("street bet: %d-%d-%d",n,n+1,n+2),11));
            wheel.addOutcome(n+1,new Outcome(String.format("street bet: %d-%d-%d",n,n+1,n+2),11));
            wheel.addOutcome(n+2,new Outcome(String.format("street bet: %d-%d-%d",n,n+1,n+2),11));
        }
    }

    public void generateSplitBets(Wheel wheel){
        int n; 
        Outcome outcome1; 
        for(int i=0;i<12;i++){
            n=3*i+1; 
            wheel.addOutcome(n,new Outcome("split bet: "+String.valueOf(n)+"-"+String.valueOf(n+1),17));
            wheel.addOutcome(n+1,new Outcome("split bet: "+String.valueOf(n)+"-"+String.valueOf(n+1),17));
            wheel.addOutcome(n+1,new Outcome("split bet: "+String.valueOf(n+1)+"-"+String.valueOf(n+2),17));
            wheel.addOutcome(n+2,new Outcome("split bet: "+String.valueOf(n+1)+"-"+String.valueOf(n+2),17));
        } 
        for(int i=1;i<=33;i++){
            outcome1=new Outcome(String.format("split bet: %d-%d",i,i+3),17);
            wheel.addOutcome(i,outcome1);
            wheel.addOutcome(i+3,outcome1);
        } 
    } 
    
    public void generateCornerBets(Wheel wheel){
        Outcome outcome1,outcome2;
        int n;
        for(int i=0;i<11;i++){
            n=3*i+1;
            outcome1=new Outcome(String.format("corner bet: %d-%d-%d-%d",n,n+1,n+3,n+4),8);
            outcome2=new Outcome(String.format("corner bet: %d-%d-%d-%d",n+1,n+2,n+4,n+5),8);
            wheel.addOutcome(n,outcome1);
            wheel.addOutcome(n+1,outcome1);
            wheel.addOutcome(n+3,outcome1);
            wheel.addOutcome(n+4,outcome1);

            wheel.addOutcome(n+1,outcome2);
            wheel.addOutcome(n+2,outcome2);
            wheel.addOutcome(n+4,outcome2);
            wheel.addOutcome(n+5,outcome2);
        }
    } 
    
    
    public void generateLineBets(Wheel wheel){
        Outcome outcome1;
        int n;
        for(int i=0;i<=10;i++){
            n=3*i+1;
            outcome1=new Outcome(String.format("line bet: %d-%d-%d-%d-%d-%d",n,n+1,n+2,n+3,n+4,n+5),5);
            wheel.addOutcome(n,outcome1);
            wheel.addOutcome(n+1,outcome1);
            wheel.addOutcome(n+2,outcome1);
            wheel.addOutcome(n+3,outcome1);
            wheel.addOutcome(n+4,outcome1);
            wheel.addOutcome(n+5,outcome1);
        }
    } 
    
    public void generateDozenBets(Wheel wheel){
        Outcome outcome1,outcome2,outcome3;
        outcome1=new Outcome("dozen bet: 1-2-3-4-5-6-7-8-9-10-11-12",2);
        outcome2=new Outcome("dozen bet: 13-14-15-16-17-18-19-20-21-22-23-24",2);
        outcome3=new Outcome("dozen bet: 25-26-27-28-29-30-31-32-33-34-35-36",2); 
        for(int m=0;m<12;m++){
            wheel.addOutcome(m+1,outcome1);
            wheel.addOutcome(12+m+1,outcome2);
            wheel.addOutcome(24+m+1,outcome3);
        }
    } 
    
    public void generateColumnBets(Wheel wheel){
        Outcome o1,o2,o3;
        o1=new Outcome("column bet: 1-4-7-10-13-16-19-22-25-28-31-34",2);
        o2=new Outcome("column bet: 2-5-8-11-14-17-20-23-26-29-32-35",2);
        o3=new Outcome("column bet: 3-6-9-12-15-18-21-24-27-30-33-36",2);
        for(int i=0;i<12;i++){
            wheel.addOutcome(3*i+1,o1);
            wheel.addOutcome(3*i+2,o2);
            wheel.addOutcome(3*i+3,o3);
        }
    } 
    
    public void generateEvenMoneyBets(Wheel wheel){
        java.util.List reds=java.util.List.of(1,3,5,7,9,12,14,16,18,19,21,23,25,27,30,32,34,36);
        Outcome outcomeLH,outcomeEO,outcomeRB;
        for(int i=1;i<37;i++){
            if(i<19)
                outcomeLH=new Outcome("low bet: "+String.valueOf(i),1);
            else
                outcomeLH=new Outcome("high bet: "+String.valueOf(i),1);
            if(i%2==0)
                outcomeEO=new Outcome("even bet: "+String.valueOf(i),1);
            else
                outcomeEO=new Outcome("odd bet: "+String.valueOf(i),1);
            if(reds.contains(i))
                outcomeRB=new Outcome("red bet: "+String.valueOf(i),1);
            else
                outcomeRB=new Outcome("black bet: "+String.valueOf(i),1);
            wheel.addOutcome(i,outcomeLH); 
            wheel.addOutcome(i,outcomeEO); 
            wheel.addOutcome(i,outcomeRB); 
        }
    } 
    
}
