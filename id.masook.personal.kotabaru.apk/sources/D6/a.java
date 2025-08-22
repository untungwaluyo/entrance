package D6;

import A1.c;
import L8.d;
import V3.b;
import android.app.Dialog;
import android.view.View;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.recyclerview.widget.RecyclerView;
import d8.l;
import g6.K;
import id.masook.masookpersonal.data.remote.models.cuti.DataKategori;
import id.masook.personal.kotabaru.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.k;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f646a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f647b;

    public /* synthetic */ a(c cVar, int i6) {
        this.f646a = i6;
        this.f647b = cVar;
    }

    public final void onClick(View view) {
        switch (this.f646a) {
            case 0:
                c cVar = this.f647b;
                cVar.f655G0.clear();
                K k2 = cVar.f651C0;
                k.c(k2);
                RecyclerView recyclerView = k2.f16436w;
                k.e(recyclerView, "rvKategoriCuti");
                int i6 = 0;
                while (i6 < recyclerView.getChildCount()) {
                    int i9 = i6 + 1;
                    View childAt = recyclerView.getChildAt(i6);
                    if (childAt != null) {
                        ((AppCompatCheckBox) childAt.findViewById(R.id.cbJenisCuti)).setChecked(false);
                        i6 = i9;
                    } else {
                        throw new IndexOutOfBoundsException();
                    }
                }
                return;
            case 1:
                HashMap hashMap = new HashMap();
                c cVar2 = this.f647b;
                Iterator it = cVar2.h0().f().entrySet().iterator();
                while (true) {
                    int i10 = 0;
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        String str = (String) entry.getKey();
                        String str2 = (String) entry.getValue();
                        if (l.D(str, "cuti_kategori_id", false)) {
                            cVar2.h0().f().remove(str);
                        } else {
                            hashMap.put(str, str2);
                        }
                    } else {
                        Iterator it2 = cVar2.f655G0.iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            int i11 = i10 + 1;
                            if (i10 >= 0) {
                                hashMap.put(c.g(i10, "cuti_kategori_id[", "]"), String.valueOf(((DataKategori) next).getCutiKategoriId()));
                                i10 = i11;
                            } else {
                                b.K();
                                throw null;
                            }
                        }
                        cVar2.h0().s(hashMap);
                        d b9 = d.b();
                        cVar2.h0().f();
                        b9.e(new Object());
                        Dialog dialog = cVar2.v0;
                        if (dialog != null) {
                            dialog.dismiss();
                            return;
                        }
                        return;
                    }
                }
            default:
                Dialog dialog2 = this.f647b.v0;
                if (dialog2 != null) {
                    dialog2.dismiss();
                    return;
                }
                return;
        }
    }
}
