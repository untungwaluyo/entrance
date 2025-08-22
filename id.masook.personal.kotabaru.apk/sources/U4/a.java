package U4;

import io.sentry.C1237p1;
import io.sentry.V;
import io.sentry.util.c;

public final /* synthetic */ class a implements o, c, C1237p1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5572a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f5573b;

    public /* synthetic */ a(String str, int i6) {
        this.f5572a = i6;
        this.f5573b = str;
    }

    public void c(V v9) {
        v9.D(this.f5573b);
    }

    public Object d() {
        switch (this.f5572a) {
            case 0:
                throw new RuntimeException(this.f5573b);
            case 1:
                throw new RuntimeException(this.f5573b);
            case 2:
                throw new RuntimeException(this.f5573b);
            default:
                throw new RuntimeException(this.f5573b);
        }
    }

    public Object g() {
        return this.f5573b;
    }
}
