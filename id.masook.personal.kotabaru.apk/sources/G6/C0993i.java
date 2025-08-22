package g6;

import android.util.SparseIntArray;
import id.masook.personal.kotabaru.R;

/* renamed from: g6.i  reason: case insensitive filesystem */
public final class C0993i extends C0992h {

    /* renamed from: A  reason: collision with root package name */
    public static final SparseIntArray f16602A;

    /* renamed from: z  reason: collision with root package name */
    public long f16603z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16602A = sparseIntArray;
        sparseIntArray.put(R.id.clHeaderContainer, 1);
        sparseIntArray.put(R.id.ivBack, 2);
        sparseIntArray.put(R.id.llcContentContainer, 3);
        sparseIntArray.put(R.id.tvLupaKataSandiFormEmailDesc, 4);
        sparseIntArray.put(R.id.tiLupaKataSandiEmail, 5);
        sparseIntArray.put(R.id.etLupaKataSandiEmail, 6);
        sparseIntArray.put(R.id.btnSubmitContainer, 7);
        sparseIntArray.put(R.id.btnSubmit, 8);
        sparseIntArray.put(R.id.llcVerifikasiOtpLink, 9);
    }

    public final void A() {
        synchronized (this) {
            this.f16603z = 1;
        }
        D();
    }

    public final void v() {
        synchronized (this) {
            this.f16603z = 0;
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16603z != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
