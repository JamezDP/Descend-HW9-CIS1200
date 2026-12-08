package org.cis1200.descend;

import java.awt.*;

/**
 * A basic game object starting in the upper left corner of the game court. It
 * is displayed as a square of a specified color.
 */
public class Player extends GameObj {
    public static final int SIZE = 16;
    public static final int INIT_POS_X = 300;
    public static final int INIT_POS_Y = 300;
    public static final int INIT_VEL_X = 0;
    public static final int INIT_VEL_Y = 0;

    private int maxHP = 100;
    private int immunityFrames = 15;
    private int hp = maxHP;
    private int hurtCooldown = 0;
    private int attackCooldown = 0;
    private static final int ATTACK_COOLDOWN_FRAMES = 10;
    private int attack = 10;
    private int attackRadius = 60;

    public static final Color PLAYER_COLOR = new Color(28, 36, 32);

    /**
     * Note that, because we don't need to do anything special when constructing
     * a Square, we simply use the superclass constructor called with the
     * correct parameters.
     */
    public Player(int courtWidth, int courtHeight) {
        super(INIT_VEL_X, INIT_VEL_Y, INIT_POS_X, INIT_POS_Y, SIZE, SIZE, courtWidth, courtHeight);
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(PLAYER_COLOR);
        g.fillRect(this.getPx(), this.getPy(), this.getWidth(), this.getHeight());
    }

    public void takeDamage(int damageTaken) {
        if (hurtCooldown == 0) {
            hp -= damageTaken;
            hurtCooldown = immunityFrames;
        }
    }

    public int getAttack() {
        return attack;
    }

    public int getHP() {
        return hp;
    }

    public void heal() {
        this.hp = maxHP;
    }

    public void setHP(int hp) {
        this.hp = hp;
    }

    public int getMaxHP() {
        return maxHP;
    }

    public int getAttackRadius() {
        return attackRadius;
    }

    public boolean isDead() {
        return (hp <= 0);
    }

    public void updateHurtCooldown() {
        if (hurtCooldown > 0) {
            hurtCooldown--;
        }
    }

    public void updateAttackCooldown() {
        if (attackCooldown > 0) {
            attackCooldown--;
        }
    }

    public void setAttackCooldown() {
        attackCooldown = ATTACK_COOLDOWN_FRAMES;
    }

    public boolean canAttack() {
        return (attackCooldown == 0);
    }

}