package id.masook.masookpersonal.ui.cuti.saldo;

import A6.f;
import B6.a;
import G6.c;
import G6.d;
import H7.j;
import I0.C;
import K5.h;
import M5.b;
import V2.n;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Z;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.measurement.C0540e2;
import dagger.android.support.DaggerAppCompatActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l1.C1393f;
import v6.o;

public final class SaldoCutiActivity extends DaggerAppCompatActivity {

    /* renamed from: G  reason: collision with root package name */
    public static final /* synthetic */ int f17775G = 0;

    /* renamed from: B  reason: collision with root package name */
    public b f17776B;

    /* renamed from: C  reason: collision with root package name */
    public n f17777C;

    /* renamed from: D  reason: collision with root package name */
    public G6.b f17778D;

    /* renamed from: E  reason: collision with root package name */
    public Z f17779E;

    /* renamed from: F  reason: collision with root package name */
    public final j f17780F = new j(new f(this, 4));

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View inflate = getLayoutInflater().inflate(R.layout.activity_saldo_cuti, (ViewGroup) null, false);
        int i6 = R.id.clHeaderSaldoCuti;
        if (((ConstraintLayout) C0540e2.n(inflate, R.id.clHeaderSaldoCuti)) != null) {
            i6 = R.id.imgBackSaldoCuti;
            ImageView imageView = (ImageView) C0540e2.n(inflate, R.id.imgBackSaldoCuti);
            if (imageView != null) {
                i6 = R.id.rvListSaldoCuti;
                RecyclerView recyclerView = (RecyclerView) C0540e2.n(inflate, R.id.rvListSaldoCuti);
                if (recyclerView != null) {
                    i6 = R.id.tvtitleSaldoCuti;
                    if (((TextView) C0540e2.n(inflate, R.id.tvtitleSaldoCuti)) != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                        this.f17777C = new n((ViewGroup) constraintLayout, (View) imageView, (View) recyclerView, 18);
                        setContentView((View) constraintLayout);
                        try {
                            if (C1393f.v(this)) {
                                b bVar = this.f17776B;
                                if (bVar != null) {
                                    bVar.t(C1393f.m(this));
                                    r();
                                    return;
                                }
                                k.m("sessionManager");
                                throw null;
                            }
                            return;
                        } catch (Exception e9) {
                            e9.printStackTrace();
                            return;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i6)));
    }

    public final void r() {
        n nVar = this.f17777C;
        if (nVar != null) {
            ((ImageView) nVar.f5930b).setOnClickListener(new a(this, 2));
            this.f17778D = new G6.b(new A6.b(3), 0);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
            n nVar2 = this.f17777C;
            if (nVar2 != null) {
                ((RecyclerView) nVar2.f5931c).setLayoutManager(linearLayoutManager);
                n nVar3 = this.f17777C;
                if (nVar3 != null) {
                    G6.b bVar = this.f17778D;
                    if (bVar != null) {
                        ((RecyclerView) nVar3.f5931c).setAdapter(bVar);
                        ((C) ((h) ((o) this.f17780F.getValue()).f23762b.f5675b.f3171h).getAllSaldoCuti()).d(this, new d(new c(this, 0), 0));
                        return;
                    }
                    k.m("adapter");
                    throw null;
                }
                k.m("binding");
                throw null;
            }
            k.m("binding");
            throw null;
        }
        k.m("binding");
        throw null;
    }
}
