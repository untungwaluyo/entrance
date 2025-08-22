package K5;

import H7.r;
import L5.i;
import L5.j;
import L5.k;
import R0.a;
import R0.c;
import S0.h;
import V7.l;
import Y5.g;
import a6.C0264a;
import a6.C0265b;
import android.content.DialogInterface;
import id.masook.masookpersonal.ui.presensi.PresensiRebuildActivity;
import java.util.ArrayList;
import v7.C1806a;

public final /* synthetic */ class s implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3568a;

    public /* synthetic */ s(int i6) {
        this.f3568a = i6;
    }

    public final Object invoke(Object obj) {
        Long l5;
        Long l7;
        String str;
        String str2;
        Double d9;
        Double d10;
        String str3;
        String str4;
        String str5;
        String str6;
        Long l8;
        Long l9;
        String str7;
        String str8;
        Double d11;
        Double d12;
        String str9;
        String str10;
        String str11;
        String str12;
        Long l10;
        Long l11;
        String str13;
        String str14;
        Double d13;
        Double d14;
        String str15;
        String str16;
        String str17;
        String str18;
        Long l12;
        String str19;
        String str20;
        String str21;
        Double d15;
        Double d16;
        String str22;
        String str23;
        Integer num;
        Integer num2;
        Integer num3;
        String str24;
        String str25;
        String str26;
        String str27;
        Integer num4;
        Integer num5;
        Integer num6;
        r rVar = r.f2055a;
        switch (this.f3568a) {
            case 0:
                c C2 = ((a) obj).C("SELECT * from presensi_manual ORDER BY waktu_scan DESC LIMIT 5");
                try {
                    int g5 = C1806a.g(C2, "id");
                    int g9 = C1806a.g(C2, "user_id");
                    int g10 = C1806a.g(C2, "lokasi_presensi_id");
                    int g11 = C1806a.g(C2, "kode");
                    int g12 = C1806a.g(C2, "latitude");
                    int g13 = C1806a.g(C2, "longitude");
                    int g14 = C1806a.g(C2, "nama_perangkat");
                    int g15 = C1806a.g(C2, "nama");
                    int g16 = C1806a.g(C2, "waktu_scan");
                    int g17 = C1806a.g(C2, "photo_path");
                    ArrayList arrayList = new ArrayList();
                    while (C2.e0()) {
                        if (C2.isNull(g5)) {
                            l5 = null;
                        } else {
                            l5 = Long.valueOf(C2.getLong(g5));
                        }
                        if (C2.isNull(g9)) {
                            l7 = null;
                        } else {
                            l7 = Long.valueOf(C2.getLong(g9));
                        }
                        if (C2.isNull(g10)) {
                            str = null;
                        } else {
                            str = C2.m(g10);
                        }
                        if (C2.isNull(g11)) {
                            str2 = null;
                        } else {
                            str2 = C2.m(g11);
                        }
                        if (C2.isNull(g12)) {
                            d9 = null;
                        } else {
                            d9 = Double.valueOf(C2.getDouble(g12));
                        }
                        if (C2.isNull(g13)) {
                            d10 = null;
                        } else {
                            d10 = Double.valueOf(C2.getDouble(g13));
                        }
                        if (C2.isNull(g14)) {
                            str3 = null;
                        } else {
                            str3 = C2.m(g14);
                        }
                        if (C2.isNull(g15)) {
                            str4 = null;
                        } else {
                            str4 = C2.m(g15);
                        }
                        if (C2.isNull(g16)) {
                            str5 = null;
                        } else {
                            str5 = C2.m(g16);
                        }
                        if (C2.isNull(g17)) {
                            str6 = null;
                        } else {
                            str6 = C2.m(g17);
                        }
                        arrayList.add(new i(l5, l7, str, str2, d9, d10, str3, str4, str5, str6));
                    }
                    return arrayList;
                } finally {
                    C2.close();
                }
            case 1:
                c C9 = ((a) obj).C("DELETE FROM presensi_manual");
                try {
                    C9.e0();
                    C9.close();
                    return rVar;
                } catch (Throwable th) {
                    Throwable th2 = th;
                    C9.close();
                    throw th2;
                }
            case 2:
                c C10 = ((a) obj).C("SELECT * from presensi_manual ORDER BY waktu_scan DESC");
                try {
                    int g18 = C1806a.g(C10, "id");
                    int g19 = C1806a.g(C10, "user_id");
                    int g20 = C1806a.g(C10, "lokasi_presensi_id");
                    int g21 = C1806a.g(C10, "kode");
                    int g22 = C1806a.g(C10, "latitude");
                    int g23 = C1806a.g(C10, "longitude");
                    int g24 = C1806a.g(C10, "nama_perangkat");
                    int g25 = C1806a.g(C10, "nama");
                    int g26 = C1806a.g(C10, "waktu_scan");
                    int g27 = C1806a.g(C10, "photo_path");
                    ArrayList arrayList2 = new ArrayList();
                    while (C10.e0()) {
                        if (C10.isNull(g18)) {
                            l8 = null;
                        } else {
                            l8 = Long.valueOf(C10.getLong(g18));
                        }
                        if (C10.isNull(g19)) {
                            l9 = null;
                        } else {
                            l9 = Long.valueOf(C10.getLong(g19));
                        }
                        if (C10.isNull(g20)) {
                            str7 = null;
                        } else {
                            str7 = C10.m(g20);
                        }
                        if (C10.isNull(g21)) {
                            str8 = null;
                        } else {
                            str8 = C10.m(g21);
                        }
                        if (C10.isNull(g22)) {
                            d11 = null;
                        } else {
                            d11 = Double.valueOf(C10.getDouble(g22));
                        }
                        if (C10.isNull(g23)) {
                            d12 = null;
                        } else {
                            d12 = Double.valueOf(C10.getDouble(g23));
                        }
                        if (C10.isNull(g24)) {
                            str9 = null;
                        } else {
                            str9 = C10.m(g24);
                        }
                        if (C10.isNull(g25)) {
                            str10 = null;
                        } else {
                            str10 = C10.m(g25);
                        }
                        if (C10.isNull(g26)) {
                            str11 = null;
                        } else {
                            str11 = C10.m(g26);
                        }
                        if (C10.isNull(g27)) {
                            str12 = null;
                        } else {
                            str12 = C10.m(g27);
                        }
                        arrayList2.add(new i(l8, l9, str7, str8, d11, d12, str9, str10, str11, str12));
                    }
                    return arrayList2;
                } finally {
                    C10.close();
                }
            case 3:
                c C11 = ((a) obj).C("SELECT * from presensi_manual ORDER BY waktu_scan DESC");
                try {
                    int g28 = C1806a.g(C11, "id");
                    int g29 = C1806a.g(C11, "user_id");
                    int g30 = C1806a.g(C11, "lokasi_presensi_id");
                    int g31 = C1806a.g(C11, "kode");
                    int g32 = C1806a.g(C11, "latitude");
                    int g33 = C1806a.g(C11, "longitude");
                    int g34 = C1806a.g(C11, "nama_perangkat");
                    int g35 = C1806a.g(C11, "nama");
                    int g36 = C1806a.g(C11, "waktu_scan");
                    int g37 = C1806a.g(C11, "photo_path");
                    ArrayList arrayList3 = new ArrayList();
                    while (C11.e0()) {
                        if (C11.isNull(g28)) {
                            l10 = null;
                        } else {
                            l10 = Long.valueOf(C11.getLong(g28));
                        }
                        if (C11.isNull(g29)) {
                            l11 = null;
                        } else {
                            l11 = Long.valueOf(C11.getLong(g29));
                        }
                        if (C11.isNull(g30)) {
                            str13 = null;
                        } else {
                            str13 = C11.m(g30);
                        }
                        if (C11.isNull(g31)) {
                            str14 = null;
                        } else {
                            str14 = C11.m(g31);
                        }
                        if (C11.isNull(g32)) {
                            d13 = null;
                        } else {
                            d13 = Double.valueOf(C11.getDouble(g32));
                        }
                        if (C11.isNull(g33)) {
                            d14 = null;
                        } else {
                            d14 = Double.valueOf(C11.getDouble(g33));
                        }
                        if (C11.isNull(g34)) {
                            str15 = null;
                        } else {
                            str15 = C11.m(g34);
                        }
                        if (C11.isNull(g35)) {
                            str16 = null;
                        } else {
                            str16 = C11.m(g35);
                        }
                        if (C11.isNull(g36)) {
                            str17 = null;
                        } else {
                            str17 = C11.m(g36);
                        }
                        if (C11.isNull(g37)) {
                            str18 = null;
                        } else {
                            str18 = C11.m(g37);
                        }
                        arrayList3.add(new i(l10, l11, str13, str14, d13, d14, str15, str16, str17, str18));
                    }
                    return arrayList3;
                } finally {
                    C11.close();
                }
            case 4:
                c C12 = ((a) obj).C("DELETE FROM presensi_non_biometrik");
                try {
                    C12.e0();
                    C12.close();
                    return rVar;
                } catch (Throwable th3) {
                    Throwable th4 = th3;
                    C12.close();
                    throw th4;
                }
            case 5:
                c C13 = ((a) obj).C("SELECT * from presensi_non_biometrik ORDER BY waktu_scan DESC");
                try {
                    int g38 = C1806a.g(C13, "id");
                    int g39 = C1806a.g(C13, "user_id");
                    int g40 = C1806a.g(C13, "waktu_scan");
                    int g41 = C1806a.g(C13, "kode");
                    int g42 = C1806a.g(C13, "latitude");
                    int g43 = C1806a.g(C13, "longitude");
                    int g44 = C1806a.g(C13, "nama_perangkat");
                    int g45 = C1806a.g(C13, "percobaan_ke");
                    ArrayList arrayList4 = new ArrayList();
                    while (C13.e0()) {
                        if (C13.isNull(g38)) {
                            l12 = null;
                        } else {
                            l12 = Long.valueOf(C13.getLong(g38));
                        }
                        if (C13.isNull(g39)) {
                            str19 = null;
                        } else {
                            str19 = C13.m(g39);
                        }
                        if (C13.isNull(g40)) {
                            str20 = null;
                        } else {
                            str20 = C13.m(g40);
                        }
                        if (C13.isNull(g41)) {
                            str21 = null;
                        } else {
                            str21 = C13.m(g41);
                        }
                        if (C13.isNull(g42)) {
                            d15 = null;
                        } else {
                            d15 = Double.valueOf(C13.getDouble(g42));
                        }
                        if (C13.isNull(g43)) {
                            d16 = null;
                        } else {
                            d16 = Double.valueOf(C13.getDouble(g43));
                        }
                        if (C13.isNull(g44)) {
                            str22 = null;
                        } else {
                            str22 = C13.m(g44);
                        }
                        if (C13.isNull(g45)) {
                            str23 = null;
                        } else {
                            str23 = C13.m(g45);
                        }
                        arrayList4.add(new j(l12, str19, str20, str21, d15, d16, str22, str23));
                    }
                    return arrayList4;
                } finally {
                    C13.close();
                }
            case 6:
                c C14 = ((a) obj).C("SELECT * from saldo_cuti");
                try {
                    int g46 = C1806a.g(C14, "cutiKategoriId");
                    int g47 = C1806a.g(C14, "sisa");
                    int g48 = C1806a.g(C14, "total");
                    int g49 = C1806a.g(C14, "nama");
                    int g50 = C1806a.g(C14, "singkat");
                    int g51 = C1806a.g(C14, "tglMulai");
                    int g52 = C1806a.g(C14, "tglSelesai");
                    int g53 = C1806a.g(C14, "digunakan");
                    int g54 = C1806a.g(C14, "maksAjuan");
                    int g55 = C1806a.g(C14, "isSaldo");
                    ArrayList arrayList5 = new ArrayList();
                    while (C14.e0()) {
                        if (C14.isNull(g46)) {
                            num = null;
                        } else {
                            num = Integer.valueOf((int) C14.getLong(g46));
                        }
                        if (C14.isNull(g47)) {
                            num2 = null;
                        } else {
                            num2 = Integer.valueOf((int) C14.getLong(g47));
                        }
                        if (C14.isNull(g48)) {
                            num3 = null;
                        } else {
                            num3 = Integer.valueOf((int) C14.getLong(g48));
                        }
                        if (C14.isNull(g49)) {
                            str24 = null;
                        } else {
                            str24 = C14.m(g49);
                        }
                        if (C14.isNull(g50)) {
                            str25 = null;
                        } else {
                            str25 = C14.m(g50);
                        }
                        if (C14.isNull(g51)) {
                            str26 = null;
                        } else {
                            str26 = C14.m(g51);
                        }
                        if (C14.isNull(g52)) {
                            str27 = null;
                        } else {
                            str27 = C14.m(g52);
                        }
                        if (C14.isNull(g53)) {
                            num4 = null;
                        } else {
                            num4 = Integer.valueOf((int) C14.getLong(g53));
                        }
                        if (C14.isNull(g54)) {
                            num5 = null;
                        } else {
                            num5 = Integer.valueOf((int) C14.getLong(g54));
                        }
                        if (C14.isNull(g55)) {
                            num6 = null;
                        } else {
                            num6 = Integer.valueOf((int) C14.getLong(g55));
                        }
                        arrayList5.add(new k(num, num2, num3, str24, str25, str26, str27, num4, num5, num6));
                    }
                    return arrayList5;
                } finally {
                    C14.close();
                }
            case 7:
                c C15 = ((a) obj).C("DELETE FROM saldo_cuti");
                try {
                    C15.e0();
                    C15.close();
                    return rVar;
                } catch (Throwable th5) {
                    Throwable th6 = th5;
                    C15.close();
                    throw th6;
                }
            case 8:
                c C16 = ((a) obj).C("DELETE FROM stat_presensi_today");
                try {
                    C16.e0();
                    C16.close();
                    return rVar;
                } catch (Throwable th7) {
                    Throwable th8 = th7;
                    C16.close();
                    throw th8;
                }
            case 9:
                return ((T5.c) obj).f5498a;
            case 10:
                return ((T5.c) obj).f5499b;
            case 11:
                int i6 = PresensiRebuildActivity.f17826Z;
                kotlin.jvm.internal.k.f((DialogInterface) obj, "it");
                return rVar;
            case 12:
                kotlin.jvm.internal.k.f((S0.a) obj, "it");
                return null;
            case 13:
                h hVar = (h) obj;
                kotlin.jvm.internal.k.f(hVar, "obj");
                return Integer.valueOf(hVar.M());
            case 14:
                h hVar2 = (h) obj;
                kotlin.jvm.internal.k.f(hVar2, "obj");
                return Long.valueOf(hVar2.j0());
            case 15:
                h hVar3 = (h) obj;
                kotlin.jvm.internal.k.f(hVar3, "statement");
                hVar3.E();
                return rVar;
            case 16:
                return ((Q5.a) obj).f4819a;
            case 17:
                return ((Q5.j) obj).f4865c;
            case 18:
                return ((Q5.j) obj).f4866d;
            case 19:
                return ((Q5.j) obj).f4864b;
            case 20:
                return ((Q5.j) obj).f4863a;
            case 21:
                return ((Y5.h) obj).f6554a;
            case 22:
                return ((Z5.a) obj).f6651b;
            case 23:
                return ((Z5.a) obj).f6650a;
            case 24:
                return ((Z5.a) obj).f6652c;
            case 25:
                return ((C0265b) obj).f6725a;
            case 26:
                return ((C0265b) obj).f6726b;
            case 27:
                return ((C0265b) obj).f6727c;
            case 28:
                return ((C0264a) obj).f6724a;
            default:
                return ((g) obj).f6553a;
        }
    }
}
