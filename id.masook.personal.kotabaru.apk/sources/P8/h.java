package P8;

import N8.e;
import O8.b;
import a.C0252a;
import org.joda.time.base.BaseSingleFieldPeriod;

public final class h extends C0252a {

    /* renamed from: d  reason: collision with root package name */
    public static final h f4661d = new h(0);

    /* renamed from: e  reason: collision with root package name */
    public static final h f4662e = new h(1);

    /* renamed from: f  reason: collision with root package name */
    public static final h f4663f = new h(2);

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f4664c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(int i6) {
        super(5);
        this.f4664c = i6;
    }

    public final Class b() {
        switch (this.f4664c) {
            case 0:
                return b.class;
            case 1:
                return e.class;
            default:
                return BaseSingleFieldPeriod.class;
        }
    }
}
