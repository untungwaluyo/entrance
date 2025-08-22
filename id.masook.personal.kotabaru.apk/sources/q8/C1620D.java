package q8;

/* renamed from: q8.D  reason: case insensitive filesystem */
public enum C1620D {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic"),
    HTTP_3("h3");
    

    /* renamed from: b  reason: collision with root package name */
    public static final C1651q f22441b = null;

    /* renamed from: a  reason: collision with root package name */
    public final String f22449a;

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, q8.q] */
    static {
        f22441b = new Object();
    }

    /* access modifiers changed from: public */
    C1620D(String str) {
        this.f22449a = str;
    }

    public final String toString() {
        return this.f22449a;
    }
}
