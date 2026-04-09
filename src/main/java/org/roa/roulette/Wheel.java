package org.roa.roulette;
// import java.util.Set;
// import java.util.TreeSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;
public class Wheel {
    List<Bin<Outcome>> bins;
    Random rng;
    final int NUMBINS=38;
    int seed=-1; 
   public Wheel() {
       bins=new ArrayList<Bin<Outcome>>(); 
       for(int i=0;i<NUMBINS;i++)
           bins.add(new Bin<Outcome>());
       rng=new Random();
   } 
    public void addOutcome(int index,Outcome outcome){
        bins.get(index).add(outcome);
    } 
    public Bin<Outcome> choose(){
        return bins.get((seed==-1)?rng.nextInt(NUMBINS):seed);
    }
    public Bin<Outcome> get(int index){
        return bins.get(index);
    }
    public void resetSeed(){
        seed=-1;
    }
    public void setSeed(int index){
        seed=index;
    }
}
