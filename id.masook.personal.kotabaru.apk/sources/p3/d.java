package P3;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

public abstract class d extends Binder implements IInterface {

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f4546g;

    public /* synthetic */ d() {
        this.f4546g = 0;
    }

    public abstract boolean O(int i6, Parcel parcel, Parcel parcel2);

    public boolean P(int i6, Parcel parcel, Parcel parcel2) {
        return false;
    }

    public abstract boolean Q(Parcel parcel, int i6);

    public final IBinder asBinder() {
        int i6 = this.f4546g;
        return this;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v25, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v3, resolved type: android.os.Parcelable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v32, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v7, resolved type: android.os.Parcelable} */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0056, code lost:
        if (super.onTransact(r20, r21, r22, r23) != false) goto L_0x0058;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTransact(int r20, android.os.Parcel r21, android.os.Parcel r22, int r23) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            r4 = 16777215(0xffffff, float:2.3509886E-38)
            int r5 = r0.f4546g
            switch(r5) {
                case 0: goto L_0x0050;
                case 1: goto L_0x003a;
                case 2: goto L_0x0024;
                default: goto L_0x000e;
            }
        L_0x000e:
            if (r1 <= r4) goto L_0x0018
            boolean r4 = super.onTransact(r20, r21, r22, r23)
            if (r4 == 0) goto L_0x001f
            r3 = 1
            goto L_0x0023
        L_0x0018:
            java.lang.String r3 = r19.getInterfaceDescriptor()
            r2.enforceInterface(r3)
        L_0x001f:
            boolean r3 = r0.Q(r2, r1)
        L_0x0023:
            return r3
        L_0x0024:
            if (r1 <= r4) goto L_0x002e
            boolean r4 = super.onTransact(r20, r21, r22, r23)
            if (r4 == 0) goto L_0x0035
            r3 = 1
            goto L_0x0039
        L_0x002e:
            java.lang.String r3 = r19.getInterfaceDescriptor()
            r2.enforceInterface(r3)
        L_0x0035:
            boolean r3 = r19.P(r20, r21, r22)
        L_0x0039:
            return r3
        L_0x003a:
            if (r1 <= r4) goto L_0x0044
            boolean r4 = super.onTransact(r20, r21, r22, r23)
            if (r4 == 0) goto L_0x004b
            r3 = 1
            goto L_0x004f
        L_0x0044:
            java.lang.String r3 = r19.getInterfaceDescriptor()
            r2.enforceInterface(r3)
        L_0x004b:
            boolean r3 = r19.O(r20, r21, r22)
        L_0x004f:
            return r3
        L_0x0050:
            if (r1 <= r4) goto L_0x005b
            boolean r4 = super.onTransact(r20, r21, r22, r23)
            if (r4 == 0) goto L_0x0062
        L_0x0058:
            r3 = 1
            goto L_0x01b9
        L_0x005b:
            java.lang.String r4 = r19.getInterfaceDescriptor()
            r2.enforceInterface(r4)
        L_0x0062:
            r4 = r0
            O3.h r4 = (O3.h) r4
            java.lang.String r5 = "Parcel data not fully consumed, unread size: "
            r6 = 0
            r7 = 2
            r8 = 0
            if (r1 == r7) goto L_0x00a9
            r7 = 3
            if (r1 == r7) goto L_0x0072
            r3 = 0
            goto L_0x01b9
        L_0x0072:
            android.os.Parcelable$Creator r1 = android.os.Bundle.CREATOR
            int r7 = P3.e.f4547a
            int r7 = r21.readInt()
            if (r7 != 0) goto L_0x007d
            goto L_0x0084
        L_0x007d:
            java.lang.Object r1 = r1.createFromParcel(r2)
            r6 = r1
            android.os.Parcelable r6 = (android.os.Parcelable) r6
        L_0x0084:
            android.os.Bundle r6 = (android.os.Bundle) r6
            int r1 = r21.dataAvail()
            if (r1 > 0) goto L_0x009f
            O3.i r1 = r4.j
            P3.o r1 = r1.f4500a
            f3.j r2 = r4.f4496i
            r1.c(r2)
            java.lang.Object[] r1 = new java.lang.Object[r8]
            P3.j r2 = r4.f4495h
            java.lang.String r4 = "onCompleteUpdate"
            r2.a(r4, r1)
            goto L_0x0058
        L_0x009f:
            android.os.BadParcelableException r2 = new android.os.BadParcelableException
            java.lang.String r1 = kotlin.jvm.internal.j.e(r1, r5)
            r2.<init>(r1)
            throw r2
        L_0x00a9:
            android.os.Parcelable$Creator r1 = android.os.Bundle.CREATOR
            int r7 = P3.e.f4547a
            int r7 = r21.readInt()
            if (r7 != 0) goto L_0x00b4
            goto L_0x00bb
        L_0x00b4:
            java.lang.Object r1 = r1.createFromParcel(r2)
            r6 = r1
            android.os.Parcelable r6 = (android.os.Parcelable) r6
        L_0x00bb:
            android.os.Bundle r6 = (android.os.Bundle) r6
            int r1 = r21.dataAvail()
            if (r1 > 0) goto L_0x01ba
            O3.i r1 = r4.j
            P3.o r1 = r1.f4500a
            f3.j r2 = r4.f4496i
            r1.c(r2)
            java.lang.Object[] r1 = new java.lang.Object[r8]
            P3.j r5 = r4.f4495h
            java.lang.String r7 = "onRequestInfo"
            r5.a(r7, r1)
            java.lang.String r1 = "error.code"
            r5 = -2
            int r7 = r6.getInt(r1, r5)
            if (r7 == 0) goto L_0x00ec
            G2.j r4 = new G2.j
            int r1 = r6.getInt(r1, r5)
            r4.<init>(r1)
            r2.b(r4)
            goto L_0x0058
        L_0x00ec:
            java.lang.String r1 = "version.code"
            r5 = -1
            r6.getInt(r1, r5)
            java.lang.String r1 = "update.availability"
            int r10 = r6.getInt(r1)
            java.lang.String r1 = "install.status"
            r6.getInt(r1, r8)
            java.lang.String r1 = "client.version.staleness"
            int r7 = r6.getInt(r1, r5)
            if (r7 != r5) goto L_0x0106
            goto L_0x0109
        L_0x0106:
            r6.getInt(r1)
        L_0x0109:
            java.lang.String r1 = "in.app.update.priority"
            r6.getInt(r1, r8)
            java.lang.String r1 = "bytes.downloaded"
            r6.getLong(r1)
            java.lang.String r1 = "total.bytes.to.download"
            r6.getLong(r1)
            java.lang.String r1 = "additional.size.required"
            long r11 = r6.getLong(r1)
            O3.i r1 = r4.f4497k
            O3.j r1 = r1.f4503d
            r1.getClass()
            java.io.File r4 = new java.io.File
            android.content.Context r1 = r1.f4504a
            java.io.File r1 = r1.getFilesDir()
            java.lang.String r5 = "assetpacks"
            r4.<init>(r1, r5)
            long r13 = O3.j.a(r4)
            java.lang.String r1 = "blocking.intent"
            android.os.Parcelable r4 = r6.getParcelable(r1)
            r15 = r4
            android.app.PendingIntent r15 = (android.app.PendingIntent) r15
            java.lang.String r4 = "nonblocking.intent"
            android.os.Parcelable r5 = r6.getParcelable(r4)
            r16 = r5
            android.app.PendingIntent r16 = (android.app.PendingIntent) r16
            java.lang.String r5 = "blocking.destructive.intent"
            android.os.Parcelable r7 = r6.getParcelable(r5)
            r17 = r7
            android.app.PendingIntent r17 = (android.app.PendingIntent) r17
            java.lang.String r7 = "nonblocking.destructive.intent"
            android.os.Parcelable r8 = r6.getParcelable(r7)
            r18 = r8
            android.app.PendingIntent r18 = (android.app.PendingIntent) r18
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            java.lang.String r9 = "update.precondition.failures:blocking.destructive.intent"
            java.util.ArrayList r9 = r6.getIntegerArrayList(r9)
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            if (r9 == 0) goto L_0x0172
            r3.addAll(r9)
        L_0x0172:
            r8.put(r5, r3)
            java.lang.String r3 = "update.precondition.failures:nonblocking.destructive.intent"
            java.util.ArrayList r3 = r6.getIntegerArrayList(r3)
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            if (r3 == 0) goto L_0x0185
            r5.addAll(r3)
        L_0x0185:
            r8.put(r7, r5)
            java.lang.String r3 = "update.precondition.failures:blocking.intent"
            java.util.ArrayList r3 = r6.getIntegerArrayList(r3)
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            if (r3 == 0) goto L_0x0198
            r5.addAll(r3)
        L_0x0198:
            r8.put(r1, r5)
            java.lang.String r1 = "update.precondition.failures:nonblocking.intent"
            java.util.ArrayList r1 = r6.getIntegerArrayList(r1)
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            if (r1 == 0) goto L_0x01ab
            r3.addAll(r1)
        L_0x01ab:
            r8.put(r4, r3)
            O3.a r1 = new O3.a
            r9 = r1
            r9.<init>(r10, r11, r13, r15, r16, r17, r18)
            r2.c(r1)
            goto L_0x0058
        L_0x01b9:
            return r3
        L_0x01ba:
            android.os.BadParcelableException r2 = new android.os.BadParcelableException
            java.lang.String r1 = kotlin.jvm.internal.j.e(r1, r5)
            r2.<init>(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: P3.d.onTransact(int, android.os.Parcel, android.os.Parcel, int):boolean");
    }

    public d(String str, int i6) {
        this.f4546g = i6;
        switch (i6) {
            case 2:
                attachInterface(this, str);
                return;
            case 3:
                attachInterface(this, str);
                return;
            default:
                attachInterface(this, str);
                return;
        }
    }
}
