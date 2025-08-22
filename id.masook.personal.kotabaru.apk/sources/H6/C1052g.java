package h6;

import y5.C1887c;

/* renamed from: h6.g  reason: case insensitive filesystem */
public final class C1052g implements C1887c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f17043a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1053h f17044b;

    public /* synthetic */ C1052g(C1053h hVar, int i6) {
        this.f17043a = i6;
        this.f17044b = hVar;
    }

    public final Object get() {
        switch (this.f17043a) {
            case 0:
                return new C1056k(this.f17044b.f17084b, 3);
            case 1:
                return new C1047b(this.f17044b.f17084b, 5);
            case 2:
                return new C1047b(this.f17044b.f17084b, 15);
            default:
                return new C1056k(this.f17044b.f17084b, 8);
        }
    }
}
