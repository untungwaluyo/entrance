package J8;

import H7.r;
import I8.B;
import V7.p;
import java.io.IOException;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;

public final /* synthetic */ class h implements p {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f3256a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f3257b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ s f3258c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ B f3259d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ s f3260e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ s f3261f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ t f3262g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ t f3263h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ t f3264i;

    public /* synthetic */ h(q qVar, long j, s sVar, B b9, s sVar2, s sVar3, t tVar, t tVar2, t tVar3) {
        this.f3256a = qVar;
        this.f3257b = j;
        this.f3258c = sVar;
        this.f3259d = b9;
        this.f3260e = sVar2;
        this.f3261f = sVar3;
        this.f3262g = tVar;
        this.f3263h = tVar2;
        this.f3264i = tVar3;
    }

    public final Object invoke(Object obj, Object obj2) {
        long j;
        int intValue = ((Integer) obj).intValue();
        long longValue = ((Long) obj2).longValue();
        B b9 = this.f3259d;
        if (intValue == 1) {
            q qVar = this.f3256a;
            if (!qVar.f20327a) {
                qVar.f20327a = true;
                if (longValue >= this.f3257b) {
                    s sVar = this.f3258c;
                    long j5 = sVar.f20329a;
                    if (j5 == 4294967295L) {
                        j5 = b9.t();
                    }
                    sVar.f20329a = j5;
                    s sVar2 = this.f3260e;
                    long j9 = 0;
                    if (sVar2.f20329a == 4294967295L) {
                        j = b9.t();
                    } else {
                        j = 0;
                    }
                    sVar2.f20329a = j;
                    s sVar3 = this.f3261f;
                    if (sVar3.f20329a == 4294967295L) {
                        j9 = b9.t();
                    }
                    sVar3.f20329a = j9;
                } else {
                    throw new IOException("bad zip: zip64 extra too short");
                }
            } else {
                throw new IOException("bad zip: zip64 extra repeated");
            }
        } else if (intValue == 10) {
            if (longValue >= 4) {
                b9.p0(4);
                b.e(b9, (int) (longValue - 4), new g(this.f3262g, b9, this.f3263h, this.f3264i));
            } else {
                throw new IOException("bad zip: NTFS extra too short");
            }
        }
        return r.f2055a;
    }
}
