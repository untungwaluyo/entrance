package i8;

import L7.i;
import N7.j;
import V7.p;
import h8.d;
import j8.C1309g;

/* renamed from: i8.c  reason: case insensitive filesystem */
public final class C1132c extends C1309g {

    /* renamed from: d  reason: collision with root package name */
    public final j f17488d;

    /* renamed from: e  reason: collision with root package name */
    public final j f17489e;

    public C1132c(p pVar, i iVar, int i6, d dVar) {
        super(iVar, i6, dVar);
        j jVar = (j) pVar;
        this.f17488d = jVar;
        this.f17489e = jVar;
    }

    /* JADX WARNING: type inference failed for: r7v3, types: [N7.j, V7.p] */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0053 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(h8.w r6, L7.d r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof i8.C1131b
            if (r0 == 0) goto L_0x0013
            r0 = r7
            i8.b r0 = (i8.C1131b) r0
            int r1 = r0.f17487g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f17487g = r1
            goto L_0x001a
        L_0x0013:
            i8.b r0 = new i8.b
            N7.c r7 = (N7.c) r7
            r0.<init>(r5, r7)
        L_0x001a:
            java.lang.Object r7 = r0.f17485e
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f17487g
            H7.r r3 = H7.r.f2055a
            r4 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r4) goto L_0x002d
            h8.w r6 = r0.f17484d
            com.bumptech.glide.c.p(r7)
            goto L_0x0049
        L_0x002d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0035:
            com.bumptech.glide.c.p(r7)
            r0.f17484d = r6
            r0.f17487g = r4
            N7.j r7 = r5.f17488d
            java.lang.Object r7 = r7.invoke(r6, r0)
            if (r7 != r1) goto L_0x0045
            goto L_0x0046
        L_0x0045:
            r7 = r3
        L_0x0046:
            if (r7 != r1) goto L_0x0049
            return r1
        L_0x0049:
            h8.v r6 = (h8.v) r6
            h8.i r6 = r6.f17215d
            boolean r6 = r6.m()
            if (r6 == 0) goto L_0x0054
            return r3
        L_0x0054:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: i8.C1132c.c(h8.w, L7.d):java.lang.Object");
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [N7.j, V7.p] */
    public final C1309g d(i iVar, int i6, d dVar) {
        return new C1132c(this.f17489e, iVar, i6, dVar);
    }

    public final String toString() {
        return "block[" + this.f17488d + "] -> " + super.toString();
    }
}
