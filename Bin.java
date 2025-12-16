import java.util.*;

public class Bin {
    private ArrayList <Integer> items = new ArrayList<Integer>();
    private int totalWeight;
    private int MAXWEIGHT = 10;

    // This is assigning all of the values from the html diagram with 
    // it's current variable that will be used throughout this program.

    public boolean willItemFit(int weight){
        // This checks the intialized weight and makes sure if it's the current max weight.
        // It will return true if it does and false if it doesn't fit .
        int checkweight = totalWeight + weight;
        if(checkweight <= MAXWEIGHT){
            return true;
        }
        else{
            return false;
        }
    }
    public void packItem(int weight){
        // This checks to see if the item can fit in with the given weight.
        if(willItemFit(weight) == true){
            items.add(weight);
            totalWeight += weight;
        }
    }
    @Override
    public String toString(){
        // This override method receives a string and then makes sure it is availab;e within the size given.
        String item = "";
        for (int i = 0; i < items.size(); i++) {
            if(i == items.size() - 1){
                item += items.get(i);                
            }
            else{
                item += items.get(i) + " ";                
            }
        }
        return item;
    }
}
