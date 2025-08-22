package J1;

public final class m {

    /* renamed from: b  reason: collision with root package name */
    public static final m f3035b = new m(0);

    /* renamed from: c  reason: collision with root package name */
    public static final m f3036c = new m(1);

    /* renamed from: d  reason: collision with root package name */
    public static final m f3037d = new m(2);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3038a;

    public /* synthetic */ m(int i6) {
        this.f3038a = i6;
    }

    public final boolean a(int i6) {
        switch (this.f3038a) {
            case 0:
                return false;
            case 1:
                return (i6 == 3 || i6 == 5) ? false : true;
            default:
                return i6 == 2;
        }
    }
}
