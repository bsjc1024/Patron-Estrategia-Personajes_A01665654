public class GameSimulator {
    public static void main(String[] args) {
        System.out.println("=== INICIO DE LA AVENTURA ===\n");

        Character hero = new Warrior();
        hero.display();
        hero.performMove();
        hero.performAttack();

        System.out.println("\n--- ¡El Guerrero encontró un portal y un hacha! ---");
        hero.setMoveBehavior(new Teleport());
        hero.setWeapon(new Axe());
        
        hero.performMove();
        hero.performAttack();

        System.out.println("\n--- Ahora el Arquero entra en escena ---");
        Character archer = new Archer();
        archer.display();
        archer.performMove();
        archer.performAttack();
    }
}