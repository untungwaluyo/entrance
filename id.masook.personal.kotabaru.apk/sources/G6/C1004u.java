package g6;

import android.util.SparseIntArray;
import id.masook.personal.kotabaru.R;

/* renamed from: g6.u  reason: case insensitive filesystem */
public final class C1004u extends C1003t {

    /* renamed from: u  reason: collision with root package name */
    public static final SparseIntArray f16746u;

    /* renamed from: t  reason: collision with root package name */
    public long f16747t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16746u = sparseIntArray;
        sparseIntArray.put(R.id.constraintLayout, 1);
        sparseIntArray.put(R.id.progressBar, 2);
        sparseIntArray.put(R.id.infoText, 3);
    }

    public final void A() {
        synchronized (this) {
            this.f16747t = 1;
        }
        D();
    }

    public final void v() {
        synchronized (this) {
            this.f16747t = 0;
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16747t != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
