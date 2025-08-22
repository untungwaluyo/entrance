package J8;

import H7.r;
import I8.B;
import V7.p;
import java.io.IOException;
import kotlin.jvm.internal.t;

public final /* synthetic */ class g implements p {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3251a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ t f3252b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ B f3253c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ t f3254d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ t f3255e;

    public /* synthetic */ g(B b9, t tVar, t tVar2, t tVar3) {
        this.f3253c = b9;
        this.f3252b = tVar;
        this.f3254d = tVar2;
        this.f3255e = tVar3;
    }

    public final Object invoke(Object obj, Object obj2) {
        boolean z9;
        boolean z10;
        int i6 = this.f3251a;
        int intValue = ((Integer) obj).intValue();
        Long l5 = (Long) obj2;
        switch (i6) {
            case 0:
                long longValue = l5.longValue();
                if (intValue == 21589) {
                    long j = 1;
                    if (longValue >= 1) {
                        B b9 = this.f3253c;
                        byte e9 = b9.e();
                        boolean z11 = true;
                        if ((e9 & 1) == 1) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if ((e9 & 2) == 2) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if ((e9 & 4) != 4) {
                            z11 = false;
                        }
                        if (z9) {
                            j = 5;
                        }
                        if (z10) {
                            j += 4;
                        }
                        if (z11) {
                            j += 4;
                        }
                        if (longValue >= j) {
                            if (z9) {
                                this.f3252b.f20330a = Integer.valueOf(b9.r());
                            }
                            if (z10) {
                                this.f3254d.f20330a = Integer.valueOf(b9.r());
                            }
                            if (z11) {
                                this.f3255e.f20330a = Integer.valueOf(b9.r());
                            }
                        } else {
                            throw new IOException("bad zip: extended timestamp extra too short");
                        }
                    } else {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                }
                return r.f2055a;
            default:
                long longValue2 = l5.longValue();
                if (intValue == 1) {
                    t tVar = this.f3252b;
                    if (tVar.f20330a != null) {
                        throw new IOException("bad zip: NTFS extra attribute tag 0x0001 repeated");
                    } else if (longValue2 == 24) {
                        B b10 = this.f3253c;
                        tVar.f20330a = Long.valueOf(b10.t());
                        this.f3254d.f20330a = Long.valueOf(b10.t());
                        this.f3255e.f20330a = Long.valueOf(b10.t());
                    } else {
                        throw new IOException("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                    }
                }
                return r.f2055a;
        }
    }

    public /* synthetic */ g(t tVar, B b9, t tVar2, t tVar3) {
        this.f3252b = tVar;
        this.f3253c = b9;
        this.f3254d = tVar2;
        this.f3255e = tVar3;
    }
}
