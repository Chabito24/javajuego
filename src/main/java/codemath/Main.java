package codemath;

import codemath.model.Game;

public class Main {

    public static void main(String[] args) {
        Game game = new Game("Edward");

        System.out.println("Jugador: " + game.getPlayer().getName());
        System.out.println("Nivel actual: " + game.getCurrentLevelNumber());
        System.out.println("Pregunta actual: " + game.getCurrentQuestion().getStatement());

        boolean result = game.answerCurrentQuestion("8");

        System.out.println("Respuesta correcta: " + result);
        System.out.println("Puntaje: " + game.getPlayer().getScore());
        System.out.println("Vidas: " + game.getPlayer().getLives());
        System.out.println("Siguiente pregunta: " + game.getCurrentQuestion().getStatement());
    }
}