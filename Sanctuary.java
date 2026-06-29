import java.util.ArrayList;


public class Sanctuary {
    private String name;
    private String island;
    private int capacity;
    private ArrayList<Animal> animals;

    public Sanctuary(String name, String island, int capacity) {
        this.name = name;
        this.island = island;
        this.capacity = capacity;
        this.animals = new ArrayList<Animal>();
    }

    public String getName() {
        return name;
    }

    public String getIsland() {
        return island;
    }

    public int getCapacity() {
        return capacity;
    }

    public ArrayList<Animal> getAnimals() {
        return animals;
    }


    public boolean addAnimal(Animal a) {
        if (a == null) {
            return false;
        }
        if (animals.size() >= capacity) {
            return false;
        }
        if (!a.getIsland().equals(island)) {
            return false;
        }
        animals.add(a);
        return true;
    }

    public Animal removeAnimal(int animalId) {
        for (int i = 0; i < animals.size(); i++) {
            Animal a = animals.get(i);
            if (a.getAnimalId() == animalId) {
                animals.remove(i);
                return a;
            }
        }
        return null;
    }

    public int getAnimalCount() {
        return animals.size();
    }


    public ArrayList<Animal> getAnimalsOfType(String type) {
        ArrayList<Animal> result = new ArrayList<Animal>();
        for (Animal a : animals) {
            if (a.getType().equals(type)) {
                result.add(a);
            }
        }
        return result;
    }


    public double getDailyFoodBudget() {
        double total = 0.0;
        for (Animal a : animals) {
            total += a.getDailyFoodCostTTD();
        }
        return Math.round(total * 100.0) / 100.0;
    }


    public ArrayList<Animal> getRelocatableAnimals() {
        ArrayList<Animal> result = new ArrayList<Animal>();
        for (Animal a : animals) {
            if (a instanceof Relocatable) {
                result.add(a);
            }
        }
        return result;
    }


    public Animal getMostExpensiveAnimal() {
        if (animals.isEmpty()) {
            return null;
        }
        Animal mostExpensive = animals.get(0);
        for (Animal a : animals) {
            if (a.getDailyFoodCostTTD() > mostExpensive.getDailyFoodCostTTD()) {
                mostExpensive = a;
            }
        }
        return mostExpensive;
    }

    public boolean transferAnimal(int animalId, Sanctuary target) {
        Animal animal = removeAnimal(animalId);
        if (animal == null) {
            return false;
        }

        if (!(animal instanceof Relocatable)) {
            animals.add(animal);
            return false;
        }

        Relocatable relocatable = (Relocatable) animal;
        String originalIsland = animal.getIsland();
        relocatable.relocateTo(target.getIsland());

        if (!target.addAnimal(animal)) {
            relocatable.relocateTo(originalIsland);
            animals.add(animal);
            return false;
        }

        return true;
    }


    public void printRoster() {
        for (Animal a : animals) {
            System.out.println("  " + a.toString());
        }
    }


    @Override
    public String toString() {
        return String.format("%s (%s) [%d/%d animals]", name, island, animals.size(), capacity);
    }
}
