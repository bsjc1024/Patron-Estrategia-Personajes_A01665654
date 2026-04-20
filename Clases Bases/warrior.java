public class Warrior extends Character {
    public Warrior() {
        this.weapon = new Sword();
        this.moveBehavior = new Walk();
    }

    @Override
    public void display() {
        System.out.println("Soy un Guerrero listo para la batalla.");
    }
}