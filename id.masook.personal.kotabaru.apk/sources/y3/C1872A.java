package y3;

import C3.e;
import android.content.Context;
import android.text.TextPaint;
import java.lang.ref.WeakReference;
import r3.C1671a;

/* renamed from: y3.A  reason: case insensitive filesystem */
public final class C1872A {

    /* renamed from: a  reason: collision with root package name */
    public final TextPaint f24380a = new TextPaint(1);

    /* renamed from: b  reason: collision with root package name */
    public final C1671a f24381b = new C1671a(this, 1);

    /* renamed from: c  reason: collision with root package name */
    public float f24382c;

    /* renamed from: d  reason: collision with root package name */
    public float f24383d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f24384e = true;

    /* renamed from: f  reason: collision with root package name */
    public final WeakReference f24385f = new WeakReference((Object) null);

    /* renamed from: g  reason: collision with root package name */
    public e f24386g;

    public C1872A(z zVar) {
        this.f24385f = new WeakReference(zVar);
    }

    public final void a(String str) {
        float f9;
        TextPaint textPaint = this.f24380a;
        float f10 = 0.0f;
        if (str == null) {
            f9 = 0.0f;
        } else {
            f9 = textPaint.measureText(str, 0, str.length());
        }
        this.f24382c = f9;
        if (str != null) {
            f10 = Math.abs(textPaint.getFontMetrics().ascent);
        }
        this.f24383d = f10;
        this.f24384e = false;
    }

    public final void b(e eVar, Context context) {
        if (this.f24386g != eVar) {
            this.f24386g = eVar;
            if (eVar != null) {
                TextPaint textPaint = this.f24380a;
                C1671a aVar = this.f24381b;
                eVar.f(context, textPaint, aVar);
                z zVar = (z) this.f24385f.get();
                if (zVar != null) {
                    textPaint.drawableState = zVar.getState();
                }
                eVar.e(context, textPaint, aVar);
                this.f24384e = true;
            }
            z zVar2 = (z) this.f24385f.get();
            if (zVar2 != null) {
                zVar2.a();
                zVar2.onStateChange(zVar2.getState());
            }
        }
    }
}
