package W1;

import b3.R0;
import java.util.Objects;

public final class p implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6172a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f6173b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f6174c;

    public /* synthetic */ p(int i6, Object obj, boolean z9) {
        this.f6172a = i6;
        this.f6174c = obj;
        this.f6173b = z9;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0053, code lost:
        if (r3 != r4) goto L_0x0055;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r9 = this;
            int r0 = r9.f6172a
            switch(r0) {
                case 0: goto L_0x0079;
                case 1: goto L_0x006d;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Object r0 = r9.f6174c
            b3.R0 r0 = (b3.R0) r0
            java.lang.Object r1 = r0.f2148b
            b3.s0 r1 = (b3.C0389s0) r1
            boolean r2 = r1.b()
            java.lang.Boolean r3 = r1.f8754y
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L_0x0021
            java.lang.Boolean r3 = r1.f8754y
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L_0x0021
            r3 = 1
            goto L_0x0022
        L_0x0021:
            r3 = 0
        L_0x0022:
            boolean r6 = r9.f6173b
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r6)
            r1.f8754y = r7
            if (r3 != r6) goto L_0x003c
            b3.Y r3 = r1.f8737f
            b3.C0389s0.l(r3)
            b3.W r3 = r3.f8428o
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r6)
            java.lang.String r8 = "Default data collection state already set to"
            r3.b(r7, r8)
        L_0x003c:
            boolean r3 = r1.b()
            if (r3 == r2) goto L_0x0055
            boolean r3 = r1.b()
            java.lang.Boolean r7 = r1.f8754y
            if (r7 == 0) goto L_0x0053
            java.lang.Boolean r7 = r1.f8754y
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L_0x0053
            r4 = 1
        L_0x0053:
            if (r3 == r4) goto L_0x0069
        L_0x0055:
            b3.Y r1 = r1.f8737f
            b3.C0389s0.l(r1)
            b3.W r1 = r1.f8425l
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r6)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.String r4 = "Default data collection is different than actual status"
            r1.c(r3, r2, r4)
        L_0x0069:
            r0.D()
            return
        L_0x006d:
            java.lang.Object r0 = r9.f6174c
            W1.t r0 = (W1.t) r0
            W1.n r0 = r0.f6184b
            boolean r1 = r9.f6173b
            r0.a(r1)
            return
        L_0x0079:
            java.lang.Object r0 = r9.f6174c
            W1.q r0 = (W1.q) r0
            r0.getClass()
            d2.m.a()
            java.lang.Object r0 = r0.f6177b
            E1.c r0 = (E1.c) r0
            boolean r1 = r0.f907c
            boolean r2 = r9.f6173b
            r0.f907c = r2
            if (r1 == r2) goto L_0x0096
            java.lang.Object r0 = r0.f908d
            W1.n r0 = (W1.n) r0
            r0.a(r2)
        L_0x0096:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: W1.p.run():void");
    }

    public p(R0 r02, boolean z9) {
        this.f6172a = 2;
        this.f6173b = z9;
        Objects.requireNonNull(r02);
        this.f6174c = r02;
    }
}
