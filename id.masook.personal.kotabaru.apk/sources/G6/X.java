package g6;

import B8.g;
import C.c;
import android.text.Html;
import android.util.SparseIntArray;
import id.masook.personal.kotabaru.R;

public final class X extends W {

    /* renamed from: O  reason: collision with root package name */
    public static final c f16504O;

    /* renamed from: P  reason: collision with root package name */
    public static final SparseIntArray f16505P;

    /* renamed from: N  reason: collision with root package name */
    public long f16506N;

    static {
        c cVar = new c(26);
        f16504O = cVar;
        int[] iArr = {R.layout.content_info_jadwal, R.layout.content_info_presensi_ditolak};
        ((String[][]) cVar.f463b)[1] = new String[]{"content_info_jadwal", "content_info_presensi_ditolak"};
        ((int[][]) cVar.f464c)[1] = new int[]{3, 4};
        ((int[][]) cVar.f465d)[1] = iArr;
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16505P = sparseIntArray;
        sparseIntArray.put(R.id.scrollMainLayout, 5);
        sparseIntArray.put(R.id.dateWrapper, 6);
        sparseIntArray.put(R.id.ilustrasiJam, 7);
        sparseIntArray.put(R.id.waktuText, 8);
        sparseIntArray.put(R.id.hariDanTanggalText, 9);
        sparseIntArray.put(R.id.pgHome, 10);
        sparseIntArray.put(R.id.llcInfoBelumEnroll2DContainer, 11);
        sparseIntArray.put(R.id.llcKuesionerContainer, 12);
        sparseIntArray.put(R.id.rvListKuesoiner, 13);
        sparseIntArray.put(R.id.indicator, 14);
        sparseIntArray.put(R.id.scanButtonWrapper, 15);
        sparseIntArray.put(R.id.btnScanLayout, 16);
        sparseIntArray.put(R.id.scanButton, 17);
        sparseIntArray.put(R.id.tvScan, 18);
        sparseIntArray.put(R.id.btnAbsenManualLayout, 19);
        sparseIntArray.put(R.id.btnAbsenManual, 20);
        sparseIntArray.put(R.id.tvPresensiManual, 21);
        sparseIntArray.put(R.id.clButtonPresensiSimpatikaContainer, 22);
        sparseIntArray.put(R.id.btnPresensiSimpatika, 23);
        sparseIntArray.put(R.id.tvPresensiSimpatikaInst, 24);
        sparseIntArray.put(R.id.versionBuild, 25);
    }

    public final void A() {
        synchronized (this) {
            this.f16506N = 8;
        }
        this.f16502y.A();
        this.f16503z.A();
        D();
    }

    public final void v() {
        long j;
        synchronized (this) {
            j = this.f16506N;
            this.f16506N = 0;
        }
        N5.c cVar = this.f16497L;
        if ((12 & j) != 0) {
            this.f16502y.G(cVar);
        }
        if ((j & 8) != 0) {
            g.t(this.f16494I, Html.fromHtml("Kami akan melakukan pemutakhiran proses presensi Anda di masa layanan Anda selanjutnya. Silakan lakukan proses enrollment/perekaman wajah Anda, untuk proses pemutakhiran tersebut! <span style='color:#5aaaf9'>Klik di sini</span>"));
        }
        this.f16502y.w();
        this.f16503z.w();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0015, code lost:
        if (r6.f16502y.y() == false) goto L_0x0018;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0017, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001e, code lost:
        if (r6.f16503z.y() == false) goto L_0x0021;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0020, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0021, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean y() {
        /*
            r6 = this;
            monitor-enter(r6)
            long r0 = r6.f16506N     // Catch:{ all -> 0x000c }
            r2 = 0
            r4 = 1
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 == 0) goto L_0x000e
            monitor-exit(r6)     // Catch:{ all -> 0x000c }
            return r4
        L_0x000c:
            r0 = move-exception
            goto L_0x0023
        L_0x000e:
            monitor-exit(r6)     // Catch:{ all -> 0x000c }
            g6.D r0 = r6.f16502y
            boolean r0 = r0.y()
            if (r0 == 0) goto L_0x0018
            return r4
        L_0x0018:
            g6.F r0 = r6.f16503z
            boolean r0 = r0.y()
            if (r0 == 0) goto L_0x0021
            return r4
        L_0x0021:
            r0 = 0
            return r0
        L_0x0023:
            monitor-exit(r6)     // Catch:{ all -> 0x000c }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g6.X.y():boolean");
    }
}
