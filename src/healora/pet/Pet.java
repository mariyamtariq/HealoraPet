package healora.pet;

public class Pet {
    private String name;
    private int level;
    private int happiness;
    private int health;
    private int energy;

    private AchievementSystem achievementSystem;

    // Constructor for new pet
    public Pet(String name) {
        this.name = name;
        this.level = 1;
        this.happiness = 50;
        this.health = 50;
        this.energy = 50;
        this.achievementSystem = new AchievementSystem();
    }

    // Constructor for loading pet from database
    public Pet(String name, int level, int happiness, int health, int energy) {
        this.name = name;
        this.level = level;
        this.happiness = happiness;
        this.health = health;
        this.energy = energy;
        this.achievementSystem = new AchievementSystem();
    }

    // === Core Pet Actions ===
    public void feed() {
        health += 10;
        happiness += 5;
        energy += 5;

        System.out.println(name + " enjoyed the food!");
        achievementSystem.recordFeed();
        levelUp();
    }

    public void play() {
        happiness += 15;
        energy -= 10;

        System.out.println(name + " had fun playing!");
        achievementSystem.recordPlay();
        levelUp();
    }

    public void rest() {
        energy += 20;
        happiness += 5;
        System.out.println(name + " is resting...");
    }

    // === Mood Integration (Member 3) ===
    public void applyMood(String mood) {
        switch(mood.toLowerCase()) {
            case "happy": 
                happiness += 10; 
                System.out.println(name + " feels happy!");
                break;
            case "sad": 
                happiness -= 10; 
                health -= 5;
                System.out.println(name + " feels sad...");
                break;
            case "angry": 
                health -= 5; 
                happiness -= 5;
                System.out.println(name + " senses anger!");
                break;
            case "calm": 
                energy += 10;
                System.out.println(name + " feels calm.");
                break;
            default: 
                System.out.println("Mood not recognized.");
        }
        levelUp();
    }

    // === Level System ===
    private void levelUp() {
        if (happiness >= 100 || health >= 100) {
            level++;
            happiness = Math.min(happiness, 100);
            health = Math.min(health, 100);
            energy = Math.min(energy, 100);

            System.out.println(name + " leveled up! 🎉 Now Level " + level);

            // Check achievements
            achievementSystem.checkLevel(this);
        }
    }

    // === Achievements ===
    public void showAchievements() {
        achievementSystem.showAchievements();
    }

    // === Getters ===
    public String getName() { return name; }
    public int getLevel() { return level; }
    public int getHappiness() { return happiness; }
    public int getHealth() { return health; }
    public int getEnergy() { return energy; }

    // === Setters (for database integration) ===
    public void setLevel(int level) { this.level = level; }
    public void setHappiness(int happiness) { this.happiness = happiness; }
    public void setHealth(int health) { this.health = health; }
    public void setEnergy(int energy) { this.energy = energy; }

    public void setAchievementSystem(AchievementSystem system) {
        this.achievementSystem = system;
    }

    public AchievementSystem getAchievementSystem() {
        return achievementSystem;
    }
}
