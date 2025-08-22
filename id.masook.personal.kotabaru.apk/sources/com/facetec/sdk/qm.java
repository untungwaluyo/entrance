package com.facetec.sdk;

import android.os.SystemClock;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.net.ssl.SSLSocket;

final class qm extends qp {

    /* renamed from: a  reason: collision with root package name */
    private final Class<?> f12872a;

    /* renamed from: b  reason: collision with root package name */
    private final Method f12873b;

    /* renamed from: c  reason: collision with root package name */
    private final Method f12874c;

    /* renamed from: d  reason: collision with root package name */
    private final Class<?> f12875d;

    /* renamed from: e  reason: collision with root package name */
    private final Method f12876e;

    public static class a implements InvocationHandler {

        /* renamed from: a  reason: collision with root package name */
        public static int f12877a;

        /* renamed from: d  reason: collision with root package name */
        public static int f12878d;

        /* renamed from: b  reason: collision with root package name */
        String f12879b;

        /* renamed from: c  reason: collision with root package name */
        boolean f12880c;

        /* renamed from: e  reason: collision with root package name */
        private final List<String> f12881e;

        public a(List<String> list) {
            this.f12881e = list;
        }

        public static int e() {
            int i6 = f12878d;
            int i9 = i6 % 6845025;
            f12878d = i6 + 1;
            if (i9 != 0) {
                return f12877a;
            }
            int uptimeMillis = (int) SystemClock.uptimeMillis();
            f12877a = uptimeMillis;
            return uptimeMillis;
        }

        public final Object invoke(Object obj, Method method, Object[] objArr) {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = or.f12340d;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return Boolean.TRUE;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.f12880c = true;
                return null;
            } else if (name.equals("protocols") && objArr.length == 0) {
                return this.f12881e;
            } else {
                if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1) {
                    Object obj2 = objArr[0];
                    if (obj2 instanceof List) {
                        List list = (List) obj2;
                        int size = list.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            if (this.f12881e.contains(list.get(i6))) {
                                String str = (String) list.get(i6);
                                this.f12879b = str;
                                return str;
                            }
                        }
                        String str2 = this.f12881e.get(0);
                        this.f12879b = str2;
                        return str2;
                    }
                }
                if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                    return method.invoke(this, objArr);
                }
                this.f12879b = (String) objArr[0];
                return null;
            }
        }
    }

    private qm(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.f12876e = method;
        this.f12874c = method2;
        this.f12873b = method3;
        this.f12872a = cls;
        this.f12875d = cls2;
    }

    public final String a(SSLSocket sSLSocket) {
        try {
            a aVar = (a) Proxy.getInvocationHandler(this.f12874c.invoke((Object) null, new Object[]{sSLSocket}));
            boolean z9 = aVar.f12880c;
            if (!z9 && aVar.f12879b == null) {
                qp.f().a(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", (Throwable) null);
                return null;
            } else if (z9) {
                return null;
            } else {
                return aVar.f12879b;
            }
        } catch (InvocationTargetException e9) {
            e = e9;
            throw or.b("unable to get selected protocol", e);
        } catch (IllegalAccessException e10) {
            e = e10;
            throw or.b("unable to get selected protocol", e);
        }
    }

    public final void b(SSLSocket sSLSocket, String str, List<oh> list) {
        List<String> c9 = qp.c(list);
        try {
            Object newProxyInstance = Proxy.newProxyInstance(qp.class.getClassLoader(), new Class[]{this.f12872a, this.f12875d}, new a(c9));
            this.f12876e.invoke((Object) null, new Object[]{sSLSocket, newProxyInstance});
        } catch (IllegalAccessException | InvocationTargetException e9) {
            throw or.b("unable to set alpn", (Exception) e9);
        }
    }

    public final void b(SSLSocket sSLSocket) {
        try {
            this.f12873b.invoke((Object) null, new Object[]{sSLSocket});
        } catch (IllegalAccessException | InvocationTargetException e9) {
            throw or.b("unable to remove alpn", (Exception) e9);
        }
    }

    public static qp a() {
        Class<SSLSocket> cls = SSLSocket.class;
        try {
            Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN");
            Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider");
            Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider");
            Class<?> cls5 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider");
            return new qm(cls2.getMethod("put", new Class[]{cls, cls3}), cls2.getMethod("get", new Class[]{cls}), cls2.getMethod("remove", new Class[]{cls}), cls4, cls5);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return null;
        }
    }
}
