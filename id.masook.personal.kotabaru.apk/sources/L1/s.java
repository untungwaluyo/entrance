package l1;

import H7.r;
import V7.l;
import g6.C0994j;
import java.util.HashMap;

public final /* synthetic */ class s implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20406a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0994j f20407b;

    public /* synthetic */ s(C0994j jVar, int i6) {
        this.f20406a = i6;
        this.f20407b = jVar;
    }

    public final Object invoke(Object obj) {
        HashMap hashMap = (HashMap) obj;
        switch (this.f20406a) {
            case 0:
                this.f20407b.b(hashMap);
                return r.f2055a;
            default:
                this.f20407b.a(hashMap);
                return r.f2055a;
        }
    }
}
