package g6;

import android.util.SparseIntArray;
import id.masook.personal.kotabaru.R;

public final class j0 extends i0 {
    public static final SparseIntArray x;

    /* renamed from: w  reason: collision with root package name */
    public long f16624w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.ivSuccessIcon, 1);
        sparseIntArray.put(R.id.tvSuccessLabel, 2);
        sparseIntArray.put(R.id.btnNextSuccessEnroll, 3);
    }

    public final void A() {
        synchronized (this) {
            this.f16624w = 1;
        }
        D();
    }

    public final void v() {
        synchronized (this) {
            this.f16624w = 0;
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16624w != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
