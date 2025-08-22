package d7;

import java.io.OutputStream;
import kotlin.jvm.internal.k;

public final class g extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    public final OutputStream f15766a;

    /* renamed from: b  reason: collision with root package name */
    public final long f15767b;

    /* renamed from: c  reason: collision with root package name */
    public long f15768c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ h f15769d;

    public g(h hVar, OutputStream outputStream, long j) {
        k.f(outputStream, "stream");
        this.f15769d = hVar;
        this.f15766a = outputStream;
        this.f15767b = j;
    }

    public final void write(byte[] bArr, int i6, int i9) {
        k.f(bArr, "b");
        this.f15766a.write(bArr, i6, i9);
        if (i9 < bArr.length) {
            this.f15768c += (long) i9;
        } else {
            this.f15768c += (long) bArr.length;
        }
        this.f15769d.f15771c.d(this.f15768c, this.f15767b);
    }

    public final void write(int i6) {
        this.f15766a.write(i6);
        long j = this.f15768c + 1;
        this.f15768c = j;
        this.f15769d.f15771c.d(j, this.f15767b);
    }
}
