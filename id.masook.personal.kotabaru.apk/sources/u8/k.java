package u8;

import b3.C0388s;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import t8.C1743a;

public final class k extends C1743a {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ u f23540e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0388s f23541f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k(String str, u uVar, C0388s sVar) {
        super(str);
        this.f23540e = uVar;
        this.f23541f = sVar;
    }

    public final long a() {
        t tVar;
        u uVar = this.f23540e;
        try {
            tVar = uVar.f();
        } catch (Throwable th) {
            tVar = new t(uVar, (e) null, th, 2);
        }
        C0388s sVar = this.f23541f;
        if (!((CopyOnWriteArrayList) sVar.f8725f).contains(uVar)) {
            return -1;
        }
        ((LinkedBlockingDeque) sVar.f8726g).put(tVar);
        return -1;
    }
}
