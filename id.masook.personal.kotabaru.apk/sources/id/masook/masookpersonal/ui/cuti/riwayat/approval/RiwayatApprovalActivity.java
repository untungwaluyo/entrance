package id.masook.masookpersonal.ui.cuti.riwayat.approval;

import A6.d;
import A6.f;
import A6.g;
import A6.h;
import H7.j;
import I7.s;
import K.e;
import L7.i;
import M5.b;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Q;
import androidx.lifecycle.Z;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.measurement.C0540e2;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import dagger.android.support.DaggerAppCompatActivity;
import f8.C0965v;
import f8.C0966w;
import g6.C0983b;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.ui.cuti.detailCuti.DetailCutiActivity;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import l1.C1393f;
import v6.o;
import v6.p;
import y1.C1867d;

public final class RiwayatApprovalActivity extends DaggerAppCompatActivity {

    /* renamed from: L  reason: collision with root package name */
    public static final /* synthetic */ int f17752L = 0;

    /* renamed from: B  reason: collision with root package name */
    public b f17753B;

    /* renamed from: C  reason: collision with root package name */
    public C0983b f17754C;

    /* renamed from: D  reason: collision with root package name */
    public d f17755D;

    /* renamed from: E  reason: collision with root package name */
    public final ArrayList f17756E = new ArrayList();

    /* renamed from: F  reason: collision with root package name */
    public Z f17757F;

    /* renamed from: G  reason: collision with root package name */
    public final j f17758G = new j(new f(this, 0));

    /* renamed from: H  reason: collision with root package name */
    public int f17759H = 1;

    /* renamed from: I  reason: collision with root package name */
    public String f17760I = "";

    /* renamed from: J  reason: collision with root package name */
    public int f17761J = 1;

    /* renamed from: K  reason: collision with root package name */
    public int f17762K;

