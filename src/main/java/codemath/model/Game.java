package codemath.model;

import java.util.List;

/**
 * Controla la lógica principal del juego CodeMath Adventure.
 * Administra el jugador, los niveles, las preguntas, las vidas,
 * el puntaje y el avance general de la partida.
 */
public class Game {

    private Player player;
    private List<Level> levels;
    private int currentLevelIndex;
    private int currentQuestionIndex;

    /**
     * Crea una nueva partida para un jugador.
     *
     * @param playerName nombre del jugador
     */
    public Game(String playerName) {
        this.player = new Player(playerName);
        this.levels = new QuestionBank().createLevels();
        this.currentLevelIndex = 0;
        this.currentQuestionIndex = 0;
    }

    /**
     * Valida la respuesta actual del jugador.
     * Si la respuesta es correcta, suma puntos y avanza a la siguiente pregunta.
     * Si es incorrecta, descuenta una vida.
     *
     * @param userAnswer respuesta ingresada por el jugador
     * @return true si la respuesta fue correcta, false en caso contrario
     */
    public boolean answerCurrentQuestion(String userAnswer) {
        if (isGameCompleted() || isGameOver()) {
            return false;
        }

        Question currentQuestion = getCurrentQuestion();

        if (currentQuestion.checkAnswer(userAnswer)) {
            player.addScore(currentQuestion.getPoints());
            moveToNextQuestion();
            return true;
        }

        player.loseLife();
        return false;
    }

    /**
     * Avanza a la siguiente pregunta. Si el nivel actual termina,
     * mueve la partida al siguiente nivel.
     */
    private void moveToNextQuestion() {
        currentQuestionIndex++;

        if (currentQuestionIndex >= getCurrentLevel().getQuestions().size()) {
            currentLevelIndex++;
            currentQuestionIndex = 0;
        }
    }

    /**
     * Obtiene la pregunta actual del juego.
     *
     * @return pregunta actual o null si el juego fue completado
     */
    public Question getCurrentQuestion() {
        if (isGameCompleted()) {
            return null;
        }

        return getCurrentLevel().getQuestions().get(currentQuestionIndex);
    }

    /**
     * Obtiene el nivel actual del juego.
     *
     * @return nivel actual o null si el juego fue completado
     */
    public Level getCurrentLevel() {
        if (isGameCompleted()) {
            return null;
        }

        return levels.get(currentLevelIndex);
    }

    /**
     * Indica si el jugador perdió la partida.
     *
     * @return true si el jugador no tiene vidas disponibles
     */
    public boolean isGameOver() {
        return !player.isAlive();
    }

    /**
     * Indica si el jugador completó todos los niveles.
     *
     * @return true si todos los niveles fueron completados
     */
    public boolean isGameCompleted() {
        return currentLevelIndex >= levels.size();
    }

    public Player getPlayer() {
        return player;
    }

    public int getCurrentLevelNumber() {
        if (isGameCompleted()) {
            return 0;
        }

        return getCurrentLevel().getNumber();
    }

    public int getCurrentQuestionNumber() {
        return currentQuestionIndex + 1;
    }
}