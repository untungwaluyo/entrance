package g6;

import android.util.SparseIntArray;
import id.masook.personal.kotabaru.R;

public final class l0 extends k0 {

    /* renamed from: C  reason: collision with root package name */
    public static final SparseIntArray f16641C;

    /* renamed from: B  reason: collision with root package name */
    public long f16642B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16641C = sparseIntArray;
        sparseIntArray.put(R.id.bgImage, 1);
        sparseIntArray.put(R.id.clInnerContainer, 2);
        sparseIntArray.put(R.id.ivIconFingerprint, 3);
        sparseIntArray.put(R.id.ivSuccessPresensiNonBiometrik, 4);
        sparseIntArray.put(R.id.tvSuccessPageTitle, 5);
        sparseIntArray.put(R.id.tvSuccessPageDesc, 6);
        sparseIntArray.put(R.id.vUnderline, 7);
        sparseIntArray.put(R.id.clInfoLokasiContainer, 8);
        sparseIntArray.put(R.id.ivIconInfoLokasi, 9);
        sparseIntArray.put(R.id.tvInfoLokasi, 10);
        sparseIntArray.put(R.id.btnSuccess, 11);
        sparseIntArray.put(R.id.llcButtonsContainer, 12);
        sparseIntArray.put(R.id.btnHistoryPage, 13);
        sparseIntArray.put(R.id.btnSuccessPage, 14);
    }

    public final void A() {
        synchronized (this) {
            this.f16642B = 1;
        }
        D();
    }

    public final void v() {
        synchronized (this) {
            this.f16642B = 0;
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16642B != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
