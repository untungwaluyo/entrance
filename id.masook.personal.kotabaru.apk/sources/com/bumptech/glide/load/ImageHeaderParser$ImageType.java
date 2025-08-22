package com.bumptech.glide.load;

import H1.c;

public enum ImageHeaderParser$ImageType {
    GIF(0),
    JPEG(1),
    RAW(2),
    PNG_A(3),
    PNG(4),
    WEBP_A(5),
    WEBP(6),
    ANIMATED_WEBP(7),
    AVIF(8),
    ANIMATED_AVIF(9),
    UNKNOWN(10);
    

    /* renamed from: a  reason: collision with root package name */
    public final boolean f9272a;

    /* access modifiers changed from: public */
    ImageHeaderParser$ImageType(int i6) {
        this.f9272a = r2;
    }

    public boolean hasAlpha() {
        return this.f9272a;
    }

    public boolean isWebp() {
        int i6 = c.f1873a[ordinal()];
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            return true;
        }
        return false;
    }
}
