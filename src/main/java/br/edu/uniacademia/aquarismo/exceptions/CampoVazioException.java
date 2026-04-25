package br.edu.uniacademia.aquarismo.exceptions;

public class CampoVazioException extends RuntimeException {
    public CampoVazioException(String campo) {
        super("O campo '" + campo + "' não pode ser vazio.");
    }
}
