package com.bumptech.glide.load.data;

import K1.f;
import java.io.FileOutputStream;
import java.io.OutputStream;

public final class c extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    public final FileOutputStream f9279a;

    /* renamed from: b  reason: collision with root package name */
    public byte[] f9280b;

    /* renamed from: c  reason: collision with root package name */
    public final f f9281c;

    /* renamed from: d  reason: collision with root package name */
    public int f9282d;

    public c(FileOutputStream fileOutputStream, f fVar) {
        this.f9279a = fileOutputStream;
        this.f9281c = fVar;
        this.f9280b = (byte[]) fVar.d(65536, byte[].class);
    }

    /* JADX INFO: finally extract failed */
    public final void close() {
        FileOutputStream fileOutputStream = this.f9279a;
        try {
            flush();
            fileOutputStream.close();
            byte[] bArr = this.f9280b;
            if (bArr != null) {
                this.f9281c.h(bArr);
                this.f9280b = null;
            }
        } catch (Throwable th) {
            fileOutputStream.close();
            throw th;
        }
    }

    public final void flush() {
        int i6 = this.f9282d;
        FileOutputStream fileOutputStream = this.f9279a;
        if (i6 > 0) {
            fileOutputStream.write(this.f9280b, 0, i6);
            this.f9282d = 0;
        }
        fileOutputStream.flush();
    }

    public final void write(int i6) {
        byte[] bArr = this.f9280b;
        int i9 = this.f9282d;
        int i10 = i9 + 1;
        this.f9282d = i10;
        bArr[i9] = (byte) i6;
        if (i10 == bArr.length && i10 > 0) {
            this.f9279a.write(bArr, 0, i10);
            this.f9282d = 0;
        }
    }

    public final void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    public final void write(byte[] bArr, int i6, int i9) {
        int i10 = 0;
        do {
            int i11 = i9 - i10;
            int i12 = i6 + i10;
            int i13 = this.f9282d;
            FileOutputStream fileOutputStream = this.f9279a;
            if (i13 != 0 || i11 < this.f9280b.length) {
                int min = Math.min(i11, this.f9280b.length - i13);
                System.arraycopy(bArr, i12, this.f9280b, this.f9282d, min);
                int i14 = this.f9282d + min;
                this.f9282d = i14;
                i10 += min;
                byte[] bArr2 = this.f9280b;
                if (i14 == bArr2.length && i14 > 0) {
                    fileOutputStream.write(bArr2, 0, i14);
                    this.f9282d = 0;
                    continue;
                }
            } else {
                fileOutputStream.write(bArr, i12, i11);
                return;
            }
        } while (i10 < i9);
    }
}
