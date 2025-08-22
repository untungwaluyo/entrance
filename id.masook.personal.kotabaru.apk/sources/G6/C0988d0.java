package g6;

import B8.g;
import M5.b;
import W6.e;
import android.util.SparseIntArray;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.personal.kotabaru.R;

/* renamed from: g6.d0  reason: case insensitive filesystem */
public final class C0988d0 extends C0986c0 {

    /* renamed from: F  reason: collision with root package name */
    public static final SparseIntArray f16559F;

    /* renamed from: E  reason: collision with root package name */
    public long f16560E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16559F = sparseIntArray;
        sparseIntArray.put(R.id.container, 4);
        sparseIntArray.put(R.id.ivCloseBtn, 5);
        sparseIntArray.put(R.id.pbNotifSebelumScan, 6);
        sparseIntArray.put(R.id.clInfoStatusContainer, 7);
        sparseIntArray.put(R.id.tvInfoStatusPresensi, 8);
        sparseIntArray.put(R.id.btnLanjut, 9);
    }

    public final void A() {
        synchronized (this) {
            this.f16560E = 4;
        }
        D();
    }

    public final void G(b bVar) {
        this.f16550C = bVar;
        synchronized (this) {
            this.f16560E |= 2;
        }
        o();
        D();
    }

    public final void v() {
        long j;
        String str;
        String str2;
        Organisasi organisasi;
        String str3;
        synchronized (this) {
            j = this.f16560E;
            this.f16560E = 0;
        }
        User user = this.f16549B;
        b bVar = this.f16550C;
        String str4 = null;
        int i6 = ((5 & j) > 0 ? 1 : ((5 & j) == 0 ? 0 : -1));
        if (i6 == 0 || user == null) {
            str = null;
        } else {
            str = user.getNama();
        }
        int i9 = ((j & 6) > 0 ? 1 : ((j & 6) == 0 ? 0 : -1));
        if (i9 != 0) {
            if (bVar != null) {
                str3 = bVar.j();
                organisasi = bVar.h();
            } else {
                str3 = null;
                organisasi = null;
            }
            if (organisasi != null) {
                str4 = organisasi.getOrganisasiNama();
            }
            String str5 = str4;
            str4 = str3;
            str2 = str5;
        } else {
            str2 = null;
        }
        if (i9 != 0) {
            e.n(this.f16554w, str4);
            g.t(this.f16556z, str2);
        }
        if (i6 != 0) {
            g.t(this.f16548A, str);
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16560E != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
