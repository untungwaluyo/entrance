package E1;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;

public final class g implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final FileInputStream f931a;

    /* renamed from: b  reason: collision with root package name */
    public final Charset f932b;

    /* renamed from: c  reason: collision with root package name */
    public byte[] f933c;

    /* renamed from: d  reason: collision with root package name */
    public int f934d;

    /* renamed from: e  reason: collision with root package name */
    public int f935e;

    public g(FileInputStream fileInputStream, Charset charset) {
        if (charset == null) {
            throw null;
        } else if (charset.equals(h.f936a)) {
            this.f931a = fileInputStream;
            this.f932b = charset;
            this.f933c = new byte[8192];
        } else {
            throw new IllegalArgumentException("Unsupported encoding");
        }
    }

    public final String b() {
        int i6;
        synchronized (this.f931a) {
            try {
                byte[] bArr = this.f933c;
                if (bArr != null) {
                    if (this.f934d >= this.f935e) {
                        int read = this.f931a.read(bArr, 0, bArr.length);
                        if (read != -1) {
                            this.f934d = 0;
                            this.f935e = read;
                        } else {
                            throw new EOFException();
                        }
                    }
                    for (int i9 = this.f934d; i9 != this.f935e; i9++) {
                        byte[] bArr2 = this.f933c;
                        if (bArr2[i9] == 10) {
                            int i10 = this.f934d;
                            if (i9 != i10) {
                                i6 = i9 - 1;
                                if (bArr2[i6] == 13) {
                                    String str = new String(bArr2, i10, i6 - i10, this.f932b.name());
                                    this.f934d = i9 + 1;
                                    return str;
                                }
                            }
                            i6 = i9;
                            String str2 = new String(bArr2, i10, i6 - i10, this.f932b.name());
                            this.f934d = i9 + 1;
                            return str2;
                        }
                    }
                    f fVar = new f(this, (this.f935e - this.f934d) + 80);
                    while (true) {
                        byte[] bArr3 = this.f933c;
                        int i11 = this.f934d;
                        fVar.write(bArr3, i11, this.f935e - i11);
                        this.f935e = -1;
                        byte[] bArr4 = this.f933c;
                        int read2 = this.f931a.read(bArr4, 0, bArr4.length);
                        if (read2 != -1) {
                            this.f934d = 0;
                            this.f935e = read2;
                            int i12 = 0;
                            while (true) {
                                if (i12 != this.f935e) {
                                    byte[] bArr5 = this.f933c;
                                    if (bArr5[i12] == 10) {
                                        int i13 = this.f934d;
                                        if (i12 != i13) {
                                            fVar.write(bArr5, i13, i12 - i13);
                                        }
                                        this.f934d = i12 + 1;
                                        String fVar2 = fVar.toString();
                                        return fVar2;
                                    }
                                    i12++;
                                }
                            }
                        } else {
                            throw new EOFException();
                        }
                    }
                } else {
                    throw new IOException("LineReader is closed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void close() {
        synchronized (this.f931a) {
            try {
                if (this.f933c != null) {
                    this.f933c = null;
                    this.f931a.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
