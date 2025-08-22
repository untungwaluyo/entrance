package id.masook.masookpersonal.ui.cuti.daftarAjuan;

import A6.f;
import A6.h;
import A6.i;
import B6.a;
import H7.j;
import I4.w;
import L8.d;
import M5.b;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Z;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.measurement.C0540e2;
import dagger.android.support.DaggerAppCompatActivity;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.ui.cuti.detailCuti.DetailCutiActivity;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import l1.C1393f;
import v6.o;
import w6.C1831a;
import w6.C1832b;
import w6.C1833c;

public final class ListDaftarAjuanActivity extends DaggerAppCompatActivity {

    /* renamed from: K  reason: collision with root package name */
    public static final /* synthetic */ int f17694K = 0;

    /* renamed from: B  reason: collision with root package name */
    public b f17695B;

    /* renamed from: C  reason: collision with root package name */
    public w f17696C;

    /* renamed from: D  reason: collision with root package name */
    public Z f17697D;

    /* renamed from: E  reason: collision with root package name */
    public final j f17698E = new j(new f(this, 25));

    /* renamed from: F  reason: collision with root package name */
    public G6.b f17699F;

    /* renamed from: G  reason: collision with root package name */
    public final ArrayList f17700G = new ArrayList();

    /* renamed from: H  reason: collision with root package name */
    public int f17701H = 1;

    /* renamed from: I  reason: collision with root package name */
    public int f17702I;

    /* renamed from: J  reason: collision with root package name */
    public String f17703J = "";

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View inflate = getLayoutInflater().inflate(R.layout.activity_daftar_ajuan, (ViewGroup) null, false);
        int i6 = R.id.clHeaderRiwayatCuti;
        if (((ConstraintLayout) C0540e2.n(inflate, R.id.clHeaderRiwayatCuti)) != null) {
            i6 = R.id.clLableDaftarAjuan;
            if (((ConstraintLayout) C0540e2.n(inflate, R.id.clLableDaftarAjuan)) != null) {
                i6 = R.id.imgBackRiwayatCuti;
                ImageView imageView = (ImageView) C0540e2.n(inflate, R.id.imgBackRiwayatCuti);
                if (imageView != null) {
                    i6 = R.id.imgOutlineWarning;
                    if (((ImageView) C0540e2.n(inflate, R.id.imgOutlineWarning)) != null) {
                        i6 = R.id.pbDaftarAjuan;
                        ProgressBar progressBar = (ProgressBar) C0540e2.n(inflate, R.id.pbDaftarAjuan);
                        if (progressBar != null) {
                            i6 = R.id.rvItemDaftarAjuan;
                            RecyclerView recyclerView = (RecyclerView) C0540e2.n(inflate, R.id.rvItemDaftarAjuan);
                            if (recyclerView != null) {
                                i6 = R.id.searchAjuan;
                                SearchView searchView = (SearchView) C0540e2.n(inflate, R.id.searchAjuan);
                                if (searchView != null) {
                                    i6 = R.id.shadowTop;
                                    if (C0540e2.n(inflate, R.id.shadowTop) != null) {
                                        i6 = R.id.svItemRiwayat;
                                        if (((LinearLayout) C0540e2.n(inflate, R.id.svItemRiwayat)) != null) {
                                            i6 = R.id.tvtitleDaftarAjuan;
                                            if (((TextView) C0540e2.n(inflate, R.id.tvtitleDaftarAjuan)) != null) {
                                                ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                                                this.f17696C = new w(constraintLayout, imageView, progressBar, recyclerView, searchView, 17);
                                                setContentView((View) constraintLayout);
                                                try {
                                                    if (C1393f.v(this)) {
                                                        b bVar = this.f17695B;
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
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i6)));
    }

    @L8.j
    public final void onItemDetailCuti(C1831a aVar) {
        k.f(aVar, "event");
        new Bundle();
        Intent intent = new Intent(this, DetailCutiActivity.class);
        intent.putExtra("CutiID", String.valueOf(aVar.f23926a));
        intent.putExtra("Approv", "1");
        intent.putExtra("sisaPengajuan", this.f17702I);
        startActivity(intent);
        finish();
    }

    public final void onStart() {
        super.onStart();
        d.b().i(this);
    }

    public final void onStop() {
        super.onStop();
        d.b().k(this);
    }

    public final void r() {
        String str;
        new Handler(Looper.getMainLooper());
        G6.b bVar = new G6.b(new A6.b(15), 2);
        new ArrayList();
        this.f17699F = bVar;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        w wVar = this.f17696C;
        if (wVar != null) {
            ((RecyclerView) wVar.f2685d).setLayoutManager(linearLayoutManager);
            w wVar2 = this.f17696C;
            if (wVar2 != null) {
                G6.b bVar2 = this.f17699F;
                if (bVar2 != null) {
                    ((RecyclerView) wVar2.f2685d).setAdapter(bVar2);
                    w wVar3 = this.f17696C;
                    if (wVar3 != null) {
                        ((ImageView) wVar3.f2683b).setOnClickListener(new a(this, 28));
                        w wVar4 = this.f17696C;
                        if (wVar4 != null) {
                            ((RecyclerView) wVar4.f2685d).j(new h(this, 6));
                            w wVar5 = this.f17696C;
                            if (wVar5 != null) {
                                ((SearchView) wVar5.f2686e).setOnQueryTextListener(new C1833c(this));
                                j jVar = this.f17698E;
                                ((o) jVar.getValue()).f23780u.d(this, new i(new C1832b(this, 0), 28));
                                ((o) jVar.getValue()).f23781v.d(this, new i(new C1832b(this, 1), 28));
                                o oVar = (o) jVar.getValue();
                                b bVar3 = this.f17695B;
                                if (bVar3 != null) {
                                    Organisasi h5 = bVar3.h();
                                    if (h5 != null) {
                                        str = h5.getOrganisasiKode();
                                    } else {
                                        str = null;
                                    }
                                    o.f(oVar, String.valueOf(str), "4", (String) null, 8);
                                    return;
                                }
                                k.m("sessionManager");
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
                k.m("cutiAdapter");
                throw null;
            }
            k.m("binding");
            throw null;
        }
        k.m("binding");
        throw null;
    }
}
