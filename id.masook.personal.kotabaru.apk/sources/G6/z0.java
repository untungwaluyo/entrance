package g6;

import B8.g;
import N1.h;
import N1.j;
import N1.l;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import com.bumptech.glide.b;
import com.bumptech.glide.m;
import de.hdodenhof.circleimageview.CircleImageView;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;

public final class z0 extends y0 {

    /* renamed from: w  reason: collision with root package name */
    public static final SparseIntArray f16792w;

    /* renamed from: v  reason: collision with root package name */
    public long f16793v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16792w = sparseIntArray;
        sparseIntArray.put(R.id.listOrgWrapper, 3);
        sparseIntArray.put(R.id.line, 4);
    }

    public final void A() {
        synchronized (this) {
            this.f16793v = 2;
        }
        D();
    }

    public final void v() {
        long j;
        synchronized (this) {
            j = this.f16793v;
            this.f16793v = 0;
        }
        if ((j & 3) != 0) {
            CircleImageView circleImageView = this.f16788t;
            k.f(circleImageView, "view");
            try {
                h hVar = new h("null", new l(new j().f4224a));
                m d9 = b.d(circleImageView.getContext());
                d9.getClass();
                ((com.bumptech.glide.k) ((com.bumptech.glide.k) ((com.bumptech.glide.k) new com.bumptech.glide.k(d9.f9299a, d9, Drawable.class, d9.f9300b).E(hVar).f()).e(J1.m.f3035b)).l(R.drawable.ic_building)).D(circleImageView);
            } catch (Exception e9) {
                e9.printStackTrace();
            }
            g.t(this.f16789u, (CharSequence) null);
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16793v != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
