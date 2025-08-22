package a2;

import Z1.c;
import Z1.g;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import d2.f;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;

/* renamed from: a2.a  reason: case insensitive filesystem */
public final class C0259a implements C0261c {

    /* renamed from: a  reason: collision with root package name */
    public final ImageView f6689a;

    /* renamed from: b  reason: collision with root package name */
    public final d f6690b;

    /* renamed from: c  reason: collision with root package name */
    public Animatable f6691c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f6692d;

    public C0259a(ImageView imageView, int i6) {
        this.f6692d = i6;
        f.c(imageView, "Argument must not be null");
        this.f6689a = imageView;
        this.f6690b = new d(imageView);
    }

    public final void a() {
        Animatable animatable = this.f6691c;
        if (animatable != null) {
            animatable.stop();
        }
    }

    public final void b(Object obj) {
        switch (this.f6692d) {
            case 0:
                this.f6689a.setImageBitmap((Bitmap) obj);
                return;
            default:
                this.f6689a.setImageDrawable((Drawable) obj);
                return;
        }
    }

    public final void c() {
        Animatable animatable = this.f6691c;
        if (animatable != null) {
            animatable.start();
        }
    }

    public final c f() {
        Object tag = this.f6689a.getTag(R.id.glide_custom_view_target_tag);
        if (tag == null) {
            return null;
        }
        if (tag instanceof c) {
            return (c) tag;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    public final void g(Drawable drawable) {
        b((Object) null);
        this.f6691c = null;
        this.f6689a.setImageDrawable(drawable);
    }

    public final void h(g gVar) {
        int i6;
        d dVar = this.f6690b;
        ImageView imageView = dVar.f6694a;
        int paddingRight = imageView.getPaddingRight() + imageView.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int i9 = 0;
        if (layoutParams != null) {
            i6 = layoutParams.width;
        } else {
            i6 = 0;
        }
        int a3 = dVar.a(imageView.getWidth(), i6, paddingRight);
        ImageView imageView2 = dVar.f6694a;
        int paddingBottom = imageView2.getPaddingBottom() + imageView2.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
        if (layoutParams2 != null) {
            i9 = layoutParams2.height;
        }
        int a7 = dVar.a(imageView2.getHeight(), i9, paddingBottom);
        if ((a3 > 0 || a3 == Integer.MIN_VALUE) && (a7 > 0 || a7 == Integer.MIN_VALUE)) {
            gVar.m(a3, a7);
            return;
        }
        ArrayList arrayList = dVar.f6695b;
        if (!arrayList.contains(gVar)) {
            arrayList.add(gVar);
        }
        if (dVar.f6696c == null) {
            ViewTreeObserver viewTreeObserver = imageView2.getViewTreeObserver();
            G.f fVar = new G.f(dVar);
            dVar.f6696c = fVar;
            viewTreeObserver.addOnPreDrawListener(fVar);
        }
    }

    public final void i(c cVar) {
        this.f6689a.setTag(R.id.glide_custom_view_target_tag, cVar);
    }

    public final void j(g gVar) {
        this.f6690b.f6695b.remove(gVar);
    }

    public final void k(Drawable drawable) {
        b((Object) null);
        this.f6691c = null;
        this.f6689a.setImageDrawable(drawable);
    }

    public final void l(Drawable drawable) {
        d dVar = this.f6690b;
        ViewTreeObserver viewTreeObserver = dVar.f6694a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(dVar.f6696c);
        }
        dVar.f6696c = null;
        dVar.f6695b.clear();
        Animatable animatable = this.f6691c;
        if (animatable != null) {
            animatable.stop();
        }
        b((Object) null);
        this.f6691c = null;
        this.f6689a.setImageDrawable(drawable);
    }

    public final void m(Object obj) {
        b(obj);
        if (obj instanceof Animatable) {
            Animatable animatable = (Animatable) obj;
            this.f6691c = animatable;
            animatable.start();
            return;
        }
        this.f6691c = null;
    }

    public final String toString() {
        return "Target for: " + this.f6689a;
    }

    public final void d() {
    }
}
