package qrcodeapi;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;


import java.awt.image.BufferedImage;
import java.util.Map;
import java.util.Set;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

@Service
public class QRCodeGenerator {

    public BufferedImage getQRCode(int size, String contents, String correction) throws QrErrorException {
        if (contents.trim().isEmpty()) {
            throw new QrErrorException("Contents cannot be null or blank");
        }
        if (size < 150 || size > 350) {
            throw new QrErrorException("Image size must be between 150 and 350 pixels");
        }

        QRCodeWriter writer = new QRCodeWriter();
        Map<EncodeHintType, ?> hints = Map.of(EncodeHintType.ERROR_CORRECTION, getCorrectionLevel(correction));
        try {
            BitMatrix bitMatrix = writer.encode(contents, BarcodeFormat.QR_CODE, size, size, hints);
            return MatrixToImageWriter.toBufferedImage(bitMatrix);
        } catch (WriterException e) {
            throw new QrErrorException("Error generating QR code: " + e.getMessage());
        }
    }

    public MediaType getMediaType(String type) throws QrErrorException {
        return switch (type) {
            case "png" -> MediaType.IMAGE_PNG;
            case "gif" -> MediaType.IMAGE_GIF;
            case "jpeg" -> MediaType.IMAGE_JPEG;
            default -> throw new QrErrorException("Only png, jpeg and gif image types are supported");
        };
    }

    public ErrorCorrectionLevel getCorrectionLevel(String correction) throws QrErrorException {
        return switch (correction) {
            case "L" -> ErrorCorrectionLevel.L;
            case "M" -> ErrorCorrectionLevel.M;
            case "Q" -> ErrorCorrectionLevel.Q;
            case "H" -> ErrorCorrectionLevel.H;
            default -> throw new QrErrorException("Permitted error correction levels are L, M, Q, H");
        };
    }
}


