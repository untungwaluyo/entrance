package g6;

import android.util.SparseIntArray;
import id.masook.personal.kotabaru.R;

public final class N extends M {

    /* renamed from: D  reason: collision with root package name */
    public static final SparseIntArray f16448D;

    /* renamed from: C  reason: collision with root package name */
    public long f16449C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16448D = sparseIntArray;
        sparseIntArray.put(R.id.llcContainer, 1);
        sparseIntArray.put(R.id.clHeaderContainer, 2);
        sparseIntArray.put(R.id.ivClose, 3);
        sparseIntArray.put(R.id.tvHeaderTitle, 4);
        sparseIntArray.put(R.id.tvResetFilter, 5);
        sparseIntArray.put(R.id.rgStatusCuti, 6);
        sparseIntArray.put(R.id.rbDiajukan, 7);
        sparseIntArray.put(R.id.rbDisetujui, 8);
        sparseIntArray.put(R.id.rbDitolak, 9);
        sparseIntArray.put(R.id.rbDibatalkan, 10);
        sparseIntArray.put(R.id.btnTerapkan, 11);
    }

    public final void A() {
        synchronized (this) {
            this.f16449C = 1;
        }
        D();
    }

    public final void v() {
        synchronized (this) {
            this.f16449C = 0;
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16449C != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
