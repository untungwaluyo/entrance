package g6;

import L5.j;
import W6.e;
import android.util.SparseIntArray;
import id.masook.personal.kotabaru.R;

public final class D0 extends C0 {

    /* renamed from: z  reason: collision with root package name */
    public static final SparseIntArray f16371z;

    /* renamed from: y  reason: collision with root package name */
    public long f16372y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16371z = sparseIntArray;
        sparseIntArray.put(R.id.namaPenggunaWrapper, 2);
        sparseIntArray.put(R.id.icPerson, 3);
        sparseIntArray.put(R.id.labelPresensi, 4);
        sparseIntArray.put(R.id.datePenggunaWrapper, 5);
        sparseIntArray.put(R.id.icDate, 6);
        sparseIntArray.put(R.id.jamPresensi, 7);
        sparseIntArray.put(R.id.lokasiPenggunaWrapper, 8);
        sparseIntArray.put(R.id.icLokasi, 9);
        sparseIntArray.put(R.id.alamatPresensi, 10);
    }

    public final void A() {
        synchronized (this) {
            this.f16372y = 2;
        }
        D();
    }

    public final void v() {
        long j;
        String str;
        synchronized (this) {
            j = this.f16372y;
            this.f16372y = 0;
        }
        j jVar = this.x;
        int i6 = ((j & 3) > 0 ? 1 : ((j & 3) == 0 ? 0 : -1));
        if (i6 == 0 || jVar == null) {
            str = null;
        } else {
            str = jVar.f3795c;
        }
        if (i6 != 0) {
            e.h(this.f16367w, str);
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16372y != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
