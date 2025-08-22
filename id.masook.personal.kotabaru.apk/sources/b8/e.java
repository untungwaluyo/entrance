package B8;

import A8.f;
import A8.h;
import android.os.Build;
import d4.C0846b;
import d8.C0857a;
import io.sentry.hints.i;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.k;

public class e implements n {

    /* renamed from: f  reason: collision with root package name */
    public static final i f436f = new i(1);

    /* renamed from: a  reason: collision with root package name */
    public final Class f437a;

    /* renamed from: b  reason: collision with root package name */
    public final Method f438b;

    /* renamed from: c  reason: collision with root package name */
    public final Method f439c;

    /* renamed from: d  reason: collision with root package name */
    public final Method f440d;

    /* renamed from: e  reason: collision with root package name */
    public final Method f441e;

    public e(Class cls) {
        this.f437a = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", new Class[]{Boolean.TYPE});
        k.e(declaredMethod, "getDeclaredMethod(...)");
        this.f438b = declaredMethod;
        this.f439c = cls.getMethod("setHostname", new Class[]{String.class});
        this.f440d = cls.getMethod("getAlpnSelectedProtocol", new Class[0]);
        this.f441e = cls.getMethod("setAlpnProtocols", new Class[]{byte[].class});
    }

    public final String a(SSLSocket sSLSocket) {
        if (!this.f437a.isInstance(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f440d.invoke(sSLSocket, new Object[0]);
            if (bArr != null) {
                return new String(bArr, C0857a.f15772a);
            }
            return null;
        } catch (IllegalAccessException e9) {
            throw new AssertionError(e9);
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if ((cause instanceof NullPointerException) && k.a(((NullPointerException) cause).getMessage(), "ssl == null")) {
                return null;
            }
            throw new AssertionError(e10);
        }
    }

    public final boolean b(SSLSocket sSLSocket) {
        return this.f437a.isInstance(sSLSocket);
    }

    public final boolean c() {
        boolean z9 = f.f157e;
        return f.f157e;
    }

    public final void d(SSLSocket sSLSocket, String str, List list) {
        k.f(list, "protocols");
        if (this.f437a.isInstance(sSLSocket)) {
            try {
                this.f438b.invoke(sSLSocket, new Object[]{Boolean.TRUE});
                if (str != null && Build.VERSION.SDK_INT <= 23) {
                    this.f439c.invoke(sSLSocket, new Object[]{str});
                }
                Method method = this.f441e;
                h hVar = h.f160a;
                method.invoke(sSLSocket, new Object[]{C0846b.j(list)});
            } catch (IllegalAccessException e9) {
                throw new AssertionError(e9);
            } catch (InvocationTargetException e10) {
                throw new AssertionError(e10);
            }
        }
    }
}
