package Y3;

import L8.h;
import T3.f;
import V2.n;
import android.os.Bundle;
import b3.F0;
import b3.G0;
import java.util.HashSet;
import java.util.Objects;

public final class b implements G0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6501a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f6502b;

    public b(h hVar) {
        Objects.requireNonNull(hVar);
        this.f6502b = hVar;
    }

    public final void a(long j, Bundle bundle, String str, String str2) {
        Object obj = this.f6502b;
        switch (this.f6501a) {
            case 0:
                n nVar = (n) obj;
                if (((HashSet) nVar.f5930b).contains(str2)) {
                    Bundle bundle2 = new Bundle();
                    f fVar = a.f6497a;
                    String g5 = F0.g(str2, F0.f8079c, F0.f8077a);
                    if (g5 != null) {
                        str2 = g5;
                    }
                    bundle2.putString("events", str2);
                    ((n) nVar.f5931c).t(bundle2);
                    return;
                }
                return;
            default:
                if (str != null && !a.f6497a.contains(str2)) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("name", str2);
                    bundle3.putLong("timestampInMillis", j);
                    bundle3.putBundle("params", bundle);
                    ((n) ((h) obj).f3856b).t(bundle3);
                    return;
                }
                return;
        }
    }

    public b(n nVar) {
        Objects.requireNonNull(nVar);
        this.f6502b = nVar;
    }
}
