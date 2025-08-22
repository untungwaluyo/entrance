package g6;

import H0.H;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import d8.l;
import id.masook.masookpersonal.data.remote.models.Kuesioner;
import id.masook.masookpersonal.data.remote.models.KuesionerItems;
import id.masook.personal.kotabaru.R;
import java.util.List;
import kotlin.jvm.internal.k;
import p6.C1599k;

public final class S extends Q {

    /* renamed from: B  reason: collision with root package name */
    public static final SparseIntArray f16468B;

    /* renamed from: A  reason: collision with root package name */
    public long f16469A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16468B = sparseIntArray;
        sparseIntArray.put(R.id.topIndicator, 3);
        sparseIntArray.put(R.id.svKuesionerContainer, 4);
        sparseIntArray.put(R.id.pbKuesioner, 5);
        sparseIntArray.put(R.id.btnLanjutPresensi, 6);
    }

    public final void A() {
        synchronized (this) {
            this.f16469A = 2;
        }
        D();
    }

    /* JADX WARNING: type inference failed for: r7v4, types: [p6.k, H0.H, H0.O] */
    public final void v() {
        long j;
        List<KuesionerItems> list;
        String str;
        synchronized (this) {
            j = this.f16469A;
            this.f16469A = 0;
        }
        Kuesioner kuesioner = this.f16467y;
        int i6 = ((j & 3) > 0 ? 1 : ((j & 3) == 0 ? 0 : -1));
        if (i6 == 0 || kuesioner == null) {
            str = null;
            list = null;
        } else {
            str = kuesioner.getJudul();
            list = kuesioner.getItems();
        }
        if (i6 != 0) {
            LinearLayoutCompat linearLayoutCompat = this.f16465v;
            k.f(linearLayoutCompat, "view");
            Object systemService = linearLayoutCompat.getContext().getSystemService("layout_inflater");
            k.d(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
            LayoutInflater layoutInflater = (LayoutInflater) systemService;
            if (list != null && !list.isEmpty()) {
                for (KuesionerItems kuesionerItems : list) {
                    View inflate = layoutInflater.inflate(R.layout.layout_pertanyaan_kuesioner, (ViewGroup) null);
                    k.d(inflate, "null cannot be cast to non-null type androidx.appcompat.widget.LinearLayoutCompat");
                    LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) inflate;
                    ((TextView) linearLayoutCompat2.findViewById(R.id.tvPertanyaan)).setText(kuesionerItems.getPertanyaan());
                    ? h5 = new H(C1599k.f22235h);
                    h5.f22236e = kuesionerItems;
                    RecyclerView recyclerView = (RecyclerView) linearLayoutCompat2.findViewById(R.id.rvPilihanJawaban);
                    recyclerView.setLayoutManager(new GridLayoutManager());
                    recyclerView.setAdapter(h5);
                    h5.k(kuesionerItems.getPilihan());
                    linearLayoutCompat.addView(linearLayoutCompat2);
                }
            }
            TextView textView = this.x;
            k.f(textView, "view");
            if (str == null || l.N(str)) {
                textView.setVisibility(8);
                return;
            }
            textView.setText(str);
            textView.setVisibility(0);
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16469A != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
