package q0;

import android.media.MediaDataSource;
import java.io.IOException;

/* renamed from: q0.a  reason: case insensitive filesystem */
public final class C1602a extends MediaDataSource {

    /* renamed from: a  reason: collision with root package name */
    public long f22246a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g f22247b;

    public C1602a(g gVar) {
        this.f22247b = gVar;
    }

    public final long getSize() {
        return -1;
    }

    public final int readAt(long j, byte[] bArr, int i6, int i9) {
        if (i9 == 0) {
            return 0;
        }
        if (j < 0) {
            return -1;
        }
        try {
            long j5 = this.f22246a;
            if (j5 != j) {
                if (j5 >= 0 && j >= j5 + ((long) this.f22247b.f22250a.available())) {
                    return -1;
                }
                this.f22247b.b(j);
                this.f22246a = j;
            }
            if (i9 > this.f22247b.f22250a.available()) {
                i9 = this.f22247b.f22250a.available();
            }
            int read = this.f22247b.read(bArr, i6, i9);
            if (read >= 0) {
                this.f22246a += (long) read;
                return read;
            }
        } catch (IOException unused) {
        }
        this.f22246a = -1;
        return -1;
    }

    public final void close() {
    }
}
