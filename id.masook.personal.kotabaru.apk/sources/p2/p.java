package p2;

import G7.a;
import android.content.Context;
import com.facebook.stetho.common.Utf8Charset;
import g6.V;
import i.C1096w;
import io.sentry.android.core.Z;
import io.sentry.transport.o;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import m2.C1408c;
import n2.C1440a;
import u2.c;
import v2.C1793h;
import v2.C1795j;
import y2.C1869a;

public final class p {

    /* renamed from: e  reason: collision with root package name */
    public static volatile o f22176e;

    /* renamed from: a  reason: collision with root package name */
    public final C1869a f22177a;

    /* renamed from: b  reason: collision with root package name */
    public final C1869a f22178b;

    /* renamed from: c  reason: collision with root package name */
    public final c f22179c;

    /* renamed from: d  reason: collision with root package name */
    public final C1793h f22180d;

    public p(C1869a aVar, C1869a aVar2, c cVar, C1793h hVar, C1795j jVar) {
        this.f22177a = aVar;
        this.f22178b = aVar2;
        this.f22179c = cVar;
        this.f22180d = hVar;
        jVar.getClass();
        jVar.f23664a.execute(new Z(jVar, 19));
    }

    public static p a() {
        o oVar = f22176e;
        if (oVar != null) {
            return (p) ((a) oVar.f19450g).get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static void b(Context context) {
        if (f22176e == null) {
            synchronized (p.class) {
                try {
                    if (f22176e == null) {
                        C1096w wVar = new C1096w(9);
                        context.getClass();
                        wVar.f17359b = context;
                        f22176e = wVar.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final o c(C1440a aVar) {
        Set set;
        byte[] bArr;
        if (aVar instanceof j) {
            aVar.getClass();
            set = Collections.unmodifiableSet(C1440a.f20787d);
        } else {
            set = Collections.singleton(new C1408c("proto"));
        }
        V a3 = i.a();
        aVar.getClass();
        a3.f16482b = "cct";
        String str = aVar.f20790a;
        String str2 = aVar.f20791b;
        if (str2 == null && str == null) {
            bArr = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bArr = ("1$" + str + "\\" + str2).getBytes(Charset.forName(Utf8Charset.NAME));
        }
        a3.f16483c = bArr;
        return new o(set, a3.K(), this);
    }
}
