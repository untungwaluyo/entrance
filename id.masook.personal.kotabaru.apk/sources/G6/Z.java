package g6;

import android.util.SparseIntArray;
import id.masook.personal.kotabaru.R;

public final class Z extends Y {

    /* renamed from: z  reason: collision with root package name */
    public static final SparseIntArray f16511z;

    /* renamed from: y  reason: collision with root package name */
    public long f16512y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16511z = sparseIntArray;
        sparseIntArray.put(R.id.ivIllustrasiNotifikasiInfoLayananGratis, 1);
        sparseIntArray.put(R.id.ivCloseNotifikasiInfoLayananGratis, 2);
        sparseIntArray.put(R.id.tvTitleNotifikasInfoLayananGratis, 3);
        sparseIntArray.put(R.id.tvDeskripsiNotifikasInfoLayananGratis, 4);
        sparseIntArray.put(R.id.btnNotifikasiLayananGratis, 5);
    }

    public final void A() {
        synchronized (this) {
            this.f16512y = 1;
        }
        D();
    }

    public final void v() {
        synchronized (this) {
            this.f16512y = 0;
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16512y != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
