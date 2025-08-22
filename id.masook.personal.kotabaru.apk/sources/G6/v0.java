package g6;

import B1.j;
import B8.g;
import U8.a;
import W6.e;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.widget.ImageView;
import com.bumptech.glide.b;
import com.bumptech.glide.m;
import d8.l;
import d8.s;
import id.masook.masookpersonal.data.remote.models.PilihanJawaban;
import id.masook.personal.kotabaru.R;
import java.io.File;
import kotlin.jvm.internal.k;
import q8.C1618B;
import q8.C1619C;
import q8.C1621E;
import q8.C1640f;
import u8.o;
import y1.C1868e;

public final class v0 extends u0 {

    /* renamed from: y  reason: collision with root package name */
    public static final SparseIntArray f16762y;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16762y = sparseIntArray;
        sparseIntArray.put(R.id.llcInnerContainer, 3);
    }

    public final void A() {
        synchronized (this) {
            this.x = 2;
        }
        D();
    }

    public final void v() {
        long j;
        String str;
        String str2;
        synchronized (this) {
            j = this.x;
            this.x = 0;
        }
        PilihanJawaban pilihanJawaban = this.f16751w;
        String str3 = null;
        int i6 = ((j & 3) > 0 ? 1 : ((j & 3) == 0 ? 0 : -1));
        if (i6 == 0 || pilihanJawaban == null) {
            str2 = null;
            str = null;
        } else {
            str2 = pilihanJawaban.getLabel();
            str = pilihanJawaban.getIcon();
        }
        if (i6 != 0) {
            ImageView imageView = this.f16748t;
            k.f(imageView, "view");
            try {
                a.f5785a.getClass();
                C1868e.g(new Object[0]);
                if (str != null) {
                    str3 = str.substring(l.P(6, str, "."));
                    k.e(str3, "substring(...)");
                }
                if (s.w(str3, ".svg", true)) {
                    Context context = imageView.getContext();
                    k.e(context, "getContext(...)");
                    String valueOf = String.valueOf(str);
                    if (e.f6270a == null) {
                        C1618B b9 = new C1618B();
                        File cacheDir = context.getCacheDir();
                        k.e(cacheDir, "getCacheDir(...)");
                        b9.f22400l = new C1640f(cacheDir);
                        e.f6270a = new C1619C(b9);
                    }
                    D8.a aVar = new D8.a(15);
                    aVar.A(valueOf);
                    C1621E e9 = new C1621E(aVar);
                    C1619C c9 = e.f6270a;
                    if (c9 != null) {
                        new o(c9, e9).c(new j((Object) imageView, (int) R.drawable.ic_default_kuesioner));
                    }
                } else {
                    m d9 = b.d(imageView.getContext());
                    d9.getClass();
                    ((com.bumptech.glide.k) ((com.bumptech.glide.k) ((com.bumptech.glide.k) ((com.bumptech.glide.k) new com.bumptech.glide.k(d9.f9299a, d9, Drawable.class, d9.f9300b).E(str).e(J1.m.f3035b)).q(true)).f()).l(R.drawable.ic_default_kuesioner)).D(imageView);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            g.t(this.f16750v, str2);
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.x != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
