package g6;

import L5.i;
import W6.e;
import android.util.SparseIntArray;
import android.widget.TextView;
import id.masook.masookpersonal.data.remote.models.AktivitasPresensiManual;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;

public final class B0 extends A0 {

    /* renamed from: D  reason: collision with root package name */
    public static final SparseIntArray f16360D;

    /* renamed from: C  reason: collision with root package name */
    public long f16361C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16360D = sparseIntArray;
        sparseIntArray.put(R.id.vUnderline, 6);
        sparseIntArray.put(R.id.ll_aktivitas, 7);
        sparseIntArray.put(R.id.fab_tambah_aktivitas, 8);
    }

    public final void A() {
        synchronized (this) {
            this.f16361C = 8;
        }
        D();
    }

    public final void v() {
        long j;
        String str;
        i iVar;
        synchronized (this) {
            j = this.f16361C;
            this.f16361C = 0;
        }
        AktivitasPresensiManual aktivitasPresensiManual = this.f16346B;
        String str2 = null;
        int i6 = ((j & 12) > 0 ? 1 : ((j & 12) == 0 ? 0 : -1));
        if (i6 != 0) {
            if (aktivitasPresensiManual != null) {
                iVar = aktivitasPresensiManual.getPresensiManual();
            } else {
                iVar = null;
            }
            if (iVar != null) {
                String str3 = iVar.j;
                str2 = iVar.f3792i;
                str = str3;
            } else {
                str = null;
            }
        } else {
            iVar = null;
            str = null;
        }
        if (i6 != 0) {
            e.k(this.f16349v, str2);
            TextView textView = this.f16350w;
            k.f(textView, "view");
            k.f(iVar, "data");
            textView.setText("Lokasi: " + iVar.f3788e + ", " + iVar.f3789f);
            e.h(this.x, str2);
            e.n(this.f16351y, str);
            TextView textView2 = this.f16352z;
            k.f(textView2, "view");
            String str4 = iVar.f3787d;
            if (str4 != null) {
                switch (str4.hashCode()) {
                    case -1314275444:
                        if (str4.equals("dinas-luar")) {
                            textView2.setText("Dinas Luar");
                            textView2.setBackground(K.e.e(textView2.getContext(), R.drawable.bg_dl_rounded_fill));
                            return;
                        }
                        return;
                    case 117618:
                        if (str4.equals("wfa")) {
                            textView2.setText("WFA");
                            textView2.setBackground(K.e.e(textView2.getContext(), R.drawable.bg_wfh_rounded_fill));
                            return;
                        }
                        return;
                    case 117625:
                        if (str4.equals("wfh")) {
                            textView2.setText("WFH");
                            textView2.setBackground(K.e.e(textView2.getContext(), R.drawable.bg_wfh_rounded_fill));
                            return;
                        }
                        return;
                    case 117632:
                        if (str4.equals("wfo")) {
                            textView2.setText("WFO");
                            textView2.setBackground(K.e.e(textView2.getContext(), R.drawable.bg_wfo_rounded_fill));
                            return;
                        }
                        return;
                    default:
                        return;
                }
            }
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16361C != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
