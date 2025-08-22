package F6;

import android.view.View;
import com.google.android.material.textfield.TextInputEditText;
import g6.O;
import kotlin.jvm.internal.k;

public final /* synthetic */ class b implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1335a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f1336b;

    public /* synthetic */ b(e eVar, int i6) {
        this.f1335a = i6;
        this.f1336b = eVar;
    }

    public final void onFocusChange(View view, boolean z9) {
        switch (this.f1335a) {
            case 0:
                e eVar = this.f1336b;
                O o5 = eVar.f1342C0;
                k.c(o5);
                o5.f16456v.setShowSoftInputOnFocus(false);
                if (z9) {
                    O o9 = eVar.f1342C0;
                    k.c(o9);
                    TextInputEditText textInputEditText = o9.f16456v;
                    k.e(textInputEditText, "etTanggalAwal");
                    eVar.j0(textInputEditText);
                    return;
                }
                return;
            default:
                e eVar2 = this.f1336b;
                O o10 = eVar2.f1342C0;
                k.c(o10);
                o10.f16455u.setShowSoftInputOnFocus(false);
                if (z9) {
                    O o11 = eVar2.f1342C0;
                    k.c(o11);
                    TextInputEditText textInputEditText2 = o11.f16455u;
                    k.e(textInputEditText2, "etTanggalAkhir");
                    eVar2.j0(textInputEditText2);
                    return;
                }
                return;
        }
    }
}
