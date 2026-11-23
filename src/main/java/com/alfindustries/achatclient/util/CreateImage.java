package com.alfindustries.achatclient.util;

import dev.tamboui.image.Image;
import dev.tamboui.image.ImageData;

import java.io.IOException;

public class CreateImage {
    public static Image fromResource(String path) {
        Image image;
        {
            try {
                image = Image.builder()
                        .data(
                                ImageData.fromResource(path)
                        )
                        .build();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return image;
    }
}
