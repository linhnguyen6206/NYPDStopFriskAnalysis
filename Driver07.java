import java.util.ArrayList;
import java.io.FileNotFoundException;

/**
 * class Driver07.
 */
public class Driver07 {
    /**
     * main class.
     * @param args String[]
     * @throws FileNotFoundException when file cannot be found
     */
    public static void main(String[] args) throws FileNotFoundException {
        Dataset dataSet = new Dataset(args[0]);
        
        long startAllPairs = System.currentTimeMillis();
        ArrayList<Incident> test1 = dataSet.getIncidents();
        System.out.println("before: " + test1.size());
        test1 = dataSet.allPairsDeduplication();
        System.out.println("after: " + test1.size());
        long endAllPairs = System.currentTimeMillis();
        long elapsed1 = endAllPairs - startAllPairs;
        System.out.println(elapsed1);
        

        long startLinear = System.currentTimeMillis();
        ArrayList<Incident> test2 = dataSet.getIncidents();
        System.out.println("before: " + test2.size());
        test2 = dataSet.hashLinearDeduplication();
        System.out.println("after: " + test2.size());
        long endLinear = System.currentTimeMillis();
        long elapsed2 = endLinear - startLinear;
        System.out.println(elapsed2);

        long startDouble = System.currentTimeMillis();
        ArrayList<Incident> test3 = dataSet.getIncidents();
        System.out.println("before: " + test3.size());
        test3 = dataSet.hashDoubleDeduplication();
        System.out.println("after: " + test3.size());
        long endDouble = System.currentTimeMillis();
        long elapsed3 = endDouble - startDouble;
        System.out.println(elapsed3);


        long startBuiltin = System.currentTimeMillis();
        dataSet.builtinSortDeduplication();
        long endBuiltin = System.currentTimeMillis();
        long elapsed4 = endBuiltin - startBuiltin;
        System.out.println(elapsed4);

        long startQuickSort = System.currentTimeMillis();
        dataSet.quickSortDeduplication();
        long endQuickSort = System.currentTimeMillis();
        long elapsed5 = endQuickSort - startQuickSort;
        System.out.println(elapsed5);
    }
}