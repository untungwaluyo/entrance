package y6;

import H7.a;
import V7.l;
import androidx.lifecycle.G;
import kotlin.jvm.internal.f;

public final /* synthetic */ class e implements G, f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f24540a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ l f24541b;

    public /* synthetic */ e(l lVar, int i6) {
        this.f24540a = i6;
        this.f24541b = lVar;
    }

    public final /* synthetic */ void a(Object obj) {
        switch (this.f24540a) {
            case 0:
                this.f24541b.invoke(obj);
                return;
            default:
                this.f24541b.invoke(obj);
                return;
        }
    }

    public final boolean equals(Object obj) {
        switch (this.f24540a) {
            case 0:
                if (!(obj instanceof G) || !(obj instanceof f)) {
                    return false;
                }
                return this.f24541b.equals(((f) obj).getFunctionDelegate());
            default:
                if (!(obj instanceof G) || !(obj instanceof f)) {
                    return false;
                }
                return this.f24541b.equals(((f) obj).getFunctionDelegate());
        }
    }

    public final a getFunctionDelegate() {
        switch (this.f24540a) {
            case 0:
                return this.f24541b;
            default:
                return this.f24541b;
        }
    }

    public final int hashCode() {
        switch (this.f24540a) {
            case 0:
                return this.f24541b.hashCode();
            default:
                return this.f24541b.hashCode();
        }
    }
}
