package s7;

/* renamed from: s7.c  reason: case insensitive filesystem */
public final class C1725c extends C1726d {

    /* renamed from: b  reason: collision with root package name */
    public static final C1725c f23234b = new C1725c(0);

    /* renamed from: c  reason: collision with root package name */
    public static final C1725c f23235c = new C1725c(1);

    /* renamed from: d  reason: collision with root package name */
    public static final C1725c f23236d = new C1725c(2);

    /* renamed from: e  reason: collision with root package name */
    public static final C1725c f23237e = new C1725c(3);

    /* renamed from: f  reason: collision with root package name */
    public static final C1725c f23238f = new C1725c(4);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f23239a;

    public /* synthetic */ C1725c(int i6) {
        this.f23239a = i6;
    }

    public final String toString() {
        switch (this.f23239a) {
            case 0:
                return "Flash.Auto";
            case 1:
                return "Flash.AutoRedEye";
            case 2:
                return "Flash.Off";
            case 3:
                return "Flash.On";
            default:
                return "Flash.Torch";
        }
    }
}
