package U1;

import F1.d;
import H1.l;
import K1.a;
import P1.c;
import Z1.f;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.bumptech.glide.b;
import com.bumptech.glide.e;
import com.bumptech.glide.k;
import com.bumptech.glide.m;
import java.util.ArrayList;

public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final d f5548a;

    /* renamed from: b  reason: collision with root package name */
    public final Handler f5549b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f5550c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final m f5551d;

    /* renamed from: e  reason: collision with root package name */
    public final a f5552e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f5553f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f5554g;

    /* renamed from: h  reason: collision with root package name */
    public k f5555h;

    /* renamed from: i  reason: collision with root package name */
    public e f5556i;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public e f5557k;

    /* renamed from: l  reason: collision with root package name */
    public Bitmap f5558l;

    /* renamed from: m  reason: collision with root package name */
    public e f5559m;

    /* renamed from: n  reason: collision with root package name */
    public int f5560n;

    /* renamed from: o  reason: collision with root package name */
    public int f5561o;

    /* renamed from: p  reason: collision with root package name */
    public int f5562p;

    public g(b bVar, d dVar, int i6, int i9, Bitmap bitmap) {
        c cVar = c.f4540b;
        a aVar = bVar.f9217a;
        e eVar = bVar.f9219c;
        m d9 = b.d(eVar.getBaseContext());
        m d10 = b.d(eVar.getBaseContext());
        d10.getClass();
        Context context = d10.f9300b;
        k z9 = new k(d10.f9299a, d10, Bitmap.class, context).a(m.f9298k).a(((f) ((f) ((f) new Z1.a().e(J1.m.f3035b)).w()).q(true)).k(i6, i9));
        this.f5551d = d9;
        Handler handler = new Handler(Looper.getMainLooper(), new E2.m(this, 2));
        this.f5552e = aVar;
        this.f5549b = handler;
        this.f5555h = z9;
        this.f5548a = dVar;
        c(cVar, bitmap);
    }

    public final void a() {
        int i6;
        int i9;
        if (this.f5553f && !this.f5554g) {
            e eVar = this.f5559m;
            if (eVar != null) {
                this.f5559m = null;
                b(eVar);
                return;
            }
            this.f5554g = true;
            d dVar = this.f5548a;
            F1.b bVar = dVar.f1119l;
            int i10 = bVar.f1097c;
            if (i10 <= 0 || (i9 = dVar.f1118k) < 0) {
                i6 = 0;
            } else if (i9 < 0 || i9 >= i10) {
                i6 = -1;
            } else {
                i6 = ((F1.a) bVar.f1099e.get(i9)).f1093i;
            }
            long uptimeMillis = SystemClock.uptimeMillis() + ((long) i6);
            int i11 = (dVar.f1118k + 1) % dVar.f1119l.f1097c;
            dVar.f1118k = i11;
            this.f5557k = new e(this.f5549b, i11, uptimeMillis);
            k E9 = this.f5555h.a((f) new Z1.a().p(new c2.b(Double.valueOf(Math.random())))).E(dVar);
            E9.C(this.f5557k, (Z1.e) null, E9, d2.f.f15660a);
        }
    }

    public final void b(e eVar) {
        int i6;
        this.f5554g = false;
        boolean z9 = this.j;
        Handler handler = this.f5549b;
        if (z9) {
            handler.obtainMessage(2, eVar).sendToTarget();
        } else if (!this.f5553f) {
            this.f5559m = eVar;
        } else {
            if (eVar.f5547g != null) {
                Bitmap bitmap = this.f5558l;
                if (bitmap != null) {
                    this.f5552e.h(bitmap);
                    this.f5558l = null;
                }
                e eVar2 = this.f5556i;
                this.f5556i = eVar;
                ArrayList arrayList = this.f5550c;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    c cVar = (c) ((f) arrayList.get(size));
                    Drawable.Callback callback = cVar.getCallback();
                    while (callback instanceof Drawable) {
                        callback = ((Drawable) callback).getCallback();
                    }
                    if (callback == null) {
                        cVar.stop();
                        cVar.invalidateSelf();
                    } else {
                        cVar.invalidateSelf();
                        g gVar = (g) cVar.f5531a.f5530b;
                        e eVar3 = gVar.f5556i;
                        if (eVar3 != null) {
                            i6 = eVar3.f5545e;
                        } else {
                            i6 = -1;
                        }
                        if (i6 == gVar.f5548a.f1119l.f1097c - 1) {
                            cVar.f5536f++;
                        }
                        int i9 = cVar.f5537g;
                        if (i9 != -1 && cVar.f5536f >= i9) {
                            cVar.stop();
                        }
                    }
                }
                if (eVar2 != null) {
                    handler.obtainMessage(2, eVar2).sendToTarget();
                }
            }
            a();
        }
    }

    public final void c(l lVar, Bitmap bitmap) {
        d2.f.c(lVar, "Argument must not be null");
        d2.f.c(bitmap, "Argument must not be null");
        this.f5558l = bitmap;
        this.f5555h = this.f5555h.a(new Z1.a().s(lVar, true));
        this.f5560n = d2.m.c(bitmap);
        this.f5561o = bitmap.getWidth();
        this.f5562p = bitmap.getHeight();
    }
}
