package g6;

import android.util.SparseIntArray;
import id.masook.personal.kotabaru.R;

public final class U extends T {

    /* renamed from: D  reason: collision with root package name */
    public static final SparseIntArray f16478D;

    /* renamed from: C  reason: collision with root package name */
    public long f16479C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16478D = sparseIntArray;
        sparseIntArray.put(R.id.legendLayout, 2);
        sparseIntArray.put(R.id.monthNameContainer, 3);
        sparseIntArray.put(R.id.prevMonth, 4);
        sparseIntArray.put(R.id.monthName, 5);
        sparseIntArray.put(R.id.nextMonth, 6);
        sparseIntArray.put(R.id.containerDate, 7);
        sparseIntArray.put(R.id.calendarView, 8);
        sparseIntArray.put(R.id.containerAktivitas, 9);
        sparseIntArray.put(R.id.aktivitas_title, 10);
        sparseIntArray.put(R.id.view, 11);
        sparseIntArray.put(R.id.rv_list_aktivitas, 12);
        sparseIntArray.put(R.id.fab_tambah_aktivitas, 13);
        sparseIntArray.put(R.id.container_info_belum_presensi, 14);
        sparseIntArray.put(R.id.ic_warning, 15);
    }

    public final void A() {
        synchronized (this) {
            this.f16479C = 1;
        }
        D();
    }

    public final void v() {
        synchronized (this) {
            this.f16479C = 0;
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16479C != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
