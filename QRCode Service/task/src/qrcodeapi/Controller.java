package qrcodeapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.awt.image.BufferedImage;
import java.util.Map;


@RestController
public class Controller {
    @Autowired
    QRCodeGenerator generator = new QRCodeGenerator();

    @GetMapping("/health")
    public ResponseEntity<String> getHealth() {
        return ResponseEntity.ok("OK");
    }

    @GetMapping("/qrcode")
    public ResponseEntity<Object> createQRCode(   @RequestParam String contents,
                                                  @RequestParam(required = false, defaultValue = "250") int size,
                                                  @RequestParam(required = false, defaultValue = "png") String type,
                                                  @RequestParam(required = false, defaultValue = "L") String correction) throws QrErrorException {
        BufferedImage bufferedImage = generator.getQRCode(size, contents,correction);
        MediaType mediaType = generator.getMediaType(type);
        return ResponseEntity.ok().contentType(mediaType).body(bufferedImage);

    }
    @ExceptionHandler(QrErrorException.class)
    ResponseEntity<Object> handleTicketException(QrErrorException ex) {
        return ResponseEntity.badRequest().body(Map.of("error", ex.error));
    }
}

