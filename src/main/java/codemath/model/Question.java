package codemath.model;

/**
 * Clase abstracta que representa una pregunta general del juego.
 * Sirve como base para preguntas matemáticas y preguntas lógicas.
 */
public abstract class Question {

    private String statement;
    private String answer;
    private int points;

    /**
     * Crea una pregunta con enunciado, respuesta correcta y puntaje.
     *
     * @param statement enunciado de la pregunta
     * @param answer respuesta correcta
     * @param points puntos asignados a la pregunta
     */
    public Question(String statement, String answer, int points) {
        this.statement = statement;
        this.answer = answer;
        this.points = points;
    }

    /**
     * Valida si la respuesta ingresada coincide con la respuesta correcta.
     * La comparación ignora mayúsculas, minúsculas y espacios externos.
     *
     * @param userAnswer respuesta ingresada por el jugador
     * @return true si la respuesta es correcta, false en caso contrario
     */
    public boolean checkAnswer(String userAnswer) {
        if (userAnswer == null) {
            return false;
        }

        return answer.trim().equalsIgnoreCase(userAnswer.trim());
    }

    public String getStatement() {
        return statement;
    }

    public String getAnswer() {
        return answer;
    }

    public int getPoints() {
        return points;
    }
}