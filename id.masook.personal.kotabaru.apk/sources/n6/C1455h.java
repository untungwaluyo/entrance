package n6;

import H7.r;
import L7.d;
import L7.i;
import V7.l;
import androidx.lifecycle.F;
import androidx.lifecycle.Q;
import f8.C0965v;
import f8.C0966w;
import java.util.ArrayList;

/* renamed from: n6.h  reason: case insensitive filesystem */
public final /* synthetic */ class C1455h implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1465r f20883a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f20884b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f20885c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ArrayList f20886d;

    public /* synthetic */ C1455h(C1465r rVar, String str, int i6, ArrayList arrayList) {
        this.f20883a = rVar;
        this.f20884b = str;
        this.f20885c = i6;
        this.f20886d = arrayList;
    }

    public final Object invoke(Object obj) {
        Throwable th = (Throwable) obj;
        C1465r rVar = this.f20883a;
        rVar.getClass();
        C1465r rVar2 = rVar;
        boolean P9 = C0966w.q(Q.g(rVar), (i) null, (C0965v) null, new C1462o(rVar2, this.f20884b, this.f20885c, this.f20886d, (d) null), 3).P();
        F f9 = rVar.f20925e;
        if (P9) {
            f9.h(Boolean.TRUE);
        } else {
            f9.h(Boolean.FALSE);
        }
        return r.f2055a;
    }
}
