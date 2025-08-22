package I8;

import com.bumptech.glide.c;
import d8.l;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.jvm.internal.k;
import z.e;

public final class s implements G {

    /* renamed from: a  reason: collision with root package name */
    public byte f2908a;

    /* renamed from: b  reason: collision with root package name */
    public final B f2909b;

    /* renamed from: c  reason: collision with root package name */
    public final Inflater f2910c;

    /* renamed from: d  reason: collision with root package name */
    public final t f2911d;

    /* renamed from: e  reason: collision with root package name */
    public final CRC32 f2912e = new CRC32();

    public s(k kVar) {
        k.f(kVar, "source");
        B b9 = new B(kVar);
        this.f2909b = b9;
        Inflater inflater = new Inflater(true);
        this.f2910c = inflater;
        this.f2911d = new t(b9, inflater);
    }

    public static void a(String str, int i6, int i9) {
        if (i9 != i6) {
            StringBuilder c9 = e.c(str, ": actual 0x");
            c9.append(l.R(8, c.r(i9)));
            c9.append(" != expected 0x");
            c9.append(l.R(8, c.r(i6)));
            throw new IOException(c9.toString());
        }
    }

    public final I G() {
        return this.f2909b.f2850a.G();
    }

    public final void b(C0109i iVar, long j, long j5) {
        C c9 = iVar.f2892a;
        k.c(c9);
        while (true) {
            int i6 = c9.f2855c;
            int i9 = c9.f2854b;
            if (j < ((long) (i6 - i9))) {
                break;
            }
            j -= (long) (i6 - i9);
            c9 = c9.f2858f;
            k.c(c9);
        }
        while (j5 > 0) {
            int i10 = (int) (((long) c9.f2854b) + j);
            int min = (int) Math.min((long) (c9.f2855c - i10), j5);
            this.f2912e.update(c9.f2853a, i10, min);
            j5 -= (long) min;
            c9 = c9.f2858f;
            k.c(c9);
            j = 0;
        }
    }

    public final void close() {
        this.f2911d.close();
    }

    public final long h(C0109i iVar, long j) {
        B b9;
        boolean z9;
        C0109i iVar2;
        long j5;
        C0109i iVar3 = iVar;
        long j9 = j;
        k.f(iVar3, "sink");
        int i6 = (j9 > 0 ? 1 : (j9 == 0 ? 0 : -1));
        if (i6 < 0) {
            throw new IllegalArgumentException(A1.c.h(j9, "byteCount < 0: ").toString());
        } else if (i6 == 0) {
            return 0;
        } else {
            byte b10 = this.f2908a;
            CRC32 crc32 = this.f2912e;
            B b11 = this.f2909b;
            if (b10 == 0) {
                b11.n0(10);
                C0109i iVar4 = b11.f2851b;
                byte t2 = iVar4.t(3);
                if (((t2 >> 1) & 1) == 1) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (z9) {
                    b(iVar4, 0, 10);
                }
                a("ID1ID2", 8075, b11.u());
                b11.p0(8);
                if (((t2 >> 2) & 1) == 1) {
                    b11.n0(2);
                    if (z9) {
                        b(iVar4, 0, 2);
                    }
                    long y02 = (long) (iVar4.y0() & 65535);
                    b11.n0(y02);
                    if (z9) {
                        b(iVar4, 0, y02);
                        j5 = y02;
                    } else {
                        j5 = y02;
                    }
                    b11.p0(j5);
                }
                if (((t2 >> 3) & 1) == 1) {
                    iVar2 = iVar4;
                    B b12 = b11;
                    long c9 = b11.c((byte) 0, 0, Long.MAX_VALUE);
                    if (c9 != -1) {
                        if (z9) {
                            b9 = b12;
                            b(iVar2, 0, c9 + 1);
                        } else {
                            b9 = b12;
                        }
                        b9.p0(c9 + 1);
                    } else {
                        throw new EOFException();
                    }
                } else {
                    iVar2 = iVar4;
                    b9 = b11;
                }
                if (((t2 >> 4) & 1) == 1) {
                    long c10 = b9.c((byte) 0, 0, Long.MAX_VALUE);
                    if (c10 != -1) {
                        if (z9) {
                            b(iVar2, 0, c10 + 1);
                        }
                        b9.p0(c10 + 1);
                    } else {
                        throw new EOFException();
                    }
                }
                if (z9) {
                    a("FHCRC", b9.w(), (short) ((int) crc32.getValue()));
                    crc32.reset();
                }
                this.f2908a = 1;
            } else {
                b9 = b11;
            }
            if (this.f2908a == 1) {
                long j10 = iVar3.f2893b;
                long h5 = this.f2911d.h(iVar3, j9);
                if (h5 != -1) {
                    b(iVar, j10, h5);
                    return h5;
                }
                this.f2908a = 2;
            }
            if (this.f2908a != 2) {
                return -1;
            }
            a("CRC", b9.r(), (int) crc32.getValue());
            a("ISIZE", b9.r(), (int) this.f2910c.getBytesWritten());
            this.f2908a = 3;
            if (b9.b()) {
                return -1;
            }
            throw new IOException("gzip finished without exhausting source");
        }
    }
}
