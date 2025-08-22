package E6;

import L8.d;
import android.app.Dialog;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import d8.l;
import g6.M;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.k;

public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1029a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f1030b;

    public /* synthetic */ b(c cVar, int i6) {
        this.f1029a = i6;
        this.f1030b = cVar;
    }

    public final void onClick(View view) {
        switch (this.f1029a) {
            case 0:
                c cVar = this.f1030b;
                M m4 = cVar.f1032C0;
                k.c(m4);
                RadioGroup radioGroup = m4.f16447z;
                k.e(radioGroup, "rgStatusCuti");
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
                cVar.f1033D0 = null;
                HashMap hashMap = new HashMap();
                for (Map.Entry entry : cVar.g0().f().entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    if (l.D(str, "k_status[0]", false)) {
                        cVar.g0().f().remove(str);
                    } else {
                        hashMap.put(str, str2);
                    }
                }
                cVar.g0().s(hashMap);
                return;
            case 1:
                HashMap hashMap2 = new HashMap();
                c cVar2 = this.f1030b;
                for (Map.Entry entry2 : cVar2.g0().f().entrySet()) {
                    String str3 = (String) entry2.getKey();
                    String str4 = (String) entry2.getValue();
                    if (l.D(str3, "k_status", false)) {
                        cVar2.g0().f().remove(str3);
                    } else {
                        hashMap2.put(str3, str4);
                    }
                }
                String str5 = cVar2.f1033D0;
                if (str5 != null) {
                    hashMap2.put("k_status[0]", str5);
                }
                cVar2.g0().s(hashMap2);
                d b9 = d.b();
                cVar2.g0().f();
                b9.e(new Object());
                Dialog dialog = cVar2.v0;
                if (dialog != null) {
                    dialog.dismiss();
                    return;
                }
                return;
            default:
                Dialog dialog2 = this.f1030b.v0;
                if (dialog2 != null) {
                    dialog2.dismiss();
                    return;
                }
                return;
        }
    }
}
