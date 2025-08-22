package s0;

import java.util.ArrayList;
import kotlin.jvm.internal.j;

public final class O implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f22978a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ P f22979b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C1700h f22980c;

    public /* synthetic */ O(C1700h hVar, P p5, int i6) {
        this.f22978a = i6;
        this.f22980c = hVar;
        this.f22979b = p5;
    }

    public final void run() {
        switch (this.f22978a) {
            case 0:
                ArrayList arrayList = this.f22980c.f23034b;
                P p5 = this.f22979b;
                if (arrayList.contains(p5)) {
                    j.a(p5.f22983c.f23076G, p5.f22981a);
                    return;
                }
                return;
            default:
                C1700h hVar = this.f22980c;
                ArrayList arrayList2 = hVar.f23034b;
                P p7 = this.f22979b;
                arrayList2.remove(p7);
                hVar.f23035c.remove(p7);
                return;
        }
    }
}
