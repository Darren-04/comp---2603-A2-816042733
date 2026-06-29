import java.util.ArrayList;


public abstract class Animal {
    private static int nextId = 1;

    private int animalId;
    private String species;
    private String nickname;
    private String island;
    private double weightKg;
    private String healthStatus;

    private ArrayList<String> sightings;


    public Animal(String species, String nickname, String island, double weightKg, String healthStatus) {
        if (species == null || species.trim().isEmpty()) {
            throw new IllegalArgumentException("species must not be null or empty");
        }
        if (nickname == null || nickname.trim().isEmpty()) {
            throw new IllegalArgumentException("nickname must not be null or empty");
        }
        if (island == null || island.trim().isEmpty()) {
            throw new IllegalArgumentException("island must not be null or empty");
        }
        if (weightKg <= 0) {
            throw new IllegalArgumentException("weightKg must be > 0");
        }
        if (!healthStatus.equals("Healthy") && !healthStatus.equals("Injured") && !healthStatus.equals("Critical")) {
            throw new IllegalArgumentException("healthStatus must be Healthy, Injured, or Critical");
        }

        this.species = species;
        this.nickname = nickname;
        this.island = island;
        this.weightKg = weightKg;
        this.healthStatus = healthStatus;

        this.animalId = nextId;
        nextId++;

        this.sightings = new ArrayList<String>();
    }

    public int getAnimalId() {
        return animalId;
    }

    public String getSpecies() {
        return species;
    }

    public String getNickname() {
        return nickname;
    }

    public String getIsland() {
        return island;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public String getHealthStatus() {
        return healthStatus;
    }

    public void setIsland(String island) {
        this.island = island;
    }

    protected ArrayList<String> getSightings() {
        return sightings;
    }


    public void updateHealth(String newStatus) {
        if (!newStatus.equals("Healthy") && !newStatus.equals("Injured") && !newStatus.equals("Critical")) {
            throw new IllegalArgumentException("healthStatus must be Healthy, Injured, or Critical");
        }
        this.healthStatus = newStatus;
    }

    public abstract String getType();


    public abstract double getDailyFoodCostTTD();


    @Override
    public String toString() {
        return String.format("#%03d %s '%s' (%s) [%s] %.2f kg - %s",
                animalId, species, nickname, island, getType(), weightKg, healthStatus);
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Animal)) {
            return false;
        }
        Animal other = (Animal) obj;
        return this.animalId == other.animalId;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(animalId);
    }
}
