package io.sentry.cache.tape;

import io.sentry.C1198e;
import io.sentry.C1261v1;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.OutputStreamWriter;
import java.nio.channels.FileChannel;
import java.util.Iterator;

public final class e extends f {

    /* renamed from: a  reason: collision with root package name */
    public final i f18867a;

    /* renamed from: b  reason: collision with root package name */
    public final c f18868b = new ByteArrayOutputStream();

    /* renamed from: c  reason: collision with root package name */
    public final C1261v1 f18869c;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.io.ByteArrayOutputStream, io.sentry.cache.tape.c] */
    public e(i iVar, C1261v1 v1Var) {
        this.f18867a = iVar;
        this.f18869c = v1Var;
    }

    public final void a(Object obj) {
        Throwable th;
        byte[] bArr;
        long j;
        boolean z9;
        long j5;
        long j9;
        long j10;
        long j11;
        c cVar = this.f18868b;
        cVar.reset();
        C1261v1 v1Var = this.f18869c;
        v1Var.getClass();
        C1198e eVar = (C1198e) obj;
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(cVar, io.sentry.cache.e.f18862c));
        try {
            ((io.sentry.cache.e) v1Var.f19476a).f18863a.getSerializer().e(eVar, bufferedWriter);
            bufferedWriter.close();
            byte[] b9 = cVar.b();
            int size = cVar.size();
            i iVar = this.f18867a;
            iVar.getClass();
            if (b9 == null) {
                throw new NullPointerException("data == null");
            } else if (size < 0 || size > b9.length) {
                throw new IndexOutOfBoundsException();
            } else if (!iVar.j) {
                int i6 = iVar.f18886i;
                if (i6 != -1 && iVar.f18881d == i6) {
                    iVar.n0(1);
                }
                long j12 = ((long) size) + 4;
                long j13 = iVar.f18880c;
                if (iVar.f18881d == 0) {
                    bArr = b9;
                    j = 32;
                } else {
                    g gVar = iVar.f18883f;
                    long j14 = gVar.f18871a;
                    long j15 = iVar.f18882e.f18871a;
                    int i9 = gVar.f18872b;
                    if (j14 >= j15) {
                        j = (j14 - j15) + 4 + ((long) i9) + 32;
                        bArr = b9;
                    } else {
                        bArr = b9;
                        j = (((j14 + 4) + ((long) i9)) + j13) - j15;
                    }
                }
                long j16 = j13 - j;
                if (j16 < j12) {
                    while (true) {
                        j16 += j13;
                        j10 = j13 << 1;
                        if (j16 >= j12) {
                            break;
                        }
                        bArr = bArr;
                        j13 = j10;
                    }
                    iVar.f18878a.setLength(j10);
                    iVar.f18878a.getChannel().force(true);
                    g gVar2 = iVar.f18883f;
                    long s02 = iVar.s0(gVar2.f18871a + 4 + ((long) gVar2.f18872b));
                    if (s02 <= iVar.f18882e.f18871a) {
                        FileChannel channel = iVar.f18878a.getChannel();
                        channel.position(iVar.f18880c);
                        j11 = s02 - 32;
                        if (channel.transferTo(32, j11, channel) != j11) {
                            throw new AssertionError("Copied insufficient number of bytes!");
                        }
                    } else {
                        j11 = 0;
                    }
                    long j17 = iVar.f18883f.f18871a;
                    long j18 = iVar.f18882e.f18871a;
                    if (j17 < j18) {
                        long j19 = (iVar.f18880c + j17) - 32;
                        iVar.t0(j10, iVar.f18881d, j18, j19);
                        iVar.f18883f = new g(iVar.f18883f.f18872b, j19);
                    } else {
                        iVar.t0(j10, iVar.f18881d, j18, j17);
                    }
                    iVar.f18880c = j10;
                    long j20 = 32;
                    while (j11 > 0) {
                        int min = (int) Math.min(j11, (long) 4096);
                        iVar.r0(min, j20, i.f18877k);
                        long j21 = (long) min;
                        j11 -= j21;
                        j20 += j21;
                    }
                }
                if (iVar.f18881d == 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (z9) {
                    j5 = 32;
                } else {
                    g gVar3 = iVar.f18883f;
                    j5 = iVar.s0(gVar3.f18871a + 4 + ((long) gVar3.f18872b));
                }
                g gVar4 = new g(size, j5);
                byte[] bArr2 = iVar.f18884g;
                i.u0(bArr2, 0, size);
                iVar.r0(4, j5, bArr2);
                iVar.r0(size, j5 + 4, bArr);
                if (z9) {
                    j9 = j5;
                } else {
                    j9 = iVar.f18882e.f18871a;
                }
                iVar.t0(iVar.f18880c, iVar.f18881d + 1, j9, j5);
                iVar.f18883f = gVar4;
                iVar.f18881d++;
                iVar.f18885h++;
                if (z9) {
                    iVar.f18882e = gVar4;
                    return;
                }
                return;
            } else {
                throw new IllegalStateException("closed");
            }
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    public final void b(int i6) {
        this.f18867a.n0(i6);
    }

    public final void clear() {
        this.f18867a.clear();
    }

    public final void close() {
        this.f18867a.close();
    }

    public final Iterator iterator() {
        i iVar = this.f18867a;
        iVar.getClass();
        return new d(this, new h(iVar));
    }

    public final int size() {
        return this.f18867a.f18881d;
    }

    public final String toString() {
        return "FileObjectQueue{queueFile=" + this.f18867a + '}';
    }
}
