package A3;

import O3.f;
import S6.a;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.datepicker.l;
import com.google.android.material.internal.NavigationMenuItemView;
import g6.x0;
import i.C1074a;
import i.C1079f;
import id.masook.masookpersonal.data.remote.models.PresensiDitolak;
import m3.b;
import n.C1424a;
import n3.e;
import o.m;
import p.Y0;
import s0.C1690F;
import s0.C1693a;
import y3.s;

public final class k implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f76a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f77b;

    public /* synthetic */ k(Object obj, int i6) {
        this.f76a = i6;
        this.f77b = obj;
    }

    public final void onClick(View view) {
        boolean z9;
        m mVar;
        switch (this.f76a) {
            case 0:
                m itemData = ((i) view).getItemData();
                b bVar = (b) this.f77b;
                if (!bVar.f84E.q(itemData, bVar.f83D, 0)) {
                    itemData.setChecked(true);
                    return;
                }
                return;
            case 1:
                l lVar = (l) this.f77b;
                int i6 = lVar.f13974p0;
                if (i6 == 2) {
                    lVar.b0(1);
                    return;
                } else if (i6 == 1) {
                    lVar.b0(2);
                    return;
                } else {
                    return;
                }
            case 2:
                C1074a aVar = (C1074a) this.f77b;
                if (aVar.f17278e) {
                    DrawerLayout drawerLayout = aVar.f17275b;
                    int h5 = drawerLayout.h(8388611);
                    View e9 = drawerLayout.e(8388611);
                    if (e9 != null) {
                        z9 = DrawerLayout.p(e9);
                    } else {
                        z9 = false;
                    }
                    if (z9 && h5 != 2) {
                        View e10 = drawerLayout.e(8388611);
                        if (e10 != null) {
                            drawerLayout.c(e10, true);
                            return;
                        }
                        throw new IllegalArgumentException("No drawer view found with gravity " + DrawerLayout.k(8388611));
                    } else if (h5 != 1) {
                        drawerLayout.r();
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case 3:
                C1079f fVar = (C1079f) this.f77b;
                Button button = fVar.f17300f;
                fVar.f17315v.obtainMessage(1, fVar.f17296b).sendToTarget();
                return;
            case 4:
                x0 x0Var = (x0) this.f77b;
                f fVar2 = x0Var.x;
                PresensiDitolak presensiDitolak = x0Var.f16782v;
                if (fVar2 != null) {
                    kotlin.jvm.internal.k.f(presensiDitolak, "presensiDitolak");
                    AppCompatActivity appCompatActivity = (AppCompatActivity) fVar2.f4490a;
                    appCompatActivity.getWindow().clearFlags(16);
                    C1690F n5 = appCompatActivity.n();
                    n5.getClass();
                    C1693a aVar2 = new C1693a(n5);
                    a aVar3 = new a();
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("presensiDitolak", presensiDitolak);
                    aVar3.V(bundle);
                    aVar3.e0(aVar2, "detailPresensiDitolak");
                    return;
                }
                return;
            case 5:
                e eVar = (e) this.f77b;
                if (eVar.j && eVar.isShowing()) {
                    if (!eVar.f20817l) {
                        TypedArray obtainStyledAttributes = eVar.getContext().obtainStyledAttributes(new int[]{16843611});
                        eVar.f20816k = obtainStyledAttributes.getBoolean(0, true);
                        obtainStyledAttributes.recycle();
                        eVar.f20817l = true;
                    }
                    if (eVar.f20816k) {
                        eVar.cancel();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ((C1424a) this.f77b).a();
                return;
            case 7:
                Y0 y02 = ((Toolbar) this.f77b).f7117M;
                if (y02 == null) {
                    mVar = null;
                } else {
                    mVar = y02.f21752b;
                }
                if (mVar != null) {
                    mVar.collapseActionView();
                    return;
                }
                return;
            default:
                NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) view;
                s sVar = (s) this.f77b;
                y3.k kVar = sVar.f24486e;
                boolean z10 = true;
                if (kVar != null) {
                    kVar.f24472f = true;
                }
                m itemData2 = navigationMenuItemView.getItemData();
                boolean q5 = sVar.f24484c.q(itemData2, sVar, 0);
                if (itemData2 == null || !itemData2.isCheckable() || !q5) {
                    z10 = false;
                } else {
                    sVar.f24486e.k(itemData2);
                }
                y3.k kVar2 = sVar.f24486e;
                if (kVar2 != null) {
                    kVar2.f24472f = false;
                }
                if (z10) {
                    sVar.e(false);
                    return;
                }
                return;
        }
    }
}
