package org.cis1200.descend;

import java.awt.*;

public class Zombie extends Enemy {

    public static final int INIT_POS_X = 300;
    public static final int INIT_POS_Y = 300;
    public static final int INIT_VEL_X = 0;
    public static final int INIT_VEL_Y = 0;

    public static final Color PLAYER_COLOR = new Color(140, 0, 0);

    public Zombie(int courtWidth, int courtHeight) {
        super(INIT_VEL_X, INIT_VEL_Y, INIT_POS_X, INIT_POS_Y, courtWidth, courtHeight);
    }

    public void draw(Graphics g){

    }


}
