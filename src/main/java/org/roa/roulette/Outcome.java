package org.roa.roulette;
public class Outcome implements Comparable<Outcome>{
    int odds;
    String name;
    public Outcome(String name,int odds) {
        this.name = name;
        this.odds = odds;
    }
   public int winAmount(int amount) {
       return amount*odds;
   }

   public int getOdds() {
       return odds;
   }
    public void setOdds(int odds) {
        this.odds = odds;
     }
    
   public void setName(String name) {
       this.name = name;
    } 
   public String getName() {
       return name;
   } 
    
    @Override
    public String toString() {
        return String.format("%s (%d:1)", name, odds);           
    }
    
    
    public String repr() {
        return String.format("Outcome (%s, %d)", name, odds);
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        return result;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Outcome other = (Outcome) obj;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        return true;
    }
    public int compareTo(Outcome o){
        return this.name.compareTo(o.name); 
    } 
}
