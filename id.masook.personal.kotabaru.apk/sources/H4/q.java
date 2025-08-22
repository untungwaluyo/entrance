package h4;

import j4.C1293c;

public final /* synthetic */ class q implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16986a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ r f16987b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f16988c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f16989d;

    public /* synthetic */ q(r rVar, long j, String str, int i6) {
        this.f16986a = i6;
        this.f16987b = rVar;
        this.f16988c = j;
        this.f16989d = str;
    }

    public final void run() {
        switch (this.f16986a) {
            case 0:
                r rVar = this.f16987b;
                rVar.f17003o.f17439b.a(new q(rVar, this.f16988c, this.f16989d, 1));
                return;
            default:
                m mVar = this.f16987b.f16996g;
                t tVar = mVar.f16976n;
                if (tVar == null || !tVar.f17015e.get()) {
                    ((C1293c) mVar.f16972i.f19682b).d(this.f16988c, this.f16989d);
                    return;
                }
                return;
        }
    }
}
