package N1;

import H1.h;
import c2.b;
import java.io.File;

public final class B implements r {

    /* renamed from: b  reason: collision with root package name */
    public static final B f4191b = new B(0);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4192a;

    public /* synthetic */ B(int i6) {
        this.f4192a = i6;
    }

    public final boolean a(Object obj) {
        switch (this.f4192a) {
            case 0:
                return true;
            case 1:
                File file = (File) obj;
                return true;
            default:
                return false;
        }
    }

    public final q b(Object obj, int i6, int i9, h hVar) {
        switch (this.f4192a) {
            case 0:
                return new q(new b(obj), new C0147d(obj, 1));
            case 1:
                File file = (File) obj;
                return new q(new b(file), new C0147d(file, 0));
            default:
                return null;
        }
    }
}
