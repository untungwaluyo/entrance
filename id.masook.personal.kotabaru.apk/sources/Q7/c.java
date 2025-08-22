package q7;

public final class c extends d {

    /* renamed from: c  reason: collision with root package name */
    public static final c f22372c = new c(0, 0);

    /* renamed from: d  reason: collision with root package name */
    public static final c f22373d = new c(180, 1);

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f22374b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i6, int i9) {
        super(i6);
        this.f22374b = i9;
    }

    public final String toString() {
        switch (this.f22374b) {
            case 0:
                return "Orientation.Vertical.Portrait";
            default:
                return "Orientation.Vertical.ReversePortrait";
        }
    }
}
