package Q1;

import A1.c;
import F3.e;
import H1.g;
import H1.j;
import J1.z;
import K1.a;
import L8.h;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class H implements j {

    /* renamed from: d  reason: collision with root package name */
    public static final g f4682d = new g("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new h((byte) 0, 12));

    /* renamed from: e  reason: collision with root package name */
    public static final g f4683e = new g("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new k());

    /* renamed from: f  reason: collision with root package name */
    public static final e f4684f = new e(11);

    /* renamed from: g  reason: collision with root package name */
    public static final List f4685g = Collections.unmodifiableList(Arrays.asList(new String[]{"TP1A", "TD1A.220804.031"}));

    /* renamed from: a  reason: collision with root package name */
    public final G f4686a;

    /* renamed from: b  reason: collision with root package name */
    public final a f4687b;

    /* renamed from: c  reason: collision with root package name */
    public final e f4688c = f4684f;

    public H(a aVar, G g5) {
        this.f4687b = aVar;
        this.f4686a = g5;
    }

    public final z a(Object obj, int i6, int i9, H1.h hVar) {
        int i10;
        long longValue = ((Long) hVar.c(f4682d)).longValue();
        if (longValue >= 0 || longValue == -1) {
            Integer num = (Integer) hVar.c(f4683e);
            if (num == null) {
                num = 2;
            }
            p pVar = (p) hVar.c(p.f4716g);
            if (pVar == null) {
                pVar = p.f4715f;
            }
            p pVar2 = pVar;
            this.f4688c.getClass();
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                this.f4686a.k(mediaMetadataRetriever, obj);
                Bitmap c9 = c(obj, mediaMetadataRetriever, longValue, num.intValue(), i6, i9, pVar2);
                if (i10 < 29) {
                    mediaMetadataRetriever.release();
                }
                return C0152d.b(this.f4687b, c9);
            } finally {
                if (Build.VERSION.SDK_INT >= 29) {
                    mediaMetadataRetriever.release();
                } else {
                    mediaMetadataRetriever.release();
                }
            }
        } else {
            throw new IllegalArgumentException(c.h(longValue, "Requested frame must be non-negative, or DEFAULT_FRAME, given: "));
        }
    }

    public final boolean b(Object obj, H1.h hVar) {
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        android.util.Log.isLoggable("VideoDecoder", 3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0064, code lost:
        if (r4 == null) goto L_0x006f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0067, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0068, code lost:
        r1 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0069, code lost:
        if (r4 != null) goto L_0x006b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x006b, code lost:
        r4.release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x006e, code lost:
        throw r1;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:22:0x0061 */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00cc  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x016c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x016d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap c(java.lang.Object r15, android.media.MediaMetadataRetriever r16, long r17, int r19, int r20, int r21, Q1.p r22) {
        /*
            r14 = this;
            r0 = r16
            r1 = r20
            r2 = r21
            r3 = r22
            java.lang.String r4 = android.os.Build.DEVICE
            r7 = 3
            java.lang.String r8 = "VideoDecoder"
            r9 = 0
            if (r4 == 0) goto L_0x0026
            java.lang.String r5 = ".+_cheets|cheets_.+"
            boolean r4 = r4.matches(r5)
            if (r4 == 0) goto L_0x0026
            r4 = 12
            java.lang.String r4 = r0.extractMetadata(r4)     // Catch:{ all -> 0x005f }
            java.lang.String r5 = "video/webm"
            boolean r4 = r5.equals(r4)     // Catch:{ all -> 0x005f }
            if (r4 != 0) goto L_0x0028
        L_0x0026:
            r10 = r14
            goto L_0x006f
        L_0x0028:
            android.media.MediaExtractor r4 = new android.media.MediaExtractor     // Catch:{ all -> 0x005f }
            r4.<init>()     // Catch:{ all -> 0x005f }
            r10 = r14
            Q1.G r5 = r10.f4686a     // Catch:{ all -> 0x0061 }
            r6 = r15
            r5.o(r4, r15)     // Catch:{ all -> 0x0061 }
            int r5 = r4.getTrackCount()     // Catch:{ all -> 0x0061 }
            r6 = 0
        L_0x0039:
            if (r6 >= r5) goto L_0x005b
            android.media.MediaFormat r11 = r4.getTrackFormat(r6)     // Catch:{ all -> 0x0061 }
            java.lang.String r12 = "mime"
            java.lang.String r11 = r11.getString(r12)     // Catch:{ all -> 0x0061 }
            java.lang.String r12 = "video/x-vnd.on2.vp8"
            boolean r11 = r12.equals(r11)     // Catch:{ all -> 0x0061 }
            if (r11 != 0) goto L_0x0050
            int r6 = r6 + 1
            goto L_0x0039
        L_0x0050:
            r4.release()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Cannot decode VP8 video on CrOS."
            r0.<init>(r1)
            throw r0
        L_0x005b:
            r4.release()
            goto L_0x006f
        L_0x005f:
            r10 = r14
            r4 = r9
        L_0x0061:
            android.util.Log.isLoggable(r8, r7)     // Catch:{ all -> 0x0067 }
            if (r4 == 0) goto L_0x006f
            goto L_0x005b
        L_0x0067:
            r0 = move-exception
            r1 = r0
            if (r4 == 0) goto L_0x006e
            r4.release()
        L_0x006e:
            throw r1
        L_0x006f:
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 27
            r11 = 24
            if (r4 < r5) goto L_0x00ca
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == r4) goto L_0x00ca
            if (r2 == r4) goto L_0x00ca
            Q1.p r4 = Q1.p.f4714e
            if (r3 == r4) goto L_0x00ca
            r4 = 18
            java.lang.String r4 = r0.extractMetadata(r4)     // Catch:{ all -> 0x00c7 }
            int r4 = java.lang.Integer.parseInt(r4)     // Catch:{ all -> 0x00c7 }
            r5 = 19
            java.lang.String r5 = r0.extractMetadata(r5)     // Catch:{ all -> 0x00c7 }
            int r5 = java.lang.Integer.parseInt(r5)     // Catch:{ all -> 0x00c7 }
            java.lang.String r6 = r0.extractMetadata(r11)     // Catch:{ all -> 0x00c7 }
            int r6 = java.lang.Integer.parseInt(r6)     // Catch:{ all -> 0x00c7 }
            r12 = 90
            if (r6 == r12) goto L_0x00a5
            r12 = 270(0x10e, float:3.78E-43)
            if (r6 != r12) goto L_0x00a8
        L_0x00a5:
            r13 = r5
            r5 = r4
            r4 = r13
        L_0x00a8:
            float r1 = r3.b(r4, r5, r1, r2)     // Catch:{ all -> 0x00c7 }
            float r2 = (float) r4     // Catch:{ all -> 0x00c7 }
            float r2 = r2 * r1
            int r6 = java.lang.Math.round(r2)     // Catch:{ all -> 0x00c7 }
            float r2 = (float) r5     // Catch:{ all -> 0x00c7 }
            float r1 = r1 * r2
            int r12 = java.lang.Math.round(r1)     // Catch:{ all -> 0x00c7 }
            r1 = r16
            r2 = r17
            r4 = r19
            r5 = r6
            r6 = r12
            android.graphics.Bitmap r9 = r1.getScaledFrameAtTime(r2, r4, r5, r6)     // Catch:{ all -> 0x00c7 }
            goto L_0x00ca
        L_0x00c7:
            android.util.Log.isLoggable(r8, r7)
        L_0x00ca:
            if (r9 != 0) goto L_0x00d0
            android.graphics.Bitmap r9 = r16.getFrameAtTime(r17, r19)
        L_0x00d0:
            java.lang.String r1 = android.os.Build.MODEL
            java.lang.String r2 = "Pixel"
            boolean r1 = r1.startsWith(r2)
            r2 = 33
            if (r1 == 0) goto L_0x00fb
            int r1 = android.os.Build.VERSION.SDK_INT
            if (r1 != r2) goto L_0x00fb
            java.util.List r1 = f4685g
            java.util.Iterator r1 = r1.iterator()
        L_0x00e6:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x016a
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = android.os.Build.ID
            boolean r2 = r3.startsWith(r2)
            if (r2 == 0) goto L_0x00e6
            goto L_0x0103
        L_0x00fb:
            int r1 = android.os.Build.VERSION.SDK_INT
            r3 = 30
            if (r1 < r3) goto L_0x016a
            if (r1 >= r2) goto L_0x016a
        L_0x0103:
            r1 = 36
            java.lang.String r1 = r0.extractMetadata(r1)     // Catch:{ NumberFormatException -> 0x0167 }
            r2 = 35
            java.lang.String r2 = r0.extractMetadata(r2)     // Catch:{ NumberFormatException -> 0x0167 }
            int r1 = java.lang.Integer.parseInt(r1)     // Catch:{ NumberFormatException -> 0x0167 }
            int r2 = java.lang.Integer.parseInt(r2)     // Catch:{ NumberFormatException -> 0x0167 }
            r3 = 7
            r4 = 6
            if (r1 == r3) goto L_0x011d
            if (r1 != r4) goto L_0x016a
        L_0x011d:
            if (r2 != r4) goto L_0x016a
            java.lang.String r0 = r0.extractMetadata(r11)     // Catch:{ NumberFormatException -> 0x0167 }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x0167 }
            int r0 = java.lang.Math.abs(r0)     // Catch:{ NumberFormatException -> 0x0167 }
            r1 = 180(0xb4, float:2.52E-43)
            if (r0 != r1) goto L_0x016a
            android.util.Log.isLoggable(r8, r7)
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            int r1 = r9.getWidth()
            float r1 = (float) r1
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            int r3 = r9.getHeight()
            float r3 = (float) r3
            float r3 = r3 / r2
            r2 = 1127481344(0x43340000, float:180.0)
            r0.postRotate(r2, r1, r3)
            int r1 = r9.getWidth()
            int r2 = r9.getHeight()
            r3 = 0
            r4 = 1
            r5 = 0
            r15 = r9
            r16 = r5
            r17 = r3
            r18 = r1
            r19 = r2
            r20 = r0
            r21 = r4
            android.graphics.Bitmap r9 = android.graphics.Bitmap.createBitmap(r15, r16, r17, r18, r19, r20, r21)
            goto L_0x016a
        L_0x0167:
            android.util.Log.isLoggable(r8, r7)
        L_0x016a:
            if (r9 == 0) goto L_0x016d
            return r9
        L_0x016d:
            A1.a r0 = new A1.a
            java.lang.String r1 = "MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Q1.H.c(java.lang.Object, android.media.MediaMetadataRetriever, long, int, int, int, Q1.p):android.graphics.Bitmap");
    }
}
