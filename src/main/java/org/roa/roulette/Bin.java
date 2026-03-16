package org.roa.roulette;
import java.util.Set;
import java.util.TreeSet;
import java.util.Collection;
import java.text.MessageFormat;
public class Bin {
    Set<Outcome> outcomes;
   public Bin() {
       outcomes=new TreeSet<>();   
   }
    public Bin(Outcome[] outcomes) {
        this(); 
        for(Outcome o:outcomes)
            this.outcomes.add(o);
    }
   // public Bin(Collection collection) {
   //     this();
   //     for(Object o:collection)
   //         this.outcomes.add((Outcome)o);
   // } 
   public String toString() {
      return MessageFormat.format("{0} {1}",
                                  outcomes.toArray());
   } 
    public int size(){
        return outcomes.size();
    }
    public void add(Outcome o){
        outcomes.add(o);
    }
}
