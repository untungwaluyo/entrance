package w6;

import G6.b;
import android.widget.SearchView;
import d8.l;
import id.masook.masookpersonal.data.remote.models.cuti.DataDaftarAjuan;
import id.masook.masookpersonal.ui.cuti.daftarAjuan.ListDaftarAjuanActivity;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import p.L0;

/* renamed from: w6.c  reason: case insensitive filesystem */
public final class C1833c implements L0, SearchView.OnQueryTextListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ListDaftarAjuanActivity f23929a;

    public C1833c(ListDaftarAjuanActivity listDaftarAjuanActivity) {
        this.f23929a = listDaftarAjuanActivity;
    }

    public final boolean onQueryTextChange(String str) {
        if (str != null && !str.equals("")) {
            ListDaftarAjuanActivity listDaftarAjuanActivity = this.f23929a;
            b bVar = listDaftarAjuanActivity.f17699F;
            if (bVar != null) {
                ArrayList arrayList = listDaftarAjuanActivity.f17700G;
                k.f(arrayList, "list");
                if (!l.N(str)) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object next : arrayList) {
                        String nama = ((DataDaftarAjuan) next).getNama();
                        k.c(nama);
                        if (l.D(nama, str, true)) {
                            arrayList2.add(next);
                        }
                    }
                    arrayList = arrayList2;
                }
                bVar.k(arrayList);
            } else {
                k.m("cutiAdapter");
                throw null;
            }
        }
        return true;
    }

    public final boolean onQueryTextSubmit(String str) {
        return true;
    }
}
