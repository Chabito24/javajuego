package codemath.model;

/**
 * Representa una pregunta lógica dentro del juego.
 */
public class LogicQuestion extends Question {

    /**
     * Crea una pregunta lógica.
     *
     * @param statement enunciado de la pregunta
     * @param answer respuesta correcta
     * @param points puntos asignados
     */
    public LogicQuestion(String statement, String answer, int points) {
        super(statement, answer, points);
    }
}