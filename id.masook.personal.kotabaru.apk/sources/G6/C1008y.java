package g6;

import android.util.SparseIntArray;
import id.masook.personal.kotabaru.R;

/* renamed from: g6.y  reason: case insensitive filesystem */
public final class C1008y extends C1007x {

    /* renamed from: D  reason: collision with root package name */
    public static final SparseIntArray f16786D;

    /* renamed from: C  reason: collision with root package name */
    public long f16787C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16786D = sparseIntArray;
        sparseIntArray.put(R.id.clHeaderContainer, 1);
        sparseIntArray.put(R.id.ivBack, 2);
        sparseIntArray.put(R.id.llcContentContainer, 3);
        sparseIntArray.put(R.id.tvVerifikasiOtpDesc, 4);
        sparseIntArray.put(R.id.etOtp, 5);
        sparseIntArray.put(R.id.llcResendContainer, 6);
        sparseIntArray.put(R.id.tvTimerResend, 7);
        sparseIntArray.put(R.id.tvResendOtp, 8);
        sparseIntArray.put(R.id.btnSubmitContainer, 9);
        sparseIntArray.put(R.id.btnSubmit, 10);
    }

    public final void A() {
        synchronized (this) {
            this.f16787C = 1;
        }
        D();
    }

    public final void v() {
        synchronized (this) {
            this.f16787C = 0;
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16787C != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
