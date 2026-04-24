public abstract class Ability {

    private String name;
    public Ability(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    abstract void use(Character user, Character target);
    // ✅ ZÁKLAD 3: vytvoř abstraktní metodu:
    // use(Character user, Character target)
}