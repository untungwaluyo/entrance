package p1;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public final /* synthetic */ class j implements x {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f22016a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f22017b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f22018c;

    public /* synthetic */ j(String str, AtomicBoolean atomicBoolean, int i6) {
        this.f22016a = i6;
        this.f22017b = str;
        this.f22018c = atomicBoolean;
    }

    public final void onResult(Object obj) {
        switch (this.f22016a) {
            case 0:
                h hVar = (h) obj;
                HashMap hashMap = l.f22023a;
                hashMap.remove(this.f22017b);
                this.f22018c.set(true);
                if (hashMap.size() == 0) {
                    l.j();
                    return;
                }
                return;
            default:
                Throwable th = (Throwable) obj;
                HashMap hashMap2 = l.f22023a;
                hashMap2.remove(this.f22017b);
                this.f22018c.set(true);
                if (hashMap2.size() == 0) {
                    l.j();
                    return;
                }
                return;
        }
    }
}
