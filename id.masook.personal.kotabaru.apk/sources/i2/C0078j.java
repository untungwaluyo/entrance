package I2;

import G2.c;
import android.accounts.Account;
import java.util.Collections;
import java.util.Set;

/* renamed from: I2.j  reason: case insensitive filesystem */
public abstract class C0078j extends C0073e implements c {

    /* renamed from: y  reason: collision with root package name */
    public final Set f2526y;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0078j(android.content.Context r10, android.os.Looper r11, int r12, I2.C0075g r13, G2.g r14, G2.h r15) {
        /*
            r9 = this;
            I2.O r3 = I2.O.a(r10)
            F2.e r4 = F2.e.f1142d
            I2.D.g(r14)
            I2.D.g(r15)
            I2.p r6 = new I2.p
            r6.<init>(r14)
            I2.p r7 = new I2.p
            r7.<init>(r15)
            java.lang.Object r14 = r13.f2502d
            r8 = r14
            java.lang.String r8 = (java.lang.String) r8
            r0 = r9
            r1 = r10
            r2 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r10 = r13.f2500b
            java.util.Set r10 = (java.util.Set) r10
            java.util.Iterator r11 = r10.iterator()
        L_0x002a:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L_0x0045
            java.lang.Object r12 = r11.next()
            com.google.android.gms.common.api.Scope r12 = (com.google.android.gms.common.api.Scope) r12
            boolean r12 = r10.contains(r12)
            if (r12 == 0) goto L_0x003d
            goto L_0x002a
        L_0x003d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Expanding scopes is not permitted, use implied scopes instead"
            r10.<init>(r11)
            throw r10
        L_0x0045:
            r9.f2526y = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.C0078j.<init>(android.content.Context, android.os.Looper, int, I2.g, G2.g, G2.h):void");
    }

    public final Set c() {
        if (m()) {
            return this.f2526y;
        }
        return Collections.emptySet();
    }

    public final Account p() {
        return null;
    }

    public final Set s() {
        return this.f2526y;
    }
}
