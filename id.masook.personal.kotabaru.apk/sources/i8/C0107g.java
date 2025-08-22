package I8;

import com.bumptech.glide.c;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.jvm.internal.k;

/* renamed from: I8.g  reason: case insensitive filesystem */
public final class C0107g extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2888a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ k f2889b;

    public /* synthetic */ C0107g(k kVar, int i6) {
        this.f2888a = i6;
        this.f2889b = kVar;
    }

    public final int available() {
        switch (this.f2888a) {
            case 0:
                return (int) Math.min(((C0109i) this.f2889b).f2893b, (long) Integer.MAX_VALUE);
            default:
                B b9 = (B) this.f2889b;
                if (!b9.f2852c) {
                    return (int) Math.min(b9.f2851b.f2893b, (long) Integer.MAX_VALUE);
                }
                throw new IOException("closed");
        }
    }

    public final void close() {
        switch (this.f2888a) {
            case 0:
                return;
            default:
                ((B) this.f2889b).close();
                return;
        }
    }

    public final int read() {
        switch (this.f2888a) {
            case 0:
                C0109i iVar = (C0109i) this.f2889b;
                if (iVar.f2893b > 0) {
                    return iVar.r0() & 255;
                }
                return -1;
            default:
                B b9 = (B) this.f2889b;
                if (!b9.f2852c) {
                    C0109i iVar2 = b9.f2851b;
                    if (iVar2.f2893b == 0 && b9.f2850a.h(iVar2, 8192) == -1) {
                        return -1;
                    }
                    return iVar2.r0() & 255;
                }
                throw new IOException("closed");
        }
    }

    public final String toString() {
        switch (this.f2888a) {
            case 0:
                return ((C0109i) this.f2889b) + ".inputStream()";
            default:
                return ((B) this.f2889b) + ".inputStream()";
        }
    }

    public long transferTo(OutputStream outputStream) {
        OutputStream outputStream2 = outputStream;
        switch (this.f2888a) {
            case 1:
                k.f(outputStream2, "out");
                B b9 = (B) this.f2889b;
                if (!b9.f2852c) {
                    long j = 0;
                    long j5 = 0;
                    while (true) {
                        C0109i iVar = b9.f2851b;
                        if (iVar.f2893b == j && b9.f2850a.h(iVar, 8192) == -1) {
                            return j5;
                        }
                        long j9 = iVar.f2893b;
                        j5 += j9;
                        c.d(j9, 0, j9);
                        C c9 = iVar.f2892a;
                        while (j9 > j) {
                            k.c(c9);
                            int min = (int) Math.min(j9, (long) (c9.f2855c - c9.f2854b));
                            outputStream2.write(c9.f2853a, c9.f2854b, min);
                            int i6 = c9.f2854b + min;
                            c9.f2854b = i6;
                            long j10 = (long) min;
                            iVar.f2893b -= j10;
                            j9 -= j10;
                            if (i6 == c9.f2855c) {
                                C a3 = c9.a();
                                iVar.f2892a = a3;
                                D.a(c9);
                                c9 = a3;
                            }
                            j = 0;
                        }
                    }
                } else {
                    throw new IOException("closed");
                }
                break;
            default:
                return super.transferTo(outputStream);
        }
    }

    public final int read(byte[] bArr, int i6, int i9) {
        switch (this.f2888a) {
            case 0:
                k.f(bArr, "sink");
                return ((C0109i) this.f2889b).q0(bArr, i6, i9);
            default:
                k.f(bArr, "data");
                B b9 = (B) this.f2889b;
                if (!b9.f2852c) {
                    c.d((long) bArr.length, (long) i6, (long) i9);
                    C0109i iVar = b9.f2851b;
                    if (iVar.f2893b == 0 && b9.f2850a.h(iVar, 8192) == -1) {
                        return -1;
                    }
                    return iVar.q0(bArr, i6, i9);
                }
                throw new IOException("closed");
        }
    }

    private final void b() {
    }
}
