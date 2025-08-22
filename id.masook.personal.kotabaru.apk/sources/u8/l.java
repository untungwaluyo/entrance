package u8;

import java.util.concurrent.atomic.AtomicInteger;
import q8.C1643i;

public final class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final C1643i f23542a;

    /* renamed from: b  reason: collision with root package name */
    public volatile AtomicInteger f23543b = new AtomicInteger(0);

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ o f23544c;

    public l(o oVar, C1643i iVar) {
        this.f23544c = oVar;
        this.f23542a = iVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x004f A[Catch:{ all -> 0x0069, all -> 0x0041 }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x006f A[Catch:{ all -> 0x0069, all -> 0x0041 }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0088 A[Catch:{ all -> 0x0069, all -> 0x0041 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r8 = this;
            java.lang.String r0 = "Callback failure for "
            java.lang.String r1 = "canceled due to "
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "OkHttp "
            r2.<init>(r3)
            u8.o r3 = r8.f23544c
            q8.E r3 = r3.f23548b
            q8.v r3 = r3.f22450a
            java.lang.String r3 = r3.i()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            u8.o r3 = r8.f23544c
            java.lang.Thread r4 = java.lang.Thread.currentThread()
            java.lang.String r5 = r4.getName()
            r4.setName(r2)
            u8.n r2 = r3.f23550d     // Catch:{ all -> 0x0041 }
            r2.h()     // Catch:{ all -> 0x0041 }
            r2 = 0
            q8.L r2 = r3.e()     // Catch:{ IOException -> 0x006c, all -> 0x0049 }
            r6 = 1
            q8.i r7 = r8.f23542a     // Catch:{ IOException -> 0x0046, all -> 0x0043 }
            r7.e(r3, r2)     // Catch:{ IOException -> 0x0046, all -> 0x0043 }
            q8.C r0 = r3.f23547a     // Catch:{ all -> 0x0041 }
            q4.b r0 = r0.f22417a     // Catch:{ all -> 0x0041 }
        L_0x003d:
            r0.i(r8)     // Catch:{ all -> 0x0041 }
            goto L_0x0092
        L_0x0041:
            r0 = move-exception
            goto L_0x009e
        L_0x0043:
            r0 = move-exception
            r2 = 1
            goto L_0x004a
        L_0x0046:
            r1 = move-exception
            r2 = 1
            goto L_0x006d
        L_0x0049:
            r0 = move-exception
        L_0x004a:
            r3.cancel()     // Catch:{ all -> 0x0069 }
            if (r2 != 0) goto L_0x006b
            java.io.IOException r2 = new java.io.IOException     // Catch:{ all -> 0x0069 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0069 }
            r6.<init>(r1)     // Catch:{ all -> 0x0069 }
            r6.append(r0)     // Catch:{ all -> 0x0069 }
            java.lang.String r1 = r6.toString()     // Catch:{ all -> 0x0069 }
            r2.<init>(r1)     // Catch:{ all -> 0x0069 }
            android.support.v4.media.session.i.a(r2, r0)     // Catch:{ all -> 0x0069 }
            q8.i r1 = r8.f23542a     // Catch:{ all -> 0x0069 }
            r1.c(r3, r2)     // Catch:{ all -> 0x0069 }
            goto L_0x006b
        L_0x0069:
            r0 = move-exception
            goto L_0x0096
        L_0x006b:
            throw r0     // Catch:{ all -> 0x0069 }
        L_0x006c:
            r1 = move-exception
        L_0x006d:
            if (r2 == 0) goto L_0x0088
            A8.h r2 = A8.h.f160a     // Catch:{ all -> 0x0069 }
            A8.h r2 = A8.h.f160a     // Catch:{ all -> 0x0069 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0069 }
            r6.<init>(r0)     // Catch:{ all -> 0x0069 }
            java.lang.String r0 = u8.o.a(r3)     // Catch:{ all -> 0x0069 }
            r6.append(r0)     // Catch:{ all -> 0x0069 }
            java.lang.String r0 = r6.toString()     // Catch:{ all -> 0x0069 }
            r6 = 4
            r2.j(r6, r0, r1)     // Catch:{ all -> 0x0069 }
            goto L_0x008d
        L_0x0088:
            q8.i r0 = r8.f23542a     // Catch:{ all -> 0x0069 }
            r0.c(r3, r1)     // Catch:{ all -> 0x0069 }
        L_0x008d:
            q8.C r0 = r3.f23547a     // Catch:{ all -> 0x0041 }
            q4.b r0 = r0.f22417a     // Catch:{ all -> 0x0041 }
            goto L_0x003d
        L_0x0092:
            r4.setName(r5)
            return
        L_0x0096:
            q8.C r1 = r3.f23547a     // Catch:{ all -> 0x0041 }
            q4.b r1 = r1.f22417a     // Catch:{ all -> 0x0041 }
            r1.i(r8)     // Catch:{ all -> 0x0041 }
            throw r0     // Catch:{ all -> 0x0041 }
        L_0x009e:
            r4.setName(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: u8.l.run():void");
    }
}
