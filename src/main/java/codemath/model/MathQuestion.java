package codemath.model;

/**
 * Representa una pregunta matemática dentro del juego.
 */
public class MathQuestion extends Question {

    /**
     * Crea una pregunta matemática.
     *
     * @param statement enunciado de la pregunta
     * @param answer respuesta correcta
     * @param points puntos asignados
     */
    public MathQuestion(String statement, String answer, int points) {
        super(statement, answer, points);
    }
}