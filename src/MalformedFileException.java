public class MalformedFileException extends Exception {

    public MalformedFileException(String message) {
        super("El archivo está mal formateado ---> " + message);
    }
}