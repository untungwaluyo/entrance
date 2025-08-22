package F6;

import L8.d;
import W6.a;
import android.app.Dialog;
import android.text.Editable;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import d8.l;
import g6.O;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import org.joda.time.DateTime;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1337a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f1338b;

    public /* synthetic */ c(e eVar, int i6) {
        this.f1337a = i6;
        this.f1338b = eVar;
    }

    public final void onClick(View view) {
        switch (this.f1337a) {
            case 0:
                e eVar = this.f1338b;
                O o5 = eVar.f1342C0;
                k.c(o5);
                RadioGroup radioGroup = o5.f16452B;
                k.e(radioGroup, "rgTanggalCuti");
                int i6 = 0;
                while (i6 < radioGroup.getChildCount()) {
                    int i9 = i6 + 1;
                    View childAt = radioGroup.getChildAt(i6);
                    if (childAt != null) {
                        if (childAt instanceof RadioButton) {
                            ((RadioButton) childAt).setChecked(false);
                        }
                        i6 = i9;
                    } else {
                        throw new IndexOutOfBoundsException();
                    }
                }
                HashMap hashMap = new HashMap();
                for (Map.Entry entry : eVar.h0().f().entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    if (l.D(str, "tgl_awal", false) || l.D(str, "tgl_akhir", false) || l.D(str, "tipeFilterTanggal", false)) {
                        eVar.h0().f().remove(str);
                    } else {
                        hashMap.put(str, str2);
                    }
                }
                eVar.h0().s(hashMap);
                return;
            case 1:
                e eVar2 = this.f1338b;
                O o9 = eVar2.f1342C0;
                k.c(o9);
                String str3 = null;
                if (o9.f16459z.isChecked()) {
                    eVar2.f1345F0 = new f(eVar2.f1347H0, eVar2.f1348I0);
                    eVar2.g0().f1349b.k(2);
                } else {
                    O o10 = eVar2.f1342C0;
                    k.c(o10);
                    if (o10.f16458y.isChecked()) {
                        String g5 = new DateTime().k(30).g("yyyy-MM-dd");
                        k.e(g5, "toString(...)");
                        String g9 = new DateTime().g("yyyy-MM-dd");
                        k.e(g9, "toString(...)");
                        eVar2.f1345F0 = new f(g5, g9);
                        eVar2.g0().f1349b.k(1);
                    } else {
                        eVar2.f1345F0 = null;
                        eVar2.g0().f1349b.k(0);
                    }
                }
                HashMap hashMap2 = new HashMap();
                for (Map.Entry entry2 : eVar2.h0().f().entrySet()) {
                    String str4 = (String) entry2.getKey();
                    String str5 = (String) entry2.getValue();
                    if (l.D(str4, "tgl_awal", false) || l.D(str4, "tgl_akhir", false)) {
                        eVar2.h0().f().remove(str4);
                    } else {
                        hashMap2.put(str4, str5);
                    }
                }
                hashMap2.put("tipeFilterTanggal", String.valueOf(eVar2.f1346G0));
                f fVar = eVar2.f1345F0;
                if (fVar != null) {
                    hashMap2.put("tgl_awal", String.valueOf(fVar.b()));
                    f fVar2 = eVar2.f1345F0;
                    if (fVar2 != null) {
                        str3 = fVar2.a();
                    }
                    hashMap2.put("tgl_akhir", String.valueOf(str3));
                } else {
                    hashMap2.remove("tipeFilterTanggal");
                    hashMap2.remove("tgl_awal");
                    hashMap2.remove("tgl_akhir");
                }
                eVar2.h0().s(hashMap2);
                O o11 = eVar2.f1342C0;
                k.c(o11);
                if (o11.f16459z.isChecked()) {
                    O o12 = eVar2.f1342C0;
                    k.c(o12);
                    Editable text = o12.f16456v.getText();
                    if (text == null || l.N(text)) {
                        O o13 = eVar2.f1342C0;
                        k.c(o13);
                        Editable text2 = o13.f16455u.getText();
                        if (text2 == null || l.N(text2)) {
                            a.g(eVar2.R(), "Harap Pilih tanggal mulai dan tanggal akhir dahulu!");
                            return;
                        }
                    }
                }
                d b9 = d.b();
                eVar2.h0().f();
                b9.e(new Object());
                Dialog dialog = eVar2.v0;
                if (dialog != null) {
                    dialog.dismiss();
                    return;
                }
                return;
            default:
                Dialog dialog2 = this.f1338b.v0;
                if (dialog2 != null) {
                    dialog2.dismiss();
                    return;
                }
                return;
        }
    }
}
