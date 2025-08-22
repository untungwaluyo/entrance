package I0;

import I7.m;
import I7.n;
import I7.u;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import android.support.v4.media.session.i;
import com.bumptech.glide.c;
import d8.s;
import f8.C0964u;
import i8.C1123B;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.k;

public final class r extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public Set f2393e;

    /* renamed from: f  reason: collision with root package name */
    public int f2394f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String[] f2395g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ C0064v f2396h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public r(String[] strArr, C0064v vVar, d dVar) {
        super(2, dVar);
        this.f2395g = strArr;
        this.f2396h = vVar;
    }

    public final d d(d dVar, Object obj) {
        return new r(this.f2395g, this.f2396h, dVar);
    }

    /* JADX INFO: finally extract failed */
    public final Object g(Object obj) {
        Set<String> set;
        a aVar = a.f4149a;
        int i6 = this.f2394f;
        C0064v vVar = this.f2396h;
        if (i6 == 0) {
            c.p(obj);
            String[] strArr = this.f2395g;
            Object[] copyOf = Arrays.copyOf(strArr, strArr.length);
            k.f(copyOf, "elements");
            Set l02 = m.l0(copyOf);
            C1123B b9 = vVar.f2410h;
            this.f2393e = l02;
            this.f2394f = 1;
            if (b9.c(l02, this) == aVar) {
                return aVar;
            }
            set = l02;
        } else if (i6 == 1) {
            set = this.f2393e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C0057n nVar = vVar.f2404b;
        k.f(set, "tables");
        ReentrantLock reentrantLock = nVar.f2350e;
        reentrantLock.lock();
        try {
            List<A> p02 = n.p0(nVar.f2349d.values());
            reentrantLock.unlock();
            for (A a3 : p02) {
                C0051h hVar = a3.f2149a;
                hVar.getClass();
                if (!(hVar instanceof C0062t)) {
                    String[] strArr2 = a3.f2151c;
                    int length = strArr2.length;
                    Set set2 = u.f2838a;
                    if (length != 0) {
                        if (length != 1) {
                            J7.j jVar = new J7.j();
                            for (String str : set) {
                                int length2 = strArr2.length;
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= length2) {
                                        break;
                                    }
                                    String str2 = strArr2[i9];
                                    if (s.w(str2, str, true)) {
                                        jVar.add(str2);
                                        break;
                                    }
                                    i9++;
                                }
                            }
                            set2 = i.f(jVar);
                        } else if (!set.isEmpty()) {
                            Iterator it = set.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (s.w((String) it.next(), strArr2[0], true)) {
                                        set2 = a3.f2152d;
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                    if (!set2.isEmpty()) {
                        a3.f2149a.a(set2);
                    }
                }
            }
            return H7.r.f2055a;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((r) d((d) obj2, (C0964u) obj)).g(H7.r.f2055a);
    }
}
