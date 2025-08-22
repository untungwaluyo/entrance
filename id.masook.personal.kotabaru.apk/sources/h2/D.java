package H2;

import E4.b;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
import s0.C1709q;

public final class D extends C1709q implements f {

    /* renamed from: W  reason: collision with root package name */
    public static final WeakHashMap f1890W = new WeakHashMap();

    /* renamed from: V  reason: collision with root package name */
    public final b f1891V = new b((byte) 0, 1);

    public final void B(Bundle bundle) {
        super.B(bundle);
        this.f1891V.i(bundle);
    }

    public final void D() {
        this.f23074E = true;
        b bVar = this.f1891V;
        bVar.f1009b = 5;
        for (l lVar : ((Map) bVar.f1010c).values()) {
            lVar.getClass();
        }
    }

    public final void I() {
        this.f23074E = true;
        b bVar = this.f1891V;
        bVar.f1009b = 3;
        for (l d9 : ((Map) bVar.f1010c).values()) {
            d9.d();
        }
    }

    public final void J(Bundle bundle) {
        this.f1891V.j(bundle);
    }

    public final void K() {
        this.f23074E = true;
        b bVar = this.f1891V;
        bVar.f1009b = 2;
        for (l lVar : ((Map) bVar.f1010c).values()) {
            lVar.f1925b = true;
            lVar.d();
        }
    }

    public final void L() {
        this.f23074E = true;
        b bVar = this.f1891V;
        bVar.f1009b = 4;
        for (l c9 : ((Map) bVar.f1010c).values()) {
            c9.c();
        }
    }

    public final void c(l lVar) {
        this.f1891V.g(lVar);
    }

    public final l d() {
        return l.class.cast(((Map) this.f1891V.f1010c).get("ConnectionlessLifecycleHelper"));
    }

    public final void j(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.j(str, fileDescriptor, printWriter, strArr);
        for (l lVar : ((Map) this.f1891V.f1010c).values()) {
            lVar.getClass();
        }
    }

    public final void z(int i6, int i9, Intent intent) {
        super.z(i6, i9, intent);
        this.f1891V.h(i6, i9, intent);
    }
}
