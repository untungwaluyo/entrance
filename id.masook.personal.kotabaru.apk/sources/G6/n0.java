package g6;

import B8.g;
import W6.e;
import android.util.SparseIntArray;
import id.masook.masookpersonal.data.remote.models.Aktivitas;
import id.masook.masookpersonal.data.remote.models.Lokasi;
import id.masook.personal.kotabaru.R;

public final class n0 extends m0 {

    /* renamed from: z  reason: collision with root package name */
    public static final SparseIntArray f16672z;

    /* renamed from: y  reason: collision with root package name */
    public long f16673y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16672z = sparseIntArray;
        sparseIntArray.put(R.id.cl_aktivitas, 4);
    }

    public final void A() {
        synchronized (this) {
            this.f16673y = 4;
        }
        D();
    }

    public final void G(String str) {
        this.x = str;
        synchronized (this) {
            this.f16673y |= 2;
        }
        o();
        D();
    }

    public final void v() {
        long j;
        String str;
        String str2;
        Lokasi lokasi;
        long j5;
        synchronized (this) {
            j = this.f16673y;
            this.f16673y = 0;
        }
        Aktivitas aktivitas = this.f16658w;
        String str3 = this.x;
        boolean z9 = false;
        String str4 = null;
        int i6 = ((j & 5) > 0 ? 1 : ((j & 5) == 0 ? 0 : -1));
        if (i6 != 0) {
            if (aktivitas != null) {
                str = aktivitas.getAktivitas();
                lokasi = aktivitas.getLokasiPresensi();
            } else {
                lokasi = null;
                str = null;
            }
            if (lokasi != null) {
                str2 = lokasi.getNama();
            } else {
                str2 = null;
            }
            if (str2 == null) {
                z9 = true;
            }
            if (i6 != 0) {
                if (z9) {
                    j5 = 16;
                } else {
                    j5 = 8;
                }
                j |= j5;
            }
        } else {
            str2 = null;
            str = null;
        }
        int i9 = ((6 & j) > 0 ? 1 : ((6 & j) == 0 ? 0 : -1));
        int i10 = ((j & 5) > 0 ? 1 : ((j & 5) == 0 ? 0 : -1));
        if (i10 != 0) {
            if (z9) {
                str4 = "";
            } else {
                str4 = str2;
            }
        }
        if (i10 != 0) {
            g.t(this.f16655t, str);
            g.t(this.f16657v, str4);
        }
        if (i9 != 0) {
            e.k(this.f16656u, str3);
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16673y != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
