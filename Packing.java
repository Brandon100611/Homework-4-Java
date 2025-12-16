import java.util.ArrayList;

public class Packing {
    public static void main(String[] args){

        // These are the two different arrayLists that captures the integers and the bins for them 
        // to run in the for loops.
        ArrayList<Integer> items = new ArrayList<Integer>();
        ArrayList<Bin> containers = new ArrayList<>();

        for (int i = 0; i < args.length ; i++) {
            int item = Integer.parseInt(args[i]);
            items.add(item);
        }
        for (int i = 0; i < items.size() ; i++) {
            boolean fits = false;
            for (int j = 0; j < containers.size(); j++) {
                Bin temp= containers.get(j);
                if(temp.willItemFit(items.get(i))){
                    temp.packItem(items.get(i));
                    fits = true;
                    break;
                }
            }
            if(fits == false){
                Bin bin = new Bin();
                containers.add(bin);
                bin.packItem(items.get(i));
            }
        }    
        for(int k = 1; k <= containers.size(); k++){
            String weight = containers.get(k - 1).toString();
            System.out.println("Container " + k + " contains items with weight " + weight);
        }
    }
}