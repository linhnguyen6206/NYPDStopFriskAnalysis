import java.io.File;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.io.FileNotFoundException;

/**
 * class Dataset.
 */

public class Dataset {
    /**
     * private incident ArrayList<Incident>
     */
    private ArrayList<Incident> incidents = new ArrayList<>();

    /**
     * Dataset constructor.
     * @param fileName type string
     * @throws FileNotFoundException when file cannot be found
     */
    public Dataset(String fileName) throws FileNotFoundException {
        incidents = new ArrayList<>();
        readFile(new String[] {fileName});
    }

    /**
     * readFile method.
     * @param args String[]
     * @throws FileNotFoundException when file cannot be found
     */
    public void readFile(String[] args) throws FileNotFoundException {
        File input = new File(args[0]);
        Scanner sc = new Scanner(input);

        if (sc.hasNextLine()) {
            sc.nextLine();
        }
        
        while (sc.hasNextLine()) {
            String[] parts = sc.nextLine().split(",");
            char sex = parts[80].replace("\"", "").trim().charAt(0);
            char race = parts[81].replace("\"", "").trim().charAt(0);
            int dob = Integer.parseInt(parts[82].replace("\"", "").trim());
            int heightFeet = Integer.parseInt(
                          parts[84].replace("\"", "").trim());
            int heightInches = Integer.parseInt(
                parts[85].replace("\"", "").trim());
            int totalHeight = (heightFeet * 12) + heightInches;
            int weight = Integer.parseInt(
                parts[86].replace("\"", "").trim());
            String hairColor = parts[87].replace("\"", "").trim();
            String eyeColor = parts[88].replace("\"", "").trim();
            char build = parts[89].replace("\"", "").trim().charAt(0);
            String descriptors = hairColor + "|" + eyeColor + "|" + build;
            Incident incident = new Incident(sex, race, dob, totalHeight, 
                weight, descriptors);
            
            incidents.add(incident);
        }
        sc.close();
    }

    /**
     * getIncidents method.
     * @return incidents
     */
    public ArrayList<Incident> getIncidents() {
        return incidents;
    }

    /**
     * allPairsDeduplication method.
     * @return result type ArrayList<Incident>
     */
    public ArrayList<Incident> allPairsDeduplication() {
        ArrayList<Incident> result = new ArrayList<>();

        for (Incident a : incidents) {
            boolean duplicate = false;

            for (Incident b : result) {
                if (a.key().equals(b.key())) {
                    duplicate = true;
                    break;
                }
            }
            if (!duplicate) {
                result.add(a);
            }
        }
        return result;
    }

    /**
     * hashLinearDeduplication method.
     * @return unique ArrayList<Incident>
     */
    public ArrayList<Incident> hashLinearDeduplication() {
        int initialCapacity = 1000003;
        ProbeHashMap<String, Incident> map = new ProbeHashMap<>(
            initialCapacity);

        for (Incident incident : incidents) {
            map.put(incident.key(), incident);
        }

        ArrayList<Incident> unique = new ArrayList<>();
        for (Incident incident : map.values()) {
            unique.add(incident);
        }

        System.out.println("average number of probes during insertions: " 
            + map.getAvgProbes());
        System.out.println("max number of probes during insertions: "
            + map.getMaxProbes());
        System.out.println("load factor after insertions: " 
            + map.getLoadFactor());
            
        return unique;
    }

    /**
     * hashDoubleDeduplication method.
     * @return unique ArrayList<Incident>
     */
    public ArrayList<Incident> hashDoubleDeduplication() {
        int initialCapacity = 1000003;
        DoubleHashMap<String, Incident> map = new DoubleHashMap<>(
            initialCapacity);

        for (Incident incident : incidents) {
            map.put(incident.key(), incident);
        }

        ArrayList<Incident> unique = new ArrayList<>();
        for (Incident incident : map.values()) {
            unique.add(incident);
        }
        
        System.out.println("average number of probes during insertions: " 
            + map.getAvgProbes());
        System.out.println("max number of probes during insertions: "
            + map.getMaxProbes());
        System.out.println("load factor after insertions: " 
            + map.getLoadFactor());
        
        return unique;
    }

    /**
     * builtinSortDeduplication() method.
     * @return unique ArrayList<Incident>
     */
    public ArrayList<Incident> builtinSortDeduplication() {
        ArrayList<Incident> unique = new ArrayList<>();
        Collections.sort(incidents);
        if (incidents.isEmpty()) {
            return unique;
        }
        unique.add(incidents.get(0));

        for (int i = 1; i < incidents.size(); i++) {
            Incident prev = incidents.get(i - 1);
            Incident curr = incidents.get(i);

            if (curr.compareTo(prev) != 0) {
                unique.add(curr);
            }
        }
        return unique;
    }

    /**
     * quickSortDeduplication method.
     * @return unique ArrayList<Incident>
     */
    public ArrayList<Incident> quickSortDeduplication() {
        ArrayList<Incident> unique = new ArrayList<>();
        Utils.quickSort(incidents);

        if (incidents.isEmpty()) {
            return unique;
        }
        unique.add(incidents.get(0));
        for (int i = 1; i < incidents.size(); i++) {
            Incident prev = incidents.get(i - 1);
            Incident curr = incidents.get(i);

            if (curr.compareTo(prev) != 0) {
                unique.add(curr);
            }
        }
        return unique;
    }
}