package f8;

public abstract class m0 {

    /* renamed from: a  reason: collision with root package name */
    public static final ThreadLocal f16255a = new ThreadLocal();

    public static O a() {
        ThreadLocal threadLocal = f16255a;
        O o5 = (O) threadLocal.get();
        if (o5 != null) {
            return o5;
        }
        C0948d dVar = new C0948d(Thread.currentThread());
        threadLocal.set(dVar);
        return dVar;
    }
}
