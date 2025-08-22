package g6;

import android.util.SparseIntArray;
import id.masook.personal.kotabaru.R;

/* renamed from: g6.A  reason: case insensitive filesystem */
public final class C0977A extends C1009z {

    /* renamed from: w  reason: collision with root package name */
    public static final SparseIntArray f16343w;

    /* renamed from: v  reason: collision with root package name */
    public long f16344v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16343w = sparseIntArray;
        sparseIntArray.put(R.id.calendarDayText, 1);
    }

    public final void A() {
        synchronized (this) {
            this.f16344v = 1;
        }
        D();
    }

    public final void v() {
        synchronized (this) {
            this.f16344v = 0;
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16344v != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
