package n6;

import H7.g;
import V3.b;
import W6.a;
import android.app.Dialog;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import id.masook.masookpersonal.data.remote.models.Konfigurasi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.ui.presensi.PresensiRebuildActivity;
import id.masook.masookpersonal.ui.webview.WebviewActivity;
import id.masook.personal.kotabaru.R;
import k4.u0;
import kotlin.jvm.internal.k;
import o6.C1504a;
import q6.C1615b;

/* renamed from: n6.c  reason: case insensitive filesystem */
public final /* synthetic */ class C1450c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20852a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1454g f20853b;

    public /* synthetic */ C1450c(C1454g gVar, int i6) {
        this.f20852a = i6;
        this.f20853b = gVar;
    }

    public final void onClick(View view) {
        Integer isAktif;
        User i6;
        Integer isFaceVerified;
        Object obj;
        User i9;
        Object obj2;
        User i10;
        User i11;
        Integer isFaceVerified2;
        Konfigurasi konfigurasi;
        Integer isAktif2;
        Integer isAktif3;
        Object obj3;
        Class<WebviewActivity> cls = WebviewActivity.class;
        Class<PresensiRebuildActivity> cls2 = PresensiRebuildActivity.class;
        C1454g gVar = this.f20853b;
        switch (this.f20852a) {
            case 0:
                gVar.Y(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                Dialog dialog = gVar.f20877s0;
                if (dialog != null) {
                    dialog.dismiss();
                    return;
                } else {
                    k.m("dialogGps");
                    throw null;
                }
            case 1:
                Dialog dialog2 = gVar.f20877s0;
                if (dialog2 != null) {
                    dialog2.dismiss();
                    return;
                } else {
                    k.m("dialogGps");
                    throw null;
                }
            case 2:
                User i12 = gVar.g0().i();
                if (i12 == null || (isAktif = i12.isAktif()) == null || isAktif.intValue() != 1) {
                    gVar.j0();
                    return;
                }
                User i13 = gVar.g0().i();
                if ((i13 == null || !i13.getOpsiTipePresensi()) && ((i9 = gVar.g0().i()) == null || (konfigurasi = i9.getKonfigurasi()) == null || !konfigurasi.isRadius())) {
                    if (!gVar.f20882y0 || !(((i10 = gVar.g0().i()) == null || (isFaceVerified2 = i10.isFaceVerified()) == null || isFaceVerified2.intValue() != 1) && (i11 = gVar.g0().i()) != null && i11.getPresensiBiometrik())) {
                        g k2 = u0.k(gVar.R(), gVar.f20866E0, gVar.f20869H0, 1);
                        if (!((Boolean) k2.f2047a).booleanValue() || (obj2 = k2.f2048b) == null) {
                            b.D(gVar.P(), cls2, new g[]{new g("internetAvailability", Boolean.valueOf(gVar.f20882y0))});
                            FragmentActivity l5 = gVar.l();
                            if (l5 != null) {
                                l5.overridePendingTransition(R.anim.slide_up_enter, R.anim.slide_up_exit);
                                return;
                            }
                            return;
                        }
                        gVar.g0().u((L5.g) obj2);
                        gVar.Y(new Intent(gVar.P(), cls));
                        return;
                    }
                    a.s(gVar.R(), new C1504a());
                    return;
                } else if (!gVar.f20882y0 || (i6 = gVar.g0().i()) == null || (isFaceVerified = i6.isFaceVerified()) == null || isFaceVerified.intValue() != 1) {
                    User i14 = gVar.g0().i();
                    if (i14 != null && i14.getPresensiBiometrik()) {
                        a.s(gVar.P(), new C1504a());
                        return;
                    }
                    return;
                } else {
                    g k5 = u0.k(gVar.R(), gVar.f20866E0, gVar.f20869H0, 1);
                    if (!((Boolean) k5.f2047a).booleanValue() || (obj = k5.f2048b) == null) {
                        b.D(gVar.P(), cls2, new g[]{new g("internetAvailability", Boolean.valueOf(gVar.f20882y0))});
                        FragmentActivity l7 = gVar.l();
                        if (l7 != null) {
                            l7.overridePendingTransition(R.anim.slide_up_enter, R.anim.slide_up_exit);
                            return;
                        }
                        return;
                    }
                    gVar.g0().u((L5.g) obj);
                    gVar.Y(new Intent(gVar.P(), cls));
                    return;
                }
            case 3:
                User i15 = gVar.g0().i();
                if (i15 == null || (isAktif2 = i15.isAktif()) == null || isAktif2.intValue() != 1) {
                    gVar.j0();
                    return;
                }
                b.D(gVar.P(), cls2, new g[]{new g("internetAvailability", Boolean.valueOf(gVar.f20882y0))});
                FragmentActivity l8 = gVar.l();
                if (l8 != null) {
                    l8.overridePendingTransition(R.anim.slide_up_enter, R.anim.slide_up_exit);
                    return;
                }
                return;
            case 4:
                User i16 = gVar.g0().i();
                if (i16 == null || (isAktif3 = i16.isAktif()) == null || isAktif3.intValue() != 1) {
                    gVar.j0();
                    return;
                }
                g k9 = u0.k(gVar.R(), gVar.f20866E0, gVar.f20869H0, 1);
                if (!((Boolean) k9.f2047a).booleanValue() || (obj3 = k9.f2048b) == null) {
                    b.D(gVar.P(), cls2, new g[]{new g("internetAvailability", Boolean.valueOf(gVar.f20882y0))});
                    FragmentActivity l9 = gVar.l();
                    if (l9 != null) {
                        l9.overridePendingTransition(R.anim.slide_up_enter, R.anim.slide_up_exit);
                        return;
                    }
                    return;
                }
                gVar.g0().u((L5.g) obj3);
                gVar.Y(new Intent(gVar.P(), cls));
                return;
            default:
                a.s(gVar.P(), new C1615b());
                return;
        }
    }
}
