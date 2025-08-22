package g6;

import android.util.SparseIntArray;
import id.masook.personal.kotabaru.R;

public final class L extends K {

    /* renamed from: B  reason: collision with root package name */
    public static final SparseIntArray f16438B;

    /* renamed from: A  reason: collision with root package name */
    public long f16439A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16438B = sparseIntArray;
        sparseIntArray.put(R.id.llcContainer, 1);
        sparseIntArray.put(R.id.clHeaderContainer, 2);
        sparseIntArray.put(R.id.ivClose, 3);
        sparseIntArray.put(R.id.tvHeaderTitle, 4);
        sparseIntArray.put(R.id.tvResetFilter, 5);
        sparseIntArray.put(R.id.rvKategoriCuti, 6);
        sparseIntArray.put(R.id.tvNoDataWarning, 7);
        sparseIntArray.put(R.id.pgJenisCuti, 8);
        sparseIntArray.put(R.id.btnTerapkan, 9);
    }

    public final void A() {
        synchronized (this) {
            this.f16439A = 1;
        }
        D();
    }

    public final void v() {
        synchronized (this) {
            this.f16439A = 0;
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16439A != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
