package Q1;

import H1.e;
import K1.a;
import android.graphics.Bitmap;
import java.security.MessageDigest;

public final class w extends C0153e {

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f4733b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(e.f1874a);

    public final void a(MessageDigest messageDigest) {
        messageDigest.update(f4733b);
    }

    public final Bitmap c(a aVar, Bitmap bitmap, int i6, int i9) {
        return B.b(aVar, bitmap, i6, i9);
    }

    public final boolean equals(Object obj) {
        return obj instanceof w;
    }

    public final int hashCode() {
        return 1572326941;
    }
}
