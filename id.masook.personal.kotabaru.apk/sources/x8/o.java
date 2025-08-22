package x8;

import H7.r;
import V7.a;
import java.io.IOException;

public final /* synthetic */ class o implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f24257a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f24258b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f24259c;

    public /* synthetic */ o(q qVar, int i6, int i9) {
        this.f24257a = qVar;
        this.f24258b = i6;
        this.f24259c = i9;
    }

    public final Object invoke() {
        int i6 = this.f24258b;
        int i9 = this.f24259c;
        q qVar = this.f24257a;
        qVar.getClass();
        try {
            qVar.f24284w.n(i6, i9, true);
        } catch (IOException e9) {
            C1846b bVar = C1846b.PROTOCOL_ERROR;
            qVar.a(bVar, bVar, e9);
        }
        return r.f2055a;
    }
}
