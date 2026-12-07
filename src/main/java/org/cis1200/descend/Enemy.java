package org.cis1200.descend;

public abstract class Enemy extends GameObj {
    public static final int SIZE = 16;
    private int hp;
    private final int attack;

    // INIT_VEL_X, INIT_VEL_Y, INIT_POS_X, INIT_POS_Y, SIZE, SIZE, courtWidth,
    // courtHeight
    public Enemy(
            int vx, int vy, int px, int py,
            int courtWidth, int courtHeight, int hp, int attack
    ) {

        super(vx, vy, px, py, SIZE, SIZE, courtWidth, courtHeight);
        this.hp = hp;
        this.attack = attack;
    }

    public abstract void update(DescendModel model);

    public int getAttack() {
        return attack;
    }

    public void takeDamage(int damageTaken) {
        hp -= damageTaken;
    }

    public boolean isDead() {
        return (hp <= 0);
    }

}
