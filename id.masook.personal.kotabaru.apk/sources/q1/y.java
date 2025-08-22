package Q1;

import K1.f;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class y extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    public volatile byte[] f4742a;

    /* renamed from: b  reason: collision with root package name */
    public int f4743b;

    /* renamed from: c  reason: collision with root package name */
    public int f4744c;

    /* renamed from: d  reason: collision with root package name */
    public int f4745d = -1;

    /* renamed from: e  reason: collision with root package name */
    public int f4746e;

    /* renamed from: f  reason: collision with root package name */
    public final f f4747f;

    public y(InputStream inputStream, f fVar) {
        super(inputStream);
        this.f4747f = fVar;
        this.f4742a = (byte[]) fVar.d(65536, byte[].class);
    }

    public static void e() {
        throw new IOException("BufferedInputStream is closed");
    }

    public final int a(InputStream inputStream, byte[] bArr) {
        int i6;
        int i9 = this.f4745d;
        if (i9 == -1 || this.f4746e - i9 >= (i6 = this.f4744c)) {
            int read = inputStream.read(bArr);
            if (read > 0) {
                this.f4745d = -1;
                this.f4746e = 0;
                this.f4743b = read;
            }
            return read;
        }
        if (i9 == 0 && i6 > bArr.length && this.f4743b == bArr.length) {
            int length = bArr.length * 2;
            if (length <= i6) {
                i6 = length;
            }
            byte[] bArr2 = (byte[]) this.f4747f.d(i6, byte[].class);
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            this.f4742a = bArr2;
            this.f4747f.h(bArr);
            bArr = bArr2;
        } else if (i9 > 0) {
            System.arraycopy(bArr, i9, bArr, 0, bArr.length - i9);
        }
        int i10 = this.f4746e - this.f4745d;
        this.f4746e = i10;
        this.f4745d = 0;
        this.f4743b = 0;
        int read2 = inputStream.read(bArr, i10, bArr.length - i10);
        int i11 = this.f4746e;
        if (read2 > 0) {
            i11 += read2;
        }
        this.f4743b = i11;
        return read2;
    }

    public final synchronized int available() {
        InputStream inputStream;
        inputStream = this.in;
        if (this.f4742a == null || inputStream == null) {
            e();
            throw null;
        }
        return (this.f4743b - this.f4746e) + inputStream.available();
    }

    public final synchronized void b() {
        if (this.f4742a != null) {
            this.f4747f.h(this.f4742a);
            this.f4742a = null;
        }
    }

    public final void close() {
        if (this.f4742a != null) {
            this.f4747f.h(this.f4742a);
            this.f4742a = null;
        }
        InputStream inputStream = this.in;
        this.in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public final synchronized void mark(int i6) {
        this.f4744c = Math.max(this.f4744c, i6);
        this.f4745d = this.f4746e;
    }

    public final boolean markSupported() {
        return true;
    }

    /* JADX WARNING: Unknown top exception splitter block from list: {B:12:0x001b=Splitter:B:12:0x001b, B:28:0x003b=Splitter:B:28:0x003b} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized int read() {
        /*
            r6 = this;
            monitor-enter(r6)
            byte[] r0 = r6.f4742a     // Catch:{ all -> 0x0019 }
            java.io.InputStream r1 = r6.in     // Catch:{ all -> 0x0019 }
            r2 = 0
            if (r0 == 0) goto L_0x003b
            if (r1 == 0) goto L_0x003b
            int r3 = r6.f4746e     // Catch:{ all -> 0x0019 }
            int r4 = r6.f4743b     // Catch:{ all -> 0x0019 }
            r5 = -1
            if (r3 < r4) goto L_0x001b
            int r1 = r6.a(r1, r0)     // Catch:{ all -> 0x0019 }
            if (r1 != r5) goto L_0x001b
            monitor-exit(r6)
            return r5
        L_0x0019:
            r0 = move-exception
            goto L_0x003f
        L_0x001b:
            byte[] r1 = r6.f4742a     // Catch:{ all -> 0x0019 }
            if (r0 == r1) goto L_0x0028
            byte[] r0 = r6.f4742a     // Catch:{ all -> 0x0019 }
            if (r0 == 0) goto L_0x0024
            goto L_0x0028
        L_0x0024:
            e()     // Catch:{ all -> 0x0019 }
            throw r2     // Catch:{ all -> 0x0019 }
        L_0x0028:
            int r1 = r6.f4743b     // Catch:{ all -> 0x0019 }
            int r2 = r6.f4746e     // Catch:{ all -> 0x0019 }
            int r1 = r1 - r2
            if (r1 <= 0) goto L_0x0039
            int r1 = r2 + 1
            r6.f4746e = r1     // Catch:{ all -> 0x0019 }
            byte r0 = r0[r2]     // Catch:{ all -> 0x0019 }
            r0 = r0 & 255(0xff, float:3.57E-43)
            monitor-exit(r6)
            return r0
        L_0x0039:
            monitor-exit(r6)
            return r5
        L_0x003b:
            e()     // Catch:{ all -> 0x0019 }
            throw r2     // Catch:{ all -> 0x0019 }
        L_0x003f:
            monitor-exit(r6)     // Catch:{ all -> 0x0019 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Q1.y.read():int");
    }

    public final synchronized void reset() {
        if (this.f4742a != null) {
            int i6 = this.f4745d;
            if (-1 != i6) {
                this.f4746e = i6;
            } else {
                throw new IOException("Mark has been invalidated, pos: " + this.f4746e + " markLimit: " + this.f4744c);
            }
        } else {
            throw new IOException("Stream is closed");
        }
    }

    public final synchronized long skip(long j) {
        if (j < 1) {
            return 0;
        }
        byte[] bArr = this.f4742a;
        if (bArr != null) {
            InputStream inputStream = this.in;
            if (inputStream != null) {
                int i6 = this.f4743b;
                int i9 = this.f4746e;
                if (((long) (i6 - i9)) >= j) {
                    this.f4746e = (int) (((long) i9) + j);
                    return j;
                }
                long j5 = ((long) i6) - ((long) i9);
                this.f4746e = i6;
                if (this.f4745d == -1 || j > ((long) this.f4744c)) {
                    long skip = inputStream.skip(j - j5);
                    if (skip > 0) {
                        this.f4745d = -1;
                    }
                    return j5 + skip;
                } else if (a(inputStream, bArr) == -1) {
                    return j5;
                } else {
                    int i10 = this.f4743b;
                    int i11 = this.f4746e;
                    if (((long) (i10 - i11)) >= j - j5) {
                        this.f4746e = (int) ((((long) i11) + j) - j5);
                        return j;
                    }
                    long j9 = (j5 + ((long) i10)) - ((long) i11);
                    this.f4746e = i10;
                    return j9;
                }
            } else {
                e();
                throw null;
            }
        } else {
            e();
            throw null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0031, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0047, code lost:
        return r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0054, code lost:
        return r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized int read(byte[] r7, int r8, int r9) {
        /*
            r6 = this;
            monitor-enter(r6)
            byte[] r0 = r6.f4742a     // Catch:{ all -> 0x002e }
            r1 = 0
            if (r0 == 0) goto L_0x0086
            if (r9 != 0) goto L_0x000b
            monitor-exit(r6)
            r7 = 0
            return r7
        L_0x000b:
            java.io.InputStream r2 = r6.in     // Catch:{ all -> 0x002e }
            if (r2 == 0) goto L_0x0082
            int r3 = r6.f4746e     // Catch:{ all -> 0x002e }
            int r4 = r6.f4743b     // Catch:{ all -> 0x002e }
            if (r3 >= r4) goto L_0x0032
            int r4 = r4 - r3
            if (r4 < r9) goto L_0x0019
            r4 = r9
        L_0x0019:
            java.lang.System.arraycopy(r0, r3, r7, r8, r4)     // Catch:{ all -> 0x002e }
            int r3 = r6.f4746e     // Catch:{ all -> 0x002e }
            int r3 = r3 + r4
            r6.f4746e = r3     // Catch:{ all -> 0x002e }
            if (r4 == r9) goto L_0x0030
            int r3 = r2.available()     // Catch:{ all -> 0x002e }
            if (r3 != 0) goto L_0x002a
            goto L_0x0030
        L_0x002a:
            int r8 = r8 + r4
            int r3 = r9 - r4
            goto L_0x0033
        L_0x002e:
            r7 = move-exception
            goto L_0x008a
        L_0x0030:
            monitor-exit(r6)
            return r4
        L_0x0032:
            r3 = r9
        L_0x0033:
            int r4 = r6.f4745d     // Catch:{ all -> 0x002e }
            r5 = -1
            if (r4 != r5) goto L_0x0048
            int r4 = r0.length     // Catch:{ all -> 0x002e }
            if (r3 < r4) goto L_0x0048
            int r4 = r2.read(r7, r8, r3)     // Catch:{ all -> 0x002e }
            if (r4 != r5) goto L_0x0072
            if (r3 != r9) goto L_0x0044
            goto L_0x0046
        L_0x0044:
            int r5 = r9 - r3
        L_0x0046:
            monitor-exit(r6)
            return r5
        L_0x0048:
            int r4 = r6.a(r2, r0)     // Catch:{ all -> 0x002e }
            if (r4 != r5) goto L_0x0055
            if (r3 != r9) goto L_0x0051
            goto L_0x0053
        L_0x0051:
            int r5 = r9 - r3
        L_0x0053:
            monitor-exit(r6)
            return r5
        L_0x0055:
            byte[] r4 = r6.f4742a     // Catch:{ all -> 0x002e }
            if (r0 == r4) goto L_0x0062
            byte[] r0 = r6.f4742a     // Catch:{ all -> 0x002e }
            if (r0 == 0) goto L_0x005e
            goto L_0x0062
        L_0x005e:
            e()     // Catch:{ all -> 0x002e }
            throw r1     // Catch:{ all -> 0x002e }
        L_0x0062:
            int r4 = r6.f4743b     // Catch:{ all -> 0x002e }
            int r5 = r6.f4746e     // Catch:{ all -> 0x002e }
            int r4 = r4 - r5
            if (r4 < r3) goto L_0x006a
            r4 = r3
        L_0x006a:
            java.lang.System.arraycopy(r0, r5, r7, r8, r4)     // Catch:{ all -> 0x002e }
            int r5 = r6.f4746e     // Catch:{ all -> 0x002e }
            int r5 = r5 + r4
            r6.f4746e = r5     // Catch:{ all -> 0x002e }
        L_0x0072:
            int r3 = r3 - r4
            if (r3 != 0) goto L_0x0077
            monitor-exit(r6)
            return r9
        L_0x0077:
            int r5 = r2.available()     // Catch:{ all -> 0x002e }
            if (r5 != 0) goto L_0x0080
            int r9 = r9 - r3
            monitor-exit(r6)
            return r9
        L_0x0080:
            int r8 = r8 + r4
            goto L_0x0033
        L_0x0082:
            e()     // Catch:{ all -> 0x002e }
            throw r1     // Catch:{ all -> 0x002e }
        L_0x0086:
            e()     // Catch:{ all -> 0x002e }
            throw r1     // Catch:{ all -> 0x002e }
        L_0x008a:
            monitor-exit(r6)     // Catch:{ all -> 0x002e }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Q1.y.read(byte[], int, int):int");
    }
}
