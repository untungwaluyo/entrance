package x4;

import u4.C1764c;
import u4.C1768g;

public final class h implements C1768g {

    /* renamed from: a  reason: collision with root package name */
    public boolean f24159a = false;

    /* renamed from: b  reason: collision with root package name */
    public boolean f24160b = false;

    /* renamed from: c  reason: collision with root package name */
    public C1764c f24161c;

    /* renamed from: d  reason: collision with root package name */
    public final f f24162d;

    public h(f fVar) {
        this.f24162d = fVar;
    }

    public final C1768g c(String str) {
        if (!this.f24159a) {
            this.f24159a = true;
            this.f24162d.h(this.f24161c, str, this.f24160b);
            return this;
        }
        throw new RuntimeException("Cannot encode a second value in the ValueEncoderContext");
    }

    public final C1768g e(boolean z9) {
        if (!this.f24159a) {
            this.f24159a = true;
            this.f24162d.e(this.f24161c, z9 ? 1 : 0, this.f24160b);
            return this;
        }
        throw new RuntimeException("Cannot encode a second value in the ValueEncoderContext");
    }
}
