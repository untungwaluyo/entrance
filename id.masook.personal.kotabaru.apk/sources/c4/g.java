package C4;

import D8.a;
import I4.s;
import J4.e;
import K3.A;
import K4.b;
import K4.c;
import U4.n;
import U4.o;
import X0.k;
import X0.m;
import b4.d;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import f3.C0924a;
import f3.C0928e;
import f3.C0939p;
import g6.V;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import m2.C1410e;
import y1.C1868e;
import y4.C1882a;

public final /* synthetic */ class g implements d, C0924a, C1882a, C1410e, A, o, C0928e, m {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f579a;

    public /* synthetic */ g(int i6) {
        this.f579a = i6;
    }

    public Object apply(Object obj) {
        e eVar = (e) obj;
        V v9 = s.f2672a;
        v9.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            v9.N(eVar, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    public Object d() {
        switch (this.f579a) {
            case 11:
                return new n(true);
            case 12:
                return new LinkedHashMap();
            case 13:
                return new TreeMap();
            case 14:
                return new ConcurrentHashMap();
            case 15:
                return new ConcurrentSkipListMap();
            case 16:
                return new ArrayList();
            case 17:
                return new LinkedHashSet();
            case 18:
                return new TreeSet();
            default:
                return new ArrayDeque();
        }
    }

    public Object h(a aVar) {
        switch (this.f579a) {
            case 0:
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(aVar);
            case 6:
                Set x = aVar.x(K4.a.class);
                c cVar = c.f3542c;
                if (cVar == null) {
                    synchronized (c.class) {
                        try {
                            cVar = c.f3542c;
                            if (cVar == null) {
                                cVar = new c(0);
                                c.f3542c = cVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return new b(x, cVar);
            case 8:
                return FirebaseSessionsRegistrar.getComponents$lambda$0(aVar);
            default:
                return FirebaseSessionsRegistrar.getComponents$lambda$1(aVar);
        }
    }

    public void j(k kVar, X0.n nVar) {
        switch (this.f579a) {
            case 27:
                kVar.c(nVar);
                return;
            case 28:
                kVar.b(nVar);
                return;
            default:
                kVar.a(nVar);
                return;
        }
    }

    public void o(Exception exc) {
        U8.a.f5785a.getClass();
        C1868e.j(new Object[0]);
    }

    public Object p(C0939p pVar) {
        switch (this.f579a) {
            case 1:
                return 403;
            default:
                return -1;
        }
    }
}
