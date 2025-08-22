package g6;

import android.util.SparseIntArray;
import id.masook.personal.kotabaru.R;

/* renamed from: g6.d  reason: case insensitive filesystem */
public final class C0987d extends C0985c {

    /* renamed from: B  reason: collision with root package name */
    public static final SparseIntArray f16557B;

    /* renamed from: A  reason: collision with root package name */
    public long f16558A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16557B = sparseIntArray;
        sparseIntArray.put(R.id.clHeaderContainer, 1);
        sparseIntArray.put(R.id.ivBack, 2);
        sparseIntArray.put(R.id.llcContentContainer, 3);
        sparseIntArray.put(R.id.tvVerifikasiOtpDesc, 4);
        sparseIntArray.put(R.id.tiPassword, 5);
        sparseIntArray.put(R.id.etPassword, 6);
        sparseIntArray.put(R.id.tiConfirmPassword, 7);
        sparseIntArray.put(R.id.etConfirmPassword, 8);
        sparseIntArray.put(R.id.tvSandiTidakCocokErrorInfo, 9);
        sparseIntArray.put(R.id.btnSubmitContainer, 10);
        sparseIntArray.put(R.id.btnSubmit, 11);
    }

    public final void A() {
        synchronized (this) {
            this.f16558A = 1;
        }
        D();
    }

    public final void v() {
        synchronized (this) {
            this.f16558A = 0;
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16558A != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
