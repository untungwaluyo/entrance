package g6;

import W6.e;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import d0.C0828b;
import d0.g;
import id.masook.masookpersonal.data.remote.models.TipePresensi;
import kotlin.jvm.internal.k;

public final class w0 extends g {

    /* renamed from: z  reason: collision with root package name */
    public static final /* synthetic */ int f16764z = 0;

    /* renamed from: t  reason: collision with root package name */
    public final ConstraintLayout f16765t;

    /* renamed from: u  reason: collision with root package name */
    public final AppCompatImageView f16766u;

    /* renamed from: v  reason: collision with root package name */
    public final TextView f16767v;

    /* renamed from: w  reason: collision with root package name */
    public final TextView f16768w;
    public TipePresensi x;

    /* renamed from: y  reason: collision with root package name */
    public long f16769y;

    public w0(C0828b bVar, View view, ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, TextView textView, TextView textView2) {
        super(bVar, view, 0);
        this.f16765t = constraintLayout;
        this.f16766u = appCompatImageView;
        this.f16767v = textView;
        this.f16768w = textView2;
    }

    public final void A() {
        synchronized (this) {
            this.f16769y = 2;
        }
        D();
    }

    public final void v() {
        long j;
        String str;
        String str2;
        String str3;
        boolean z9;
        synchronized (this) {
            j = this.f16769y;
            this.f16769y = 0;
        }
        TipePresensi tipePresensi = this.x;
        int i6 = ((j & 3) > 0 ? 1 : ((j & 3) == 0 ? 0 : -1));
        if (i6 == 0 || tipePresensi == null) {
            str3 = null;
            str2 = null;
            str = null;
            z9 = false;
        } else {
            z9 = tipePresensi.isVisible();
            str3 = tipePresensi.getIcon();
            str2 = tipePresensi.getLabel();
            str = tipePresensi.getDeskripsi();
        }
        if (i6 != 0) {
            ConstraintLayout constraintLayout = this.f16765t;
            k.f(constraintLayout, "view");
            if (z9) {
                constraintLayout.setVisibility(0);
            } else {
                constraintLayout.setVisibility(8);
            }
            e.o(this.f16766u, str3);
            B8.g.t(this.f16767v, str);
            B8.g.t(this.f16768w, str2);
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16769y != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
