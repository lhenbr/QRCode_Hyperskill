package qrcodeapi;

public class QrErrorException extends Throwable {
    String error;

    public QrErrorException(String error) {
        this.error = error;
    }
}



