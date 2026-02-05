package com.videoxogos;

import com.videoxogos.controller.ControllerPuntuaciones;
import com.videoxogos.model.Puntuaciones;

public class Main {
    public static void main(String[] args) {

        ControllerPuntuaciones cp = new ControllerPuntuaciones();

        Puntuaciones p1 = new Puntuaciones("Mario", "Space Invaders", 1200, 15, 3);
        Puntuaciones p2 = new Puntuaciones("Adam", "Space Invaders", 1600, 17, 4);
        Puntuaciones p3 = new Puntuaciones("Xabier", "Tetris", 999999, 70, 100);
        Puntuaciones p4 = new Puntuaciones("Álvaro", "Arkanoid", 7300, 36, 7);
        Puntuaciones p5 = new Puntuaciones("Eloy", "Pang", 4350, 32, 10);
        Puntuaciones p6 = new Puntuaciones("Rodrigo", "Super Mario Bros", 35600, 60, 18);
        Puntuaciones p7 = new Puntuaciones("Pablo", "Super Mario Bros", 43500,71, 23);

        cp.addPuntuaciones(p1);
        cp.addPuntuaciones(p2);
        cp.addPuntuaciones(p3);
        cp.addPuntuaciones(p4);
        cp.addPuntuaciones(p5);
        cp.addPuntuaciones(p6);
        cp.addPuntuaciones(p7);
    }
}