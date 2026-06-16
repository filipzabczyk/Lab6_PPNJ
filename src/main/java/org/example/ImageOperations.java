package org.example;

import javafx.scene.image.Image;
import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;

public class ImageOperations {

    public static WritableImage copyImage(Image image) {

        int width = (int) image.getWidth();
        int height = (int) image.getHeight();

        WritableImage result = new WritableImage(width, height);

        PixelReader reader = image.getPixelReader();
        PixelWriter writer = result.getPixelWriter();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                writer.setColor(x, y, reader.getColor(x, y));
            }
        }

        return result;
    }

    public static WritableImage scale(Image image, int newWidth, int newHeight) {

        int oldWidth = (int) image.getWidth();
        int oldHeight = (int) image.getHeight();

        WritableImage result = new WritableImage(newWidth, newHeight);

        PixelReader reader = image.getPixelReader();
        PixelWriter writer = result.getPixelWriter();

        for (int y = 0; y < newHeight; y++) {
            for (int x = 0; x < newWidth; x++) {

                int sourceX = x * oldWidth / newWidth;
                int sourceY = y * oldHeight / newHeight;

                writer.setColor(
                        x,
                        y,
                        reader.getColor(sourceX, sourceY)
                );
            }
        }

        return result;
    }

    public static WritableImage rotateLeft(Image image) {

        int width = (int) image.getWidth();
        int height = (int) image.getHeight();

        WritableImage result = new WritableImage(height, width);

        PixelReader reader = image.getPixelReader();
        PixelWriter writer = result.getPixelWriter();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                writer.setColor(
                        y,
                        width - 1 - x,
                        reader.getColor(x, y)
                );
            }
        }

        return result;
    }

    public static WritableImage rotateRight(Image image) {

        int width = (int) image.getWidth();
        int height = (int) image.getHeight();

        WritableImage result = new WritableImage(height, width);

        PixelReader reader = image.getPixelReader();
        PixelWriter writer = result.getPixelWriter();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                writer.setColor(
                        height - 1 - y,
                        x,
                        reader.getColor(x, y)
                );
            }
        }

        return result;
    }

    public static WritableImage negative(Image image) {

        int width = (int) image.getWidth();
        int height = (int) image.getHeight();

        WritableImage result = new WritableImage(width, height);

        PixelReader reader = image.getPixelReader();
        PixelWriter writer = result.getPixelWriter();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                Color color = reader.getColor(x, y);

                Color newColor = new Color(
                        1.0 - color.getRed(),
                        1.0 - color.getGreen(),
                        1.0 - color.getBlue(),
                        color.getOpacity()
                );

                writer.setColor(x, y, newColor);
            }
        }

        return result;
    }

    public static WritableImage threshold(Image image, int threshold) {

        int width = (int) image.getWidth();
        int height = (int) image.getHeight();

        WritableImage result = new WritableImage(width, height);

        PixelReader reader = image.getPixelReader();
        PixelWriter writer = result.getPixelWriter();

        double normalizedThreshold = threshold / 255.0;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                Color color = reader.getColor(x, y);

                if (color.getBrightness() >= normalizedThreshold) {
                    writer.setColor(x, y, Color.WHITE);
                } else {
                    writer.setColor(x, y, Color.BLACK);
                }
            }
        }

        return result;
    }

    public static WritableImage contour(Image image) {

        int width = (int) image.getWidth();
        int height = (int) image.getHeight();

        WritableImage result = new WritableImage(width, height);

        PixelReader reader = image.getPixelReader();
        PixelWriter writer = result.getPixelWriter();

        for (int y = 1; y < height - 1; y++) {
            for (int x = 1; x < width - 1; x++) {

                Color current = reader.getColor(x, y);
                Color right = reader.getColor(x + 1, y);
                Color bottom = reader.getColor(x, y + 1);

                double difference =
                        Math.abs(current.getBrightness() - right.getBrightness())
                                + Math.abs(current.getBrightness() - bottom.getBrightness());

                if (difference > 0.25) {
                    writer.setColor(x, y, Color.BLACK);
                } else {
                    writer.setColor(x, y, Color.WHITE);
                }
            }
        }

        return result;
    }
}
