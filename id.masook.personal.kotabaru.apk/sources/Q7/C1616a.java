package q7;

/* renamed from: q7.a  reason: case insensitive filesystem */
public final class C1616a extends b {

    /* renamed from: c  reason: collision with root package name */
    public static final C1616a f22369c = new C1616a(90, 0);

    /* renamed from: d  reason: collision with root package name */
    public static final C1616a f22370d = new C1616a(270, 1);

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f22371b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1616a(int i6, int i9) {
        super(i6);
        this.f22371b = i9;
    }

    public final String toString() {
        switch (this.f22371b) {
            case 0:
                return "Orientation.Horizontal.Landscape";
            default:
                return "Orientation.Horizontal.ReverseLandscape";
        }
    }
}
