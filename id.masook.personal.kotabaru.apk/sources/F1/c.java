package F1;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f1105a = new byte[256];

    /* renamed from: b  reason: collision with root package name */
    public ByteBuffer f1106b;

    /* renamed from: c  reason: collision with root package name */
    public b f1107c;

    /* renamed from: d  reason: collision with root package name */
    public int f1108d = 0;

    public final boolean a() {
        if (this.f1107c.f1096b != 0) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: type inference failed for: r6v3, types: [java.lang.Object, F1.a] */
    /* JADX WARNING: type inference failed for: r6v32, types: [java.lang.Object, F1.a] */
    public final b b() {
        boolean z9;
        byte[] bArr;
        boolean z10;
        boolean z11;
        boolean z12;
        if (this.f1106b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        } else if (a()) {
            return this.f1107c;
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i6 = 0; i6 < 6; i6++) {
                sb.append((char) c());
            }
            if (!sb.toString().startsWith("GIF")) {
                this.f1107c.f1096b = 1;
            } else {
                this.f1107c.f1100f = this.f1106b.getShort();
                this.f1107c.f1101g = this.f1106b.getShort();
                int c9 = c();
                b bVar = this.f1107c;
                if ((c9 & 128) != 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                bVar.f1102h = z12;
                bVar.f1103i = (int) Math.pow(2.0d, (double) ((c9 & 7) + 1));
                this.f1107c.j = c();
                b bVar2 = this.f1107c;
                c();
                bVar2.getClass();
                if (this.f1107c.f1102h && !a()) {
                    b bVar3 = this.f1107c;
                    bVar3.f1095a = e(bVar3.f1103i);
                    b bVar4 = this.f1107c;
                    bVar4.f1104k = bVar4.f1095a[bVar4.j];
                }
            }
            if (!a()) {
                boolean z13 = false;
                while (!z13 && !a() && this.f1107c.f1097c <= Integer.MAX_VALUE) {
                    int c10 = c();
                    if (c10 == 33) {
                        int c11 = c();
                        if (c11 == 1) {
                            f();
                        } else if (c11 == 249) {
                            this.f1107c.f1098d = new Object();
                            c();
                            int c12 = c();
                            a aVar = this.f1107c.f1098d;
                            int i9 = (c12 & 28) >> 2;
                            aVar.f1091g = i9;
                            if (i9 == 0) {
                                aVar.f1091g = 1;
                            }
                            if ((c12 & 1) != 0) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            aVar.f1090f = z9;
                            short s3 = this.f1106b.getShort();
                            if (s3 < 2) {
                                s3 = 10;
                            }
                            a aVar2 = this.f1107c.f1098d;
                            aVar2.f1093i = s3 * 10;
                            aVar2.f1092h = c();
                            c();
                        } else if (c11 == 254) {
                            f();
                        } else if (c11 != 255) {
                            f();
                        } else {
                            d();
                            StringBuilder sb2 = new StringBuilder();
                            int i10 = 0;
                            while (true) {
                                bArr = this.f1105a;
                                if (i10 >= 11) {
                                    break;
                                }
                                sb2.append((char) bArr[i10]);
                                i10++;
                            }
                            if (sb2.toString().equals("NETSCAPE2.0")) {
                                do {
                                    d();
                                    if (bArr[0] == 1) {
                                        byte b9 = bArr[1];
                                        byte b10 = bArr[2];
                                        this.f1107c.getClass();
                                    }
                                    if (this.f1108d <= 0) {
                                        break;
                                    }
                                } while (a());
                            } else {
                                f();
                            }
                        }
                    } else if (c10 == 44) {
                        b bVar5 = this.f1107c;
                        if (bVar5.f1098d == null) {
                            bVar5.f1098d = new Object();
                        }
                        bVar5.f1098d.f1085a = this.f1106b.getShort();
                        this.f1107c.f1098d.f1086b = this.f1106b.getShort();
                        this.f1107c.f1098d.f1087c = this.f1106b.getShort();
                        this.f1107c.f1098d.f1088d = this.f1106b.getShort();
                        int c13 = c();
                        if ((c13 & 128) != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        int pow = (int) Math.pow(2.0d, (double) ((c13 & 7) + 1));
                        a aVar3 = this.f1107c.f1098d;
                        if ((c13 & 64) != 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        aVar3.f1089e = z11;
                        if (z10) {
                            aVar3.f1094k = e(pow);
                        } else {
                            aVar3.f1094k = null;
                        }
                        this.f1107c.f1098d.j = this.f1106b.position();
                        c();
                        f();
                        if (!a()) {
                            b bVar6 = this.f1107c;
                            bVar6.f1097c++;
                            bVar6.f1099e.add(bVar6.f1098d);
                        }
                    } else if (c10 != 59) {
                        this.f1107c.f1096b = 1;
                    } else {
                        z13 = true;
                    }
                }
                b bVar7 = this.f1107c;
                if (bVar7.f1097c < 0) {
                    bVar7.f1096b = 1;
                }
            }
            return this.f1107c;
        }
    }

    public final int c() {
        try {
            return this.f1106b.get() & 255;
        } catch (Exception unused) {
            this.f1107c.f1096b = 1;
            return 0;
        }
    }

    public final void d() {
        int c9 = c();
        this.f1108d = c9;
        if (c9 > 0) {
            int i6 = 0;
            while (true) {
                try {
                    int i9 = this.f1108d;
                    if (i6 < i9) {
                        int i10 = i9 - i6;
                        this.f1106b.get(this.f1105a, i6, i10);
                        i6 += i10;
                    } else {
                        return;
                    }
                } catch (Exception unused) {
                    Log.isLoggable("GifHeaderParser", 3);
                    this.f1107c.f1096b = 1;
                    return;
                }
            }
        }
    }

    public final int[] e(int i6) {
        byte[] bArr = new byte[(i6 * 3)];
        int[] iArr = null;
        try {
            this.f1106b.get(bArr);
            iArr = new int[256];
            int i9 = 0;
            int i10 = 0;
            while (i9 < i6) {
                int i11 = i10 + 2;
                i10 += 3;
                int i12 = i9 + 1;
                iArr[i9] = ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10] & 255) << 16) | -16777216 | (bArr[i11] & 255);
                i9 = i12;
            }
        } catch (BufferUnderflowException unused) {
            Log.isLoggable("GifHeaderParser", 3);
            this.f1107c.f1096b = 1;
        }
        return iArr;
    }

    public final void f() {
        int c9;
        do {
            c9 = c();
            this.f1106b.position(Math.min(this.f1106b.position() + c9, this.f1106b.limit()));
        } while (c9 > 0);
    }
}
