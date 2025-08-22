package h8;

import V7.l;
import java.io.File;
import kotlin.jvm.internal.k;

public final class u implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f17213a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f17214b;

    public /* synthetic */ u(Object obj, int i6) {
        this.f17213a = i6;
        this.f17214b = obj;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0068, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        w.C1807a.d(r2, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x006c, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke(java.lang.Object r9) {
        /*
            r8 = this;
            int r0 = r8.f17213a
            switch(r0) {
                case 0: goto L_0x00e8;
                case 1: goto L_0x007a;
                default: goto L_0x0005;
            }
        L_0x0005:
            y7.c r9 = (y7.C1891c) r9
            java.lang.Object r0 = r8.f17214b
            java.io.File r0 = (java.io.File) r0
            java.lang.String r1 = "input"
            kotlin.jvm.internal.k.g(r9, r1)
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch:{ FileNotFoundException -> 0x0073 }
            r1.<init>(r0)     // Catch:{ FileNotFoundException -> 0x0073 }
            java.io.BufferedOutputStream r2 = new java.io.BufferedOutputStream     // Catch:{ FileNotFoundException -> 0x0073 }
            r3 = 8192(0x2000, float:1.14794E-41)
            r2.<init>(r1, r3)     // Catch:{ FileNotFoundException -> 0x0073 }
            byte[] r1 = r9.f24546a     // Catch:{ all -> 0x0066 }
            r2.write(r1)     // Catch:{ all -> 0x0066 }
            r2.flush()     // Catch:{ all -> 0x0066 }
            r1 = 0
            w.C1807a.d(r2, r1)     // Catch:{ IOException -> 0x0064 }
            int r9 = r9.f24547b     // Catch:{ IOException -> 0x0064 }
            java.lang.String r1 = "file"
            kotlin.jvm.internal.k.g(r0, r1)     // Catch:{ IOException -> 0x0064 }
            q0.h r1 = new q0.h     // Catch:{ IOException -> 0x005d }
            java.lang.String r0 = r0.getPath()     // Catch:{ IOException -> 0x005d }
            r1.<init>((java.lang.String) r0)     // Catch:{ IOException -> 0x005d }
            int r9 = 360 - r9
            int r9 = r9 % 360
            r0 = 90
            if (r9 == r0) goto L_0x004f
            r0 = 180(0xb4, float:2.52E-43)
            if (r9 == r0) goto L_0x004d
            r0 = 270(0x10e, float:3.78E-43)
            if (r9 == r0) goto L_0x004a
            r9 = 1
            goto L_0x0050
        L_0x004a:
            r9 = 8
            goto L_0x0050
        L_0x004d:
            r9 = 3
            goto L_0x0050
        L_0x004f:
            r9 = 6
        L_0x0050:
            java.lang.String r9 = java.lang.String.valueOf(r9)     // Catch:{ IOException -> 0x005d }
            r1.E(r9)     // Catch:{ IOException -> 0x005d }
            r1.A()     // Catch:{ IOException -> 0x005d }
            H7.r r9 = H7.r.f2055a
            return r9
        L_0x005d:
            r9 = move-exception
            A1.a r0 = new A1.a     // Catch:{ IOException -> 0x0064 }
            r0.<init>(r9)     // Catch:{ IOException -> 0x0064 }
            throw r0     // Catch:{ IOException -> 0x0064 }
        L_0x0064:
            r9 = move-exception
            goto L_0x006d
        L_0x0066:
            r9 = move-exception
            throw r9     // Catch:{ all -> 0x0068 }
        L_0x0068:
            r0 = move-exception
            w.C1807a.d(r2, r9)     // Catch:{ IOException -> 0x0064 }
            throw r0     // Catch:{ IOException -> 0x0064 }
        L_0x006d:
            A1.a r0 = new A1.a
            r0.<init>(r9)
            throw r0
        L_0x0073:
            r9 = move-exception
            A1.a r0 = new A1.a
            r0.<init>(r9)
            throw r0
        L_0x007a:
            y7.c r9 = (y7.C1891c) r9
            java.lang.String r0 = "input"
            kotlin.jvm.internal.k.g(r9, r0)
            android.graphics.BitmapFactory$Options r0 = new android.graphics.BitmapFactory$Options
            r0.<init>()
            r1 = 1
            r0.inJustDecodeBounds = r1
            byte[] r2 = r9.f24546a
            int r3 = r2.length
            r4 = 0
            android.graphics.BitmapFactory.decodeByteArray(r2, r4, r3, r0)
            s7.i r3 = new s7.i
            int r5 = r0.outWidth
            int r0 = r0.outHeight
            r3.<init>(r5, r0)
            java.lang.Object r6 = r8.f17214b
            V7.l r6 = (V7.l) r6
            java.lang.Object r3 = r6.invoke(r3)
            s7.i r3 = (s7.C1731i) r3
            float r5 = (float) r5
            int r6 = r3.f23250a
            float r6 = (float) r6
            float r5 = r5 / r6
            float r0 = (float) r0
            int r6 = r3.f23251b
            float r7 = (float) r6
            float r0 = r0 / r7
            float r0 = java.lang.Math.min(r5, r0)
            android.graphics.BitmapFactory$Options r5 = new android.graphics.BitmapFactory$Options
            r5.<init>()
            int r0 = (int) r0
            r5.inSampleSize = r0
            int r0 = r2.length
            android.graphics.Bitmap r0 = android.graphics.BitmapFactory.decodeByteArray(r2, r4, r0)
            if (r0 == 0) goto L_0x00e0
            int r2 = r0.getWidth()
            int r3 = r3.f23250a
            if (r2 != r3) goto L_0x00cf
            int r2 = r0.getHeight()
            if (r2 != r6) goto L_0x00cf
            goto L_0x00d3
        L_0x00cf:
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createScaledBitmap(r0, r3, r6, r1)
        L_0x00d3:
            y7.a r1 = new y7.a
            java.lang.String r2 = "bitmap"
            kotlin.jvm.internal.k.b(r0, r2)
            int r9 = r9.f24547b
            r1.<init>(r0, r9)
            return r1
        L_0x00e0:
            m7.a r9 = new m7.a
            java.lang.String r0 = "Unable to decode bitmap"
            r9.<init>(r0)
            throw r9
        L_0x00e8:
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            H7.r r9 = H7.r.f2055a
            java.lang.Object r0 = r8.f17214b
            f8.h r0 = (f8.C0952h) r0
            r0.h(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: h8.u.invoke(java.lang.Object):java.lang.Object");
    }

    public u(File file) {
        this.f17213a = 2;
        k.g(file, "file");
        this.f17214b = file;
    }
}
