package Q1;

import C.c;
import H1.a;
import H1.g;
import H1.h;
import H1.i;
import K1.f;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.DisplayMetrics;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import d2.m;
import d4.C0846b;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;

public final class r {

    /* renamed from: f  reason: collision with root package name */
    public static final g f4719f = g.a(a.f1871c, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat");

    /* renamed from: g  reason: collision with root package name */
    public static final g f4720g = new g("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", (Object) null, g.f1875e);

    /* renamed from: h  reason: collision with root package name */
    public static final g f4721h;

    /* renamed from: i  reason: collision with root package name */
    public static final g f4722i;
    public static final Set j = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"image/vnd.wap.wbmp", "image/x-ico"})));

    /* renamed from: k  reason: collision with root package name */
    public static final C0846b f4723k = new C0846b(10);

    /* renamed from: l  reason: collision with root package name */
    public static final ArrayDeque f4724l = new ArrayDeque(0);

    /* renamed from: a  reason: collision with root package name */
    public final K1.a f4725a;

    /* renamed from: b  reason: collision with root package name */
    public final DisplayMetrics f4726b;

    /* renamed from: c  reason: collision with root package name */
    public final f f4727c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f4728d;

    /* renamed from: e  reason: collision with root package name */
    public final x f4729e = x.a();

    static {
        p pVar = p.f4711b;
        Boolean bool = Boolean.FALSE;
        f4721h = g.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize");
        f4722i = g.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode");
        Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser$ImageType.JPEG, ImageHeaderParser$ImageType.PNG_A, ImageHeaderParser$ImageType.PNG));
        char[] cArr = m.f15672a;
    }

    public r(ArrayList arrayList, DisplayMetrics displayMetrics, K1.a aVar, f fVar) {
        this.f4728d = arrayList;
        d2.f.c(displayMetrics, "Argument must not be null");
        this.f4726b = displayMetrics;
        d2.f.c(aVar, "Argument must not be null");
        this.f4725a = aVar;
        d2.f.c(fVar, "Argument must not be null");
        this.f4727c = fVar;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:27|28) */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        throw r0;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0054 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Bitmap c(C.c r4, android.graphics.BitmapFactory.Options r5, Q1.q r6, K1.a r7) {
        /*
            boolean r0 = r5.inJustDecodeBounds
            if (r0 != 0) goto L_0x0020
            r6.n()
            int r0 = r4.f462a
            switch(r0) {
                case 11: goto L_0x0020;
                case 12: goto L_0x000d;
                default: goto L_0x000c;
            }
        L_0x000c:
            goto L_0x0020
        L_0x000d:
            java.lang.Object r0 = r4.f464c
            com.bumptech.glide.load.data.h r0 = (com.bumptech.glide.load.data.h) r0
            java.lang.Object r0 = r0.f9285b
            Q1.y r0 = (Q1.y) r0
            monitor-enter(r0)
            byte[] r1 = r0.f4742a     // Catch:{ all -> 0x001d }
            int r1 = r1.length     // Catch:{ all -> 0x001d }
            r0.f4744c = r1     // Catch:{ all -> 0x001d }
            monitor-exit(r0)
            goto L_0x0020
        L_0x001d:
            r4 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
            throw r4
        L_0x0020:
            int r0 = r5.outWidth
            int r1 = r5.outHeight
            java.lang.String r2 = r5.outMimeType
            java.util.concurrent.locks.Lock r3 = Q1.B.f4677d
            r3.lock()
            android.graphics.Bitmap r4 = r4.m(r5)     // Catch:{ IllegalArgumentException -> 0x0035 }
            r3.unlock()
            return r4
        L_0x0033:
            r4 = move-exception
            goto L_0x0056
        L_0x0035:
            r3 = move-exception
            java.io.IOException r0 = e(r3, r0, r1, r2, r5)     // Catch:{ all -> 0x0033 }
            java.lang.String r1 = "Downsampler"
            r2 = 3
            android.util.Log.isLoggable(r1, r2)     // Catch:{ all -> 0x0033 }
            android.graphics.Bitmap r1 = r5.inBitmap     // Catch:{ all -> 0x0033 }
            if (r1 == 0) goto L_0x0055
            r7.h(r1)     // Catch:{ IOException -> 0x0054 }
            r1 = 0
            r5.inBitmap = r1     // Catch:{ IOException -> 0x0054 }
            android.graphics.Bitmap r4 = c(r4, r5, r6, r7)     // Catch:{ IOException -> 0x0054 }
            java.util.concurrent.locks.Lock r5 = Q1.B.f4677d
            r5.unlock()
            return r4
        L_0x0054:
            throw r0     // Catch:{ all -> 0x0033 }
        L_0x0055:
            throw r0     // Catch:{ all -> 0x0033 }
        L_0x0056:
            java.util.concurrent.locks.Lock r5 = Q1.B.f4677d
            r5.unlock()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Q1.r.c(C.c, android.graphics.BitmapFactory$Options, Q1.q, K1.a):android.graphics.Bitmap");
    }

    public static String d(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    public static IOException e(IllegalArgumentException illegalArgumentException, int i6, int i9, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i6 + ", outHeight: " + i9 + ", outMimeType: " + str + ", inBitmap: " + d(options.inBitmap), illegalArgumentException);
    }

    public static void f(BitmapFactory.Options options) {
        g(options);
        ArrayDeque arrayDeque = f4724l;
        synchronized (arrayDeque) {
            arrayDeque.offer(options);
        }
    }

    public static void g(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public final C0152d a(c cVar, int i6, int i9, h hVar, q qVar) {
        BitmapFactory.Options options;
        BitmapFactory.Options options2;
        boolean z9;
        h hVar2 = hVar;
        byte[] bArr = (byte[]) this.f4727c.d(65536, byte[].class);
        synchronized (r.class) {
            ArrayDeque arrayDeque = f4724l;
            synchronized (arrayDeque) {
                options = (BitmapFactory.Options) arrayDeque.poll();
            }
            if (options == null) {
                options = new BitmapFactory.Options();
                g(options);
            }
            options2 = options;
        }
        options2.inTempStorage = bArr;
        a aVar = (a) hVar2.c(f4719f);
        i iVar = (i) hVar2.c(f4720g);
        p pVar = (p) hVar2.c(p.f4716g);
        boolean booleanValue = ((Boolean) hVar2.c(f4721h)).booleanValue();
        g gVar = f4722i;
        if (hVar2.c(gVar) == null || !((Boolean) hVar2.c(gVar)).booleanValue()) {
            z9 = false;
        } else {
            z9 = true;
        }
        try {
            return C0152d.b(this.f4725a, b(cVar, options2, pVar, aVar, iVar, z9, i6, i9, booleanValue, qVar));
        } finally {
            f(options2);
            this.f4727c.h(bArr);
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x024a  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x024c  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0276  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x0286 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x0316  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x0320  */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x0325  */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x035a A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x036f  */
    /* JADX WARNING: Removed duplicated region for block: B:179:0x0376  */
    /* JADX WARNING: Removed duplicated region for block: B:185:0x03a5  */
    /* JADX WARNING: Removed duplicated region for block: B:188:0x03b3  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x03b6  */
    /* JADX WARNING: Removed duplicated region for block: B:194:0x03c2  */
    /* JADX WARNING: Removed duplicated region for block: B:211:0x0409  */
    /* JADX WARNING: Removed duplicated region for block: B:213:0x041d  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:233:0x04b9 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x01b7  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x01d7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap b(C.c r28, android.graphics.BitmapFactory.Options r29, Q1.p r30, H1.a r31, H1.i r32, boolean r33, int r34, int r35, boolean r36, Q1.q r37) {
        /*
            r27 = this;
            r1 = r27
            r0 = r28
            r2 = r29
            r3 = r30
            r4 = r32
            r5 = r37
            r7 = -1
            r8 = 0
            r9 = 1
            int r10 = d2.h.f15662a
            android.os.SystemClock.elapsedRealtimeNanos()
            r2.inJustDecodeBounds = r9
            K1.a r10 = r1.f4725a
            c(r0, r2, r5, r10)
            r2.inJustDecodeBounds = r8
            int r11 = r2.outWidth
            int r12 = r2.outHeight
            int[] r11 = new int[]{r11, r12}
            r12 = r11[r8]
            r11 = r11[r9]
            if (r12 == r7) goto L_0x0031
            if (r11 != r7) goto L_0x002e
            goto L_0x0031
        L_0x002e:
            r13 = r33
            goto L_0x0032
        L_0x0031:
            r13 = 0
        L_0x0032:
            int r14 = r0.f462a
            switch(r14) {
                case 11: goto L_0x00a9;
                case 12: goto L_0x0091;
                default: goto L_0x0037;
            }
        L_0x0037:
            java.lang.Object r14 = r0.f465d
            com.bumptech.glide.load.data.h r14 = (com.bumptech.glide.load.data.h) r14
            java.lang.Object r15 = r0.f464c
            K1.f r15 = (K1.f) r15
            java.lang.Object r6 = r0.f463b
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            int r8 = r6.size()
            r9 = 0
        L_0x0048:
            if (r9 >= r8) goto L_0x008f
            java.lang.Object r17 = r6.get(r9)
            r7 = r17
            H1.d r7 = (H1.d) r7
            r33 = r6
            Q1.y r6 = new Q1.y     // Catch:{ all -> 0x0084 }
            r17 = r8
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch:{ all -> 0x0084 }
            android.os.ParcelFileDescriptor r18 = r14.e()     // Catch:{ all -> 0x0084 }
            java.io.FileDescriptor r4 = r18.getFileDescriptor()     // Catch:{ all -> 0x0084 }
            r8.<init>(r4)     // Catch:{ all -> 0x0084 }
            r6.<init>(r8, r15)     // Catch:{ all -> 0x0084 }
            int r4 = r7.d(r6, r15)     // Catch:{ all -> 0x0082 }
            r6.b()
            r14.e()
            r6 = -1
            if (r4 == r6) goto L_0x0078
            r7 = r4
            goto L_0x00e8
        L_0x0078:
            r4 = 1
            int r9 = r9 + r4
            r4 = r32
            r6 = r33
            r8 = r17
            r7 = -1
            goto L_0x0048
        L_0x0082:
            r0 = move-exception
            goto L_0x0086
        L_0x0084:
            r0 = move-exception
            r6 = 0
        L_0x0086:
            if (r6 == 0) goto L_0x008b
            r6.b()
        L_0x008b:
            r14.e()
            throw r0
        L_0x008f:
            r7 = -1
            goto L_0x00e8
        L_0x0091:
            java.lang.Object r4 = r0.f464c
            com.bumptech.glide.load.data.h r4 = (com.bumptech.glide.load.data.h) r4
            java.lang.Object r4 = r4.f9285b
            Q1.y r4 = (Q1.y) r4
            r4.reset()
            java.lang.Object r6 = r0.f463b
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            java.lang.Object r7 = r0.f465d
            K1.f r7 = (K1.f) r7
            int r7 = V3.b.t(r6, r4, r7)
            goto L_0x00e8
        L_0x00a9:
            java.lang.Object r4 = r0.f464c
            java.nio.ByteBuffer r4 = (java.nio.ByteBuffer) r4
            java.nio.ByteBuffer r4 = d2.b.c(r4)
            java.lang.Object r6 = r0.f465d
            K1.f r6 = (K1.f) r6
            if (r4 != 0) goto L_0x00b8
            goto L_0x008f
        L_0x00b8:
            java.lang.Object r7 = r0.f463b
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            int r8 = r7.size()
            r9 = 0
        L_0x00c1:
            if (r9 >= r8) goto L_0x00e6
            java.lang.Object r14 = r7.get(r9)
            H1.d r14 = (H1.d) r14
            int r14 = r14.b(r4, r6)     // Catch:{ all -> 0x00dc }
            r15 = 0
            java.nio.Buffer r16 = r4.position(r15)
            java.nio.ByteBuffer r16 = (java.nio.ByteBuffer) r16
            r15 = -1
            if (r14 == r15) goto L_0x00d9
            r7 = r14
            goto L_0x00e8
        L_0x00d9:
            r14 = 1
            int r9 = r9 + r14
            goto L_0x00c1
        L_0x00dc:
            r0 = move-exception
            r2 = r0
            r3 = 0
            java.nio.Buffer r0 = r4.position(r3)
            java.nio.ByteBuffer r0 = (java.nio.ByteBuffer) r0
            throw r2
        L_0x00e6:
            r15 = -1
            goto L_0x008f
        L_0x00e8:
            r4 = 90
            r6 = 270(0x10e, float:3.78E-43)
            switch(r7) {
                case 3: goto L_0x00f7;
                case 4: goto L_0x00f7;
                case 5: goto L_0x00f4;
                case 6: goto L_0x00f4;
                case 7: goto L_0x00f1;
                case 8: goto L_0x00f1;
                default: goto L_0x00ef;
            }
        L_0x00ef:
            r8 = 0
            goto L_0x00f9
        L_0x00f1:
            r8 = 270(0x10e, float:3.78E-43)
            goto L_0x00f9
        L_0x00f4:
            r8 = 90
            goto L_0x00f9
        L_0x00f7:
            r8 = 180(0xb4, float:2.52E-43)
        L_0x00f9:
            switch(r7) {
                case 2: goto L_0x00fe;
                case 3: goto L_0x00fe;
                case 4: goto L_0x00fe;
                case 5: goto L_0x00fe;
                case 6: goto L_0x00fe;
                case 7: goto L_0x00fe;
                case 8: goto L_0x00fe;
                default: goto L_0x00fc;
            }
        L_0x00fc:
            r9 = 0
            goto L_0x00ff
        L_0x00fe:
            r9 = 1
        L_0x00ff:
            r14 = -2147483648(0xffffffff80000000, float:-0.0)
            r15 = r34
            if (r15 != r14) goto L_0x0112
            if (r8 == r4) goto L_0x010e
            if (r8 != r6) goto L_0x010a
            goto L_0x010e
        L_0x010a:
            r6 = r35
            r15 = r12
            goto L_0x0114
        L_0x010e:
            r6 = r35
            r15 = r11
            goto L_0x0114
        L_0x0112:
            r6 = r35
        L_0x0114:
            if (r6 != r14) goto L_0x0120
            if (r8 == r4) goto L_0x011f
            r6 = 270(0x10e, float:3.78E-43)
            if (r8 != r6) goto L_0x011d
            goto L_0x011f
        L_0x011d:
            r6 = r11
            goto L_0x0120
        L_0x011f:
            r6 = r12
        L_0x0120:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r14 = r28.r()
            java.lang.String r4 = "Downsampler"
            if (r12 <= 0) goto L_0x02f1
            if (r11 > 0) goto L_0x013a
            r3 = r4
            r17 = r7
            r33 = r9
            r4 = r12
            r19 = r13
            r1 = 3
            r26 = r11
            r11 = r6
            r6 = r26
            goto L_0x02ff
        L_0x013a:
            r17 = r7
            r7 = 90
            if (r8 == r7) goto L_0x014a
            r7 = 270(0x10e, float:3.78E-43)
            if (r8 != r7) goto L_0x0145
            goto L_0x014a
        L_0x0145:
            r33 = r9
            r8 = r11
            r7 = r12
            goto L_0x014e
        L_0x014a:
            r33 = r9
            r7 = r11
            r8 = r12
        L_0x014e:
            float r9 = r3.b(r7, r8, r15, r6)
            r19 = 0
            int r20 = (r9 > r19 ? 1 : (r9 == r19 ? 0 : -1))
            if (r20 <= 0) goto L_0x02a9
            r19 = r13
            int r13 = r3.a(r7, r8, r15, r6)
            if (r13 == 0) goto L_0x02a1
            float r1 = (float) r7
            r20 = r11
            float r11 = r9 * r1
            r21 = r12
            double r11 = (double) r11
            r22 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r11 = r11 + r22
            int r11 = (int) r11
            float r12 = (float) r8
            r24 = r4
            float r4 = r9 * r12
            double r3 = (double) r4
            double r3 = r3 + r22
            int r3 = (int) r3
            int r4 = r7 / r11
            int r3 = r8 / r3
            r11 = 1
            if (r13 != r11) goto L_0x0182
            int r3 = java.lang.Math.max(r4, r3)
            goto L_0x0186
        L_0x0182:
            int r3 = java.lang.Math.min(r4, r3)
        L_0x0186:
            int r4 = android.os.Build.VERSION.SDK_INT
            r11 = 23
            if (r4 > r11) goto L_0x019a
            java.util.Set r11 = j
            r25 = r6
            java.lang.String r6 = r2.outMimeType
            boolean r6 = r11.contains(r6)
            if (r6 == 0) goto L_0x019c
            r3 = 1
            goto L_0x01b1
        L_0x019a:
            r25 = r6
        L_0x019c:
            int r3 = java.lang.Integer.highestOneBit(r3)
            r6 = 1
            int r3 = java.lang.Math.max(r6, r3)
            if (r13 != r6) goto L_0x01b1
            float r11 = (float) r3
            r13 = 1065353216(0x3f800000, float:1.0)
            float r9 = r13 / r9
            int r9 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r9 >= 0) goto L_0x01b1
            int r3 = r3 << r6
        L_0x01b1:
            r2.inSampleSize = r3
            com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = com.bumptech.glide.load.ImageHeaderParser$ImageType.JPEG
            if (r14 != r6) goto L_0x01d7
            r4 = 8
            int r6 = java.lang.Math.min(r3, r4)
            float r6 = (float) r6
            float r1 = r1 / r6
            double r7 = (double) r1
            double r7 = java.lang.Math.ceil(r7)
            int r1 = (int) r7
            float r12 = r12 / r6
            double r6 = (double) r12
            double r6 = java.lang.Math.ceil(r6)
            int r6 = (int) r6
            int r3 = r3 / r4
            if (r3 <= 0) goto L_0x01d1
            int r1 = r1 / r3
            int r6 = r6 / r3
        L_0x01d1:
            r3 = r30
            r11 = r25
            goto L_0x023f
        L_0x01d7:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = com.bumptech.glide.load.ImageHeaderParser$ImageType.PNG
            if (r14 == r6) goto L_0x0230
            com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = com.bumptech.glide.load.ImageHeaderParser$ImageType.PNG_A
            if (r14 != r6) goto L_0x01e0
            goto L_0x0230
        L_0x01e0:
            boolean r6 = r14.isWebp()
            if (r6 == 0) goto L_0x0206
            r6 = 24
            if (r4 < r6) goto L_0x01f6
            float r3 = (float) r3
            float r1 = r1 / r3
            int r1 = java.lang.Math.round(r1)
            float r12 = r12 / r3
            int r6 = java.lang.Math.round(r12)
            goto L_0x01d1
        L_0x01f6:
            float r3 = (float) r3
            float r1 = r1 / r3
            double r6 = (double) r1
            double r6 = java.lang.Math.floor(r6)
            int r1 = (int) r6
            float r12 = r12 / r3
            double r3 = (double) r12
            double r3 = java.lang.Math.floor(r3)
        L_0x0204:
            int r6 = (int) r3
            goto L_0x01d1
        L_0x0206:
            int r1 = r7 % r3
            if (r1 != 0) goto L_0x020e
            int r1 = r8 % r3
            if (r1 == 0) goto L_0x0210
        L_0x020e:
            r1 = 1
            goto L_0x0215
        L_0x0210:
            int r1 = r7 / r3
            int r6 = r8 / r3
            goto L_0x01d1
        L_0x0215:
            r2.inJustDecodeBounds = r1
            c(r0, r2, r5, r10)
            r3 = 0
            r2.inJustDecodeBounds = r3
            int r4 = r2.outWidth
            int r6 = r2.outHeight
            int[] r4 = new int[]{r4, r6}
            r6 = r4[r3]
            r3 = r4[r1]
            r1 = r6
            r11 = r25
            r6 = r3
            r3 = r30
            goto L_0x023f
        L_0x0230:
            float r3 = (float) r3
            float r1 = r1 / r3
            double r6 = (double) r1
            double r6 = java.lang.Math.floor(r6)
            int r1 = (int) r6
            float r12 = r12 / r3
            double r3 = (double) r12
            double r3 = java.lang.Math.floor(r3)
            goto L_0x0204
        L_0x023f:
            float r1 = r3.b(r1, r6, r15, r11)
            double r3 = (double) r1
            r6 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r1 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r1 > 0) goto L_0x024c
            r8 = r3
            goto L_0x024e
        L_0x024c:
            double r8 = r6 / r3
        L_0x024e:
            r12 = 4746794007244308480(0x41dfffffffc00000, double:2.147483647E9)
            double r8 = r8 * r12
            long r8 = java.lang.Math.round(r8)
            int r9 = (int) r8
            double r12 = (double) r9
            double r12 = r12 * r3
            double r12 = r12 + r22
            int r8 = (int) r12
            float r12 = (float) r8
            float r9 = (float) r9
            float r12 = r12 / r9
            double r12 = (double) r12
            double r12 = r3 / r12
            double r8 = (double) r8
            double r12 = r12 * r8
            double r12 = r12 + r22
            int r8 = (int) r12
            r2.inTargetDensity = r8
            if (r1 > 0) goto L_0x0276
        L_0x0270:
            r6 = 4746794007244308480(0x41dfffffffc00000, double:2.147483647E9)
            goto L_0x0279
        L_0x0276:
            double r3 = r6 / r3
            goto L_0x0270
        L_0x0279:
            double r3 = r3 * r6
            long r3 = java.lang.Math.round(r3)
            int r1 = (int) r3
            r2.inDensity = r1
            int r3 = r2.inTargetDensity
            if (r3 <= 0) goto L_0x0291
            if (r1 <= 0) goto L_0x0291
            if (r3 == r1) goto L_0x0291
            r1 = 1
            r2.inScaled = r1
        L_0x028d:
            r3 = r24
            r1 = 2
            goto L_0x0297
        L_0x0291:
            r1 = 0
            r2.inTargetDensity = r1
            r2.inDensity = r1
            goto L_0x028d
        L_0x0297:
            android.util.Log.isLoggable(r3, r1)
            r1 = r27
            r6 = r20
            r4 = r21
            goto L_0x030a
        L_0x02a1:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Cannot round with null rounding"
            r0.<init>(r1)
            throw r0
        L_0x02a9:
            r20 = r11
            r21 = r12
            r11 = r6
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Cannot scale with factor: "
            r1.<init>(r2)
            r1.append(r9)
            java.lang.String r2 = " from: "
            r1.append(r2)
            r1.append(r3)
            java.lang.String r2 = ", source: ["
            r1.append(r2)
            r4 = r21
            r1.append(r4)
            java.lang.String r2 = "x"
            r1.append(r2)
            r6 = r20
            r1.append(r6)
            java.lang.String r3 = "], target: ["
            r1.append(r3)
            r1.append(r15)
            r1.append(r2)
            r1.append(r11)
            java.lang.String r2 = "]"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x02f1:
            r3 = r4
            r17 = r7
            r33 = r9
            r4 = r12
            r19 = r13
            r26 = r11
            r11 = r6
            r6 = r26
            r1 = 3
        L_0x02ff:
            boolean r7 = android.util.Log.isLoggable(r3, r1)
            if (r7 == 0) goto L_0x0308
            java.util.Objects.toString(r14)
        L_0x0308:
            r1 = r27
        L_0x030a:
            Q1.x r7 = r1.f4729e
            r9 = r33
            r8 = r19
            boolean r7 = r7.c(r15, r11, r8, r9)
            if (r7 == 0) goto L_0x0320
            android.graphics.Bitmap$Config r8 = android.graphics.Bitmap.Config.HARDWARE
            r2.inPreferredConfig = r8
            r8 = 0
            r2.inMutable = r8
            goto L_0x0321
        L_0x0320:
            r8 = 0
        L_0x0321:
            if (r7 == 0) goto L_0x0325
        L_0x0323:
            r7 = 1
            goto L_0x0356
        L_0x0325:
            H1.a r7 = H1.a.f1869a
            r9 = r31
            if (r9 == r7) goto L_0x0351
            com.bumptech.glide.load.ImageHeaderParser$ImageType r7 = r28.r()     // Catch:{ IOException -> 0x0334 }
            boolean r7 = r7.hasAlpha()     // Catch:{ IOException -> 0x0334 }
            goto L_0x0340
        L_0x0334:
            r7 = 3
            boolean r7 = android.util.Log.isLoggable(r3, r7)
            if (r7 == 0) goto L_0x033f
            java.util.Objects.toString(r31)
        L_0x033f:
            r7 = 0
        L_0x0340:
            if (r7 == 0) goto L_0x0345
            android.graphics.Bitmap$Config r7 = android.graphics.Bitmap.Config.ARGB_8888
            goto L_0x0347
        L_0x0345:
            android.graphics.Bitmap$Config r7 = android.graphics.Bitmap.Config.RGB_565
        L_0x0347:
            r2.inPreferredConfig = r7
            android.graphics.Bitmap$Config r9 = android.graphics.Bitmap.Config.RGB_565
            if (r7 != r9) goto L_0x0323
            r7 = 1
            r2.inDither = r7
            goto L_0x0356
        L_0x0351:
            r7 = 1
            android.graphics.Bitmap$Config r9 = android.graphics.Bitmap.Config.ARGB_8888
            r2.inPreferredConfig = r9
        L_0x0356:
            int r9 = android.os.Build.VERSION.SDK_INT
            if (r4 < 0) goto L_0x0360
            if (r6 < 0) goto L_0x0360
            if (r36 == 0) goto L_0x0360
            r6 = r11
            goto L_0x039d
        L_0x0360:
            int r11 = r2.inTargetDensity
            if (r11 <= 0) goto L_0x036c
            int r12 = r2.inDensity
            if (r12 <= 0) goto L_0x036c
            if (r11 == r12) goto L_0x036c
            r12 = 1
            goto L_0x036d
        L_0x036c:
            r12 = 0
        L_0x036d:
            if (r12 == 0) goto L_0x0376
            float r11 = (float) r11
            int r12 = r2.inDensity
            float r12 = (float) r12
            float r13 = r11 / r12
            goto L_0x0378
        L_0x0376:
            r13 = 1065353216(0x3f800000, float:1.0)
        L_0x0378:
            int r11 = r2.inSampleSize
            float r4 = (float) r4
            float r11 = (float) r11
            float r4 = r4 / r11
            double r14 = (double) r4
            double r14 = java.lang.Math.ceil(r14)
            int r4 = (int) r14
            float r6 = (float) r6
            float r6 = r6 / r11
            double r11 = (double) r6
            double r11 = java.lang.Math.ceil(r11)
            int r6 = (int) r11
            float r4 = (float) r4
            float r4 = r4 * r13
            int r15 = java.lang.Math.round(r4)
            float r4 = (float) r6
            float r4 = r4 * r13
            int r6 = java.lang.Math.round(r4)
            r4 = 2
            android.util.Log.isLoggable(r3, r4)
        L_0x039d:
            r4 = 26
            if (r15 <= 0) goto L_0x03be
            if (r6 <= 0) goto L_0x03be
            if (r9 < r4) goto L_0x03b3
            android.graphics.Bitmap$Config r11 = r2.inPreferredConfig
            android.graphics.Bitmap$Config r12 = android.graphics.Bitmap.Config.HARDWARE
            if (r11 != r12) goto L_0x03ae
            goto L_0x03be
        L_0x03ae:
            android.graphics.Bitmap$Config r11 = r29.outConfig
            goto L_0x03b4
        L_0x03b3:
            r11 = 0
        L_0x03b4:
            if (r11 != 0) goto L_0x03b8
            android.graphics.Bitmap$Config r11 = r2.inPreferredConfig
        L_0x03b8:
            android.graphics.Bitmap r6 = r10.f(r15, r6, r11)
            r2.inBitmap = r6
        L_0x03be:
            r6 = r32
            if (r6 == 0) goto L_0x03fb
            r11 = 28
            if (r9 < r11) goto L_0x03ee
            H1.i r4 = H1.i.f1881a
            if (r6 != r4) goto L_0x03db
            android.graphics.ColorSpace r4 = r29.outColorSpace
            if (r4 == 0) goto L_0x03db
            android.graphics.ColorSpace r4 = r29.outColorSpace
            boolean r4 = r4.isWideGamut()
            if (r4 == 0) goto L_0x03db
            r8 = 1
        L_0x03db:
            if (r8 == 0) goto L_0x03e2
            android.graphics.ColorSpace$Named r4 = android.graphics.ColorSpace.Named.DISPLAY_P3
            goto L_0x03e6
        L_0x03e2:
            android.graphics.ColorSpace$Named r4 = android.graphics.ColorSpace.Named.SRGB
        L_0x03e6:
            android.graphics.ColorSpace r4 = android.graphics.ColorSpace.get(r4)
            r2.inPreferredColorSpace = r4
            goto L_0x03fb
        L_0x03ee:
            if (r9 < r4) goto L_0x03fb
            android.graphics.ColorSpace$Named r4 = android.graphics.ColorSpace.Named.SRGB
            android.graphics.ColorSpace r4 = android.graphics.ColorSpace.get(r4)
            r2.inPreferredColorSpace = r4
        L_0x03fb:
            android.graphics.Bitmap r0 = c(r0, r2, r5, r10)
            r5.g(r10, r0)
            r4 = 2
            boolean r3 = android.util.Log.isLoggable(r3, r4)
            if (r3 == 0) goto L_0x041b
            d(r0)
            android.graphics.Bitmap r2 = r2.inBitmap
            d(r2)
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            r2.getName()
            android.os.SystemClock.elapsedRealtimeNanos()
        L_0x041b:
            if (r0 == 0) goto L_0x04b9
            android.util.DisplayMetrics r2 = r1.f4726b
            int r2 = r2.densityDpi
            r0.setDensity(r2)
            switch(r17) {
                case 2: goto L_0x042a;
                case 3: goto L_0x042a;
                case 4: goto L_0x042a;
                case 5: goto L_0x042a;
                case 6: goto L_0x042a;
                case 7: goto L_0x042a;
                case 8: goto L_0x042a;
                default: goto L_0x0427;
            }
        L_0x0427:
            r6 = r0
            goto L_0x04af
        L_0x042a:
            android.graphics.Matrix r2 = new android.graphics.Matrix
            r2.<init>()
            r3 = 1127481344(0x43340000, float:180.0)
            r4 = 1119092736(0x42b40000, float:90.0)
            r5 = -1028390912(0xffffffffc2b40000, float:-90.0)
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            switch(r17) {
                case 2: goto L_0x0462;
                case 3: goto L_0x045e;
                case 4: goto L_0x0455;
                case 5: goto L_0x044c;
                case 6: goto L_0x0448;
                case 7: goto L_0x043f;
                case 8: goto L_0x043b;
                default: goto L_0x043a;
            }
        L_0x043a:
            goto L_0x0467
        L_0x043b:
            r2.setRotate(r5)
            goto L_0x0467
        L_0x043f:
            r2.setRotate(r5)
            r5 = 1065353216(0x3f800000, float:1.0)
            r2.postScale(r6, r5)
            goto L_0x0467
        L_0x0448:
            r2.setRotate(r4)
            goto L_0x0467
        L_0x044c:
            r5 = 1065353216(0x3f800000, float:1.0)
            r2.setRotate(r4)
            r2.postScale(r6, r5)
            goto L_0x0467
        L_0x0455:
            r5 = 1065353216(0x3f800000, float:1.0)
            r2.setRotate(r3)
            r2.postScale(r6, r5)
            goto L_0x0467
        L_0x045e:
            r2.setRotate(r3)
            goto L_0x0467
        L_0x0462:
            r5 = 1065353216(0x3f800000, float:1.0)
            r2.setScale(r6, r5)
        L_0x0467:
            android.graphics.RectF r3 = new android.graphics.RectF
            int r4 = r0.getWidth()
            float r4 = (float) r4
            int r5 = r0.getHeight()
            float r5 = (float) r5
            r6 = 0
            r3.<init>(r6, r6, r4, r5)
            r2.mapRect(r3)
            float r4 = r3.width()
            int r4 = java.lang.Math.round(r4)
            float r5 = r3.height()
            int r5 = java.lang.Math.round(r5)
            android.graphics.Bitmap$Config r6 = r0.getConfig()
            if (r6 == 0) goto L_0x0495
            android.graphics.Bitmap$Config r6 = r0.getConfig()
            goto L_0x0497
        L_0x0495:
            android.graphics.Bitmap$Config r6 = android.graphics.Bitmap.Config.ARGB_8888
        L_0x0497:
            android.graphics.Bitmap r4 = r10.g(r4, r5, r6)
            float r5 = r3.left
            float r5 = -r5
            float r3 = r3.top
            float r3 = -r3
            r2.postTranslate(r5, r3)
            boolean r3 = r0.hasAlpha()
            r4.setHasAlpha(r3)
            Q1.B.a(r0, r4, r2)
            r6 = r4
        L_0x04af:
            boolean r2 = r0.equals(r6)
            if (r2 != 0) goto L_0x04ba
            r10.h(r0)
            goto L_0x04ba
        L_0x04b9:
            r6 = 0
        L_0x04ba:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Q1.r.b(C.c, android.graphics.BitmapFactory$Options, Q1.p, H1.a, H1.i, boolean, int, int, boolean, Q1.q):android.graphics.Bitmap");
    }
}
