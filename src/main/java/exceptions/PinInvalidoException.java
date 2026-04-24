package exceptions;

public class PinInvalidoException extends RuntimeException {
    public PinInvalidoException() {
        super("Error: PIN de acceso parental inválido (debe tener exactamente 4 cifras).");
    }
}
