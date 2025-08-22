package Q1;

import J1.w;
import J1.z;
import K1.a;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import d2.f;
import d2.m;

/* renamed from: Q1.d  reason: case insensitive filesystem */
public final class C0152d implements z, w {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4697a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4698b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f4699c;

    public C0152d(a aVar, Bitmap bitmap) {
        f.c(bitmap, "Bitmap must not be null");
        this.f4698b = bitmap;
        f.c(aVar, "BitmapPool must not be null");
        this.f4699c = aVar;
    }

    public static C0152d b(a aVar, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return new C0152d(aVar, bitmap);
    }

    public final void a() {
        switch (this.f4697a) {
            case 0:
                ((Bitmap) this.f4698b).prepareToDraw();
                return;
            default:
                z zVar = (z) this.f4699c;
                if (zVar instanceof w) {
                    ((w) zVar).a();
                    return;
                }
                return;
        }
    }

    public final int c() {
        switch (this.f4697a) {
            case 0:
                return m.c((Bitmap) this.f4698b);
            default:
                return ((z) this.f4699c).c();
        }
    }

    public final Class d() {
        switch (this.f4697a) {
            case 0:
                return Bitmap.class;
            default:
                return BitmapDrawable.class;
        }
    }

    public final void e() {
        switch (this.f4697a) {
            case 0:
                ((a) this.f4699c).h((Bitmap) this.f4698b);
                return;
            default:
                ((z) this.f4699c).e();
                return;
        }
    }

    public final Object get() {
        switch (this.f4697a) {
            case 0:
                return (Bitmap) this.f4698b;
            default:
                return new BitmapDrawable((Resources) this.f4698b, (Bitmap) ((z) this.f4699c).get());
        }
    }

    public C0152d(Resources resources, z zVar) {
        f.c(resources, "Argument must not be null");
        this.f4698b = resources;
        f.c(zVar, "Argument must not be null");
        this.f4699c = zVar;
    }
}
