package G6;

import H7.a;
import V7.l;
import androidx.lifecycle.G;
import kotlin.jvm.internal.f;

public final /* synthetic */ class d implements G, f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1507a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ l f1508b;

    public /* synthetic */ d(l lVar, int i6) {
        this.f1507a = i6;
        this.f1508b = lVar;
    }

    public final /* synthetic */ void a(Object obj) {
        switch (this.f1507a) {
            case 0:
                ((c) this.f1508b).invoke(obj);
                return;
            case 1:
                ((H6.f) this.f1508b).invoke(obj);
                return;
            case 2:
                ((c) this.f1508b).invoke(obj);
                return;
            default:
                ((c) this.f1508b).invoke(obj);
                return;
        }
    }

    public final boolean equals(Object obj) {
        switch (this.f1507a) {
            case 0:
                if (!(obj instanceof G) || !(obj instanceof f)) {
                    return false;
                }
                return ((c) this.f1508b).equals(((f) obj).getFunctionDelegate());
            case 1:
                if (!(obj instanceof G) || !(obj instanceof f)) {
                    return false;
                }
                return ((H6.f) this.f1508b).equals(((f) obj).getFunctionDelegate());
            case 2:
                if (!(obj instanceof G) || !(obj instanceof f)) {
                    return false;
                }
                return ((c) this.f1508b).equals(((f) obj).getFunctionDelegate());
            default:
                if (!(obj instanceof G) || !(obj instanceof f)) {
                    return false;
                }
                return ((c) this.f1508b).equals(((f) obj).getFunctionDelegate());
        }
    }

    public final a getFunctionDelegate() {
        switch (this.f1507a) {
            case 0:
                return (c) this.f1508b;
            case 1:
                return (H6.f) this.f1508b;
            case 2:
                return (c) this.f1508b;
            default:
                return (c) this.f1508b;
        }
    }

    public final int hashCode() {
        switch (this.f1507a) {
            case 0:
                return ((c) this.f1508b).hashCode();
            case 1:
                return ((H6.f) this.f1508b).hashCode();
            case 2:
                return ((c) this.f1508b).hashCode();
            default:
                return ((c) this.f1508b).hashCode();
        }
    }
}
