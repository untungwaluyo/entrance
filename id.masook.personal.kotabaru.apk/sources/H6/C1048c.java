package h6;

import H0.H;
import H6.p;
import I6.C0098b;
import I6.i;
import I6.n;
import I6.r;
import M5.c;
import N6.b;
import N6.m;
import S6.d;
import U6.g;
import androidx.lifecycle.Z;
import id.masook.masookpersonal.ui.MainActivity;
import id.masook.masookpersonal.ui.aktivasi.AktivasiAkunActivity;
import id.masook.masookpersonal.ui.auth.lupaKataSandi.BuatKataSandiBaruActivity;
import id.masook.masookpersonal.ui.cuti.detailCuti.DetailCutiActivity;
import id.masook.masookpersonal.ui.cuti.riwayat.cuti.RiwayatCutiActivity;
import id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity;
import id.masook.masookpersonal.ui.splashscreen.SplashScreenActivity;
import java.util.ArrayList;
import n6.C1447C;
import s6.C1722b;
import t6.C1741a;
import t6.C1742b;
import w5.C1829b;

/* renamed from: h6.c  reason: case insensitive filesystem */
public final class C1048c implements C1829b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f17035a;

    /* renamed from: b  reason: collision with root package name */
    public final C1053h f17036b;

    public /* synthetic */ C1048c(C1053h hVar, int i6) {
        this.f17035a = i6;
        this.f17036b = hVar;
    }

    /* JADX WARNING: type inference failed for: r1v12, types: [H0.H, N6.b] */
    /* JADX WARNING: type inference failed for: r1v19, types: [H0.H, S6.d] */
    /* JADX WARNING: type inference failed for: r1v31, types: [java.lang.Object, W6.d] */
    /* JADX WARNING: type inference failed for: r1v32, types: [java.lang.Object, W6.f] */
    public final void a(Object obj) {
        switch (this.f17035a) {
            case 0:
                AktivasiAkunActivity aktivasiAkunActivity = (AktivasiAkunActivity) obj;
                C1053h hVar = this.f17036b;
                aktivasiAkunActivity.f15806A = hVar.c();
                aktivasiAkunActivity.f17651B = hVar.d();
                aktivasiAkunActivity.f17653D = (Z) hVar.f17068L0.get();
                return;
            case 1:
                BuatKataSandiBaruActivity buatKataSandiBaruActivity = (BuatKataSandiBaruActivity) obj;
                C1053h hVar2 = this.f17036b;
                buatKataSandiBaruActivity.f15806A = hVar2.c();
                buatKataSandiBaruActivity.f17671B = hVar2.d();
                buatKataSandiBaruActivity.f17673D = (Z) hVar2.f17068L0.get();
                return;
            case 2:
                DetailCutiActivity detailCutiActivity = (DetailCutiActivity) obj;
                C1053h hVar3 = this.f17036b;
                detailCutiActivity.f15806A = hVar3.c();
                detailCutiActivity.f17705B = hVar3.d();
                detailCutiActivity.f17706C = (Z) hVar3.f17068L0.get();
                return;
            case 3:
                i iVar = (i) obj;
                C1053h hVar4 = this.f17036b;
                iVar.f24163A0 = hVar4.c();
                iVar.f2724B0 = hVar4.d();
                iVar.f2727E0 = new C0098b(hVar4.d(), 0);
                return;
            case 4:
                p pVar = (p) obj;
                C1053h hVar5 = this.f17036b;
                pVar.f24163A0 = hVar5.c();
                pVar.f2040B0 = hVar5.d();
                return;
            case 5:
                m mVar = (m) obj;
                C1053h hVar6 = this.f17036b;
                mVar.f24164V = hVar6.c();
                mVar.f4339W = hVar6.d();
                ? h5 = new H(b.f4290f);
                h5.f4291e = hVar6.d();
                mVar.f4341Y = h5;
                mVar.f4342Z = (Z) hVar6.f17068L0.get();
                return;
            case 6:
                r rVar = (r) obj;
                C1053h hVar7 = this.f17036b;
                rVar.f24164V = hVar7.c();
                rVar.f2746W = hVar7.d();
                rVar.f2748Y = (Z) hVar7.f17068L0.get();
                rVar.f2752r0 = new n(hVar7.d());
                ? h9 = new H(d.f5359h);
                h9.f5360e = hVar7.d();
                rVar.f2753s0 = h9;
                new C0098b(hVar7.d(), 1);
                return;
            case 7:
                C1741a aVar = (C1741a) obj;
                C1053h hVar8 = this.f17036b;
                aVar.f24163A0 = hVar8.c();
                aVar.f23349B0 = hVar8.d();
                return;
            case 8:
                MainActivity mainActivity = (MainActivity) obj;
                C1053h hVar9 = this.f17036b;
                mainActivity.f15806A = hVar9.c();
                mainActivity.f17632B = hVar9.d();
                hVar9.b();
                mainActivity.f17634D = (Z) hVar9.f17068L0.get();
                return;
            case 9:
                C1722b bVar = (C1722b) obj;
                C1053h hVar10 = this.f17036b;
                bVar.f24163A0 = hVar10.c();
                bVar.f23221B0 = hVar10.d();
                return;
            case 10:
                C1742b bVar2 = (C1742b) obj;
                C1053h hVar11 = this.f17036b;
                bVar2.f24163A0 = hVar11.c();
                bVar2.f23352B0 = hVar11.d();
                return;
            case 11:
                Presensi2DActivity presensi2DActivity = (Presensi2DActivity) obj;
                C1053h hVar12 = this.f17036b;
                presensi2DActivity.f15806A = hVar12.c();
                presensi2DActivity.f17851B = hVar12.d();
                presensi2DActivity.f17853D = (Z) hVar12.f17068L0.get();
                hVar12.b();
                presensi2DActivity.f17857H = new Object();
                hVar12.b();
                presensi2DActivity.f17859J = new Object();
                return;
            case 12:
                RiwayatCutiActivity riwayatCutiActivity = (RiwayatCutiActivity) obj;
                C1053h hVar13 = this.f17036b;
                riwayatCutiActivity.f15806A = hVar13.c();
                riwayatCutiActivity.f17764B = hVar13.d();
                A6.d dVar = new A6.d(new A6.b(1), 1);
                dVar.f137f = new ArrayList();
                riwayatCutiActivity.f17766D = dVar;
                riwayatCutiActivity.f17773K = (Z) hVar13.f17068L0.get();
                return;
            case 13:
                SplashScreenActivity splashScreenActivity = (SplashScreenActivity) obj;
                C1053h hVar14 = this.f17036b;
                splashScreenActivity.f15806A = hVar14.c();
                splashScreenActivity.f17930B = new M5.b(hVar14.b(), new c(hVar14.b()));
                splashScreenActivity.f17932D = (Z) hVar14.f17068L0.get();
                return;
            case 14:
                C1447C c9 = (C1447C) obj;
                C1053h hVar15 = this.f17036b;
                c9.f24163A0 = hVar15.c();
                c9.f20844B0 = hVar15.d();
                return;
            default:
                g gVar = (g) obj;
                C1053h hVar16 = this.f17036b;
                gVar.f24164V = hVar16.c();
                gVar.f5738W = hVar16.d();
                gVar.f5740Y = (Z) hVar16.f17068L0.get();
                gVar.f5742p0 = (Z) hVar16.f17068L0.get();
                hVar16.b();
                gVar.f5745s0 = new U6.c(hVar16.d(), 0);
                gVar.f5748w0 = new U6.c(hVar16.d(), 1);
                return;
        }
    }
}
