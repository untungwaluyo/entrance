package g6;

import android.util.SparseIntArray;
import id.masook.personal.kotabaru.R;

public final class t0 extends s0 {

    /* renamed from: A  reason: collision with root package name */
    public static final SparseIntArray f16744A;

    /* renamed from: z  reason: collision with root package name */
    public long f16745z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16744A = sparseIntArray;
        sparseIntArray.put(R.id.circularProgressBar, 1);
        sparseIntArray.put(R.id.tvPercentKuesioner, 2);
        sparseIntArray.put(R.id.tvtitleKuesioner, 3);
        sparseIntArray.put(R.id.tvDescKuesioner, 4);
        sparseIntArray.put(R.id.tvTenggat, 5);
    }

    public final void A() {
        synchronized (this) {
            this.f16745z = 2;
        }
        D();
    }

    public final void v() {
        synchronized (this) {
            this.f16745z = 0;
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16745z != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
