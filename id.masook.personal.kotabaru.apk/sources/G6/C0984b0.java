package g6;

import B8.g;
import android.text.Html;
import android.util.SparseIntArray;
import id.masook.personal.kotabaru.R;

/* renamed from: g6.b0  reason: case insensitive filesystem */
public final class C0984b0 extends C0982a0 {

    /* renamed from: z  reason: collision with root package name */
    public static final SparseIntArray f16539z;

    /* renamed from: y  reason: collision with root package name */
    public long f16540y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16539z = sparseIntArray;
        sparseIntArray.put(R.id.ivIllustrasiNotifikasiInfoStatusLisensi, 2);
        sparseIntArray.put(R.id.ivCloseNotifikasiInfoStatusLisensi, 3);
        sparseIntArray.put(R.id.tvTitleNotifikasInfoStatusLisensi, 4);
        sparseIntArray.put(R.id.btnNotifikasiStatusLisensi, 5);
    }

    public final void A() {
        synchronized (this) {
            this.f16540y = 1;
        }
        D();
    }

    public final void v() {
        long j;
        synchronized (this) {
            j = this.f16540y;
            this.f16540y = 0;
        }
        if ((j & 1) != 0) {
            g.t(this.f16525w, Html.fromHtml("Kami informasikan bahwa saat ini Anda menggunakan layanan Masook dengan <b>lisensi versi gratis</b>. Sehingga fitur yang Anda bisa gunakan saat ini terbatas. Kondisi lisensi versi gratis Anda saat ini, karena instansi Anda belum berlangganan atau Operator Instansi Anda tidak memilih Anda untuk bisa menggunakan lisensi versi berbayar."));
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16540y != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
