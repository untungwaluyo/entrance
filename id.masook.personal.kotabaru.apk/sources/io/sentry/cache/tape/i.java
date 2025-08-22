package io.sentry.cache.tape;

import A1.c;
import android.support.v4.media.session.h;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class i implements Closeable, Iterable {

    /* renamed from: k  reason: collision with root package name */
    public static final byte[] f18877k = new byte[4096];

    /* renamed from: a  reason: collision with root package name */
    public RandomAccessFile f18878a;

    /* renamed from: b  reason: collision with root package name */
    public final File f18879b;

    /* renamed from: c  reason: collision with root package name */
    public long f18880c;

    /* renamed from: d  reason: collision with root package name */
    public int f18881d;

    /* renamed from: e  reason: collision with root package name */
    public g f18882e;

    /* renamed from: f  reason: collision with root package name */
    public g f18883f;

    /* renamed from: g  reason: collision with root package name */
    public final byte[] f18884g = new byte[32];

    /* renamed from: h  reason: collision with root package name */
    public int f18885h = 0;

    /* renamed from: i  reason: collision with root package name */
    public final int f18886i;
    public boolean j;

    public i(File file, RandomAccessFile randomAccessFile, int i6) {
        this.f18879b = file;
        this.f18878a = randomAccessFile;
        this.f18886i = i6;
        r();
    }

    /* JADX INFO: finally extract failed */
    public static RandomAccessFile a(File file) {
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.setLength(4096);
                randomAccessFile.seek(0);
                randomAccessFile.writeInt(-2147483647);
                randomAccessFile.writeLong(4096);
                randomAccessFile.close();
                if (!file2.renameTo(file)) {
                    throw new IOException("Rename failed!");
                }
            } catch (Throwable th) {
                randomAccessFile.close();
                throw th;
            }
        }
        return new RandomAccessFile(file, "rwd");
    }

    public static int u(byte[] bArr, int i6) {
        return ((bArr[i6] & 255) << 24) + ((bArr[i6 + 1] & 255) << 16) + ((bArr[i6 + 2] & 255) << 8) + (bArr[i6 + 3] & 255);
    }

    public static void u0(byte[] bArr, int i6, int i9) {
        bArr[i6] = (byte) (i9 >> 24);
        bArr[i6 + 1] = (byte) (i9 >> 16);
        bArr[i6 + 2] = (byte) (i9 >> 8);
        bArr[i6 + 3] = (byte) i9;
    }

    public static void v0(int i6, long j5, byte[] bArr) {
        bArr[i6] = (byte) ((int) (j5 >> 56));
        bArr[i6 + 1] = (byte) ((int) (j5 >> 48));
        bArr[i6 + 2] = (byte) ((int) (j5 >> 40));
        bArr[i6 + 3] = (byte) ((int) (j5 >> 32));
        bArr[i6 + 4] = (byte) ((int) (j5 >> 24));
        bArr[i6 + 5] = (byte) ((int) (j5 >> 16));
        bArr[i6 + 6] = (byte) ((int) (j5 >> 8));
        bArr[i6 + 7] = (byte) ((int) j5);
    }

    public static long x(byte[] bArr, int i6) {
        return ((((long) bArr[i6]) & 255) << 56) + ((((long) bArr[i6 + 1]) & 255) << 48) + ((((long) bArr[i6 + 2]) & 255) << 40) + ((((long) bArr[i6 + 3]) & 255) << 32) + ((((long) bArr[i6 + 4]) & 255) << 24) + ((((long) bArr[i6 + 5]) & 255) << 16) + ((((long) bArr[i6 + 6]) & 255) << 8) + (((long) bArr[i6 + 7]) & 255);
    }

    public final g b(long j5) {
        g gVar = g.f18870c;
        if (j5 == 0) {
            return gVar;
        }
        byte[] bArr = this.f18884g;
        if (!q0(4, j5, bArr)) {
            return gVar;
        }
        return new g(u(bArr, 0), j5);
    }

    public final void clear() {
        if (!this.j) {
            t0(4096, 0, 0, 0);
            this.f18878a.seek(32);
            this.f18878a.write(f18877k, 0, 4064);
            this.f18881d = 0;
            g gVar = g.f18870c;
            this.f18882e = gVar;
            this.f18883f = gVar;
            if (this.f18880c > 4096) {
                this.f18878a.setLength(4096);
                this.f18878a.getChannel().force(true);
            }
            this.f18880c = 4096;
            this.f18885h++;
            return;
        }
        throw new IllegalStateException("closed");
    }

    public final void close() {
        this.j = true;
        this.f18878a.close();
    }

    public final Iterator iterator() {
        return new h(this);
    }

    public final void n0(int i6) {
        int i9 = i6;
        if (i9 < 0) {
            throw new IllegalArgumentException(c.g(i9, "Cannot remove negative (", ") number of elements."));
        } else if (i9 != 0) {
            int i10 = this.f18881d;
            if (i9 == i10) {
                clear();
            } else if (i10 == 0) {
                throw new NoSuchElementException();
            } else if (i9 <= i10) {
                g gVar = this.f18882e;
                long j5 = gVar.f18871a;
                int i11 = gVar.f18872b;
                long j9 = j5;
                int i12 = 0;
                long j10 = 0;
                while (i12 < i9) {
                    j10 += (long) (i11 + 4);
                    j9 = s0(j9 + 4 + ((long) i11));
                    byte[] bArr = this.f18884g;
                    if (q0(4, j9, bArr)) {
                        i11 = u(bArr, 0);
                        i12++;
                    } else {
                        return;
                    }
                }
                t0(this.f18880c, this.f18881d - i9, j9, this.f18883f.f18871a);
                this.f18881d -= i9;
                this.f18885h++;
                this.f18882e = new g(i11, j9);
                long j11 = j10;
                while (j11 > 0) {
                    int min = (int) Math.min(j11, (long) 4096);
                    r0(min, j5, f18877k);
                    long j12 = (long) min;
                    j11 -= j12;
                    j5 += j12;
                }
            } else {
                throw new IllegalArgumentException(c.l(h.r(i9, "Cannot remove more elements (", ") than present in queue ("), this.f18881d, ")."));
            }
        }
    }

    public final void p0() {
        this.f18878a.close();
        File file = this.f18879b;
        file.delete();
        this.f18878a = a(file);
        r();
    }

    public final boolean q0(int i6, long j5, byte[] bArr) {
        try {
            long s02 = s0(j5);
            long j9 = this.f18880c;
            if (((long) i6) + s02 <= j9) {
                this.f18878a.seek(s02);
                this.f18878a.readFully(bArr, 0, i6);
                return true;
            }
            int i9 = (int) (j9 - s02);
            this.f18878a.seek(s02);
            this.f18878a.readFully(bArr, 0, i9);
            this.f18878a.seek(32);
            this.f18878a.readFully(bArr, i9, i6 - i9);
            return true;
        } catch (EOFException unused) {
            p0();
            return false;
        } catch (IOException e9) {
            throw e9;
        } catch (Throwable unused2) {
            p0();
            return false;
        }
    }

    public final void r() {
        this.f18878a.seek(0);
        RandomAccessFile randomAccessFile = this.f18878a;
        byte[] bArr = this.f18884g;
        randomAccessFile.readFully(bArr);
        this.f18880c = x(bArr, 4);
        this.f18881d = u(bArr, 12);
        long x = x(bArr, 16);
        long x9 = x(bArr, 24);
        if (this.f18880c > this.f18878a.length()) {
            throw new IOException("File is truncated. Expected length: " + this.f18880c + ", Actual length: " + this.f18878a.length());
        } else if (this.f18880c > 32) {
            this.f18882e = b(x);
            this.f18883f = b(x9);
        } else {
            throw new IOException(h.p(new StringBuilder("File is corrupt; length stored in header ("), this.f18880c, ") is invalid."));
        }
    }

    public final void r0(int i6, long j5, byte[] bArr) {
        long s02 = s0(j5);
        long j9 = this.f18880c;
        if (((long) i6) + s02 <= j9) {
            this.f18878a.seek(s02);
            this.f18878a.write(bArr, 0, i6);
            return;
        }
        int i9 = (int) (j9 - s02);
        this.f18878a.seek(s02);
        this.f18878a.write(bArr, 0, i9);
        this.f18878a.seek(32);
        this.f18878a.write(bArr, i9, i6 - i9);
    }

    public final long s0(long j5) {
        long j9 = this.f18880c;
        if (j5 < j9) {
            return j5;
        }
        return (j5 + 32) - j9;
    }

    public final void t0(long j5, int i6, long j9, long j10) {
        this.f18878a.seek(0);
        byte[] bArr = this.f18884g;
        u0(bArr, 0, -2147483647);
        v0(4, j5, bArr);
        u0(bArr, 12, i6);
        v0(16, j9, bArr);
        v0(24, j10, bArr);
        this.f18878a.write(bArr, 0, 32);
    }

    public final String toString() {
        return "QueueFile{file=" + this.f18879b + ", zero=true, length=" + this.f18880c + ", size=" + this.f18881d + ", first=" + this.f18882e + ", last=" + this.f18883f + '}';
    }
}
