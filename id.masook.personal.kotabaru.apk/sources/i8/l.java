package I8;

import I7.m;
import J8.b;
import android.support.v4.media.session.h;
import com.bumptech.glide.c;
import d8.C0857a;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.jvm.internal.k;

public class l implements Serializable, Comparable {

    /* renamed from: d  reason: collision with root package name */
    public static final l f2894d = new l(new byte[0]);

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f2895a;

    /* renamed from: b  reason: collision with root package name */
    public transient int f2896b;

    /* renamed from: c  reason: collision with root package name */
    public transient String f2897c;

    public l(byte[] bArr) {
        k.f(bArr, "data");
        this.f2895a = bArr;
    }

    public static int g(l lVar, l lVar2) {
        lVar.getClass();
        k.f(lVar2, "other");
        return lVar.f(lVar2.f2895a, 0);
    }

    public static int k(l lVar, l lVar2) {
        lVar.getClass();
        k.f(lVar2, "other");
        return lVar.j(lVar2.f2895a);
    }

    public static /* synthetic */ l p(l lVar, int i6, int i9, int i10) {
        if ((i10 & 1) != 0) {
            i6 = 0;
        }
        if ((i10 & 2) != 0) {
            i9 = -1234567890;
        }
        return lVar.o(i6, i9);
    }

    public String a() {
        byte[] bArr = C0101a.f2873a;
        byte[] bArr2 = this.f2895a;
        k.f(bArr2, "<this>");
        k.f(bArr, "map");
        byte[] bArr3 = new byte[(((bArr2.length + 2) / 3) * 4)];
        int length = bArr2.length - (bArr2.length % 3);
        int i6 = 0;
        int i9 = 0;
        while (i6 < length) {
            byte b9 = bArr2[i6];
            int i10 = i6 + 2;
            byte b10 = bArr2[i6 + 1];
            i6 += 3;
            byte b11 = bArr2[i10];
            bArr3[i9] = bArr[(b9 & 255) >> 2];
            bArr3[i9 + 1] = bArr[((b9 & 3) << 4) | ((b10 & 255) >> 4)];
            int i11 = i9 + 3;
            bArr3[i9 + 2] = bArr[((b10 & 15) << 2) | ((b11 & 255) >> 6)];
            i9 += 4;
            bArr3[i11] = bArr[b11 & 63];
        }
        int length2 = bArr2.length - length;
        if (length2 == 1) {
            byte b12 = bArr2[i6];
            bArr3[i9] = bArr[(b12 & 255) >> 2];
            bArr3[i9 + 1] = bArr[(b12 & 3) << 4];
            bArr3[i9 + 2] = 61;
            bArr3[i9 + 3] = 61;
        } else if (length2 == 2) {
            int i12 = i6 + 1;
            byte b13 = bArr2[i6];
            byte b14 = bArr2[i12];
            bArr3[i9] = bArr[(b13 & 255) >> 2];
            bArr3[i9 + 1] = bArr[((b13 & 3) << 4) | ((b14 & 255) >> 4)];
            bArr3[i9 + 2] = bArr[(b14 & 15) << 2];
            bArr3[i9 + 3] = 61;
        }
        return new String(bArr3, C0857a.f15772a);
    }

