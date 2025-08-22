package C3;

import android.graphics.Typeface;
import com.google.android.gms.internal.measurement.A1;
import g6.C1006w;
import y3.C1875b;

public final class a extends A1 {

    /* renamed from: b  reason: collision with root package name */
    public final Typeface f538b;

    /* renamed from: c  reason: collision with root package name */
    public final C1006w f539c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f540d;

    public a(C1006w wVar, Typeface typeface) {
        this.f538b = typeface;
        this.f539c = wVar;
    }

    public final void w(int i6) {
        if (!this.f540d) {
            C1875b bVar = (C1875b) this.f539c.f16763a;
            if (bVar.j(this.f538b)) {
                bVar.h(false);
            }
        }
    }

    public final void x(Typeface typeface, boolean z9) {
        if (!this.f540d) {
            C1875b bVar = (C1875b) this.f539c.f16763a;
            if (bVar.j(typeface)) {
                bVar.h(false);
            }
        }
    }
}
