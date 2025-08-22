package g6;

import android.util.SparseIntArray;
import id.masook.personal.kotabaru.R;

public final class h0 extends g0 {

    /* renamed from: A  reason: collision with root package name */
    public static final SparseIntArray f16600A;

    /* renamed from: z  reason: collision with root package name */
    public long f16601z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16600A = sparseIntArray;
        sparseIntArray.put(R.id.clContainer, 1);
        sparseIntArray.put(R.id.clInnerContainer, 2);
        sparseIntArray.put(R.id.ivPilihTipePresensiTitle, 3);
        sparseIntArray.put(R.id.imgClose, 4);
        sparseIntArray.put(R.id.clTipePresensiContainer, 5);
        sparseIntArray.put(R.id.rvPilihanTipePresensi, 6);
        sparseIntArray.put(R.id.llcInfoContainer, 7);
        sparseIntArray.put(R.id.clInfoLokasiContainer, 8);
        sparseIntArray.put(R.id.ivIconInfoLokasi, 9);
        sparseIntArray.put(R.id.tvInfoLokasi, 10);
        sparseIntArray.put(R.id.clInfoContainer, 11);
        sparseIntArray.put(R.id.ivIconInfo, 12);
        sparseIntArray.put(R.id.tvInfo, 13);
        sparseIntArray.put(R.id.llcButtonsContainer, 14);
        sparseIntArray.put(R.id.btnBatal, 15);
        sparseIntArray.put(R.id.btnSimpan, 16);
    }

    public final void A() {
        synchronized (this) {
            this.f16601z = 2;
        }
        D();
    }

    public final void v() {
        synchronized (this) {
            this.f16601z = 0;
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16601z != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