    /* JADX WARNING: Removed duplicated region for block: B:7:0x002a A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002c A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int compareTo(I8.l r10) {
        /*
            r9 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.k.f(r10, r0)
            int r0 = r9.d()
            int r1 = r10.d()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = 0
        L_0x0013:
            r5 = -1
            r6 = 1
            if (r4 >= r2) goto L_0x002e
            byte r7 = r9.i(r4)
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r8 = r10.i(r4)
            r8 = r8 & 255(0xff, float:3.57E-43)
            if (r7 != r8) goto L_0x0028
            int r4 = r4 + 1
            goto L_0x0013
        L_0x0028:
            if (r7 >= r8) goto L_0x002c
        L_0x002a:
            r3 = -1
            goto L_0x0034
        L_0x002c:
            r3 = 1
            goto L_0x0034
        L_0x002e:
            if (r0 != r1) goto L_0x0031
            goto L_0x0034
        L_0x0031:
            if (r0 >= r1) goto L_0x002c
            goto L_0x002a
        L_0x0034:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: I8.l.compareTo(I8.l):int");
    }

    public l c(String str) {
        MessageDigest instance = MessageDigest.getInstance(str);
        instance.update(this.f2895a, 0, d());
        byte[] digest = instance.digest();
        k.c(digest);
        return new l(digest);
    }

    public int d() {
        return this.f2895a.length;
    }

    public String e() {
        byte[] bArr = this.f2895a;
        char[] cArr = new char[(bArr.length * 2)];
        int i6 = 0;
        for (byte b9 : bArr) {
            int i9 = i6 + 1;
            char[] cArr2 = b.f3224a;
            cArr[i6] = cArr2[(b9 >> 4) & 15];
            i6 += 2;
            cArr[i9] = cArr2[b9 & 15];
        }
        return new String(cArr);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            int d9 = lVar.d();
            byte[] bArr = this.f2895a;
            if (d9 != bArr.length || !lVar.m(0, bArr, 0, bArr.length)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public int f(byte[] bArr, int i6) {
        k.f(bArr, "other");
        byte[] bArr2 = this.f2895a;
        int length = bArr2.length - bArr.length;
        int max = Math.max(i6, 0);
        if (max <= length) {
            while (!c.b(bArr2, max, bArr, 0, bArr.length)) {
                if (max != length) {
                    max++;
                }
            }
            return max;
        }
        return -1;
    }

    public byte[] h() {
        return this.f2895a;
    }

    public int hashCode() {
        int i6 = this.f2896b;
        if (i6 != 0) {
            return i6;
        }
        int hashCode = Arrays.hashCode(this.f2895a);
        this.f2896b = hashCode;
        return hashCode;
    }

    public byte i(int i6) {
        return this.f2895a[i6];
    }

    public int j(byte[] bArr) {
        k.f(bArr, "other");
        int d9 = d();
        byte[] bArr2 = this.f2895a;
        for (int min = Math.min(d9, bArr2.length - bArr.length); -1 < min; min--) {
            if (c.b(bArr2, min, bArr, 0, bArr.length)) {
                return min;
            }
        }
        return -1;
    }

    public boolean l(int i6, l lVar, int i9) {
        k.f(lVar, "other");
        return lVar.m(0, this.f2895a, i6, i9);
    }

    public boolean m(int i6, byte[] bArr, int i9, int i10) {
        k.f(bArr, "other");
        if (i6 >= 0) {
            byte[] bArr2 = this.f2895a;
            if (i6 > bArr2.length - i10 || i9 < 0 || i9 > bArr.length - i10 || !c.b(bArr2, i6, bArr, i9, i10)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public String n(Charset charset) {
        k.f(charset, "charset");
        return new String(this.f2895a, charset);
    }

    public l o(int i6, int i9) {
        if (i9 == -1234567890) {
            i9 = d();
        }
        if (i6 >= 0) {
            byte[] bArr = this.f2895a;
            if (i9 > bArr.length) {
                throw new IllegalArgumentException(h.o(new StringBuilder("endIndex > length("), bArr.length, ')').toString());
            } else if (i9 - i6 < 0) {
                throw new IllegalArgumentException("endIndex < beginIndex");
            } else if (i6 == 0 && i9 == bArr.length) {
                return this;
            } else {
                return new l(m.c0(bArr, i6, i9));
            }
        } else {
            throw new IllegalArgumentException("beginIndex < 0");
        }
    }

    public l q() {
        int i6 = 0;
        while (true) {
            byte[] bArr = this.f2895a;
            if (i6 >= bArr.length) {
                return this;
            }
            byte b9 = bArr[i6];
            if (b9 < 65 || b9 > 90) {
                i6++;
            } else {
                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                k.e(copyOf, "copyOf(...)");
                copyOf[i6] = (byte) (b9 + 32);
                for (int i9 = i6 + 1; i9 < copyOf.length; i9++) {
                    byte b10 = copyOf[i9];
                    if (b10 >= 65 && b10 <= 90) {
                        copyOf[i9] = (byte) (b10 + 32);
                    }
                }
                return new l(copyOf);
            }
        }
    }

    public final String r() {
        String str = this.f2897c;
        if (str != null) {
            return str;
        }
        byte[] h5 = h();
        k.f(h5, "<this>");
        String str2 = new String(h5, C0857a.f15772a);
        this.f2897c = str2;
        return str2;
    }

    public void s(C0109i iVar, int i6) {
        k.f(iVar, "buffer");
        iVar.G0(this.f2895a, 0, i6);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0124, code lost:
        if (r6 == 64) goto L_0x01a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0130, code lost:
        if (r6 == 64) goto L_0x01a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x015c, code lost:
        if (r6 == 64) goto L_0x01a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x0163, code lost:
        if (r6 == 64) goto L_0x01a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x016a, code lost:
        if (r6 == 64) goto L_0x01a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x019b, code lost:
        if (r6 == 64) goto L_0x01a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x019e, code lost:
        if (r6 == 64) goto L_0x01a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x01a1, code lost:
        if (r6 == 64) goto L_0x01a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x01a4, code lost:
        if (r6 == 64) goto L_0x01a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003c, code lost:
        r5 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x007a, code lost:
        if (r6 == 64) goto L_0x01a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x008b, code lost:
        if (r6 == 64) goto L_0x01a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x00b6, code lost:
        if (r6 == 64) goto L_0x01a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x00c8, code lost:
        if (r6 == 64) goto L_0x01a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x00e8, code lost:
        if (r6 == 64) goto L_0x01a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x00f0, code lost:
        if (r6 == 64) goto L_0x01a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0120, code lost:
        if (r6 == 64) goto L_0x01a6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String toString() {
        /*
            r17 = this;
            r0 = r17
            byte[] r1 = r0.f2895a
            int r2 = r1.length
            if (r2 != 0) goto L_0x000b
            java.lang.String r1 = "[size=0]"
            goto L_0x0266
        L_0x000b:
            int r2 = r1.length
            r4 = 0
            r5 = 0
            r6 = 0
        L_0x000f:
            r8 = 64
            if (r4 >= r2) goto L_0x01a6
            byte r9 = r1[r4]
            r12 = 65533(0xfffd, float:9.1831E-41)
            r13 = 160(0xa0, float:2.24E-43)
            r14 = 127(0x7f, float:1.78E-43)
            r15 = 32
            r10 = 13
            r11 = 10
            r3 = 65536(0x10000, float:9.18355E-41)
            if (r9 < 0) goto L_0x006f
            int r16 = r6 + 1
            if (r6 != r8) goto L_0x002c
            goto L_0x01a6
        L_0x002c:
            if (r9 == r11) goto L_0x003a
            if (r9 == r10) goto L_0x003a
            if (r9 < 0) goto L_0x0035
            if (r9 >= r15) goto L_0x0035
            goto L_0x003c
        L_0x0035:
            if (r14 > r9) goto L_0x003a
            if (r9 >= r13) goto L_0x003a
            goto L_0x003c
        L_0x003a:
            if (r9 != r12) goto L_0x003f
        L_0x003c:
            r5 = -1
            goto L_0x01a6
        L_0x003f:
            if (r9 >= r3) goto L_0x0043
            r6 = 1
            goto L_0x0044
        L_0x0043:
            r6 = 2
        L_0x0044:
            int r5 = r5 + r6
            int r4 = r4 + 1
        L_0x0047:
            r6 = r16
            if (r4 >= r2) goto L_0x000f
            byte r9 = r1[r4]
            if (r9 < 0) goto L_0x000f
            int r4 = r4 + 1
            int r16 = r6 + 1
            if (r6 != r8) goto L_0x0057
            goto L_0x01a6
        L_0x0057:
            if (r9 == r11) goto L_0x0065
            if (r9 == r10) goto L_0x0065
            if (r9 < 0) goto L_0x0060
            if (r9 >= r15) goto L_0x0060
            goto L_0x0067
        L_0x0060:
            if (r14 > r9) goto L_0x0065
            if (r9 >= r13) goto L_0x0065
            goto L_0x0067
        L_0x0065:
            if (r9 != r12) goto L_0x0068
        L_0x0067:
            goto L_0x003c
        L_0x0068:
            if (r9 >= r3) goto L_0x006c
            r6 = 1
            goto L_0x006d
        L_0x006c:
            r6 = 2
        L_0x006d:
            int r5 = r5 + r6
            goto L_0x0047
        L_0x006f:
            int r7 = r9 >> 5
            r3 = -2
            r12 = 128(0x80, float:1.794E-43)
            if (r7 != r3) goto L_0x00ba
            int r3 = r4 + 1
            if (r2 > r3) goto L_0x007e
            if (r6 != r8) goto L_0x003c
            goto L_0x01a6
        L_0x007e:
            byte r3 = r1[r3]
            r7 = r3 & 192(0xc0, float:2.69E-43)
            if (r7 != r12) goto L_0x00b6
            r3 = r3 ^ 3968(0xf80, float:5.56E-42)
            int r7 = r9 << 6
            r3 = r3 ^ r7
            if (r3 >= r12) goto L_0x008f
            if (r6 != r8) goto L_0x003c
            goto L_0x01a6
        L_0x008f:
            int r7 = r6 + 1
            if (r6 != r8) goto L_0x0095
            goto L_0x01a6
        L_0x0095:
            if (r3 == r11) goto L_0x00a3
            if (r3 == r10) goto L_0x00a3
            if (r3 < 0) goto L_0x009e
            if (r3 >= r15) goto L_0x009e
            goto L_0x00a8
        L_0x009e:
            if (r14 > r3) goto L_0x00a3
            if (r3 >= r13) goto L_0x00a3
            goto L_0x00a8
        L_0x00a3:
            r6 = 65533(0xfffd, float:9.1831E-41)
            if (r3 != r6) goto L_0x00a9
        L_0x00a8:
            goto L_0x003c
        L_0x00a9:
            r6 = 65536(0x10000, float:9.18355E-41)
            if (r3 >= r6) goto L_0x00af
            r10 = 1
            goto L_0x00b0
        L_0x00af:
            r10 = 2
        L_0x00b0:
            int r5 = r5 + r10
            int r4 = r4 + 2
        L_0x00b3:
            r6 = r7
            goto L_0x000f
        L_0x00b6:
            if (r6 != r8) goto L_0x003c
            goto L_0x01a6
        L_0x00ba:
            int r7 = r9 >> 4
            r13 = 57344(0xe000, float:8.0356E-41)
            r14 = 55296(0xd800, float:7.7486E-41)
            if (r7 != r3) goto L_0x0128
            int r3 = r4 + 2
            if (r2 > r3) goto L_0x00cc
            if (r6 != r8) goto L_0x003c
            goto L_0x01a6
        L_0x00cc:
            int r7 = r4 + 1
            byte r7 = r1[r7]
            r15 = r7 & 192(0xc0, float:2.69E-43)
            if (r15 != r12) goto L_0x0124
            byte r3 = r1[r3]
            r15 = r3 & 192(0xc0, float:2.69E-43)
            if (r15 != r12) goto L_0x0120
            r12 = -123008(0xfffffffffffe1f80, float:NaN)
            r3 = r3 ^ r12
            int r7 = r7 << 6
            r3 = r3 ^ r7
            int r7 = r9 << 12
            r3 = r3 ^ r7
            r7 = 2048(0x800, float:2.87E-42)
            if (r3 >= r7) goto L_0x00ec
            if (r6 != r8) goto L_0x003c
            goto L_0x01a6
        L_0x00ec:
            if (r14 > r3) goto L_0x00f4
            if (r3 >= r13) goto L_0x00f4
            if (r6 != r8) goto L_0x003c
            goto L_0x01a6
        L_0x00f4:
            int r7 = r6 + 1
            if (r6 != r8) goto L_0x00fa
            goto L_0x01a6
        L_0x00fa:
            if (r3 == r11) goto L_0x010e
            if (r3 == r10) goto L_0x010e
            if (r3 < 0) goto L_0x0105
            r6 = 32
            if (r3 >= r6) goto L_0x0105
            goto L_0x0113
        L_0x0105:
            r6 = 127(0x7f, float:1.78E-43)
            if (r6 > r3) goto L_0x010e
            r6 = 160(0xa0, float:2.24E-43)
            if (r3 >= r6) goto L_0x010e
            goto L_0x0113
        L_0x010e:
            r6 = 65533(0xfffd, float:9.1831E-41)
            if (r3 != r6) goto L_0x0115
        L_0x0113:
            goto L_0x003c
        L_0x0115:
            r6 = 65536(0x10000, float:9.18355E-41)
            if (r3 >= r6) goto L_0x011b
            r10 = 1
            goto L_0x011c
        L_0x011b:
            r10 = 2
        L_0x011c:
            int r5 = r5 + r10
            int r4 = r4 + 3
            goto L_0x00b3
        L_0x0120:
            if (r6 != r8) goto L_0x003c
            goto L_0x01a6
        L_0x0124:
            if (r6 != r8) goto L_0x003c
            goto L_0x01a6
        L_0x0128:
            int r7 = r9 >> 3
            if (r7 != r3) goto L_0x01a4
            int r3 = r4 + 3
            if (r2 > r3) goto L_0x0134
            if (r6 != r8) goto L_0x003c
            goto L_0x01a6
        L_0x0134:
            int r7 = r4 + 1
            byte r7 = r1[r7]
            r15 = r7 & 192(0xc0, float:2.69E-43)
            if (r15 != r12) goto L_0x01a1
            int r15 = r4 + 2
            byte r15 = r1[r15]
            r10 = r15 & 192(0xc0, float:2.69E-43)
            if (r10 != r12) goto L_0x019e
            byte r3 = r1[r3]
            r10 = r3 & 192(0xc0, float:2.69E-43)
            if (r10 != r12) goto L_0x019b
            r10 = 3678080(0x381f80, float:5.154088E-39)
            r3 = r3 ^ r10
            int r10 = r15 << 6
            r3 = r3 ^ r10
            int r7 = r7 << 12
            r3 = r3 ^ r7
            int r7 = r9 << 18
            r3 = r3 ^ r7
            r7 = 1114111(0x10ffff, float:1.561202E-39)
            if (r3 <= r7) goto L_0x015f
            if (r6 != r8) goto L_0x003c
            goto L_0x01a6
        L_0x015f:
            if (r14 > r3) goto L_0x0166
            if (r3 >= r13) goto L_0x0166
            if (r6 != r8) goto L_0x003c
            goto L_0x01a6
        L_0x0166:
            r7 = 65536(0x10000, float:9.18355E-41)
            if (r3 >= r7) goto L_0x016d
            if (r6 != r8) goto L_0x003c
            goto L_0x01a6
        L_0x016d:
            int r7 = r6 + 1
            if (r6 != r8) goto L_0x0172
            goto L_0x01a6
        L_0x0172:
            if (r3 == r11) goto L_0x0188
            r6 = 13
            if (r3 == r6) goto L_0x0188
            if (r3 < 0) goto L_0x017f
            r6 = 32
            if (r3 >= r6) goto L_0x017f
            goto L_0x018d
        L_0x017f:
            r6 = 127(0x7f, float:1.78E-43)
            if (r6 > r3) goto L_0x0188
            r6 = 160(0xa0, float:2.24E-43)
            if (r3 >= r6) goto L_0x0188
            goto L_0x018d
        L_0x0188:
            r6 = 65533(0xfffd, float:9.1831E-41)
            if (r3 != r6) goto L_0x018f
        L_0x018d:
            goto L_0x003c
        L_0x018f:
            r6 = 65536(0x10000, float:9.18355E-41)
            if (r3 >= r6) goto L_0x0195
            r10 = 1
            goto L_0x0196
        L_0x0195:
            r10 = 2
        L_0x0196:
            int r5 = r5 + r10
            int r4 = r4 + 4
            goto L_0x00b3
        L_0x019b:
            if (r6 != r8) goto L_0x003c
            goto L_0x01a6
        L_0x019e:
            if (r6 != r8) goto L_0x003c
            goto L_0x01a6
        L_0x01a1:
            if (r6 != r8) goto L_0x003c
            goto L_0x01a6
        L_0x01a4:
            if (r6 != r8) goto L_0x003c
        L_0x01a6:
            java.lang.String r2 = "…]"
            java.lang.String r3 = "[size="
            r4 = 93
            r6 = -1
            if (r5 != r6) goto L_0x0210
            int r5 = r1.length
            if (r5 > r8) goto L_0x01c9
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "[hex="
            r1.<init>(r2)
            java.lang.String r2 = r17.e()
            r1.append(r2)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            goto L_0x0266
        L_0x01c9:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r3)
            int r3 = r1.length
            r4.append(r3)
            java.lang.String r3 = " hex="
            r4.append(r3)
            int r3 = r1.length
            if (r8 > r3) goto L_0x01f8
            int r3 = r1.length
            if (r8 != r3) goto L_0x01df
            r3 = r0
            goto L_0x01e9
        L_0x01df:
            I8.l r3 = new I8.l
            r5 = 0
            byte[] r1 = I7.m.c0(r1, r5, r8)
            r3.<init>(r1)
        L_0x01e9:
            java.lang.String r1 = r3.e()
            r4.append(r1)
            r4.append(r2)
            java.lang.String r1 = r4.toString()
            goto L_0x0266
        L_0x01f8:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "endIndex > length("
            r2.<init>(r3)
            int r1 = r1.length
            r3 = 41
            java.lang.String r1 = android.support.v4.media.session.h.o(r2, r1, r3)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L_0x0210:
            java.lang.String r6 = r17.r()
            r7 = 0
            java.lang.String r7 = r6.substring(r7, r5)
            java.lang.String r8 = "substring(...)"
            kotlin.jvm.internal.k.e(r7, r8)
            java.lang.String r8 = "\\"
            java.lang.String r9 = "\\\\"
            java.lang.String r7 = d8.s.y(r7, r8, r9)
            java.lang.String r8 = "\n"
            java.lang.String r9 = "\\n"
            java.lang.String r7 = d8.s.y(r7, r8, r9)
            java.lang.String r8 = "\r"
            java.lang.String r9 = "\\r"
            java.lang.String r7 = d8.s.y(r7, r8, r9)
            int r6 = r6.length()
            if (r5 >= r6) goto L_0x0255
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r3)
            int r1 = r1.length
            r4.append(r1)
            java.lang.String r1 = " text="
            r4.append(r1)
            r4.append(r7)
            r4.append(r2)
            java.lang.String r1 = r4.toString()
            goto L_0x0266
        L_0x0255:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "[text="
            r1.<init>(r2)
            r1.append(r7)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
        L_0x0266:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: I8.l.toString():java.lang.String");
    }
}
