package q8;

import I8.k;

/* renamed from: q8.N  reason: case insensitive filesystem */
public final class C1630N extends C1632P {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1659y f22497a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f22498b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ k f22499c;

    public C1630N(k kVar, C1659y yVar, long j) {
        this.f22497a = yVar;
        this.f22498b = j;
        this.f22499c = kVar;
    }

    public final long contentLength() {
        return this.f22498b;
    }

    public final C1659y contentType() {
        return this.f22497a;
    }

    public final k source() {
        return this.f22499c;
    }
}
