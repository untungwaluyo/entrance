package A8;

import B8.c;
import B8.d;
import E8.b;
import android.os.Build;
import android.util.Log;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import l1.C1393f;
import q8.C1619C;

public abstract class h {

    /* renamed from: a  reason: collision with root package name */
    public static volatile h f160a;

    /* renamed from: b  reason: collision with root package name */
    public static final Logger f161b = Logger.getLogger(C1619C.class.getName());

    static {
        h hVar;
        Level level;
        try {
            for (Map.Entry entry : c.f434b.entrySet()) {
                String str = (String) entry.getValue();
                Logger logger = Logger.getLogger((String) entry.getKey());
                if (c.f433a.add(logger)) {
                    logger.setUseParentHandlers(false);
                    if (Log.isLoggable(str, 3)) {
                        level = Level.FINE;
                    } else if (Log.isLoggable(str, 4)) {
                        level = Level.INFO;
                    } else {
                        level = Level.WARNING;
                    }
                    logger.setLevel(level);
                    logger.addHandler(d.f435a);
                }
            }
        } catch (RuntimeException e9) {
            e9.printStackTrace();
        }
        h hVar2 = null;
        if (d.f152e) {
            hVar = new d();
        } else {
            hVar = null;
        }
        if (hVar == null) {
            if (f.f157e) {
                hVar2 = new f();
            }
            hVar = hVar2;
        }
        if (hVar != null) {
            f160a = hVar;
            return;
        }
        throw new IllegalStateException(j.e(Build.VERSION.SDK_INT, "Expected Android API level 21+ but was "));
    }

    public abstract C1393f c(X509TrustManager x509TrustManager);

    public E8.d d(X509TrustManager x509TrustManager) {
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        return new b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public abstract void e(SSLSocket sSLSocket, String str, List list);

    public void f(Socket socket, InetSocketAddress inetSocketAddress, int i6) {
        k.f(inetSocketAddress, "address");
        socket.connect(inetSocketAddress, i6);
    }

    public abstract String g(SSLSocket sSLSocket);

    public Object h() {
        if (f161b.isLoggable(Level.FINE)) {
            return new Throwable("response.body().close()");
        }
        return null;
    }

    public abstract boolean i(String str);

    public void j(int i6, String str, Throwable th) {
        Level level;
        k.f(str, "message");
        if (i6 == 5) {
            level = Level.WARNING;
        } else {
            level = Level.INFO;
        }
        f161b.log(level, str, th);
    }

    public void k(Object obj, String str) {
        k.f(str, "message");
        if (obj == null) {
            str = str.concat(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        j(5, str, (Throwable) obj);
    }

    public SSLContext l() {
        SSLContext instance = SSLContext.getInstance("TLS");
        k.e(instance, "getInstance(...)");
        return instance;
    }

    public final String toString() {
        return getClass().getSimpleName();
    }
}
