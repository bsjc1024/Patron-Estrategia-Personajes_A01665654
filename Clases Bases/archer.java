public class Archer extends Character {
    public Archer() {
        this.weapon = new BowAndArrow();
        this.moveBehavior = new Run();
    }

    @Override
    public void display() {
        System.out.println("Soy un Arquero con vista de águila.");
    }
}