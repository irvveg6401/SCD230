package TheAwakening;

public class TheHunter 

{

    private String name;
    private int level;
    private String rank;
    private String hunterClass;
    private int health;
    private int experience;

    // Constructor
    public TheHunter(String name, int level, String rank, String hunterClass, int health, int experience) {
        this.name = name;
        this.level = level;
        this.rank = rank;
        this.hunterClass = hunterClass;
        this.health = health;
        this.experience = experience;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public String getRank() {
        return rank;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }

    public String getHunterClass() {
        return hunterClass;
    }

    public void setHunterClass(String hunterClass) {
        this.hunterClass = hunterClass;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    // Displays hunter information
    public void displayHunter() {
        System.out.println("\n========== HUNTER PROFILE ==========");
        System.out.println("Name: " + name);
        System.out.println("Level: " + level);
        System.out.println("Rank: " + rank);
        System.out.println("Class: " + hunterClass);
        System.out.println("Health: " + health);
        System.out.println("Experience: " + experience + " XP");
        System.out.println("====================================");
    }
}