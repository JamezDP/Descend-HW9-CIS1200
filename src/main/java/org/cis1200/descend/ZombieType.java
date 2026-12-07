package org.cis1200.descend;

import java.awt.*;

public enum ZombieType {

    NORMAL(20, 25, 3, Zombie.ZOMBIE_NORMAL),
    FAST(15, 15, 6, Zombie.ZOMBIE_FAST),
    SLOW(33, 45, 2, Zombie.ZOMBIE_SLOW);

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
