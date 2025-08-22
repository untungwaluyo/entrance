package P3;

import I0.C0063u;
import android.os.IBinder;

public final class n extends k {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IBinder f4556b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0063u f4557c;

    public n(C0063u uVar, IBinder iBinder) {
        this.f4557c = uVar;
        this.f4556b = iBinder;
    }

    /* JADX WARNING: type inference failed for: r2v5, types: [android.os.IInterface] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
            r6 = this;
            I0.u r0 = r6.f4557c
            int r1 = P3.g.f4549h
            android.os.IBinder r1 = r6.f4556b
            if (r1 != 0) goto L_0x000a
            r1 = 0
            goto L_0x001e
        L_0x000a:
            java.lang.String r2 = "com.google.android.play.core.appupdate.protocol.IAppUpdateService"
            android.os.IInterface r2 = r1.queryLocalInterface(r2)
            boolean r3 = r2 instanceof P3.h
            if (r3 == 0) goto L_0x0018
            r1 = r2
            P3.h r1 = (P3.h) r1
            goto L_0x001e
        L_0x0018:
            P3.f r2 = new P3.f
            r2.<init>(r1)
            r1 = r2
        L_0x001e:
            P3.h r1 = (P3.h) r1
            java.lang.Object r0 = r0.f2402b
            P3.o r0 = (P3.o) r0
            r0.f4570m = r1
            P3.j r1 = r0.f4560b
            r2 = 0
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.String r4 = "linkToDeath"
            r1.a(r4, r3)
            P3.h r1 = r0.f4570m     // Catch:{ RemoteException -> 0x003c }
            android.os.IBinder r1 = r1.asBinder()     // Catch:{ RemoteException -> 0x003c }
            P3.l r3 = r0.j     // Catch:{ RemoteException -> 0x003c }
            r1.linkToDeath(r3, r2)     // Catch:{ RemoteException -> 0x003c }
            goto L_0x0053
        L_0x003c:
            java.lang.Object[] r1 = new java.lang.Object[r2]
            P3.j r3 = r0.f4560b
            r3.getClass()
            r4 = 6
            java.lang.String r5 = "PlayCore"
            boolean r4 = android.util.Log.isLoggable(r5, r4)
            if (r4 == 0) goto L_0x0053
            java.lang.String r3 = r3.f4551a
            java.lang.String r4 = "linkToDeath failed"
            P3.j.b(r3, r4, r1)
        L_0x0053:
            r0.f4565g = r2
            java.util.ArrayList r1 = r0.f4562d
            java.util.Iterator r1 = r1.iterator()
        L_0x005b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x006b
            java.lang.Object r2 = r1.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            goto L_0x005b
        L_0x006b:
            java.util.ArrayList r0 = r0.f4562d
            r0.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: P3.n.a():void");
    }
}
