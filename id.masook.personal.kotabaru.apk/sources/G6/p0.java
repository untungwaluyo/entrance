package g6;

import B8.g;
import android.util.SparseIntArray;
import id.masook.masookpersonal.data.remote.models.cuti.DataKategori;
import id.masook.personal.kotabaru.R;

public final class p0 extends o0 {

    /* renamed from: z  reason: collision with root package name */
    public static final SparseIntArray f16689z;

    /* renamed from: y  reason: collision with root package name */
    public long f16690y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16689z = sparseIntArray;
        sparseIntArray.put(R.id.cbJenisCuti, 2);
        sparseIntArray.put(R.id.vDivider, 3);
    }

    public final void A() {
        synchronized (this) {
            this.f16690y = 2;
        }
        D();
    }

    public final void v() {
        long j;
        String str;
        synchronized (this) {
            j = this.f16690y;
            this.f16690y = 0;
        }
        DataKategori dataKategori = this.f16679w;
        int i6 = ((j & 3) > 0 ? 1 : ((j & 3) == 0 ? 0 : -1));
        if (i6 == 0 || dataKategori == null) {
            str = null;
        } else {
            str = dataKategori.getNama();
        }
        if (i6 != 0) {
            g.t(this.f16678v, str);
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16690y != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
