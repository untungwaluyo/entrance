package D0;

import E0.a;
import E0.f;
import E0.g;
import E0.h;
import E0.i;
import U3.b;
import android.net.Uri;
import android.view.InputEvent;
import c1.K;
import f8.C0966w;
import f8.F;
import kotlin.jvm.internal.k;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final f f604a;

    public d(f fVar) {
        this.f604a = fVar;
    }

    public b a(a aVar) {
        k.f(aVar, "deletionRequest");
        throw null;
    }

    public b b() {
        return K.a(C0966w.e(C0966w.b(F.f16199a), new a(this, (L7.d) null)));
    }

    public b c(g gVar) {
        k.f(gVar, "request");
        throw null;
    }

    public b d(Uri uri, InputEvent inputEvent) {
        k.f(uri, "attributionSource");
        return K.a(C0966w.e(C0966w.b(F.f16199a), new b(this, uri, inputEvent, (L7.d) null)));
    }

    public b e(Uri uri) {
        k.f(uri, "trigger");
        return K.a(C0966w.e(C0966w.b(F.f16199a), new c(this, uri, (L7.d) null)));
    }

    public b f(h hVar) {
        k.f(hVar, "request");
        throw null;
    }

    public b g(i iVar) {
        k.f(iVar, "request");
        throw null;
    }
}
