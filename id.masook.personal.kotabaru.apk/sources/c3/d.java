package C3;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import com.google.android.gms.internal.measurement.A1;

public final class d extends A1 {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f543b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TextPaint f544c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ A1 f545d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ e f546e;

    public d(e eVar, Context context, TextPaint textPaint, A1 a12) {
        this.f546e = eVar;
        this.f543b = context;
        this.f544c = textPaint;
        this.f545d = a12;
    }

    public final void w(int i6) {
        this.f545d.w(i6);
    }

    public final void x(Typeface typeface, boolean z9) {
        this.f546e.g(this.f543b, this.f544c, typeface);
        this.f545d.x(typeface, z9);
    }
}
