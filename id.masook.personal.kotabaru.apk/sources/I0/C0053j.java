package I0;

import H7.r;
import I7.n;
import I7.u;
import J7.j;
import V7.l;
import f8.a0;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.k;

/* renamed from: I0.j  reason: case insensitive filesystem */
public final /* synthetic */ class C0053j extends i implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2318a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0053j(int i6, Object obj, Class cls, String str, String str2, int i9, int i10) {
        super(i6, obj, cls, str, str2, i9);
        this.f2318a = i10;
    }

    /* JADX INFO: finally extract failed */
    public final Object invoke(Object obj) {
        switch (this.f2318a) {
            case 0:
                Set set = (Set) obj;
                k.f(set, "p0");
                C0057n nVar = (C0057n) this.receiver;
                ReentrantLock reentrantLock = nVar.f2350e;
                reentrantLock.lock();
                try {
                    List<A> p02 = n.p0(nVar.f2349d.values());
                    reentrantLock.unlock();
                    for (A a3 : p02) {
                        a3.getClass();
                        int[] iArr = a3.f2150b;
                        int length = iArr.length;
                        Set set2 = u.f2838a;
                        if (length != 0) {
                            int i6 = 0;
                            if (length != 1) {
                                j jVar = new j();
                                int length2 = iArr.length;
                                int i9 = 0;
                                while (i6 < length2) {
                                    int i10 = i9 + 1;
                                    if (set.contains(Integer.valueOf(iArr[i6]))) {
                                        jVar.add(a3.f2151c[i9]);
                                    }
                                    i6++;
                                    i9 = i10;
                                }
                                set2 = android.support.v4.media.session.i.f(jVar);
                            } else if (set.contains(Integer.valueOf(iArr[0]))) {
                                set2 = a3.f2152d;
                            }
                        }
                        if (!set2.isEmpty()) {
                            a3.f2149a.a(set2);
                        }
                    }
                    return r.f2055a;
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            default:
                ((a0) this.receiver).k((Throwable) obj);
                return r.f2055a;
        }
    }
}
