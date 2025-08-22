package g6;

import A3.k;
import C.c;
import O3.f;
import W6.e;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import d0.g;
import id.masook.masookpersonal.data.remote.models.PresensiDitolak;
import kotlin.jvm.internal.j;

public final class x0 extends g {

    /* renamed from: A  reason: collision with root package name */
    public final k f16778A;

    /* renamed from: B  reason: collision with root package name */
    public long f16779B = -1;

    /* renamed from: t  reason: collision with root package name */
    public final TextView f16780t;

    /* renamed from: u  reason: collision with root package name */
    public final TextView f16781u;

    /* renamed from: v  reason: collision with root package name */
    public PresensiDitolak f16782v;

    /* renamed from: w  reason: collision with root package name */
    public String f16783w;
    public f x;

    /* renamed from: y  reason: collision with root package name */
    public final ConstraintLayout f16784y;

    /* renamed from: z  reason: collision with root package name */
    public final TextView f16785z;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public x0(View view) {
        super((Object) null, view, 0);
        Object[] C2 = g.C(view, 4, (c) null, (SparseIntArray) null);
        this.f16780t = (TextView) C2[1];
        this.f16781u = (TextView) C2[2];
        this.f16780t.setTag((Object) null);
        this.f16781u.setTag((Object) null);
        ConstraintLayout constraintLayout = (ConstraintLayout) C2[0];
        this.f16784y = constraintLayout;
        constraintLayout.setTag((Object) null);
        TextView textView = (TextView) C2[3];
        this.f16785z = textView;
        textView.setTag((Object) null);
        F(view);
        this.f16778A = new k(this, 4);
        A();
    }

    public final void A() {
        synchronized (this) {
            this.f16779B = 8;
        }
        D();
    }

    public final void G(f fVar) {
        this.x = fVar;
        synchronized (this) {
            this.f16779B |= 2;
        }
        o();
        D();
    }

    public final void H(String str) {
        this.f16783w = str;
        synchronized (this) {
            this.f16779B |= 1;
        }
        o();
        D();
    }

    public final void v() {
        long j;
        String str;
        String str2;
        String str3;
        String str4;
        synchronized (this) {
            j = this.f16779B;
            this.f16779B = 0;
        }
        String str5 = this.f16783w;
        PresensiDitolak presensiDitolak = this.f16782v;
        boolean z9 = false;
        String str6 = null;
        int i6 = ((j & 12) > 0 ? 1 : ((j & 12) == 0 ? 0 : -1));
        if (i6 != 0) {
            if (presensiDitolak != null) {
                str = presensiDitolak.getNama_lokasi();
            } else {
                str = null;
            }
            if (str == null) {
                z9 = true;
            }
            if (i6 != 0) {
                j = z9 ? j | 32 : j | 16;
            }
        } else {
            str = null;
        }
        if ((j & 32) != 0) {
            if (presensiDitolak != null) {
                str3 = presensiDitolak.getLongitude();
                str4 = presensiDitolak.getLatitude();
            } else {
                str4 = null;
                str3 = null;
            }
            str2 = j.f(j.f(str4, ", "), str3);
        } else {
            str2 = null;
        }
        int i9 = ((12 & j) > 0 ? 1 : ((12 & j) == 0 ? 0 : -1));
        if (i9 != 0) {
            if (z9) {
                str6 = str2;
            } else {
                str6 = str;
            }
        }
        if (i9 != 0) {
            B8.g.t(this.f16780t, str6);
        }
        if ((9 & j) != 0) {
            e.h(this.f16781u, str5);
            e.k(this.f16785z, str5);
        }
        if ((j & 8) != 0) {
            this.f16784y.setOnClickListener(this.f16778A);
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16779B != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
