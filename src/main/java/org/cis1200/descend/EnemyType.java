package org.cis1200.descend;

import java.awt.*;

public enum EnemyType {

    ZOMBIE_NORMAL(15, 25, 2, Zombie.ZOMBIE_NORMAL),
    ZOMBIE_FAST(8, 15, 3, Zombie.ZOMBIE_FAST),
    ZOMBIE_SLOW(33, 45, 1, Zombie.ZOMBIE_SLOW),
    SWEEPER_SWIFT(12, 55, 4, Sweeper.SWEEPER_SWIFT),
    SWEEPER_STEADY(18, 100, 2, Sweeper.SWEEPER_STEADY);

    private final int attack;
    private final int hp;
    private final int speed;
    private final Color color;

    EnemyType(int attack, int hp, int speed, Color color) {
        this.attack = attack;
        this.hp = hp;
        this.speed = speed;
        this.color = color;
    }

    public int getHP() {
        return hp;
    }

    public int getSpeed() {
        return speed;
    }

    public int getAttack() {
        return attack;
    }

    public Color getColor() {
        return color;
    }

}
