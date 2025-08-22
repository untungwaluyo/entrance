package Q1;

import H1.d;
import K1.f;
import K4.c;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.facebook.stetho.common.Utf8Charset;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

public final class o implements d {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f4709a = "Exif\u0000\u0000".getBytes(Charset.forName(Utf8Charset.NAME));

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f4710b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public static int e(n nVar, f fVar) {
        boolean z9;
        int i6;
        byte[] bArr;
        try {
            int m4 = nVar.m();
            if ((m4 & 65496) == 65496 || m4 == 19789 || m4 == 18761) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (!z9) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            while (true) {
                if (nVar.i() == 255) {
                    short i9 = nVar.i();
                    if (i9 != 218) {
                        if (i9 != 217) {
                            i6 = nVar.m() - 2;
                            if (i9 == 225) {
                                break;
                            }
                            long j = (long) i6;
                            if (nVar.c(j) != j) {
                                Log.isLoggable("DfltImageHeaderParser", 3);
                                break;
                            }
                        } else {
                            Log.isLoggable("DfltImageHeaderParser", 3);
                            break;
                        }
                    } else {
                        break;
                    }
                } else {
                    Log.isLoggable("DfltImageHeaderParser", 3);
                    break;
                }
            }
            i6 = -1;
            if (i6 == -1) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            bArr = (byte[]) fVar.d(i6, byte[].class);
            int g5 = g(nVar, bArr, i6);
            fVar.h(bArr);
            return g5;
        } catch (m unused) {
            return -1;
        } catch (Throwable th) {
            fVar.h(bArr);
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003b, code lost:
        return com.bumptech.glide.load.ImageHeaderParser$ImageType.PNG;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0039 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.bumptech.glide.load.ImageHeaderParser$ImageType f(Q1.n r8) {
        /*
            int r0 = r8.m()     // Catch:{ m -> 0x0102 }
            r1 = 65496(0xffd8, float:9.178E-41)
            if (r0 != r1) goto L_0x000c
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.JPEG     // Catch:{ m -> 0x0102 }
            return r8
        L_0x000c:
            int r0 = r0 << 8
            short r1 = r8.i()     // Catch:{ m -> 0x0102 }
            r0 = r0 | r1
            r1 = 4671814(0x474946, float:6.546606E-39)
            if (r0 != r1) goto L_0x001b
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.GIF     // Catch:{ m -> 0x0102 }
            return r8
        L_0x001b:
            int r0 = r0 << 8
            short r1 = r8.i()     // Catch:{ m -> 0x0102 }
            r0 = r0 | r1
            r1 = -1991225785(0xffffffff89504e47, float:-2.5073895E-33)
            if (r0 != r1) goto L_0x003c
            r0 = 21
            r8.c(r0)     // Catch:{ m -> 0x0102 }
            short r8 = r8.i()     // Catch:{ m -> 0x0039 }
            r0 = 3
            if (r8 < r0) goto L_0x0036
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.PNG_A     // Catch:{ m -> 0x0039 }
            goto L_0x0038
        L_0x0036:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.PNG     // Catch:{ m -> 0x0039 }
        L_0x0038:
            return r8
        L_0x0039:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.PNG     // Catch:{ m -> 0x0102 }
            return r8
        L_0x003c:
            r1 = 1380533830(0x52494646, float:2.16116855E11)
            r2 = 4
            if (r0 == r1) goto L_0x00a1
            int r1 = r8.m()     // Catch:{ m -> 0x0102 }
            int r1 = r1 << 16
            int r4 = r8.m()     // Catch:{ m -> 0x0102 }
            r1 = r1 | r4
            r4 = 1718909296(0x66747970, float:2.8862439E23)
            if (r1 == r4) goto L_0x0056
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.UNKNOWN     // Catch:{ m -> 0x0102 }
            goto L_0x00a0
        L_0x0056:
            int r1 = r8.m()     // Catch:{ m -> 0x0102 }
            int r1 = r1 << 16
            int r4 = r8.m()     // Catch:{ m -> 0x0102 }
            r1 = r1 | r4
            r4 = 1635150195(0x61766973, float:2.8409359E20)
            if (r1 != r4) goto L_0x0069
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.ANIMATED_AVIF     // Catch:{ m -> 0x0102 }
            goto L_0x00a0
        L_0x0069:
            r5 = 1
            r6 = 0
            r7 = 1635150182(0x61766966, float:2.8409336E20)
            if (r1 != r7) goto L_0x0072
            r1 = 1
            goto L_0x0073
        L_0x0072:
            r1 = 0
        L_0x0073:
            r8.c(r2)     // Catch:{ m -> 0x0102 }
            int r0 = r0 + -16
            int r2 = r0 % 4
            if (r2 != 0) goto L_0x0099
        L_0x007c:
            r2 = 5
            if (r6 >= r2) goto L_0x0099
            if (r0 <= 0) goto L_0x0099
            int r2 = r8.m()     // Catch:{ m -> 0x0102 }
            int r2 = r2 << 16
            int r3 = r8.m()     // Catch:{ m -> 0x0102 }
            r2 = r2 | r3
            if (r2 != r4) goto L_0x0091
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.ANIMATED_AVIF     // Catch:{ m -> 0x0102 }
            goto L_0x00a0
        L_0x0091:
            if (r2 != r7) goto L_0x0094
            r1 = 1
        L_0x0094:
            int r6 = r6 + 1
            int r0 = r0 + -4
            goto L_0x007c
        L_0x0099:
            if (r1 == 0) goto L_0x009e
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.AVIF     // Catch:{ m -> 0x0102 }
            goto L_0x00a0
        L_0x009e:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.UNKNOWN     // Catch:{ m -> 0x0102 }
        L_0x00a0:
            return r8
        L_0x00a1:
            r8.c(r2)     // Catch:{ m -> 0x0102 }
            int r0 = r8.m()     // Catch:{ m -> 0x0102 }
            int r0 = r0 << 16
            int r1 = r8.m()     // Catch:{ m -> 0x0102 }
            r0 = r0 | r1
            r1 = 1464156752(0x57454250, float:2.16888601E14)
            if (r0 == r1) goto L_0x00b7
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.UNKNOWN     // Catch:{ m -> 0x0102 }
            return r8
        L_0x00b7:
            int r0 = r8.m()     // Catch:{ m -> 0x0102 }
            int r0 = r0 << 16
            int r1 = r8.m()     // Catch:{ m -> 0x0102 }
            r0 = r0 | r1
            r1 = r0 & -256(0xffffffffffffff00, float:NaN)
            r4 = 1448097792(0x56503800, float:5.7234734E13)
            if (r1 == r4) goto L_0x00cc
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.UNKNOWN     // Catch:{ m -> 0x0102 }
            return r8
        L_0x00cc:
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 88
            if (r0 != r1) goto L_0x00ea
            r8.c(r2)     // Catch:{ m -> 0x0102 }
            short r8 = r8.i()     // Catch:{ m -> 0x0102 }
            r0 = r8 & 2
            if (r0 == 0) goto L_0x00e0
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.ANIMATED_WEBP     // Catch:{ m -> 0x0102 }
            return r8
        L_0x00e0:
            r8 = r8 & 16
            if (r8 == 0) goto L_0x00e7
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.WEBP_A     // Catch:{ m -> 0x0102 }
            return r8
        L_0x00e7:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.WEBP     // Catch:{ m -> 0x0102 }
            return r8
        L_0x00ea:
            r1 = 76
            if (r0 != r1) goto L_0x00ff
            r8.c(r2)     // Catch:{ m -> 0x0102 }
            short r8 = r8.i()     // Catch:{ m -> 0x0102 }
            r8 = r8 & 8
            if (r8 == 0) goto L_0x00fc
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.WEBP_A     // Catch:{ m -> 0x0102 }
            goto L_0x00fe
        L_0x00fc:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.WEBP     // Catch:{ m -> 0x0102 }
        L_0x00fe:
            return r8
        L_0x00ff:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.WEBP     // Catch:{ m -> 0x0102 }
            return r8
        L_0x0102:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.UNKNOWN
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Q1.o.f(Q1.n):com.bumptech.glide.load.ImageHeaderParser$ImageType");
    }

    public static int g(n nVar, byte[] bArr, int i6) {
        boolean z9;
        ByteOrder byteOrder;
        int i9;
        int i10;
        if (nVar.h(bArr, i6) != i6) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            return -1;
        }
        byte[] bArr2 = f4709a;
        if (bArr == null || i6 <= bArr2.length) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (z9) {
            int i11 = 0;
            while (true) {
                if (i11 >= bArr2.length) {
                    break;
                } else if (bArr[i11] != bArr2[i11]) {
                    z9 = false;
                    break;
                } else {
                    i11++;
                }
            }
        }
        if (z9) {
            l lVar = new l(bArr, i6);
            short c9 = lVar.c(6);
            if (c9 == 18761) {
                byteOrder = ByteOrder.LITTLE_ENDIAN;
            } else if (c9 != 19789) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                byteOrder = ByteOrder.BIG_ENDIAN;
            } else {
                byteOrder = ByteOrder.BIG_ENDIAN;
            }
            ByteBuffer byteBuffer = lVar.f4708a;
            byteBuffer.order(byteOrder);
            if (byteBuffer.remaining() - 10 >= 4) {
                i9 = byteBuffer.getInt(10);
            } else {
                i9 = -1;
            }
            short c10 = lVar.c(i9 + 6);
            for (int i12 = 0; i12 < c10; i12++) {
                int i13 = (i12 * 12) + i9 + 8;
                if (lVar.c(i13) == 274) {
                    short c11 = lVar.c(i13 + 2);
                    if (c11 < 1 || c11 > 12) {
                        Log.isLoggable("DfltImageHeaderParser", 3);
                    } else {
                        int i14 = i13 + 4;
                        if (byteBuffer.remaining() - i14 >= 4) {
                            i10 = byteBuffer.getInt(i14);
                        } else {
                            i10 = -1;
                        }
                        if (i10 < 0) {
                            Log.isLoggable("DfltImageHeaderParser", 3);
                        } else {
                            Log.isLoggable("DfltImageHeaderParser", 3);
                            int i15 = i10 + f4710b[c11];
                            if (i15 > 4) {
                                Log.isLoggable("DfltImageHeaderParser", 3);
                            } else {
                                int i16 = i13 + 8;
                                if (i16 < 0 || i16 > byteBuffer.remaining()) {
                                    Log.isLoggable("DfltImageHeaderParser", 3);
                                } else if (i15 >= 0 && i15 + i16 <= byteBuffer.remaining()) {
                                    return lVar.c(i16);
                                } else {
                                    Log.isLoggable("DfltImageHeaderParser", 3);
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }
        Log.isLoggable("DfltImageHeaderParser", 3);
        return -1;
    }

    public final ImageHeaderParser$ImageType a(ByteBuffer byteBuffer) {
        d2.f.c(byteBuffer, "Argument must not be null");
        return f(new k(byteBuffer));
    }

    public final int b(ByteBuffer byteBuffer, f fVar) {
        k kVar = new k(byteBuffer);
        d2.f.c(fVar, "Argument must not be null");
        return e(kVar, fVar);
    }

    public final ImageHeaderParser$ImageType c(InputStream inputStream) {
        return f(new c((Object) inputStream, 13));
    }

    public final int d(InputStream inputStream, f fVar) {
        c cVar = new c((Object) inputStream, 13);
        d2.f.c(fVar, "Argument must not be null");
        return e(cVar, fVar);
    }
}
