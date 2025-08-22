package k6;

import H7.g;
import L7.d;
import L7.i;
import V3.b;
import W6.a;
import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.view.View;
import androidx.lifecycle.Q;
import com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton;
import com.google.android.material.textfield.TextInputEditText;
import d8.l;
import f8.C0965v;
import f8.C0966w;
import g6.C0981a;
import id.masook.masookpersonal.ui.aktivasi.AktivasiAkunActivity;
import id.masook.masookpersonal.ui.auth.LoginActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;

/* renamed from: k6.b  reason: case insensitive filesystem */
public final /* synthetic */ class C1366b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20236a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AktivasiAkunActivity f20237b;

    public /* synthetic */ C1366b(AktivasiAkunActivity aktivasiAkunActivity, int i6) {
        this.f20236a = i6;
        this.f20237b = aktivasiAkunActivity;
    }

    public final void onClick(View view) {
        AktivasiAkunActivity aktivasiAkunActivity = this.f20237b;
        switch (this.f20236a) {
            case 0:
                C0981a aVar = aktivasiAkunActivity.f17652C;
                if (aVar != null) {
                    Editable text = ((TextInputEditText) aVar.j).getText();
                    if (text == null || l.N(text)) {
                        Context applicationContext = aktivasiAkunActivity.getApplicationContext();
                        k.e(applicationContext, "getApplicationContext(...)");
                        String string = aktivasiAkunActivity.getString(R.string.username_form_required);
                        k.e(string, "getString(...)");
                        a.g(applicationContext, string);
                        return;
                    }
                    C0981a aVar2 = aktivasiAkunActivity.f17652C;
                    if (aVar2 != null) {
                        Editable text2 = ((TextInputEditText) aVar2.f16520h).getText();
                        if (text2 == null || l.N(text2)) {
                            Context applicationContext2 = aktivasiAkunActivity.getApplicationContext();
                            k.e(applicationContext2, "getApplicationContext(...)");
                            String string2 = aktivasiAkunActivity.getString(R.string.password_form_required);
                            k.e(string2, "getString(...)");
                            a.g(applicationContext2, string2);
                            return;
                        }
                        C0981a aVar3 = aktivasiAkunActivity.f17652C;
                        if (aVar3 != null) {
                            Editable text3 = ((TextInputEditText) aVar3.f16521i).getText();
                            if (text3 == null || l.N(text3)) {
                                Context applicationContext3 = aktivasiAkunActivity.getApplicationContext();
                                k.e(applicationContext3, "getApplicationContext(...)");
                                String string3 = aktivasiAkunActivity.getString(R.string.password_confirmation_form_required);
                                k.e(string3, "getString(...)");
                                a.g(applicationContext3, string3);
                                return;
                            }
                            C0981a aVar4 = aktivasiAkunActivity.f17652C;
                            if (aVar4 != null) {
                                String valueOf = String.valueOf(((TextInputEditText) aVar4.f16520h).getText());
                                C0981a aVar5 = aktivasiAkunActivity.f17652C;
                                if (aVar5 == null) {
                                    k.m("binding");
                                    throw null;
                                } else if (!valueOf.equals(String.valueOf(((TextInputEditText) aVar5.f16521i).getText()))) {
                                    Context applicationContext4 = aktivasiAkunActivity.getApplicationContext();
                                    k.e(applicationContext4, "getApplicationContext(...)");
                                    String string4 = aktivasiAkunActivity.getString(R.string.password_confirmation_form_not_match);
                                    k.e(string4, "getString(...)");
                                    a.g(applicationContext4, string4);
                                    return;
                                } else {
                                    String str = aktivasiAkunActivity.f17655F;
                                    if (str == null || l.N(str)) {
                                        Context applicationContext5 = aktivasiAkunActivity.getApplicationContext();
                                        k.e(applicationContext5, "getApplicationContext(...)");
                                        String string5 = aktivasiAkunActivity.getString(R.string.token_not_found);
                                        k.e(string5, "getString(...)");
                                        a.g(applicationContext5, string5);
                                        aktivasiAkunActivity.finish();
                                        return;
                                    }
                                    C0981a aVar6 = aktivasiAkunActivity.f17652C;
                                    if (aVar6 != null) {
                                        ((CircularProgressButton) aVar6.f16518f).f();
                                        C1370f fVar = (C1370f) aktivasiAkunActivity.f17654E.getValue();
                                        C0981a aVar7 = aktivasiAkunActivity.f17652C;
                                        if (aVar7 != null) {
                                            String valueOf2 = String.valueOf(((TextInputEditText) aVar7.j).getText());
                                            C0981a aVar8 = aktivasiAkunActivity.f17652C;
                                            if (aVar8 != null) {
                                                String valueOf3 = String.valueOf(((TextInputEditText) aVar8.f16520h).getText());
                                                C0981a aVar9 = aktivasiAkunActivity.f17652C;
                                                if (aVar9 != null) {
                                                    String valueOf4 = String.valueOf(((TextInputEditText) aVar9.f16521i).getText());
                                                    String valueOf5 = String.valueOf(aktivasiAkunActivity.f17655F);
                                                    fVar.getClass();
                                                    C0966w.q(Q.g(fVar), (i) null, (C0965v) null, new C1368d(fVar, valueOf2, valueOf3, valueOf4, valueOf5, (d) null), 3);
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
                            } else {
                                k.m("binding");
                                throw null;
                            }
                        } else {
                            k.m("binding");
                            throw null;
                        }
                    } else {
                        k.m("binding");
                        throw null;
                    }
                } else {
                    k.m("binding");
                    throw null;
                }
            default:
                int i6 = AktivasiAkunActivity.f17650G;
                Intent f9 = b.f(aktivasiAkunActivity, LoginActivity.class, new g[0]);
                f9.addFlags(32768);
                f9.addFlags(268435456);
                aktivasiAkunActivity.startActivity(f9);
                return;
        }
    }
}
