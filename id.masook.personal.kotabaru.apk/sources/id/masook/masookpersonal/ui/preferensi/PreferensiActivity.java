package id.masook.masookpersonal.ui.preferensi;

import M5.a;
import M5.b;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import d0.C0829c;
import dagger.android.support.DaggerAppCompatActivity;
import g6.C1001q;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l1.C1393f;

public final class PreferensiActivity extends DaggerAppCompatActivity {

    /* renamed from: E  reason: collision with root package name */
    public static final /* synthetic */ int f17822E = 0;

    /* renamed from: B  reason: collision with root package name */
    public a f17823B;

    /* renamed from: C  reason: collision with root package name */
    public b f17824C;

    /* renamed from: D  reason: collision with root package name */
    public C1001q f17825D;

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            if (C1393f.v(this)) {
                b bVar = this.f17824C;
                if (bVar != null) {
                    bVar.t(C1393f.m(this));
                    LayoutInflater layoutInflater = getLayoutInflater();
                    int i6 = C1001q.f16691A;
                    C1001q qVar = (C1001q) C0829c.b(layoutInflater, R.layout.activity_preferensi, (ViewGroup) null, false);
                    this.f17825D = qVar;
                    if (qVar != null) {
                        setContentView(qVar.f15545i);
                        s();
                        return;
                    }
                    k.m("binding");
                    throw null;
                }
                k.m("sessionManager");
                throw null;
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final a r() {
        a aVar = this.f17823B;
        if (aVar != null) {
            return aVar;
        }
        k.m("preferensiPengguna");
        throw null;
    }

    public final void s() {
        C1001q qVar = this.f17825D;
        if (qVar != null) {
            qVar.f16695w.setChecked(r().f4124b);
            C1001q qVar2 = this.f17825D;
            if (qVar2 != null) {
                qVar2.f16693u.setExpanded(r().f4124b);
                C1001q qVar3 = this.f17825D;
                if (qVar3 != null) {
                    qVar3.x.setChecked(r().f4125c);
                    C1001q qVar4 = this.f17825D;
                    if (qVar4 != null) {
                        qVar4.f16697z.setChecked(r().f4126d);
                        C1001q qVar5 = this.f17825D;
                        if (qVar5 != null) {
                            qVar5.f16696y.setChecked(r().f4127e);
                            C1001q qVar6 = this.f17825D;
                            if (qVar6 != null) {
                                qVar6.f16695w.setOnCheckedChangeListener(new L6.a(this, 0));
                                C1001q qVar7 = this.f17825D;
                                if (qVar7 != null) {
                                    qVar7.x.setOnCheckedChangeListener(new L6.a(this, 1));
                                    C1001q qVar8 = this.f17825D;
                                    if (qVar8 != null) {
                                        qVar8.f16697z.setOnCheckedChangeListener(new L6.a(this, 2));
                                        C1001q qVar9 = this.f17825D;
                                        if (qVar9 != null) {
                                            qVar9.f16696y.setOnCheckedChangeListener(new L6.a(this, 3));
                                            C1001q qVar10 = this.f17825D;
                                            if (qVar10 != null) {
                                                qVar10.f16694v.setOnClickListener(new B6.a(this, 11));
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
}
