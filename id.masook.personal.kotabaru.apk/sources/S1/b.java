package S1;

import F1.d;
import J1.w;
import J1.z;
import K1.a;
import K5.h;
import U1.c;
import U1.e;
import U1.g;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.m;
import d2.f;

public final class b implements z, w {

    /* renamed from: a  reason: collision with root package name */
    public final Drawable f5265a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f5266b;

    public b(Drawable drawable, int i6) {
        this.f5266b = i6;
        f.c(drawable, "Argument must not be null");
        this.f5265a = drawable;
    }

    public void a() {
        switch (this.f5266b) {
            case 1:
                ((g) ((c) this.f5265a).f5531a.f5530b).f5558l.prepareToDraw();
                return;
            default:
                Drawable drawable = this.f5265a;
                if (drawable instanceof BitmapDrawable) {
                    ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
                    return;
                } else if (drawable instanceof c) {
                    ((g) ((c) drawable).f5531a.f5530b).f5558l.prepareToDraw();
                    return;
                } else {
                    return;
                }
        }
    }

    public final int c() {
        switch (this.f5266b) {
            case 0:
                Drawable drawable = this.f5265a;
                return Math.max(1, drawable.getIntrinsicHeight() * drawable.getIntrinsicWidth() * 4);
            default:
                g gVar = (g) ((c) this.f5265a).f5531a.f5530b;
                d dVar = gVar.f5548a;
                return (dVar.j.length * 4) + dVar.f1112d.limit() + dVar.f1117i.length + gVar.f5560n;
        }
    }

    public final Class d() {
        switch (this.f5266b) {
            case 0:
                return this.f5265a.getClass();
            default:
                return c.class;
        }
    }

    public final void e() {
        K1.f fVar;
        K1.f fVar2;
        K1.f fVar3;
        switch (this.f5266b) {
            case 0:
                return;
            default:
                c cVar = (c) this.f5265a;
                cVar.stop();
                cVar.f5534d = true;
                g gVar = (g) cVar.f5531a.f5530b;
                gVar.f5550c.clear();
                Bitmap bitmap = gVar.f5558l;
                if (bitmap != null) {
                    gVar.f5552e.h(bitmap);
                    gVar.f5558l = null;
                }
                gVar.f5553f = false;
                e eVar = gVar.f5556i;
                m mVar = gVar.f5551d;
                if (eVar != null) {
                    mVar.b(eVar);
                    gVar.f5556i = null;
                }
                e eVar2 = gVar.f5557k;
                if (eVar2 != null) {
                    mVar.b(eVar2);
                    gVar.f5557k = null;
                }
                e eVar3 = gVar.f5559m;
                if (eVar3 != null) {
                    mVar.b(eVar3);
                    gVar.f5559m = null;
                }
                d dVar = gVar.f5548a;
                dVar.f1119l = null;
                byte[] bArr = dVar.f1117i;
                h hVar = dVar.f1111c;
                if (!(bArr == null || (fVar3 = (K1.f) hVar.f3556c) == null)) {
                    fVar3.h(bArr);
                }
                int[] iArr = dVar.j;
                if (!(iArr == null || (fVar2 = (K1.f) hVar.f3556c) == null)) {
                    fVar2.h(iArr);
                }
                Bitmap bitmap2 = dVar.f1120m;
                if (bitmap2 != null) {
                    ((a) hVar.f3555b).h(bitmap2);
                }
                dVar.f1120m = null;
                dVar.f1112d = null;
                dVar.f1126s = null;
                byte[] bArr2 = dVar.f1113e;
                if (!(bArr2 == null || (fVar = (K1.f) hVar.f3556c) == null)) {
                    fVar.h(bArr2);
                }
                gVar.j = true;
                return;
        }
    }

    public final Object get() {
        Drawable drawable = this.f5265a;
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return drawable;
        }
        return constantState.newDrawable();
    }

    private final void b() {
    }
}
