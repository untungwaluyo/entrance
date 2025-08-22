package Q1;

import J1.z;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import d2.f;
import d2.m;
import java.io.File;

public final class C implements z {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4678a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4679b;

    public /* synthetic */ C(Object obj, int i6) {
        this.f4678a = i6;
        this.f4679b = obj;
    }

    public final int c() {
        switch (this.f4678a) {
            case 0:
                return m.c((Bitmap) this.f4679b);
            case 1:
                return ((byte[]) this.f4679b).length;
            case 2:
                return m.d(Bitmap.Config.ARGB_8888) * ((AnimatedImageDrawable) this.f4679b).getIntrinsicHeight() * ((AnimatedImageDrawable) this.f4679b).getIntrinsicWidth() * 2;
            default:
                return 1;
        }
    }

    public final Class d() {
        switch (this.f4678a) {
            case 0:
                return Bitmap.class;
            case 1:
                return byte[].class;
            case 2:
                return Drawable.class;
            default:
                return ((File) this.f4679b).getClass();
        }
    }

    public final void e() {
        switch (this.f4678a) {
            case 0:
            case 1:
                return;
            case 2:
                ((AnimatedImageDrawable) this.f4679b).stop();
                ((AnimatedImageDrawable) this.f4679b).clearAnimationCallbacks();
                return;
            default:
                return;
        }
    }

    public final Object get() {
        switch (this.f4678a) {
            case 0:
                return (Bitmap) this.f4679b;
            case 1:
                return (byte[]) this.f4679b;
            case 2:
                return (AnimatedImageDrawable) this.f4679b;
            default:
                return (File) this.f4679b;
        }
    }

    public C(byte[] bArr) {
        this.f4678a = 1;
        f.c(bArr, "Argument must not be null");
        this.f4679b = bArr;
    }

    public C(File file) {
        this.f4678a = 3;
        f.c(file, "Argument must not be null");
        this.f4679b = file;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void f() {
    }
}
