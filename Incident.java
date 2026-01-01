/** 
 * class Incident.
 */

public class Incident implements Comparable<Incident> {
    private char sex;
    private char race;
    private int dob;
    private int height;
    private int weight;
    private String descriptors; // Combine hair, eye, and build

    /**
     * Constructor Incident.
     * @param sex type char
     * @param race type char
     * @param dob type int
     * @param height type int
     * @param weight type int
     * @param descriptors type String
     */
    public Incident(char sex, char race, int dob, int height,
        int weight, String descriptors) {
        this.sex = sex;
        this.race = race;
        this.dob = dob;
        this.height = height;
        this.weight = weight;
        this.descriptors = descriptors;
    }

    /**
     * getSex method.
     * @return sex
     */
    public char getSex() {
        return sex;
    }

    /**
     * getRace method.
     * @return race
     */
    public char getRace() {
        return race;
    }

    /**
     * getDob method.
     * @return dob
     */
    public int getDob() {
        return dob;
    }

    /**
     * getHeight method.
     * @return heightInches
     */
    public int getHeight() {
        return height;
    }

    /**
     * getWeight method.
     * @return weight
     */
    public int getWeight() {
        return weight;
    }

    /**
     * getBuild method.
     * @return build
     */
    public String getDescriptors() {
        return descriptors;
    }

    /**
     * equals method.
     * @param o object
     * @return true or false
     */
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof Incident)) {
            return false;
        } 

        Incident incident = (Incident) o;
        if (incident.key().equals(this.key())) {
            return true;
        }
        return false;
    }


    /**
     * hashCode method.
     * @return hashCode of the key
     */
    @Override
    public int hashCode() {
        return key().hashCode();
    }

    /**
     * key.
     * @return key of the object
     */
    public String key() {
        return sex + "|" + race + "|" + dob + "|" + height + "|" +
            weight + "|" + descriptors;
    }

    /**
     * compareTo method.
     * return -1 or 0 or 1
     */
    @Override
    public int compareTo(Incident incident) {
        return this.key().compareTo(incident.key());
    }
}