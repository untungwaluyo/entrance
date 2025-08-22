package h7;

/* renamed from: h7.b  reason: case insensitive filesystem */
public final class C1061b extends C1062c {

    /* renamed from: b  reason: collision with root package name */
    public static final C1061b f17142b = new C1061b(0);

    /* renamed from: c  reason: collision with root package name */
    public static final C1061b f17143c = new C1061b(1);

    /* renamed from: d  reason: collision with root package name */
    public static final C1061b f17144d = new C1061b(2);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f17145a;

    public /* synthetic */ C1061b(int i6) {
        this.f17145a = i6;
    }

    public final String toString() {
        switch (this.f17145a) {
            case 0:
                return "LensPosition.Back";
            case 1:
                return "LensPosition.External";
            default:
                return "LensPosition.Front";
        }
    }
}
