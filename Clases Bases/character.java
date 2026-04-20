public abstract class Character {
    protected WeaponBehavior weapon;
    protected MoveBehavior moveBehavior;

    public abstract void display();

    public void performAttack() {
        weapon.attack();
    }

    public void performMove() {
        moveBehavior.move();
    }

    public void setWeapon(WeaponBehavior w) {
        this.weapon = w;
    }

    public void setMoveBehavior(MoveBehavior m) {
        this.moveBehavior = m;
    }
}