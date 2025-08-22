package V4;

import S4.q;
import java.net.InetAddress;
import java.net.URI;
import java.net.URL;
import java.util.BitSet;
import java.util.Currency;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

public abstract class f0 {

    /* renamed from: A  reason: collision with root package name */
    public static final V f6015A;

    /* renamed from: B  reason: collision with root package name */
    public static final C0227i f6016B = C0228j.f6046d;

    /* renamed from: a  reason: collision with root package name */
    public static final V f6017a = new V(Class.class, new L().a(), 0);

    /* renamed from: b  reason: collision with root package name */
    public static final V f6018b = new V(BitSet.class, new W().a(), 0);

    /* renamed from: c  reason: collision with root package name */
    public static final Z f6019c = new Z();

    /* renamed from: d  reason: collision with root package name */
    public static final X f6020d;

    /* renamed from: e  reason: collision with root package name */
    public static final X f6021e = new X(Byte.TYPE, Byte.class, new a0());

    /* renamed from: f  reason: collision with root package name */
    public static final X f6022f = new X(Short.TYPE, Short.class, new b0());

    /* renamed from: g  reason: collision with root package name */
    public static final X f6023g = new X(Integer.TYPE, Integer.class, new c0());

    /* renamed from: h  reason: collision with root package name */
    public static final V f6024h = new V(AtomicInteger.class, new d0().a(), 0);

    /* renamed from: i  reason: collision with root package name */
    public static final V f6025i = new V(AtomicBoolean.class, new e0().a(), 0);
    public static final V j = new V(AtomicIntegerArray.class, new B().a(), 0);

    /* renamed from: k  reason: collision with root package name */
    public static final C f6026k = new C();

    /* renamed from: l  reason: collision with root package name */
    public static final X f6027l = new X(Character.TYPE, Character.class, new F());

    /* renamed from: m  reason: collision with root package name */
    public static final H f6028m = new H();

    /* renamed from: n  reason: collision with root package name */
    public static final I f6029n = new I();

    /* renamed from: o  reason: collision with root package name */
    public static final J f6030o = new J();

    /* renamed from: p  reason: collision with root package name */
    public static final V f6031p;

    /* renamed from: q  reason: collision with root package name */
    public static final V f6032q = new V(StringBuilder.class, new K(), 0);

    /* renamed from: r  reason: collision with root package name */
    public static final V f6033r = new V(StringBuffer.class, new M(), 0);

    /* renamed from: s  reason: collision with root package name */
    public static final V f6034s = new V(URL.class, new N(), 0);

    /* renamed from: t  reason: collision with root package name */
    public static final V f6035t = new V(URI.class, new O(), 0);

    /* renamed from: u  reason: collision with root package name */
    public static final V f6036u = new V(InetAddress.class, new P(), 1);

    /* renamed from: v  reason: collision with root package name */
    public static final V f6037v = new V(UUID.class, new Q(), 0);

    /* renamed from: w  reason: collision with root package name */
    public static final V f6038w = new V(Currency.class, new S().a(), 0);
    public static final C0233o x = new C0233o(new T(), 2);

    /* renamed from: y  reason: collision with root package name */
    public static final V f6039y = new V(Locale.class, new U(), 0);

    /* renamed from: z  reason: collision with root package name */
    public static final C0231m f6040z;

    static {
        Y y8 = new Y();
        f6020d = new X(Boolean.TYPE, Boolean.class, y8);
        new D();
        new E();
        G g5 = new G();
        f6031p = new V(String.class, g5, 0);
        C0231m mVar = C0231m.f6054a;
        f6040z = mVar;
        f6015A = new V(q.class, mVar, 1);
    }
}
