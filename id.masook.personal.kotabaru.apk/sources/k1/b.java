package K1;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3377a;

    public /* synthetic */ b(int i6) {
        this.f3377a = i6;
    }

    public final int a(Object obj) {
        switch (this.f3377a) {
            case 0:
                return ((byte[]) obj).length;
            default:
                return ((int[]) obj).length;
        }
    }

    public final int b() {
        switch (this.f3377a) {
            case 0:
                return 1;
            default:
                return 4;
        }
    }

    public final String c() {
        switch (this.f3377a) {
            case 0:
                return "ByteArrayPool";
            default:
                return "IntegerArrayPool";
        }
    }
}
