package A6;

import H0.b0;
import I4.w;
import M5.b;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import com.kizitonwose.calendarview.CalendarView;
import g6.C0983b;
import g6.C0997m;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.ui.cuti.daftarAjuan.ListDaftarAjuanActivity;
import id.masook.masookpersonal.ui.cuti.riwayat.approval.RiwayatApprovalActivity;
import id.masook.masookpersonal.ui.cuti.riwayat.cuti.RiwayatCutiActivity;
import kotlin.jvm.internal.k;
import v6.o;

public final class h extends b0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f144a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f145b;

    public /* synthetic */ h(Object obj, int i6) {
        this.f144a = i6;
        this.f145b = obj;
    }

    public void a(RecyclerView recyclerView, int i6) {
        String str;
        String str2;
        String str3;
        switch (this.f144a) {
            case 0:
                if (i6 != 0) {
                    RiwayatApprovalActivity riwayatApprovalActivity = (RiwayatApprovalActivity) this.f145b;
                    if (!k.a(riwayatApprovalActivity.f17760I, "null")) {
                        C0983b bVar = riwayatApprovalActivity.f17754C;
                        String str4 = null;
                        if (bVar != null) {
                            ((ProgressBar) bVar.f16534i).setVisibility(0);
                            riwayatApprovalActivity.f17761J++;
                            riwayatApprovalActivity.f17762K = 1;
                            int i9 = riwayatApprovalActivity.f17759H;
                            if (i9 == 1) {
                                o s3 = riwayatApprovalActivity.s();
                                Organisasi h5 = riwayatApprovalActivity.t().h();
                                if (h5 != null) {
                                    str4 = h5.getOrganisasiKode();
                                }
                                s3.e(String.valueOf(str4), "5", "6", String.valueOf(riwayatApprovalActivity.f17761J));
                                return;
                            } else if (i9 == 2) {
                                o s9 = riwayatApprovalActivity.s();
                                Organisasi h9 = riwayatApprovalActivity.t().h();
                                if (h9 != null) {
                                    str = h9.getOrganisasiKode();
                                } else {
                                    str = null;
                                }
                                s9.e(String.valueOf(str), "5", (String) null, String.valueOf(riwayatApprovalActivity.f17761J));
                                return;
                            } else if (i9 != 3) {
                                o s10 = riwayatApprovalActivity.s();
                                Organisasi h10 = riwayatApprovalActivity.t().h();
                                if (h10 != null) {
                                    str4 = h10.getOrganisasiKode();
                                }
                                s10.e(String.valueOf(str4), "5", "6", String.valueOf(riwayatApprovalActivity.f17761J));
                                return;
                            } else {
                                o s11 = riwayatApprovalActivity.s();
                                Organisasi h11 = riwayatApprovalActivity.t().h();
                                if (h11 != null) {
                                    str2 = h11.getOrganisasiKode();
                                } else {
                                    str2 = null;
                                }
                                s11.e(String.valueOf(str2), "6", (String) null, String.valueOf(riwayatApprovalActivity.f17761J));
                                return;
                            }
                        } else {
                            k.m("binding");
                            throw null;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case 1:
                if (i6 != 0) {
                    RiwayatCutiActivity riwayatCutiActivity = (RiwayatCutiActivity) this.f145b;
                    if (!k.a(riwayatCutiActivity.f17772J, "null")) {
                        C0997m mVar = riwayatCutiActivity.f17765C;
                        String str5 = null;
                        if (mVar != null) {
                            ((ProgressBar) mVar.f16647e).setVisibility(0);
                            riwayatCutiActivity.f17771I++;
                            o s12 = riwayatCutiActivity.s();
                            Organisasi h12 = riwayatCutiActivity.t().h();
                            if (h12 != null) {
                                str5 = h12.getOrganisasiKode();
                            }
                            s12.g(String.valueOf(str5), riwayatCutiActivity.t().f(), String.valueOf(riwayatCutiActivity.f17771I));
                            return;
                        }
                        k.m("binding");
                        throw null;
                    }
                    return;
                }
                return;
            case 4:
                if (i6 == 0) {
                    ((CalendarView) this.f145b).getCalendarAdapter().k();
                    return;
                }
                return;
            case 6:
                if (i6 != 0) {
                    ListDaftarAjuanActivity listDaftarAjuanActivity = (ListDaftarAjuanActivity) this.f145b;
                    if (!k.a(listDaftarAjuanActivity.f17703J, "null")) {
                        w wVar = listDaftarAjuanActivity.f17696C;
                        if (wVar != null) {
                            ((ProgressBar) wVar.f2684c).setVisibility(0);
                            listDaftarAjuanActivity.f17701H++;
                            o oVar = (o) listDaftarAjuanActivity.f17698E.getValue();
                            b bVar2 = listDaftarAjuanActivity.f17695B;
                            if (bVar2 != null) {
                                Organisasi h13 = bVar2.h();
                                if (h13 != null) {
                                    str3 = h13.getOrganisasiKode();
                                } else {
                                    str3 = null;
                                }
                                oVar.e(String.valueOf(str3), "4", (String) null, String.valueOf(listDaftarAjuanActivity.f17701H));
                                return;
                            }
                            k.m("sessionManager");
                            throw null;
                        }
                        k.m("binding");
                        throw null;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(androidx.recyclerview.widget.RecyclerView r9, int r10, int r11) {
        /*
            r8 = this;
            int r10 = r8.f144a
            switch(r10) {
                case 2: goto L_0x0120;
                case 3: goto L_0x00a1;
                case 4: goto L_0x009b;
                case 5: goto L_0x0006;
                default: goto L_0x0005;
            }
        L_0x0005:
            return
        L_0x0006:
            H0.Y r9 = r9.getLayoutManager()
            java.lang.Object r10 = r8.f145b
            me.relex.circleindicator.CircleIndicator2 r10 = (me.relex.circleindicator.CircleIndicator2) r10
            r11 = -1
            if (r9 != 0) goto L_0x0013
        L_0x0011:
            r9 = -1
            goto L_0x003e
        L_0x0013:
            H0.L r0 = r10.f20670l
            r0.getClass()
            boolean r1 = r9.e()
            if (r1 == 0) goto L_0x0027
            H0.J r0 = r0.f(r9)
            android.view.View r9 = H0.L.d(r9, r0)
            goto L_0x0037
        L_0x0027:
            boolean r1 = r9.d()
            if (r1 == 0) goto L_0x0036
            H0.J r0 = r0.e(r9)
            android.view.View r9 = H0.L.d(r9, r0)
            goto L_0x0037
        L_0x0036:
            r9 = 0
        L_0x0037:
            if (r9 != 0) goto L_0x003a
            goto L_0x0011
        L_0x003a:
            int r9 = H0.Y.G(r9)
        L_0x003e:
            if (r9 != r11) goto L_0x0041
            goto L_0x009a
        L_0x0041:
            int r11 = r10.j
            if (r11 != r9) goto L_0x0046
            goto L_0x009a
        L_0x0046:
            android.animation.Animator r11 = r10.f20666g
            boolean r11 = r11.isRunning()
            if (r11 == 0) goto L_0x0058
            android.animation.Animator r11 = r10.f20666g
            r11.end()
            android.animation.Animator r11 = r10.f20666g
            r11.cancel()
        L_0x0058:
            android.animation.Animator r11 = r10.f20665f
            boolean r11 = r11.isRunning()
            if (r11 == 0) goto L_0x006a
            android.animation.Animator r11 = r10.f20665f
            r11.end()
            android.animation.Animator r11 = r10.f20665f
            r11.cancel()
        L_0x006a:
            int r11 = r10.j
            if (r11 < 0) goto L_0x0083
            android.view.View r11 = r10.getChildAt(r11)
            if (r11 == 0) goto L_0x0083
            int r0 = r10.f20664e
            r11.setBackgroundResource(r0)
            android.animation.Animator r0 = r10.f20666g
            r0.setTarget(r11)
            android.animation.Animator r11 = r10.f20666g
            r11.start()
        L_0x0083:
            android.view.View r11 = r10.getChildAt(r9)
            if (r11 == 0) goto L_0x0098
            int r0 = r10.f20663d
            r11.setBackgroundResource(r0)
            android.animation.Animator r0 = r10.f20665f
            r0.setTarget(r11)
            android.animation.Animator r11 = r10.f20665f
            r11.start()
        L_0x0098:
            r10.j = r9
        L_0x009a:
            return
        L_0x009b:
            java.lang.String r10 = "recyclerView"
            kotlin.jvm.internal.k.f(r9, r10)
            return
        L_0x00a1:
            java.lang.String r10 = "recyclerView"
            kotlin.jvm.internal.k.f(r9, r10)
            if (r11 <= 0) goto L_0x011f
            java.lang.Object r9 = r8.f145b
            I6.r r9 = (I6.r) r9
            androidx.recyclerview.widget.LinearLayoutManager r10 = r9.f2751q0
            r11 = 0
            java.lang.String r0 = "layoutManager"
            if (r10 == 0) goto L_0x011b
            int r10 = r10.v()
            r9.f2754t0 = r10
            androidx.recyclerview.widget.LinearLayoutManager r10 = r9.f2751q0
            if (r10 == 0) goto L_0x0117
            int r10 = r10.B()
            r9.f2755u0 = r10
            g6.a r10 = r9.f2747X
            kotlin.jvm.internal.k.c(r10)
            java.lang.Object r10 = r10.f16521i
            androidx.recyclerview.widget.RecyclerView r10 = (androidx.recyclerview.widget.RecyclerView) r10
            H0.Y r10 = r10.getLayoutManager()
            java.lang.String r11 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager"
            kotlin.jvm.internal.k.d(r10, r11)
            androidx.recyclerview.widget.LinearLayoutManager r10 = (androidx.recyclerview.widget.LinearLayoutManager) r10
            int r10 = r10.L0()
            boolean r11 = r9.f2756w0
            if (r11 != 0) goto L_0x011f
            int r11 = r9.f2754t0
            int r11 = r11 + r10
            int r10 = r9.f2755u0
            if (r11 < r10) goto L_0x011f
            y1.e r10 = U8.a.f5785a
            r11 = 0
            java.lang.Object[] r11 = new java.lang.Object[r11]
            r10.getClass()
            y1.C1868e.g(r11)
            int r10 = r9.v0
            int r10 = r10 + 1
            r9.v0 = r10
            M5.b r10 = r9.f0()
            id.masook.masookpersonal.data.remote.models.User r10 = r10.i()
            if (r10 == 0) goto L_0x011f
            java.lang.Integer r10 = r10.getUserId()
            if (r10 == 0) goto L_0x011f
            int r10 = r10.intValue()
            S6.g r11 = r9.e0()
            int r9 = r9.v0
            java.lang.String r0 = ""
            r11.e(r0, r10, r9)
            goto L_0x011f
        L_0x0117:
            kotlin.jvm.internal.k.m(r0)
            throw r11
        L_0x011b:
            kotlin.jvm.internal.k.m(r0)
            throw r11
        L_0x011f:
            return
        L_0x0120:
            int r10 = r9.computeHorizontalScrollOffset()
            int r9 = r9.computeVerticalScrollOffset()
            java.lang.Object r11 = r8.f145b
            H0.v r11 = (H0.C0023v) r11
            androidx.recyclerview.widget.RecyclerView r0 = r11.f1819s
            int r0 = r0.computeVerticalScrollRange()
            int r1 = r11.f1818r
            int r2 = r0 - r1
            int r3 = r11.f1802a
            r4 = 0
            r5 = 1
            if (r2 <= 0) goto L_0x0140
            if (r1 < r3) goto L_0x0140
            r2 = 1
            goto L_0x0141
        L_0x0140:
            r2 = 0
        L_0x0141:
            r11.f1820t = r2
            androidx.recyclerview.widget.RecyclerView r2 = r11.f1819s
            int r2 = r2.computeHorizontalScrollRange()
            int r6 = r11.f1817q
            int r7 = r2 - r6
            if (r7 <= 0) goto L_0x0153
            if (r6 < r3) goto L_0x0153
            r3 = 1
            goto L_0x0154
        L_0x0153:
            r3 = 0
        L_0x0154:
            r11.f1821u = r3
            boolean r7 = r11.f1820t
            if (r7 != 0) goto L_0x0164
            if (r3 != 0) goto L_0x0164
            int r9 = r11.f1822v
            if (r9 == 0) goto L_0x019f
            r11.f(r4)
            goto L_0x019f
        L_0x0164:
            r3 = 1073741824(0x40000000, float:2.0)
            if (r7 == 0) goto L_0x017d
            float r9 = (float) r9
            float r4 = (float) r1
            float r7 = r4 / r3
            float r7 = r7 + r9
            float r7 = r7 * r4
            float r9 = (float) r0
            float r7 = r7 / r9
            int r9 = (int) r7
            r11.f1812l = r9
            int r9 = r1 * r1
            int r9 = r9 / r0
            int r9 = java.lang.Math.min(r1, r9)
            r11.f1811k = r9
        L_0x017d:
            boolean r9 = r11.f1821u
            if (r9 == 0) goto L_0x0196
            float r9 = (float) r10
            float r10 = (float) r6
            float r0 = r10 / r3
            float r0 = r0 + r9
            float r0 = r0 * r10
            float r9 = (float) r2
            float r0 = r0 / r9
            int r9 = (int) r0
            r11.f1815o = r9
            int r9 = r6 * r6
            int r9 = r9 / r2
            int r9 = java.lang.Math.min(r6, r9)
            r11.f1814n = r9
        L_0x0196:
            int r9 = r11.f1822v
            if (r9 == 0) goto L_0x019c
            if (r9 != r5) goto L_0x019f
        L_0x019c:
            r11.f(r5)
        L_0x019f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: A6.h.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
