package g6;

import android.util.SparseIntArray;
import id.masook.personal.kotabaru.R;

public final class f0 extends e0 {

    /* renamed from: z  reason: collision with root package name */
    public static final SparseIntArray f16586z;

    /* renamed from: y  reason: collision with root package name */
    public long f16587y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16586z = sparseIntArray;
        sparseIntArray.put(R.id.ivIllustrasiNotifikasiEnroll2D, 1);
        sparseIntArray.put(R.id.ivCloseNotifikasiEnroll2D, 2);
        sparseIntArray.put(R.id.tvTitleNotifikasiEnroll2D, 3);
        sparseIntArray.put(R.id.tvDeskripsiNotifikasiEnroll2D, 4);
        sparseIntArray.put(R.id.llcButtonsContainer, 5);
        sparseIntArray.put(R.id.btnSkipEnrollment2D, 6);
        sparseIntArray.put(R.id.btnNextEnrollment2D, 7);
    }

    public final void A() {
        synchronized (this) {
            this.f16587y = 1;
        }
        D();
    }

    public final void v() {
        synchronized (this) {
            this.f16587y = 0;
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16587y != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
