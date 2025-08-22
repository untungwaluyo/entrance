package r8;

import I8.C0109i;
import I8.G;
import I8.I;
import com.bumptech.glide.d;
import kotlin.jvm.internal.k;
import q8.C1632P;
import q8.C1659y;

/* renamed from: r8.a  reason: case insensitive filesystem */
public final class C1679a extends C1632P implements G {

    /* renamed from: a  reason: collision with root package name */
    public final C1659y f22880a;

    /* renamed from: b  reason: collision with root package name */
    public final long f22881b;

    public C1679a(C1659y yVar, long j) {
        this.f22880a = yVar;
        this.f22881b = j;
    }

    public final I G() {
        return I.f2865d;
    }

    public final long contentLength() {
        return this.f22881b;
    }

    public final C1659y contentType() {
        return this.f22880a;
    }

    public final long h(C0109i iVar, long j) {
        k.f(iVar, "sink");
        throw new IllegalStateException("Unreadable ResponseBody! These Response objects have bodies that are stripped:\n * Response.cacheResponse\n * Response.networkResponse\n * Response.priorResponse\n * EventSourceListener\n * WebSocketListener\n(It is safe to call contentType() and contentLength() on these response bodies.)");
    }

    public final I8.k source() {
        return d.b(this);
    }

    public final void close() {
    }
}
