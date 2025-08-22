package n;

import com.google.android.gms.internal.measurement.C0540e2;
import p.d1;

public final class i extends C0540e2 {
    public final /* synthetic */ int j = 0;

    /* renamed from: k  reason: collision with root package name */
    public boolean f20727k;

    /* renamed from: l  reason: collision with root package name */
    public int f20728l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ Object f20729m;

    public i(j jVar) {
        this.f20729m = jVar;
        this.f20727k = false;
        this.f20728l = 0;
    }

    public final void a() {
        switch (this.j) {
            case 0:
                int i6 = this.f20728l + 1;
                this.f20728l = i6;
                j jVar = (j) this.f20729m;
                if (i6 == jVar.f20730a.size()) {
                    C0540e2 e2Var = jVar.f20733d;
                    if (e2Var != null) {
                        e2Var.a();
                    }
                    this.f20728l = 0;
                    this.f20727k = false;
                    jVar.f20734e = false;
                    return;
                }
                return;
            default:
                if (!this.f20727k) {
                    ((d1) this.f20729m).f21772a.setVisibility(this.f20728l);
                    return;
                }
                return;
        }
    }

    public void b() {
        switch (this.j) {
            case 1:
                this.f20727k = true;
                return;
            default:
                return;
        }
    }

    public final void c() {
        switch (this.j) {
            case 0:
                if (!this.f20727k) {
                    this.f20727k = true;
                    C0540e2 e2Var = ((j) this.f20729m).f20733d;
                    if (e2Var != null) {
                        e2Var.c();
                        return;
                    }
                    return;
                }
                return;
            default:
                ((d1) this.f20729m).f21772a.setVisibility(0);
                return;
        }
    }

    public i(d1 d1Var, int i6) {
        this.f20729m = d1Var;
        this.f20728l = i6;
        this.f20727k = false;
    }
}
