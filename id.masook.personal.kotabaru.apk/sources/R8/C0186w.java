package R8;

import I8.k;
import q8.C1632P;
import q8.C1659y;

/* renamed from: R8.w  reason: case insensitive filesystem */
public final class C0186w extends C1632P {

    /* renamed from: a  reason: collision with root package name */
    public final C1659y f5211a;

    /* renamed from: b  reason: collision with root package name */
    public final long f5212b;

    public C0186w(C1659y yVar, long j) {
        this.f5211a = yVar;
        this.f5212b = j;
    }

    public final long contentLength() {
        return this.f5212b;
    }

    public final C1659y contentType() {
        return this.f5211a;
    }

    public final k source() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }
}
