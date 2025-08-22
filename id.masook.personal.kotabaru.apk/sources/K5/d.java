package K5;

import H7.r;
import I4.w;
import K.e;
import K3.g;
import L5.i;
import L5.j;
import N0.f;
import N6.b;
import N6.m;
import R0.a;
import S0.h;
import V7.l;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import c5.C0460b;
import g6.C0994j;
import g6.T;
import id.masook.masookpersonal.data.remote.responses.DataResponse;
import id.masook.masookpersonal.ui.cuti.formPengajuan.FormPengajuanCutiActivity;
import id.masook.personal.kotabaru.R;
import io.sentry.internal.debugmeta.c;
import java.io.IOException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;
import n6.C1448a;
import n6.C1454g;
import n6.C1465r;
import n8.C1471c;
import n8.C1472d;
import org.joda.time.DateTime;
import y1.C1868e;

public final /* synthetic */ class d implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3550a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f3551b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f3552c;

    public /* synthetic */ d(Object obj, Object obj2, int i6) {
        this.f3550a = i6;
        this.f3551b = obj;
        this.f3552c = obj2;
    }

    public final Object invoke(Object obj) {
        LocalDate localDate;
        String str;
        String str2;
        switch (this.f3550a) {
            case 0:
                return Long.valueOf(((e) ((c) this.f3551b).f18996c).q((a) obj, (L5.a) this.f3552c));
            case 1:
                ((e) ((c) this.f3551b).f18996c).p((a) obj, (List) this.f3552c);
                return r.f2055a;
            case 2:
                ((e) ((h) this.f3551b).f3556c).p((a) obj, (ArrayList) this.f3552c);
                return r.f2055a;
            case 3:
                ((e) ((w) this.f3551b).f2684c).p((a) obj, (ArrayList) this.f3552c);
                return r.f2055a;
            case 4:
                ((e) ((w) this.f3551b).f2684c).p((a) obj, (ArrayList) this.f3552c);
                return r.f2055a;
            case 5:
                return Long.valueOf(((e) ((h) this.f3551b).f3556c).q((a) obj, (i) this.f3552c));
            case 6:
                return Long.valueOf(((e) ((h) this.f3551b).f3556c).q((a) obj, (j) this.f3552c));
            case 7:
                ((e) ((h) this.f3551b).f3556c).p((a) obj, (List) this.f3552c);
                return r.f2055a;
            case 8:
                S0.a aVar = (S0.a) obj;
                k.f(aVar, "db");
                f fVar = (f) this.f3551b;
                h N9 = aVar.N(fVar.f4177a);
                int length = fVar.f4179c.length;
                for (int i6 = 1; i6 < length; i6++) {
                    int i9 = fVar.f4179c[i6];
                    if (i9 == 1) {
                        N9.l(i6, fVar.f4180d[i6]);
                    } else if (i9 == 2) {
                        N9.j(i6, fVar.f4181e[i6]);
                    } else if (i9 == 3) {
                        String str3 = fVar.f4182f[i6];
                        k.c(str3);
                        N9.g(i6, str3);
                    } else if (i9 == 4) {
                        byte[] bArr = fVar.f4183g[i6];
                        k.c(bArr);
                        N9.B(bArr, i6);
                    } else if (i9 == 5) {
                        N9.i(i6);
                    }
                }
                return ((l) this.f3552c).invoke(N9);
            case 9:
                YearMonth yearMonth = (YearMonth) this.f3552c;
                C0460b bVar = (C0460b) obj;
                k.f(bVar, "it");
                m mVar = (m) this.f3551b;
                b bVar2 = mVar.f4341Y;
                if (bVar2 != null) {
                    bVar2.k((List) null);
                    T t2 = mVar.f4340X;
                    k.c(t2);
                    String i10 = mVar.f4345r0.format(g.r(bVar.f9110a));
                    int A9 = bVar.f9110a.getYear();
                    t2.x.setText(i10 + " " + A9);
                    if (yearMonth.equals(bVar.f9110a) && (localDate = mVar.v0) != null) {
                        mVar.b0(localDate);
                    }
                    return r.f2055a;
                }
                k.m("aktivitasAdapter");
                throw null;
            case 10:
                Throwable th = (Throwable) obj;
                ((g8.d) this.f3551b).f16799c.removeCallbacks((B5.d) this.f3552c);
                return r.f2055a;
            case 11:
                DataResponse dataResponse = (DataResponse) obj;
                ArrayList<DataResponse.Jadwal> jadwal = dataResponse.getJadwal();
                C1454g gVar = (C1454g) this.f3551b;
                if (jadwal == null || !(!jadwal.isEmpty())) {
                    FragmentActivity P9 = gVar.P();
                    String r7 = gVar.r(R.string.jadwal_not_set_yet);
                    k.e(r7, "getString(...)");
                    B5.c cVar = new B5.c(P9);
                    cVar.f415a.setMessage(r7);
                    String r9 = gVar.r(R.string.oke);
                    k.e(r9, "getString(...)");
                    cVar.c(r9, new C1448a(gVar, 9));
                    cVar.d();
                    Button button = cVar.e().getButton(-1);
                    if (button != null) {
                        button.setTextColor(e.c(gVar.R(), R.color.colorPrimary));
                    }
                } else {
                    Integer isJadwalDisable = dataResponse.isJadwalDisable();
                    if (isJadwalDisable != null) {
                        int intValue = isJadwalDisable.intValue();
                        C1465r d02 = gVar.d0();
                        String g5 = ((DateTime) this.f3552c).g("yyyy-MM-dd");
                        k.e(g5, "toString(...)");
                        d02.h(g5, intValue, jadwal);
                    }
                }
                return r.f2055a;
            case 12:
                Throwable th2 = (Throwable) obj;
                ((C1471c) this.f3552c).getClass();
                ((C1472d) this.f3551b).a((Object) null);
                return r.f2055a;
            case 13:
                s8.g gVar2 = (s8.g) this.f3551b;
                E1.c cVar2 = (E1.c) this.f3552c;
                k.f((IOException) obj, "it");
                synchronized (gVar2) {
                    cVar2.f();
                }
                return r.f2055a;
            default:
                List<L5.k> list = (List) obj;
                int i11 = FormPengajuanCutiActivity.f17727T;
                k.c(list);
                for (L5.k kVar : list) {
                    C1868e eVar = U8.a.f5785a;
                    String str4 = kVar.f3807g;
                    int i12 = 0;
                    eVar.getClass();
                    C1868e.j(new Object[0]);
                    if (k.a(kVar.f3801a, (Integer) this.f3551b)) {
                        FormPengajuanCutiActivity formPengajuanCutiActivity = (FormPengajuanCutiActivity) this.f3552c;
                        C0994j jVar = formPengajuanCutiActivity.f17728B;
                        if (jVar != null) {
                            ((TextView) jVar.f16622q).setText(kVar.f3804d);
                            C0994j jVar2 = formPengajuanCutiActivity.f17728B;
                            if (jVar2 != null) {
                                if (!k.a(kVar.f3807g, "null")) {
                                    str = W6.e.b(12, kVar.f3807g, "yyyy-MM-dd");
                                } else {
                                    str = "Berlaku Selamanya";
                                }
                                ((TextView) jVar2.f16616k).setText(str);
                                Integer num = kVar.j;
                                Integer num2 = kVar.f3809i;
                                Integer num3 = kVar.f3803c;
                                String str5 = "Saldo";
                                if (num != null && num.intValue() == 1) {
                                    C0994j jVar3 = formPengajuanCutiActivity.f17728B;
                                    if (jVar3 != null) {
                                        ((TextView) jVar3.f16621p).setText(str5);
                                        C0994j jVar4 = formPengajuanCutiActivity.f17728B;
                                        if (jVar4 != null) {
                                            ((TextView) jVar4.f16617l).setText(String.valueOf(num3));
                                        } else {
                                            k.m("binding");
                                            throw null;
                                        }
                                    } else {
                                        k.m("binding");
                                        throw null;
                                    }
                                } else if (num != null && num.intValue() == 0) {
                                    C0994j jVar5 = formPengajuanCutiActivity.f17728B;
                                    if (jVar5 != null) {
                                        if (num2 != null) {
                                            str5 = "Maks Pengajuan";
                                        }
                                        ((TextView) jVar5.f16621p).setText(str5);
                                        C0994j jVar6 = formPengajuanCutiActivity.f17728B;
                                        if (jVar6 != null) {
                                            if (num2 != null) {
                                                str2 = String.valueOf(num2);
                                            } else {
                                                str2 = String.valueOf(num3);
                                            }
                                            ((TextView) jVar6.f16617l).setText(str2);
                                        } else {
                                            k.m("binding");
                                            throw null;
                                        }
                                    } else {
                                        k.m("binding");
                                        throw null;
                                    }
                                }
                                if (num2 != null) {
                                    i12 = num2.intValue();
                                } else if (num3 != null) {
                                    i12 = num3.intValue();
                                }
                                formPengajuanCutiActivity.f17743R = i12;
                            } else {
                                k.m("binding");
                                throw null;
                            }
                        } else {
                            k.m("binding");
                            throw null;
                        }
                    }
                }
                return r.f2055a;
        }
    }
}
