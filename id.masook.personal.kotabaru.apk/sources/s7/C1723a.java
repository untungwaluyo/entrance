package s7;

/* renamed from: s7.a  reason: case insensitive filesystem */
public final class C1723a extends C1724b {

    /* renamed from: b  reason: collision with root package name */
    public static final C1723a f23229b = new C1723a(0);

    /* renamed from: c  reason: collision with root package name */
    public static final C1723a f23230c = new C1723a(1);

    /* renamed from: d  reason: collision with root package name */
    public static final C1723a f23231d = new C1723a(2);

    /* renamed from: e  reason: collision with root package name */
    public static final C1723a f23232e = new C1723a(3);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f23233a;

    public /* synthetic */ C1723a(int i6) {
        this.f23233a = i6;
    }

    public final String toString() {
        switch (this.f23233a) {
            case 0:
                return "AntiBandingMode.Auto";
            case 1:
                return "AntiBandingMode.HZ50";
            case 2:
                return "AntiBandingMode.HZ60";
            default:
                return "AntiBandingMode.None";
        }
    }
}
