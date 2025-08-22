package N6;

import D8.a;
import H7.g;
import L7.d;
import L7.i;
import V3.b;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import androidx.lifecycle.Q;
import f8.C0965v;
import f8.C0966w;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.ui.MainActivity;
import id.masook.masookpersonal.ui.webview.WebviewActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;

public final /* synthetic */ class p implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4351a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ s f4352b;

    public /* synthetic */ p(s sVar, int i6) {
        this.f4351a = i6;
        this.f4352b = sVar;
    }

    public final void onClick(View view) {
        String str;
        String str2;
        String str3;
        String str4;
        Integer num;
        Integer userId;
        s sVar = this.f4352b;
        switch (this.f4351a) {
            case 0:
                if (sVar.h0().g() != null) {
                    sVar.h0().v("tambahAktivitasFragment");
                    sVar.Y(new Intent(sVar.P(), WebviewActivity.class));
                    sVar.P().finish();
                    return;
                }
                Intent f9 = b.f(sVar.P(), MainActivity.class, new g[]{new g("internetAvailability", Boolean.valueOf(sVar.f4361F0)), new g("openPage", "historyPage")});
                f9.addFlags(32768);
                f9.addFlags(268435456);
                sVar.Y(f9);
                return;
            default:
                sVar.P().getWindow().setFlags(16, 16);
                Bundle bundle = sVar.f23095g;
                if (bundle != null) {
                    str = bundle.getString("isManual");
                } else {
                    str = null;
                }
                sVar.f4366K0 = String.valueOf(str);
                Bundle bundle2 = sVar.f23095g;
                if (bundle2 != null) {
                    str2 = bundle2.getString("lokasiId");
                } else {
                    str2 = null;
                }
                sVar.f4363H0 = String.valueOf(str2);
                Bundle bundle3 = sVar.f23095g;
                if (bundle3 != null) {
                    str3 = bundle3.getString("presensiId");
                } else {
                    str3 = null;
                }
                sVar.f4364I0 = String.valueOf(str3);
                Bundle bundle4 = sVar.f23095g;
                if (bundle4 != null) {
                    str4 = bundle4.getString("presensiManualId");
                } else {
                    str4 = null;
                }
                sVar.f4365J0 = String.valueOf(str4);
                User i6 = sVar.h0().i();
                if (i6 != null) {
                    num = i6.getUserId();
                } else {
                    num = null;
                }
                String valueOf = String.valueOf(num);
                a aVar = sVar.f4358C0;
                k.c(aVar);
                sVar.f4362G0 = new L5.a((Long) null, valueOf, ((EditText) aVar.f674f).getText().toString(), sVar.f4367L0, sVar.f4363H0, (String) null, sVar.f4365J0, sVar.f4366K0);
                a aVar2 = sVar.f4358C0;
                k.c(aVar2);
                Editable text = ((EditText) aVar2.f674f).getText();
                k.e(text, "getText(...)");
                if (text.length() <= 0) {
                    Context R4 = sVar.R();
                    String r7 = sVar.r(R.string.emptyAktivitasWarning);
                    k.e(r7, "getString(...)");
                    W6.a.g(R4, r7);
                    return;
                } else if (k.a(sVar.f4366K0, "1")) {
                    h g0 = sVar.g0();
                    L5.a aVar3 = sVar.f4362G0;
                    if (aVar3 != null) {
                        g0.getClass();
                        try {
                            C0966w.q(Q.g(g0), (i) null, (C0965v) null, new g(g0, aVar3, (d) null), 3);
                            return;
                        } catch (Exception e9) {
                            e9.printStackTrace();
                            return;
                        }
                    } else {
                        k.m("aktivitasManual");
                        throw null;
                    }
                } else {
                    User i9 = sVar.h0().i();
                    if (i9 != null && (userId = i9.getUserId()) != null) {
                        int intValue = userId.intValue();
                        h g02 = sVar.g0();
                        String valueOf2 = String.valueOf(intValue);
                        String str5 = sVar.f4367L0;
                        a aVar4 = sVar.f4358C0;
                        k.c(aVar4);
                        String obj = ((EditText) aVar4.f674f).getText().toString();
                        String str6 = sVar.f4363H0;
                        String str7 = sVar.f4364I0;
                        String str8 = sVar.f4365J0;
                        g02.getClass();
                        k.f(valueOf2, "userId");
                        k.f(str5, "waktu");
                        k.f(obj, "aktivitas");
                        C0966w.q(Q.g(g02), (i) null, (C0965v) null, new f(g02, valueOf2, str5, obj, str6, str7, str8, (d) null), 3);
                        return;
                    }
                    return;
                }
        }
    }
}
