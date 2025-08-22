package Q1;

import C3.f;
import F1.d;
import F3.e;
import H1.h;
import H1.j;
import J1.z;
import K1.a;
import P1.b;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;

/* renamed from: Q1.c  reason: case insensitive filesystem */
public final class C0151c implements j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4695a;

    /* renamed from: b  reason: collision with root package name */
    public final a f4696b;

    public C0151c() {
        this.f4695a = 0;
        this.f4696b = new e(8);
    }

    public final z a(Object obj, int i6, int i9, h hVar) {
        switch (this.f4695a) {
            case 0:
                return c(f.f(obj), i6, i9, hVar);
            default:
                return C0152d.b(this.f4696b, ((d) obj).b());
        }
    }

    public final /* bridge */ /* synthetic */ boolean b(Object obj, h hVar) {
        switch (this.f4695a) {
            case 0:
                f.v(obj);
                return true;
            default:
                d dVar = (d) obj;
                return true;
        }
    }

    public C0152d c(ImageDecoder.Source source, int i6, int i9, h hVar) {
        Bitmap d9 = ImageDecoder.decodeBitmap(source, new b(i6, i9, hVar));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            d9.getWidth();
            d9.getHeight();
        }
        return new C0152d((a) (e) this.f4696b, d9);
    }

    public C0151c(a aVar) {
        this.f4695a = 1;
        this.f4696b = aVar;
    }
}
