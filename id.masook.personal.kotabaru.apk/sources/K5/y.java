package K5;

import A6.i;
import H7.r;
import R0.a;
import R0.c;
import V7.l;
import androidx.lifecycle.C;
import androidx.lifecycle.D;
import androidx.lifecycle.E;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.t;
import v7.C1806a;

public final /* synthetic */ class y implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3573a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f3574b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Serializable f3575c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f3576d;

    public /* synthetic */ y(Object obj, Serializable serializable, Object obj2, int i6) {
        this.f3573a = i6;
        this.f3574b = obj;
        this.f3575c = serializable;
        this.f3576d = obj2;
    }

    public final Object invoke(Object obj) {
        Long l5;
        String str;
        String str2;
        String str3;
        switch (this.f3573a) {
            case 0:
                c C2 = ((a) obj).C("SELECT * FROM stat_presensi_today WHERE user_id=? AND organisasi_id=? AND tanggal=?");
                String str4 = (String) this.f3574b;
                if (str4 == null) {
                    try {
                        C2.i(1);
                    } catch (Throwable th) {
                        C2.close();
                        throw th;
                    }
                } else {
                    C2.v(1, str4);
                }
                String str5 = (String) this.f3575c;
                if (str5 == null) {
                    C2.i(2);
                } else {
                    C2.v(2, str5);
                }
                String str6 = (String) this.f3576d;
                if (str6 == null) {
                    C2.i(3);
                } else {
                    C2.v(3, str6);
                }
                int g5 = C1806a.g(C2, "id");
                int g9 = C1806a.g(C2, "user_id");
                int g10 = C1806a.g(C2, "organisasi_id");
                int g11 = C1806a.g(C2, "tanggal");
                int g12 = C1806a.g(C2, "status");
                ArrayList arrayList = new ArrayList();
                while (C2.e0()) {
                    String str7 = null;
                    if (C2.isNull(g5)) {
                        l5 = null;
                    } else {
                        l5 = Long.valueOf(C2.getLong(g5));
                    }
                    if (C2.isNull(g9)) {
                        str = null;
                    } else {
                        str = C2.m(g9);
                    }
                    if (C2.isNull(g10)) {
                        str2 = null;
                    } else {
                        str2 = C2.m(g10);
                    }
                    if (C2.isNull(g11)) {
                        str3 = null;
                    } else {
                        str3 = C2.m(g11);
                    }
                    if (!C2.isNull(g12)) {
                        str7 = C2.m(g12);
                    }
                    arrayList.add(new L5.l(l5, str, str2, str3, str7));
                }
                C2.close();
                return arrayList;
            default:
                C c9 = (C) ((l) this.f3574b).invoke(obj);
                t tVar = (t) this.f3575c;
                Object obj2 = tVar.f20330a;
                if (obj2 != c9) {
                    E e9 = (E) this.f3576d;
                    if (obj2 != null) {
                        D d9 = (D) e9.f7570l.b((C) obj2);
                        if (d9 != null) {
                            d9.f7567a.i(d9);
                        }
                    }
                    tVar.f20330a = c9;
                    if (c9 != null) {
                        e9.l(c9, new i(new G6.c(e9, 10), 16));
                    }
                }
                return r.f2055a;
        }
    }
}
