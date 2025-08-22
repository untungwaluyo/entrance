package R8;

import I8.B;
import I8.k;
import com.bumptech.glide.d;
import java.io.IOException;
import q8.C1632P;
import q8.C1659y;

/* renamed from: R8.v  reason: case insensitive filesystem */
public final class C0185v extends C1632P {

    /* renamed from: a  reason: collision with root package name */
    public final C1632P f5208a;

    /* renamed from: b  reason: collision with root package name */
    public final B f5209b;

    /* renamed from: c  reason: collision with root package name */
    public IOException f5210c;

    public C0185v(C1632P p5) {
        this.f5208a = p5;
        this.f5209b = d.b(new C0184u(this, p5.source()));
    }

    public final void close() {
        this.f5208a.close();
    }

    public final long contentLength() {
        return this.f5208a.contentLength();
    }

    public final C1659y contentType() {
        return this.f5208a.contentType();
    }

    public final k source() {
        return this.f5209b;
    }
}
