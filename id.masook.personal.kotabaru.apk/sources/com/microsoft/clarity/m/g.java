package com.microsoft.clarity.m;

import com.microsoft.clarity.a.I;
import com.microsoft.clarity.models.display.common.IRect;
import com.microsoft.clarity.models.display.images.Image;
import com.microsoft.clarity.q.c;
import java.security.MessageDigest;
import kotlin.jvm.internal.k;

public final class g extends e {
    public final Image b(d dVar) {
        k.f(dVar, "buffer");
        IRect iRect = new IRect(dVar.d(), dVar.d(), dVar.d(), dVar.d());
        int l5 = dVar.l();
        if (l5 == 0) {
            return I.f14642a;
        }
        byte[] bArr = new byte[l5];
        dVar.a(bArr, 0, l5, false);
        dVar.a((((l5 + 3) >>> 2) << 2) - l5, false);
        MessageDigest messageDigest = c.f15410a;
        messageDigest.reset();
        return new Image(iRect, bArr, c.a(messageDigest, bArr), (byte[]) null);
    }
}
