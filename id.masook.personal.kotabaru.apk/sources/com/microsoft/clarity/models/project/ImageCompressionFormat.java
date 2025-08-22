package com.microsoft.clarity.models.project;

import kotlin.jvm.internal.e;

public enum ImageCompressionFormat {
    Unknown(0),
    PNG(1),
    WEBP_LOSSY(2);
    
    public static final Companion Companion = null;
    private final int value;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final ImageCompressionFormat fromInt(int i6) {
            ImageCompressionFormat imageCompressionFormat;
            ImageCompressionFormat[] values = ImageCompressionFormat.values();
            int length = values.length;
            int i9 = 0;
            while (true) {
                if (i9 >= length) {
                    imageCompressionFormat = null;
                    break;
                }
                imageCompressionFormat = values[i9];
                if (imageCompressionFormat.getValue() == i6) {
                    break;
                }
                i9++;
            }
            if (imageCompressionFormat == null) {
                return ImageCompressionFormat.Unknown;
            }
            return imageCompressionFormat;
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion((e) null);
    }

    private ImageCompressionFormat(int i6) {
        this.value = i6;
    }

    public final int getValue() {
        return this.value;
    }
}
