package g6;

import android.util.SparseIntArray;
import id.masook.personal.kotabaru.R;

public final class G extends F {

    /* renamed from: w  reason: collision with root package name */
    public static final SparseIntArray f16376w;

    /* renamed from: v  reason: collision with root package name */
    public long f16377v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16376w = sparseIntArray;
        sparseIntArray.put(R.id.rv_presensi_ditolak, 1);
    }

    public final void A() {
        synchronized (this) {
            this.f16377v = 1;
        }
        D();
    }

    public final void v() {
        synchronized (this) {
            this.f16377v = 0;
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16377v != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
