package X0;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.j;
import z.e;

public final class v {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f6366a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final View f6367b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f6368c = new ArrayList();

    public v(View view) {
        this.f6367b = view;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r3 = (X0.v) r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof X0.v
            if (r0 == 0) goto L_0x0018
            X0.v r3 = (X0.v) r3
            android.view.View r0 = r3.f6367b
            android.view.View r1 = r2.f6367b
            if (r1 != r0) goto L_0x0018
            java.util.HashMap r0 = r2.f6366a
            java.util.HashMap r3 = r3.f6366a
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0018
            r3 = 1
            return r3
        L_0x0018:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X0.v.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return this.f6366a.hashCode() + (this.f6367b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder c9 = e.c("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        c9.append(this.f6367b);
        c9.append("\n");
        String f9 = j.f(c9.toString(), "    values:");
        HashMap hashMap = this.f6366a;
        for (String str : hashMap.keySet()) {
            f9 = f9 + "    " + str + ": " + hashMap.get(str) + "\n";
        }
        return f9;
    }
}
