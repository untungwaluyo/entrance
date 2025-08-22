package j4;

import J1.C;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class k implements Closeable {

    /* renamed from: g  reason: collision with root package name */
    public static final Logger f19691g = Logger.getLogger(k.class.getName());

    /* renamed from: a  reason: collision with root package name */
    public final RandomAccessFile f19692a;

    /* renamed from: b  reason: collision with root package name */
    public int f19693b;

    /* renamed from: c  reason: collision with root package name */
    public int f19694c;

    /* renamed from: d  reason: collision with root package name */
    public h f19695d;

    /* renamed from: e  reason: collision with root package name */
    public h f19696e;

    /* renamed from: f  reason: collision with root package name */
    public final byte[] f19697f;

    /* JADX INFO: finally extract failed */
    public k(File file) {
        byte[] bArr = new byte[16];
        this.f19697f = bArr;
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.setLength(4096);
                randomAccessFile.seek(0);
                byte[] bArr2 = new byte[16];
                int[] iArr = {4096, 0, 0, 0};
                int i6 = 0;
                for (int i9 = 0; i9 < 4; i9++) {
                    q0(bArr2, i6, iArr[i9]);
                    i6 += 4;
                }
                randomAccessFile.write(bArr2);
                randomAccessFile.close();
                if (!file2.renameTo(file)) {
                    throw new IOException("Rename failed!");
                }
            } catch (Throwable th) {
                randomAccessFile.close();
                throw th;
            }
        }
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rwd");
        this.f19692a = randomAccessFile2;
        randomAccessFile2.seek(0);
        randomAccessFile2.readFully(bArr);
        int t2 = t(bArr, 0);
        this.f19693b = t2;
        if (((long) t2) <= randomAccessFile2.length()) {
            this.f19694c = t(bArr, 4);
            int t4 = t(bArr, 8);
            int t5 = t(bArr, 12);
            this.f19695d = r(t4);
            this.f19696e = r(t5);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.f19693b + ", Actual length: " + randomAccessFile2.length());
    }

    public static void q0(byte[] bArr, int i6, int i9) {
        bArr[i6] = (byte) (i9 >> 24);
        bArr[i6 + 1] = (byte) (i9 >> 16);
        bArr[i6 + 2] = (byte) (i9 >> 8);
        bArr[i6 + 3] = (byte) i9;
    }

    public static int t(byte[] bArr, int i6) {
        return ((bArr[i6] & 255) << 24) + ((bArr[i6 + 1] & 255) << 16) + ((bArr[i6 + 2] & 255) << 8) + (bArr[i6 + 3] & 255);
    }

    public final void b(byte[] bArr) {
        int i6;
        int i9;
        int length = bArr.length;
        synchronized (this) {
            if (length >= 0) {
                if (length <= bArr.length) {
                    n(length);
                    boolean p5 = p();
                    if (p5) {
                        i6 = 16;
                    } else {
                        h hVar = this.f19696e;
                        i6 = n0(hVar.f19686a + 4 + hVar.f19687b);
                    }
                    h hVar2 = new h(i6, length);
                    q0(this.f19697f, 0, length);
                    x(this.f19697f, i6, 4);
                    x(bArr, i6 + 4, length);
                    if (p5) {
                        i9 = i6;
                    } else {
                        i9 = this.f19695d.f19686a;
                    }
                    p0(this.f19693b, this.f19694c + 1, i9, i6);
                    this.f19696e = hVar2;
                    this.f19694c++;
                    if (p5) {
                        this.f19695d = hVar2;
                    }
                }
            }
            throw new IndexOutOfBoundsException();
        }
    }

    public final synchronized void close() {
        this.f19692a.close();
    }

    public final synchronized void e() {
        p0(4096, 0, 0, 0);
        this.f19694c = 0;
        h hVar = h.f19685c;
        this.f19695d = hVar;
        this.f19696e = hVar;
        if (this.f19693b > 4096) {
            RandomAccessFile randomAccessFile = this.f19692a;
            randomAccessFile.setLength((long) 4096);
            randomAccessFile.getChannel().force(true);
        }
        this.f19693b = 4096;
    }

    public final void n(int i6) {
        int i9 = i6 + 4;
        int y8 = this.f19693b - y();
        if (y8 < i9) {
            int i10 = this.f19693b;
            do {
                y8 += i10;
                i10 <<= 1;
            } while (y8 < i9);
            RandomAccessFile randomAccessFile = this.f19692a;
            randomAccessFile.setLength((long) i10);
            randomAccessFile.getChannel().force(true);
            h hVar = this.f19696e;
            int n02 = n0(hVar.f19686a + 4 + hVar.f19687b);
            if (n02 < this.f19695d.f19686a) {
                FileChannel channel = randomAccessFile.getChannel();
                channel.position((long) this.f19693b);
                long j = (long) (n02 - 4);
                if (channel.transferTo(16, j, channel) != j) {
                    throw new AssertionError("Copied insufficient number of bytes!");
                }
            }
            int i11 = this.f19696e.f19686a;
            int i12 = this.f19695d.f19686a;
            if (i11 < i12) {
                int i13 = (this.f19693b + i11) - 16;
                p0(i10, this.f19694c, i12, i13);
                this.f19696e = new h(i13, this.f19696e.f19687b);
            } else {
                p0(i10, this.f19694c, i12, i11);
            }
            this.f19693b = i10;
        }
    }

    public final int n0(int i6) {
        int i9 = this.f19693b;
        if (i6 < i9) {
            return i6;
        }
        return (i6 + 16) - i9;
    }

    public final synchronized void o(j jVar) {
        int i6 = this.f19695d.f19686a;
        for (int i9 = 0; i9 < this.f19694c; i9++) {
            h r7 = r(i6);
            jVar.a(new i(this, r7), r7.f19687b);
            i6 = n0(r7.f19686a + 4 + r7.f19687b);
        }
    }

    public final synchronized boolean p() {
        boolean z9;
        if (this.f19694c == 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        return z9;
    }

    public final void p0(int i6, int i9, int i10, int i11) {
        int[] iArr = {i6, i9, i10, i11};
        byte[] bArr = this.f19697f;
        int i12 = 0;
        for (int i13 = 0; i13 < 4; i13++) {
            q0(bArr, i12, iArr[i13]);
            i12 += 4;
        }
        RandomAccessFile randomAccessFile = this.f19692a;
        randomAccessFile.seek(0);
        randomAccessFile.write(bArr);
    }

    public final h r(int i6) {
        if (i6 == 0) {
            return h.f19685c;
        }
        RandomAccessFile randomAccessFile = this.f19692a;
        randomAccessFile.seek((long) i6);
        return new h(i6, randomAccessFile.readInt());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(k.class.getSimpleName());
        sb.append("[fileLength=");
        sb.append(this.f19693b);
        sb.append(", size=");
        sb.append(this.f19694c);
        sb.append(", first=");
        sb.append(this.f19695d);
        sb.append(", last=");
        sb.append(this.f19696e);
        sb.append(", element lengths=[");
        try {
            o(new C(sb));
        } catch (IOException e9) {
            f19691g.log(Level.WARNING, "read error", e9);
        }
        sb.append("]]");
        return sb.toString();
    }

    public final synchronized void u() {
        try {
            if (p()) {
                throw new NoSuchElementException();
            } else if (this.f19694c == 1) {
                e();
            } else {
                h hVar = this.f19695d;
                int n02 = n0(hVar.f19686a + 4 + hVar.f19687b);
                w(n02, this.f19697f, 0, 4);
                int t2 = t(this.f19697f, 0);
                p0(this.f19693b, this.f19694c - 1, n02, this.f19696e.f19686a);
                this.f19694c--;
                this.f19695d = new h(n02, t2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void w(int i6, byte[] bArr, int i9, int i10) {
        int n02 = n0(i6);
        int i11 = n02 + i10;
        int i12 = this.f19693b;
        RandomAccessFile randomAccessFile = this.f19692a;
        if (i11 <= i12) {
            randomAccessFile.seek((long) n02);
            randomAccessFile.readFully(bArr, i9, i10);
            return;
        }
        int i13 = i12 - n02;
        randomAccessFile.seek((long) n02);
        randomAccessFile.readFully(bArr, i9, i13);
        randomAccessFile.seek(16);
        randomAccessFile.readFully(bArr, i9 + i13, i10 - i13);
    }

    public final void x(byte[] bArr, int i6, int i9) {
        int n02 = n0(i6);
        int i10 = n02 + i9;
        int i11 = this.f19693b;
        RandomAccessFile randomAccessFile = this.f19692a;
        if (i10 <= i11) {
            randomAccessFile.seek((long) n02);
            randomAccessFile.write(bArr, 0, i9);
            return;
        }
        int i12 = i11 - n02;
        randomAccessFile.seek((long) n02);
        randomAccessFile.write(bArr, 0, i12);
        randomAccessFile.seek(16);
        randomAccessFile.write(bArr, i12, i9 - i12);
    }

    public final int y() {
        if (this.f19694c == 0) {
            return 16;
        }
        h hVar = this.f19696e;
        int i6 = hVar.f19686a;
        int i9 = this.f19695d.f19686a;
        if (i6 >= i9) {
            return (i6 - i9) + 4 + hVar.f19687b + 16;
        }
        return (((i6 + 4) + hVar.f19687b) + this.f19693b) - i9;
    }
}
