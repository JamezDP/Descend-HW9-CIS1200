package org.cis1200.descend;

import java.awt.*;

public enum ZombieType {

    NORMAL(15, 25, 3, Zombie.ZOMBIE_NORMAL),
    FAST(10, 15, 6, Zombie.ZOMBIE_FAST),
    SLOW(25, 50, 2, Zombie.ZOMBIE_SLOW);

    public final int attack;
    public final int hp;
    public final int speed;
    public final Color color;

    ZombieType(int attack, int hp, int speed, Color color) {
        this.attack = attack;
        this.hp = hp;
        this.speed = speed;
        this.color = color;
    }

}
