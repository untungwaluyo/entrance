package K0;

import G6.c;
import H7.r;
import L7.d;
import M7.a;
import androidx.work.impl.WorkDatabase_Impl;
import i8.C1136g;
import i8.C1137h;

public final class l implements C1136g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1136g f3313a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WorkDatabase_Impl f3314b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f3315c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c f3316d;

    public l(C1136g gVar, WorkDatabase_Impl workDatabase_Impl, boolean z9, c cVar) {
        this.f3313a = gVar;
        this.f3314b = workDatabase_Impl;
        this.f3315c = z9;
        this.f3316d = cVar;
    }

    public final Object b(C1137h hVar, d dVar) {
        Object b9 = this.f3313a.b(new k(hVar, this.f3314b, this.f3315c, this.f3316d), dVar);
        if (b9 == a.f4149a) {
            return b9;
        }
        return r.f2055a;
    }
}
