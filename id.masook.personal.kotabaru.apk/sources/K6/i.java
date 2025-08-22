package k6;

import D8.a;
import L7.d;
import android.content.Context;
import android.text.Editable;
import android.view.View;
import androidx.lifecycle.Q;
import com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton;
import com.google.android.material.textfield.TextInputEditText;
import d8.l;
import f8.C0965v;
import f8.C0966w;
import id.masook.masookpersonal.ui.aktivasi.AktivasiTokenActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;

public final /* synthetic */ class i implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20261a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AktivasiTokenActivity f20262b;

    public /* synthetic */ i(AktivasiTokenActivity aktivasiTokenActivity, int i6) {
        this.f20261a = i6;
        this.f20262b = aktivasiTokenActivity;
    }

    public final void onClick(View view) {
        AktivasiTokenActivity aktivasiTokenActivity = this.f20262b;
        switch (this.f20261a) {
            case 0:
                a aVar = aktivasiTokenActivity.f17658C;
                if (aVar != null) {
                    Editable text = ((TextInputEditText) aVar.f673e).getText();
                    if (text == null || l.N(text)) {
                        Context applicationContext = aktivasiTokenActivity.getApplicationContext();
                        k.e(applicationContext, "getApplicationContext(...)");
                        String string = aktivasiTokenActivity.getString(R.string.token_form_required);
                        k.e(string, "getString(...)");
                        W6.a.g(applicationContext, string);
                        return;
                    }
                    a aVar2 = aktivasiTokenActivity.f17658C;
                    if (aVar2 != null) {
                        ((CircularProgressButton) aVar2.f672d).f();
                        C1370f fVar = (C1370f) aktivasiTokenActivity.f17660E.getValue();
                        a aVar3 = aktivasiTokenActivity.f17658C;
                        if (aVar3 != null) {
                            String valueOf = String.valueOf(((TextInputEditText) aVar3.f673e).getText());
                            fVar.getClass();
                            C0966w.q(Q.g(fVar), (L7.i) null, (C0965v) null, new C1369e(fVar, valueOf, (d) null), 3);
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
            default:
                int i6 = AktivasiTokenActivity.f17656F;
                aktivasiTokenActivity.onBackPressed();
                return;
        }
    }
}
