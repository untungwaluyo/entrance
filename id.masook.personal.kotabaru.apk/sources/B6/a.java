package B6;

import D6.e;
import H6.q;
import H7.g;
import I6.f;
import K3.w;
import L7.i;
import L8.d;
import N6.m;
import P6.o;
import R6.j;
import V3.b;
import android.app.Dialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Q;
import com.google.android.gms.internal.measurement.A1;
import f8.C0965v;
import f8.C0966w;
import id.masook.masookpersonal.data.remote.models.Konfigurasi;
import id.masook.masookpersonal.data.remote.models.Kuesioner;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.data.remote.models.cuti.ItemDaftarCuti;
import id.masook.masookpersonal.data.remote.responses.DataItemRiwayatPresensiByDate;
import id.masook.masookpersonal.ui.MainActivity;
import id.masook.masookpersonal.ui.auth.LoginActivity;
import id.masook.masookpersonal.ui.auth.lupaKataSandi.SuccessBuatSandiBaruActivity;
import id.masook.masookpersonal.ui.cuti.daftarAjuan.ListDaftarAjuanActivity;
import id.masook.masookpersonal.ui.cuti.saldo.SaldoCutiActivity;
import id.masook.masookpersonal.ui.enrollUser.Enroll2DActivity;
import id.masook.masookpersonal.ui.enrollUser.EnrollUserActivity;
import id.masook.masookpersonal.ui.onboarding.OnBoardingActivity;
import id.masook.masookpersonal.ui.preferensi.PreferensiActivity;
import id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity;
import id.masook.masookpersonal.ui.presensi.selectLocation.SelectLocActivity;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import o6.C1504a;
import o6.C1505b;
import o6.C1506c;
import p6.C1591c;
import p6.C1595g;
import p6.C1596h;
import s0.C1690F;
import t6.C1741a;
import t6.C1742b;
import u6.C1777c;
import v6.p;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f420a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f421b;

    public /* synthetic */ a(Object obj, int i6) {
        this.f420a = i6;
        this.f421b = obj;
    }

    /* JADX WARNING: type inference failed for: r0v8, types: [I6.c, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v34, types: [java.lang.Object, n6.s] */
    public final void onClick(View view) {
        C1690F n5;
        Konfigurasi konfigurasi;
        Konfigurasi konfigurasi2;
        Konfigurasi konfigurasi3;
        Integer num;
        Integer num2;
        String str;
        String str2;
        Kuesioner kuesioner;
        Class<LoginActivity> cls = LoginActivity.class;
        Class<MainActivity> cls2 = MainActivity.class;
        String str3 = null;
        int i6 = 0;
        Object obj = this.f421b;
        switch (this.f420a) {
            case 0:
                d b9 = d.b();
                Integer cutiId = ((ItemDaftarCuti) obj).getCutiId();
                k.c(cutiId);
                b9.e(new p(cutiId.intValue()));
                return;
            case 1:
                AppCompatCheckBox appCompatCheckBox = ((e) obj).f658u.f16676t;
                appCompatCheckBox.setChecked(!appCompatCheckBox.isChecked());
                return;
            case 2:
                int i9 = SaldoCutiActivity.f17775G;
                ((SaldoCutiActivity) obj).onBackPressed();
                return;
            case 3:
                Dialog dialog = ((H6.p) obj).v0;
                if (dialog != null) {
                    dialog.dismiss();
                    return;
                }
                return;
            case 4:
                q qVar = (q) obj;
                Intent f9 = b.f(qVar.P(), cls2, new g[]{new g("internetAvailability", Boolean.TRUE)});
                f9.addFlags(32768);
                f9.addFlags(268435456);
                qVar.Y(f9);
                return;
            case 5:
                f fVar = new f();
                FragmentActivity l5 = ((I6.k) obj).l();
                if (l5 != null && (n5 = l5.n()) != null) {
                    fVar.f0(n5, "BottomSheetFragment");
                    return;
                }
                return;
            case 6:
                d b10 = d.b();
                ? obj2 = new Object();
                obj2.f2709a = (DataItemRiwayatPresensiByDate) obj;
                b10.e(obj2);
                return;
            case 7:
                int i10 = OnBoardingActivity.f17817F;
                OnBoardingActivity onBoardingActivity = (OnBoardingActivity) obj;
                M5.b bVar = onBoardingActivity.f17818B;
                if (bVar != null) {
                    SharedPreferences.Editor edit = bVar.f4130c.edit();
                    edit.putBoolean("finishGuide", true);
                    edit.apply();
                    onBoardingActivity.f17820D = onBoardingActivity.getIntent().getBooleanExtra("internetAvailability", false);
                    M5.b bVar2 = onBoardingActivity.f17818B;
                    if (bVar2 == null) {
                        k.m("sessionManager");
                        throw null;
                    } else if (bVar2.l()) {
                        Intent f10 = b.f(onBoardingActivity, cls2, new g[]{new g("internetAvailability", Boolean.valueOf(onBoardingActivity.f17820D))});
                        f10.addFlags(32768);
                        f10.addFlags(268435456);
                        onBoardingActivity.startActivity(f10);
                        onBoardingActivity.finish();
                        return;
                    } else {
                        Intent f11 = b.f(onBoardingActivity, cls, new g[]{new g("internetAvailability", Boolean.valueOf(onBoardingActivity.f17820D))});
                        f11.addFlags(32768);
                        f11.addFlags(268435456);
                        onBoardingActivity.startActivity(f11);
                        onBoardingActivity.finish();
                        return;
                    }
                } else {
                    k.m("sessionManager");
                    throw null;
                }
            case 8:
                K3.d dVar = (K3.d) obj;
                EditText editText = dVar.f3425i;
                if (editText != null) {
                    Editable text = editText.getText();
                    if (text != null) {
                        text.clear();
                    }
                    dVar.q();
                    return;
                }
                return;
            case 9:
                ((K3.k) obj).u();
                return;
            case 10:
                w wVar = (w) obj;
                EditText editText2 = wVar.f3523f;
                if (editText2 != null) {
                    int selectionEnd = editText2.getSelectionEnd();
                    EditText editText3 = wVar.f3523f;
                    if (editText3 == null || !(editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                        wVar.f3523f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    } else {
                        wVar.f3523f.setTransformationMethod((TransformationMethod) null);
                    }
                    if (selectionEnd >= 0) {
                        wVar.f3523f.setSelection(selectionEnd);
                    }
                    wVar.q();
                    return;
                }
                return;
            case 11:
                int i11 = PreferensiActivity.f17822E;
                ((PreferensiActivity) obj).onBackPressed();
                return;
            case 12:
                m mVar = (m) obj;
                User i12 = mVar.a0().i();
                Class<SelectLocActivity> cls3 = SelectLocActivity.class;
                Class<m> cls4 = m.class;
                if (i12 == null || (konfigurasi2 = i12.getKonfigurasi()) == null || !konfigurasi2.isSequentialActivity()) {
                    User i13 = mVar.a0().i();
                    if (i13 == null || (konfigurasi = i13.getKonfigurasi()) == null || !konfigurasi.isRadius()) {
                        W6.a.s(mVar.P(), A1.s("0", "0", "0", "0", (String) null));
                        return;
                    }
                    b.D(mVar.P(), cls3, new g[]{new g("internetAvailability", Boolean.valueOf(mVar.f4348u0)), new g("fromHistoryAktivitas", cls4.getSimpleName())});
                    return;
                }
                User i14 = mVar.a0().i();
                if (i14 == null || (konfigurasi3 = i14.getKonfigurasi()) == null || !konfigurasi3.isRadius()) {
                    b.D(mVar.P(), ScanAbsenUserActivity.class, new g[]{new g("internetAvailability", Boolean.valueOf(mVar.f4348u0))});
                    return;
                }
                b.D(mVar.P(), cls3, new g[]{new g("internetAvailability", Boolean.valueOf(mVar.f4348u0)), new g("fromHistoryAktivitas", cls4.getSimpleName())});
                return;
            case 13:
                Dialog dialog2 = ((P6.d) obj).v0;
                if (dialog2 != null) {
                    dialog2.dismiss();
                    return;
                }
                return;
            case 14:
                ((o) obj).h0();
                return;
            case 15:
                j jVar = (j) obj;
                Dialog dialog3 = jVar.v0;
                if (dialog3 != null) {
                    dialog3.dismiss();
                }
                Intent f12 = b.f(jVar.P(), cls2, new g[]{new g("internetAvailability", Boolean.valueOf(W6.a.f(jVar.R())))});
                f12.addFlags(32768);
                f12.addFlags(268435456);
                jVar.Y(f12);
                return;
            case 16:
                Dialog dialog4 = ((S6.a) obj).v0;
                if (dialog4 != null) {
                    dialog4.dismiss();
                    return;
                }
                return;
            case 17:
                com.google.android.material.datepicker.q qVar2 = (com.google.android.material.datepicker.q) obj;
                qVar2.Z0.setEnabled(qVar2.g0().d());
                qVar2.f14016X0.toggle();
                if (qVar2.f14005M0 != 1) {
                    i6 = 1;
                }
                qVar2.f14005M0 = i6;
                qVar2.n0(qVar2.f14016X0);
                qVar2.l0();
                return;
            case 18:
                int i15 = SuccessBuatSandiBaruActivity.f17681C;
                SuccessBuatSandiBaruActivity successBuatSandiBaruActivity = (SuccessBuatSandiBaruActivity) obj;
                Intent f13 = b.f(successBuatSandiBaruActivity, cls, new g[0]);
                f13.addFlags(32768);
                f13.addFlags(268435456);
                successBuatSandiBaruActivity.startActivity(f13);
                return;
            case 19:
                d b11 = d.b();
                L5.g gVar = (L5.g) obj;
                k.c(gVar);
                ? obj3 = new Object();
                obj3.f20945a = gVar;
                b11.e(obj3);
                return;
            case 20:
                C1504a aVar = (C1504a) obj;
                try {
                    Dialog dialog5 = aVar.v0;
                    if (dialog5 != null) {
                        dialog5.dismiss();
                    }
                    User i16 = aVar.g0().i();
                    if (i16 == null || !i16.is2dVerified()) {
                        FragmentActivity P9 = aVar.P();
                        User i17 = aVar.g0().i();
                        if (i17 != null) {
                            num = i17.getUserId();
                        } else {
                            num = null;
                        }
                        g gVar2 = new g("userId", String.valueOf(num));
                        Organisasi h5 = aVar.g0().h();
                        if (h5 != null) {
                            str3 = h5.getOrganisasiKode();
                        }
                        b.D(P9, EnrollUserActivity.class, new g[]{gVar2, new g("kodeOrganisasi", String.valueOf(str3))});
                        return;
                    }
                    b.D(aVar.P(), Enroll2DActivity.class, new g[0]);
                    return;
                } catch (Exception e9) {
                    e9.printStackTrace();
                    return;
                }
            case 21:
                Dialog dialog6 = ((C1505b) obj).v0;
                if (dialog6 != null) {
                    dialog6.dismiss();
                    return;
                }
                return;
            case 22:
                Dialog dialog7 = ((C1506c) obj).v0;
                if (dialog7 != null) {
                    dialog7.dismiss();
                    return;
                }
                return;
            case 23:
                Dialog dialog8 = ((o6.f) obj).v0;
                if (dialog8 != null) {
                    dialog8.dismiss();
                    return;
                }
                return;
            case 24:
                HashMap hashMap = new HashMap();
                C1591c cVar = (C1591c) obj;
                User i18 = cVar.i0().i();
                if (i18 != null) {
                    num2 = i18.getUserId();
                } else {
                    num2 = null;
                }
                hashMap.put("user_id", String.valueOf(num2));
                Organisasi h9 = cVar.i0().h();
                if (h9 != null) {
                    str = h9.getOrganisasiKode();
                } else {
                    str = null;
                }
                hashMap.put("kode_organisasi", String.valueOf(str));
                User i19 = cVar.i0().i();
                if (i19 == null || (kuesioner = i19.getKuesioner()) == null) {
                    str2 = null;
                } else {
                    str2 = kuesioner.getKode();
                }
                hashMap.put("kode_soal", String.valueOf(str2));
                for (Map.Entry entry : cVar.f22211F0.entrySet()) {
                    hashMap.put(entry.getKey(), entry.getValue());
                }
                C1596h h02 = cVar.h0();
                h02.getClass();
                C0966w.q(Q.g(h02), (i) null, (C0965v) null, new C1595g(h02, hashMap, (L7.d) null), 3);
                return;
            case 25:
                M5.b bVar3 = ((C1741a) obj).f23349B0;
                if (bVar3 != null) {
                    bVar3.m();
                    return;
                } else {
                    k.m("sessionManager");
                    throw null;
                }
            case 26:
                Dialog dialog9 = ((C1742b) obj).v0;
                if (dialog9 != null) {
                    dialog9.dismiss();
                    return;
                }
                return;
            case 27:
                Dialog dialog10 = ((C1777c) obj).v0;
                if (dialog10 != null) {
                    dialog10.dismiss();
                    return;
                }
                return;
            default:
                int i20 = ListDaftarAjuanActivity.f17694K;
                ((ListDaftarAjuanActivity) obj).onBackPressed();
                return;
        }
    }
}
