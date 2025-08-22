package V4;

import S4.B;
import S4.C;
import S4.n;
import Z4.a;

public final class V implements C {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6001a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f6002b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ B f6003c;

    public /* synthetic */ V(Object obj, B b9, int i6) {
        this.f6001a = i6;
        this.f6002b = obj;
        this.f6003c = b9;
    }

    public final B a(n nVar, a aVar) {
        switch (this.f6001a) {
            case 0:
                if (aVar.f6647a == ((Class) this.f6002b)) {
                    return this.f6003c;
                }
                return null;
            case 1:
                Class cls = aVar.f6647a;
                if (!((Class) this.f6002b).isAssignableFrom(cls)) {
                    return null;
                }
                return new C0221c(this, cls);
            default:
                if (aVar.equals((a) this.f6002b)) {
                    return this.f6003c;
                }
                return null;
        }
    }

    public String toString() {
        switch (this.f6001a) {
            case 0:
                return "Factory[type=" + ((Class) this.f6002b).getName() + ",adapter=" + this.f6003c + "]";
            case 1:
                return "Factory[typeHierarchy=" + ((Class) this.f6002b).getName() + ",adapter=" + this.f6003c + "]";
            default:
                return super.toString();
        }
    }
}
