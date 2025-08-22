package C3;

import L.b;
import android.graphics.Typeface;
import com.google.android.gms.internal.measurement.A1;

public final class c extends b {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ A1 f541h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ e f542i;

    public c(e eVar, A1 a12) {
        this.f542i = eVar;
        this.f541h = a12;
    }

    public final void h(int i6) {
        this.f542i.f558m = true;
        this.f541h.w(i6);
    }

    public final void i(Typeface typeface) {
        e eVar = this.f542i;
        eVar.f559n = Typeface.create(typeface, eVar.f549c);
        eVar.f558m = true;
        this.f541h.x(eVar.f559n, false);
    }
}
