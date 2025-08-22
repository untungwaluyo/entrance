package G6;

import H6.b;
import H7.r;
import I0.G;
import I2.C0075g;
import I6.f;
import I7.C0099a;
import K5.h;
import V7.l;
import W6.a;
import android.content.Context;
import android.widget.Toast;
import androidx.lifecycle.E;
import androidx.recyclerview.widget.RecyclerView;
import d7.C0854a;
import d7.d;
import d8.g;
import g6.C0983b;
import id.masook.masookpersonal.data.remote.models.AktivitasPresensiManual;
import id.masook.masookpersonal.ui.cuti.saldo.SaldoCutiActivity;
import id.masook.masookpersonal.ui.enrollUser.EnrollUserActivity;
import id.masook.masookpersonal.ui.presensi.selectLocation.SelectLocActivity;
import id.masook.personal.kotabaru.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;
import l1.C1393f;
import r8.C1683e;
import u.i;
import v7.C1806a;

public final /* synthetic */ class c implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1505a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1506b;

    public /* synthetic */ c(Object obj, int i6) {
        this.f1505a = i6;
        this.f1506b = obj;
    }

    /* JADX WARNING: type inference failed for: r4v7, types: [u.i, u.e] */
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
        String str7;
        ArrayList arrayList;
        String str8;
        Object obj2 = obj;
        r rVar = r.f2055a;
        Object obj3 = this.f1506b;
        switch (this.f1505a) {
            case 0:
                List list = (List) obj2;
                b bVar = ((SaldoCutiActivity) obj3).f17778D;
                if (bVar != null) {
                    bVar.k(list);
                    return rVar;
                }
                k.m("adapter");
                throw null;
            case 1:
                Throwable th = (Throwable) obj2;
                ((b) obj3).f2007c.h(Boolean.TRUE);
                return rVar;
            case 2:
                String str9 = (String) obj2;
                int i6 = EnrollUserActivity.f17807K;
                EnrollUserActivity enrollUserActivity = (EnrollUserActivity) obj3;
                if (str9 == null || d8.l.N(str9)) {
                    Context applicationContext = enrollUserActivity.getApplicationContext();
                    k.e(applicationContext, "getApplicationContext(...)");
                    String string = enrollUserActivity.getString(R.string.getSessionTokenFailedMessage);
                    k.e(string, "getString(...)");
                    a.g(applicationContext, string);
                } else {
                    try {
                        if (C1393f.v(enrollUserActivity)) {
                            enrollUserActivity.r().t(C1393f.m(enrollUserActivity));
                            enrollUserActivity.f17812F = new d(enrollUserActivity.f17815I, enrollUserActivity, str9, enrollUserActivity.f17811E, enrollUserActivity.f17813G, C0854a.f15734a, enrollUserActivity.getIntent().getStringExtra("userId"), enrollUserActivity.getIntent().getStringExtra("kodeOrganisasi"));
                        }
                    } catch (Exception e9) {
                        e9.printStackTrace();
                    }
                }
                return rVar;
            case 3:
                k.f((R0.a) obj2, "it");
                return ((Callable) obj3).call();
            case 4:
                S0.a aVar = (S0.a) obj2;
                k.f(aVar, "db");
                ((G) obj3).f2172g = aVar;
                return rVar;
            case 5:
                k.f((R0.a) obj2, "it");
                return ((V7.a) obj3).invoke();
            case 6:
                U.b bVar2 = (U.b) obj2;
                Calendar instance = Calendar.getInstance();
                Calendar instance2 = Calendar.getInstance();
                instance.setTimeInMillis(((Number) bVar2.f5512a).longValue());
                Object obj4 = bVar2.f5513b;
                instance2.setTimeInMillis(((Number) obj4).longValue());
                Object obj5 = bVar2.f5512a;
                k.e(obj5, "first");
                f fVar = (f) obj3;
                fVar.f2716D0 = a.d(((Number) obj5).longValue());
                k.e(obj4, "second");
                fVar.f2717E0 = a.d(((Number) obj4).longValue());
                if (TimeUnit.MILLISECONDS.toDays(instance2.getTimeInMillis() - instance.getTimeInMillis()) > 30) {
                    Toast.makeText(fVar.R(), "Rentang tanggal tidak boleh lebih dari 31 hari", 0).show();
                } else {
                    C0983b bVar3 = fVar.f2715C0;
                    k.c(bVar3);
                    bVar3.f16528c.setText(fVar.f2716D0);
                    C0983b bVar4 = fVar.f2715C0;
                    k.c(bVar4);
                    bVar4.f16527b.setText(fVar.f2717E0);
                }
                return rVar;
            case 7:
                if (obj2 == ((C0099a) obj3)) {
                    return "(this Collection)";
                }
                return String.valueOf(obj);
            case 8:
                R0.a aVar2 = (R0.a) obj2;
                h hVar = (h) obj3;
                R0.c C2 = aVar2.C("SELECT * FROM presensi_manual");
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
                    ? iVar = new i(0);
                    while (C2.e0()) {
                        if (C2.isNull(g5)) {
                            str8 = null;
                        } else {
                            str8 = C2.m(g5);
                        }
                        if (str8 != null && !iVar.containsKey(str8)) {
                            iVar.put(str8, new ArrayList());
                        }
                    }
                    C2.reset();
                    hVar.k(aVar2, iVar);
                    ArrayList arrayList2 = new ArrayList();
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
                        L5.i iVar2 = new L5.i(l5, l7, str, str2, d9, d10, str3, str4, str5, str6);
                        if (C2.isNull(g5)) {
                            str7 = null;
                        } else {
                            str7 = C2.m(g5);
                        }
                        if (str7 != null) {
                            arrayList = (ArrayList) iVar.get(str7);
                        } else {
                            arrayList = new ArrayList();
                        }
                        arrayList2.add(new AktivitasPresensiManual(iVar2, arrayList));
                    }
                    C2.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    C2.close();
                    throw th2;
                }
            case 9:
                List list2 = (List) obj2;
                int i9 = SelectLocActivity.f17917M;
                k.c(list2);
                SelectLocActivity selectLocActivity = (SelectLocActivity) obj3;
                if (!list2.isEmpty()) {
                    selectLocActivity.f17923G = list2;
                    R6.f fVar2 = new R6.f(list2, selectLocActivity, selectLocActivity.u(), selectLocActivity.r(), selectLocActivity.t());
                    C0075g gVar = selectLocActivity.f17919C;
                    if (gVar != null) {
                        ((RecyclerView) gVar.f2503e).setAdapter(fVar2);
                    } else {
                        k.m("binding");
                        throw null;
                    }
                } else {
                    String string2 = selectLocActivity.getString(R.string.hubungiAdmin);
                    k.e(string2, "getString(...)");
                    a.h(selectLocActivity, string2);
                }
                return rVar;
            case 10:
                ((E) obj3).k(obj2);
                return rVar;
            case 11:
                return ((g) obj3).b(((Integer) obj2).intValue());
            default:
                k.f((IOException) obj2, "it");
                TimeZone timeZone = C1683e.f22887a;
                ((s8.g) obj3).f23311k = true;
                return rVar;
        }
    }
}
