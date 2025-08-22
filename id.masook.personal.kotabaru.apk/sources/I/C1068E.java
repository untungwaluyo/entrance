package i;

import E2.e;
import J1.C;
import android.content.Context;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import com.google.android.gms.internal.measurement.A1;
import g6.C1006w;
import h0.C1015a;
import java.util.ArrayList;
import o.m;
import p.C1533k;
import p.Y0;
import p.d1;
import y1.C1868e;

/* renamed from: i.E  reason: case insensitive filesystem */
public final class C1068E extends A1 {

    /* renamed from: b  reason: collision with root package name */
    public final d1 f17229b;

    /* renamed from: c  reason: collision with root package name */
    public final C1091r f17230c;

    /* renamed from: d  reason: collision with root package name */
    public final C1006w f17231d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f17232e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f17233f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f17234g;

    /* renamed from: h  reason: collision with root package name */
    public final ArrayList f17235h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public final e f17236i = new e((Object) this, 25);

    public C1068E(Toolbar toolbar, CharSequence charSequence, C1091r rVar) {
        C1868e eVar = new C1868e(this, 28);
        d1 d1Var = new d1(toolbar, false);
        this.f17229b = d1Var;
        rVar.getClass();
        this.f17230c = rVar;
        d1Var.f21781k = rVar;
        toolbar.setOnMenuItemClickListener(eVar);
        if (!d1Var.f21778g) {
            d1Var.f21779h = charSequence;
            if ((d1Var.f21773b & 8) != 0) {
                Toolbar toolbar2 = d1Var.f21772a;
                toolbar2.setTitle(charSequence);
                if (d1Var.f21778g) {
                    ViewCompat.e0(toolbar2.getRootView(), charSequence);
                }
            }
        }
        this.f17231d = new C1006w((Object) this);
    }

    public final boolean A() {
        return this.f17229b.f21772a.v();
    }

    public final void D(CharSequence charSequence) {
        d1 d1Var = this.f17229b;
        if (!d1Var.f21778g) {
            d1Var.f21779h = charSequence;
            if ((d1Var.f21773b & 8) != 0) {
                Toolbar toolbar = d1Var.f21772a;
                toolbar.setTitle(charSequence);
                if (d1Var.f21778g) {
                    ViewCompat.e0(toolbar.getRootView(), charSequence);
                }
            }
        }
    }

    public final Menu J() {
        boolean z9 = this.f17233f;
        d1 d1Var = this.f17229b;
        if (!z9) {
            C c9 = new C((Object) this);
            C1015a aVar = new C1015a((Object) this);
            Toolbar toolbar = d1Var.f21772a;
            toolbar.f7118N = c9;
            toolbar.f7119O = aVar;
            ActionMenuView actionMenuView = toolbar.f7124a;
            if (actionMenuView != null) {
                actionMenuView.f6936u = c9;
                actionMenuView.f6937v = aVar;
            }
            this.f17233f = true;
        }
        return d1Var.f21772a.getMenu();
    }

    public final boolean c() {
        C1533k kVar;
        ActionMenuView actionMenuView = this.f17229b.f21772a.f7124a;
        if (actionMenuView == null || (kVar = actionMenuView.f6935t) == null || !kVar.c()) {
            return false;
        }
        return true;
    }

    public final boolean d() {
        m mVar;
        Y0 y02 = this.f17229b.f21772a.f7117M;
        if (y02 == null || (mVar = y02.f21752b) == null) {
            return false;
        }
        if (y02 == null) {
            mVar = null;
        }
        if (mVar == null) {
            return true;
        }
        mVar.collapseActionView();
        return true;
    }

    public final void f(boolean z9) {
        if (z9 != this.f17234g) {
            this.f17234g = z9;
            ArrayList arrayList = this.f17235h;
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                throw new ClassCastException();
            }
        }
    }

    public final int i() {
        return this.f17229b.f21773b;
    }

    public final Context n() {
        return this.f17229b.f21772a.getContext();
    }

    public final boolean p() {
        d1 d1Var = this.f17229b;
        Toolbar toolbar = d1Var.f21772a;
        e eVar = this.f17236i;
        toolbar.removeCallbacks(eVar);
        ViewCompat.U(d1Var.f21772a, eVar);
        return true;
    }

    public final void v() {
        this.f17229b.f21772a.removeCallbacks(this.f17236i);
    }

    public final boolean y(int i6, KeyEvent keyEvent) {
        Menu J9 = J();
        if (J9 == null) {
            return false;
        }
        boolean z9 = true;
        if (KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() == 1) {
            z9 = false;
        }
        J9.setQwertyMode(z9);
        return J9.performShortcut(i6, keyEvent, 0);
    }

    public final boolean z(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            A();
        }
        return true;
    }

    public final void u() {
    }

    public final void B(boolean z9) {
    }

    public final void C(boolean z9) {
    }
}
