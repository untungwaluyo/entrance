package com.microsoft.clarity.m;

import com.microsoft.clarity.a.I;
import com.microsoft.clarity.models.display.common.IRect;
import com.microsoft.clarity.models.display.images.Image;
import com.microsoft.clarity.q.c;
import java.security.MessageDigest;
import kotlin.jvm.internal.k;

public final class f extends e {
    public final Image b(d dVar) {
        byte[] bArr;
        IRect iRect;
        k.f(dVar, "buffer");
        int d9 = dVar.d();
        int l5 = dVar.l();
        byte[] bArr2 = null;
        if (Integer.compare(l5 ^ Integer.MIN_VALUE, Integer.MIN_VALUE) > 0) {
            bArr = new byte[l5];
            dVar.a(bArr, 0, l5, false);
            dVar.a((((l5 + 3) >>> 2) << 2) - l5, false);
        } else {
            bArr = null;
        }
        if ((d9 & 256) != 0) {
            iRect = new IRect(dVar.d(), dVar.d(), dVar.d(), dVar.d());
        } else {
            iRect = null;
        }
        if ((d9 & 512) != 0) {
            int l7 = dVar.l();
            if (Integer.compare(l7 ^ Integer.MIN_VALUE, Integer.MIN_VALUE) > 0) {
                bArr2 = new byte[l7];
                dVar.a(bArr2, 0, l7, false);
                dVar.a((((l7 + 3) >>> 2) << 2) - l7, false);
            }
        }
        if (bArr == null) {
            return I.f14642a;
        }
        MessageDigest messageDigest = c.f15410a;
        messageDigest.reset();
        return new Image(iRect, bArr, c.a(messageDigest, bArr), bArr2);
    }
}
