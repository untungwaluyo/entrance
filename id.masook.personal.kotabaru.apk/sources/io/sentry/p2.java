package io.sentry;

import java.util.Locale;

public enum p2 {
    LOW(0.8f, 50000, 10),
    MEDIUM(1.0f, 75000, 30),
    HIGH(1.0f, 100000, 50);
    
    public final int bitRate;
    public final int screenshotQuality;
    public final float sizeScale;

    private p2(float f9, int i6, int i9) {
        this.sizeScale = f9;
        this.bitRate = i6;
        this.screenshotQuality = i9;
    }

    public String serializedName() {
        return name().toLowerCase(Locale.ROOT);
    }
}
