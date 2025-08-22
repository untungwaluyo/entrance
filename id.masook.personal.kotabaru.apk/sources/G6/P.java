package g6;

import android.util.SparseIntArray;
import id.masook.personal.kotabaru.R;

public final class P extends O {

    /* renamed from: F  reason: collision with root package name */
    public static final SparseIntArray f16460F;

    /* renamed from: E  reason: collision with root package name */
    public long f16461E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16460F = sparseIntArray;
        sparseIntArray.put(R.id.llcContainer, 1);
        sparseIntArray.put(R.id.clHeaderContainer, 2);
        sparseIntArray.put(R.id.ivClose, 3);
        sparseIntArray.put(R.id.tvHeaderTitle, 4);
        sparseIntArray.put(R.id.tvResetFilter, 5);
        sparseIntArray.put(R.id.rgTanggalCuti, 6);
        sparseIntArray.put(R.id.rbSemuaTanggal, 7);
        sparseIntArray.put(R.id.rb30HariTerakhir, 8);
        sparseIntArray.put(R.id.rbPilihTanggalSendiri, 9);
        sparseIntArray.put(R.id.llcPilihTanggalContainer, 10);
        sparseIntArray.put(R.id.tiTanggalAwal, 11);
        sparseIntArray.put(R.id.etTanggalAwal, 12);
        sparseIntArray.put(R.id.tiTanggalAkhir, 13);
        sparseIntArray.put(R.id.etTanggalAkhir, 14);
        sparseIntArray.put(R.id.btnTerapkan, 15);
    }

    public final void A() {
        synchronized (this) {
            this.f16461E = 1;
        }
        D();
    }

    public final void v() {
        synchronized (this) {
            this.f16461E = 0;
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16461E != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