    public static void v(TextView textView, TextView textView2, TextView textView3, Chip chip, Chip chip2, Chip chip3) {
        textView.setTextColor(e.c(textView.getContext(), R.color.colorWhite));
        textView.setBackgroundTintList(e.d(textView.getContext(), R.color.colorDarkPrimary));
        textView2.setTextColor(e.c(textView2.getContext(), R.color.colorGrey));
        textView2.setBackgroundTintList(e.d(textView2.getContext(), R.color.colorLightGrey));
        textView3.setTextColor(e.c(textView3.getContext(), R.color.colorGrey));
        textView3.setBackgroundTintList(e.d(textView3.getContext(), R.color.colorLightGrey));
        chip.setChecked(true);
        chip2.setChecked(false);
        chip3.setChecked(false);
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View inflate = getLayoutInflater().inflate(R.layout.activity_approval_cuti, (ViewGroup) null, false);
        int i6 = R.id.chipDisetujuiApproval;
        Chip chip = (Chip) C0540e2.n(inflate, R.id.chipDisetujuiApproval);
        if (chip != null) {
            i6 = R.id.chipDitolakApproval;
            Chip chip2 = (Chip) C0540e2.n(inflate, R.id.chipDitolakApproval);
            if (chip2 != null) {
                i6 = R.id.chip_group;
                if (((ChipGroup) C0540e2.n(inflate, R.id.chip_group)) != null) {
                    i6 = R.id.chipSemuaApproval;
                    Chip chip3 = (Chip) C0540e2.n(inflate, R.id.chipSemuaApproval);
                    if (chip3 != null) {
                        i6 = R.id.clHeaderRiwayatCuti;
                        if (((ConstraintLayout) C0540e2.n(inflate, R.id.clHeaderRiwayatCuti)) != null) {
                            i6 = R.id.hsChip;
                            if (((HorizontalScrollView) C0540e2.n(inflate, R.id.hsChip)) != null) {
                                i6 = R.id.imgBackRiwayatCuti;
                                ImageView imageView = (ImageView) C0540e2.n(inflate, R.id.imgBackRiwayatCuti);
                                if (imageView != null) {
                                    i6 = R.id.llcNoDataRiwayat;
                                    LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) C0540e2.n(inflate, R.id.llcNoDataRiwayat);
                                    if (linearLayoutCompat != null) {
                                        i6 = R.id.pbRiwayatApprov;
                                        ProgressBar progressBar = (ProgressBar) C0540e2.n(inflate, R.id.pbRiwayatApprov);
                                        if (progressBar != null) {
                                            i6 = R.id.rvItemRiwayatApprov;
                                            RecyclerView recyclerView = (RecyclerView) C0540e2.n(inflate, R.id.rvItemRiwayatApprov);
                                            if (recyclerView != null) {
                                                i6 = R.id.searchAjuan;
                                                SearchView searchView = (SearchView) C0540e2.n(inflate, R.id.searchAjuan);
                                                if (searchView != null) {
                                                    i6 = R.id.shadowTop;
                                                    if (C0540e2.n(inflate, R.id.shadowTop) != null) {
                                                        i6 = R.id.svItemRiwayat;
                                                        LinearLayout linearLayout = (LinearLayout) C0540e2.n(inflate, R.id.svItemRiwayat);
                                                        if (linearLayout != null) {
                                                            i6 = R.id.tvDesNoData;
                                                            TextView textView = (TextView) C0540e2.n(inflate, R.id.tvDesNoData);
                                                            if (textView != null) {
                                                                i6 = R.id.tvItemSemuaApproval;
                                                                TextView textView2 = (TextView) C0540e2.n(inflate, R.id.tvItemSemuaApproval);
                                                                if (textView2 != null) {
                                                                    i6 = R.id.tvItemSetujuiApproval;
                                                                    TextView textView3 = (TextView) C0540e2.n(inflate, R.id.tvItemSetujuiApproval);
                                                                    if (textView3 != null) {
                                                                        i6 = R.id.tvItemTolakApproval;
                                                                        TextView textView4 = (TextView) C0540e2.n(inflate, R.id.tvItemTolakApproval);
                                                                        if (textView4 != null) {
                                                                            i6 = R.id.tvtitleNodata;
                                                                            TextView textView5 = (TextView) C0540e2.n(inflate, R.id.tvtitleNodata);
                                                                            if (textView5 != null) {
                                                                                i6 = R.id.tvtitleRiwayatCuti;
                                                                                if (((TextView) C0540e2.n(inflate, R.id.tvtitleRiwayatCuti)) != null) {
                                                                                    ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                                                                                    this.f17754C = new C0983b(constraintLayout, chip, chip2, chip3, imageView, linearLayoutCompat, progressBar, recyclerView, searchView, linearLayout, textView, textView2, textView3, textView4, textView5);
                                                                                    setContentView((View) constraintLayout);
                                                                                    try {
                                                                                        if (C1393f.v(this)) {
                                                                                            t().t(C1393f.m(this));
                                                                                            u();
                                                                                            return;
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
    public final void onItemDetailCuti(p pVar) {
        k.f(pVar, "event");
        new Bundle();
        Intent intent = new Intent(this, DetailCutiActivity.class);
        intent.putExtra("CutiID", String.valueOf(pVar.f23785a));
        intent.putExtra("Approv", "2");
        startActivity(intent);
    }

    public final void onStart() {
        super.onStart();
        L8.d.b().i(this);
    }

    public final void onStop() {
        super.onStop();
        L8.d.b().k(this);
    }

    public final void r() {
        this.f17762K = 0;
        this.f17760I = "";
        this.f17761J = 1;
        this.f17756E.clear();
        d dVar = this.f17755D;
        if (dVar != null) {
            dVar.k(s.f2836a);
            ((ArrayList) dVar.f137f).clear();
            return;
        }
        k.m("approvalAdapter");
        throw null;
    }

    public final o s() {
        return (o) this.f17758G.getValue();
    }

    public final b t() {
        b bVar = this.f17753B;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    public final void u() {
        String str;
        String str2;
        new Handler(Looper.getMainLooper());
        o s3 = s();
        Organisasi h5 = t().h();
        if (h5 != null) {
            str = h5.getOrganisasiKode();
        } else {
            str = null;
        }
        String valueOf = String.valueOf(str);
        s3.getClass();
        C0966w.q(Q.g(s3), (i) null, (C0965v) null, new v6.j(s3, valueOf, (L7.d) null), 3);
        o s9 = s();
        Organisasi h9 = t().h();
        if (h9 != null) {
            str2 = h9.getOrganisasiKode();
        } else {
            str2 = null;
        }
        o.f(s9, String.valueOf(str2), "5", "6", 8);
        d dVar = new d(new A6.b(0), 0);
        dVar.f137f = new ArrayList();
        this.f17755D = dVar;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        C0983b bVar = this.f17754C;
        if (bVar != null) {
            ((RecyclerView) bVar.j).setLayoutManager(linearLayoutManager);
            C0983b bVar2 = this.f17754C;
            if (bVar2 != null) {
                d dVar2 = this.f17755D;
                if (dVar2 != null) {
                    ((RecyclerView) bVar2.j).setAdapter(dVar2);
                    C0983b bVar3 = this.f17754C;
                    if (bVar3 != null) {
                        ((SearchView) bVar3.f16535k).setOnQueryTextListener(new C1867d(this, 1));
                        C0983b bVar4 = this.f17754C;
                        if (bVar4 != null) {
                            ((ImageView) bVar4.f16533h).setOnClickListener(new g(this, 0));
                            C0983b bVar5 = this.f17754C;
                            if (bVar5 != null) {
                                ((Chip) bVar5.f16532g).setOnClickListener(new g(this, 1));
                                C0983b bVar6 = this.f17754C;
                                if (bVar6 != null) {
                                    ((Chip) bVar6.f16530e).setOnClickListener(new g(this, 2));
                                    C0983b bVar7 = this.f17754C;
                                    if (bVar7 != null) {
                                        ((Chip) bVar7.f16531f).setOnClickListener(new g(this, 3));
                                        C0983b bVar8 = this.f17754C;
                                        if (bVar8 != null) {
                                            ((RecyclerView) bVar8.j).j(new h(this, 0));
                                            s().f23761K.d(this, new A6.i(new A6.e(this, 0), 0));
                                            s().f23760J.d(this, new A6.i(new A6.e(this, 1), 0));
                                            s().f23780u.d(this, new A6.i(new A6.e(this, 2), 0));
                                            s().f23781v.d(this, new A6.i(new A6.e(this, 3), 0));
                                            return;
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
                            k.m("binding");
                            throw null;
                        }
                        k.m("binding");
                        throw null;
                    }
                    k.m("binding");
                    throw null;
                }
                k.m("approvalAdapter");
                throw null;
            }
            k.m("binding");
            throw null;
        }
        k.m("binding");
        throw null;
    }
}
