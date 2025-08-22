package Q1;

import H1.g;
import H1.h;
import H1.k;
import K1.f;

/* renamed from: Q1.b  reason: case insensitive filesystem */
public final class C0150b implements k {

    /* renamed from: b  reason: collision with root package name */
    public static final g f4692b = g.a(90, "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality");

    /* renamed from: c  reason: collision with root package name */
    public static final g f4693c = new g("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", (Object) null, g.f1875e);

    /* renamed from: a  reason: collision with root package name */
    public final f f4694a;

    public C0150b(f fVar) {
        this.f4694a = fVar;
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0085 A[SYNTHETIC, Splitter:B:40:0x0085] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean f(java.lang.Object r7, java.io.File r8, H1.h r9) {
        /*
            r6 = this;
            J1.z r7 = (J1.z) r7
            java.lang.String r0 = "BitmapEncoder"
            java.lang.Object r7 = r7.get()
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
            H1.g r1 = f4693c
            java.lang.Object r2 = r9.c(r1)
            android.graphics.Bitmap$CompressFormat r2 = (android.graphics.Bitmap.CompressFormat) r2
            if (r2 == 0) goto L_0x0015
            goto L_0x0020
        L_0x0015:
            boolean r2 = r7.hasAlpha()
            if (r2 == 0) goto L_0x001e
            android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.PNG
            goto L_0x0020
        L_0x001e:
            android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.JPEG
        L_0x0020:
            r7.getWidth()
            r7.getHeight()
            int r3 = d2.h.f15662a
            android.os.SystemClock.elapsedRealtimeNanos()
            H1.g r3 = f4692b
            java.lang.Object r3 = r9.c(r3)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r4 = 0
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch:{ IOException -> 0x005e }
            r5.<init>(r8)     // Catch:{ IOException -> 0x005e }
            K1.f r8 = r6.f4694a
            if (r8 == 0) goto L_0x004d
            com.bumptech.glide.load.data.c r4 = new com.bumptech.glide.load.data.c     // Catch:{ IOException -> 0x0049, all -> 0x004b }
            r4.<init>(r5, r8)     // Catch:{ IOException -> 0x0049, all -> 0x004b }
            goto L_0x004e
        L_0x0047:
            r4 = r5
            goto L_0x0083
        L_0x0049:
            r4 = r5
            goto L_0x005e
        L_0x004b:
            r7 = move-exception
            goto L_0x0047
        L_0x004d:
            r4 = r5
        L_0x004e:
            r7.compress(r2, r3, r4)     // Catch:{ IOException -> 0x005e }
            r4.close()     // Catch:{ IOException -> 0x005e }
            r4.close()     // Catch:{ IOException -> 0x005a, all -> 0x0058 }
            goto L_0x005a
        L_0x0058:
            r7 = move-exception
            goto L_0x0089
        L_0x005a:
            r8 = 1
            goto L_0x0068
        L_0x005c:
            r7 = move-exception
            goto L_0x0083
        L_0x005e:
            r8 = 3
            android.util.Log.isLoggable(r0, r8)     // Catch:{ all -> 0x005c }
            if (r4 == 0) goto L_0x0067
            r4.close()     // Catch:{ IOException -> 0x0067, all -> 0x0058 }
        L_0x0067:
            r8 = 0
        L_0x0068:
            r3 = 2
            boolean r0 = android.util.Log.isLoggable(r0, r3)
            if (r0 == 0) goto L_0x0082
            java.util.Objects.toString(r2)
            d2.m.c(r7)
            android.os.SystemClock.elapsedRealtimeNanos()
            java.lang.Object r9 = r9.c(r1)
            java.util.Objects.toString(r9)
            r7.hasAlpha()
        L_0x0082:
            return r8
        L_0x0083:
            if (r4 == 0) goto L_0x008a
            r4.close()     // Catch:{ IOException -> 0x008a, all -> 0x0058 }
            goto L_0x008a
        L_0x0089:
            throw r7
        L_0x008a:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Q1.C0150b.f(java.lang.Object, java.io.File, H1.h):boolean");
    }

    public final int i(h hVar) {
        return 2;
    }
}
