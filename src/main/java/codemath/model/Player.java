package codemath.model;

/**
 * Representa al jugador principal de CodeMath Adventure.
 * Administra el nombre, las vidas y el puntaje acumulado.
 */
public class Player {

    private String name;
    private int lives;
    private int score;

    /**
     * Crea un jugador con tres vidas y puntaje inicial en cero.
     *
     * @param name nombre del jugador
     */
    public Player(String name) {
        this.name = name;
        this.lives = 3;
        this.score = 0;
    }

    /**
     * Descuenta una vida al jugador si aún tiene vidas disponibles.
     */
    public void loseLife() {
        if (lives > 0) {
            lives--;
        }
    }

    /**
     * Suma puntos al puntaje del jugador.
     *
     * @param points puntos obtenidos
     */
    public void addScore(int points) {
        if (points > 0) {
            score += points;
        }
    }

    /**
     * Indica si el jugador todavía tiene vidas disponibles.
     *
     * @return true si el jugador tiene vidas, false en caso contrario
     */
    public boolean isAlive() {
        return lives > 0;
    }

    public String getName() {
        return name;
    }

    public int getLives() {
        return lives;
    }

    public int getScore() {
        return score;
    }
}