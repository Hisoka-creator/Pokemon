
package pokemon;

public class Pokemon {
    
    
    private String id;
    private String name;
    private String type;
    private String level;
    private String ability;
    private String weight;

    // --- Constructor ---
    public Pokemon(String id, String name, String type, String level, String ability, String weight) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.level = level;
        this.ability = ability;
        this.weight = weight;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getLevel() {
        return level;
    }

    public String getAbility() {
        return ability;
    }
    
     public String getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + type + "," + level + "," + ability + "," + weight;
    }
    
}
