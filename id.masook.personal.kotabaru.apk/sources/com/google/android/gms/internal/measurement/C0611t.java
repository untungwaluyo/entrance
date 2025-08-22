package com.google.android.gms.internal.measurement;

import C.c;
import I4.w;
import O2.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeMap;

/* renamed from: com.google.android.gms.internal.measurement.t  reason: case insensitive filesystem */
public final class C0611t {

    /* renamed from: a  reason: collision with root package name */
    public final Object f13627a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f13628b;

    public /* synthetic */ C0611t(Object obj, Object obj2) {
        this.f13627a = obj;
        this.f13628b = obj2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        r8 = com.google.android.gms.internal.measurement.C0643z1.f13729a;
        r0 = r0.acquireUnstableContentProviderClient(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00a0, code lost:
        if (r0 == null) goto L_0x010c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        r5 = r0.query(r8, (java.lang.String[]) null, (java.lang.String) null, new java.lang.String[]{r1}, (java.lang.String) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00ae, code lost:
        if (r5 == null) goto L_0x00ed;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00b4, code lost:
        if (r5.moveToFirst() == false) goto L_0x00c7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00b6, code lost:
        r4 = r5.getString(1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
        r5.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        r0.release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00c1, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00c3, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00c5, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:?, code lost:
        r5.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:?, code lost:
        r0.release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00cd, code lost:
        r4 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00ce, code lost:
        if (r4 == null) goto L_0x00d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00d4, code lost:
        if (r4.equals((java.lang.Object) null) == false) goto L_0x00d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00d6, code lost:
        r4 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00d7, code lost:
        monitor-enter(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00da, code lost:
        if (r3 != r2.f21817g) goto L_0x00e6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00dc, code lost:
        ((java.util.HashMap) r2.f21812b).put(r1, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00e4, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00e6, code lost:
        monitor-exit(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00e7, code lost:
        if (r4 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00ec, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00f4, code lost:
        throw new java.lang.Exception("ContentProvider query returned null cursor");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00f5, code lost:
        if (r5 != null) goto L_0x00f7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:?, code lost:
        r5.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x00fb, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:?, code lost:
        r1.addSuppressed(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0107, code lost:
        throw new java.lang.Exception("ContentProvider query failed", r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:?, code lost:
        r0.release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x010b, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0113, code lost:
        throw new java.lang.Exception("Unable to acquire ContentProviderClient");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:?, code lost:
        return r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:?, code lost:
        return r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a() {
        /*
            r13 = this;
            java.lang.Object r0 = r13.f13627a
            com.google.android.gms.internal.measurement.I1 r0 = (com.google.android.gms.internal.measurement.I1) r0
            java.lang.Object r1 = r13.f13628b
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.f13255b
            android.content.Context r0 = (android.content.Context) r0
            r0.getClass()
            android.content.ContentResolver r0 = r0.getContentResolver()
            p.h1 r2 = com.google.android.gms.internal.measurement.C0638y1.f13727a
            if (r0 == 0) goto L_0x0117
            monitor-enter(r2)
            java.lang.Object r3 = r2.f21812b     // Catch:{ all -> 0x0044 }
            java.util.HashMap r3 = (java.util.HashMap) r3     // Catch:{ all -> 0x0044 }
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L_0x0047
            java.lang.Object r3 = r2.f21811a     // Catch:{ all -> 0x0044 }
            java.util.concurrent.atomic.AtomicBoolean r3 = (java.util.concurrent.atomic.AtomicBoolean) r3     // Catch:{ all -> 0x0044 }
            r3.set(r5)     // Catch:{ all -> 0x0044 }
            java.util.HashMap r3 = new java.util.HashMap     // Catch:{ all -> 0x0044 }
            r5 = 16
            r6 = 1065353216(0x3f800000, float:1.0)
            r3.<init>(r5, r6)     // Catch:{ all -> 0x0044 }
            r2.f21812b = r3     // Catch:{ all -> 0x0044 }
            java.lang.Object r3 = new java.lang.Object     // Catch:{ all -> 0x0044 }
            r3.<init>()     // Catch:{ all -> 0x0044 }
            r2.f21817g = r3     // Catch:{ all -> 0x0044 }
            android.net.Uri r3 = com.google.android.gms.internal.measurement.C0643z1.f13729a     // Catch:{ all -> 0x0044 }
            Z.a r5 = new Z.a     // Catch:{ all -> 0x0044 }
            r5.<init>((p.h1) r2)     // Catch:{ all -> 0x0044 }
            r0.registerContentObserver(r3, r4, r5)     // Catch:{ all -> 0x0044 }
            goto L_0x007b
        L_0x0044:
            r0 = move-exception
            goto L_0x0115
        L_0x0047:
            java.lang.Object r3 = r2.f21811a     // Catch:{ all -> 0x0044 }
            java.util.concurrent.atomic.AtomicBoolean r3 = (java.util.concurrent.atomic.AtomicBoolean) r3     // Catch:{ all -> 0x0044 }
            boolean r3 = r3.getAndSet(r5)     // Catch:{ all -> 0x0044 }
            if (r3 == 0) goto L_0x007b
            java.lang.Object r3 = r2.f21812b     // Catch:{ all -> 0x0044 }
            java.util.HashMap r3 = (java.util.HashMap) r3     // Catch:{ all -> 0x0044 }
            r3.clear()     // Catch:{ all -> 0x0044 }
            java.lang.Object r3 = r2.f21813c     // Catch:{ all -> 0x0044 }
            java.util.HashMap r3 = (java.util.HashMap) r3     // Catch:{ all -> 0x0044 }
            r3.clear()     // Catch:{ all -> 0x0044 }
            java.lang.Object r3 = r2.f21814d     // Catch:{ all -> 0x0044 }
            java.util.HashMap r3 = (java.util.HashMap) r3     // Catch:{ all -> 0x0044 }
            r3.clear()     // Catch:{ all -> 0x0044 }
            java.lang.Object r3 = r2.f21815e     // Catch:{ all -> 0x0044 }
            java.util.HashMap r3 = (java.util.HashMap) r3     // Catch:{ all -> 0x0044 }
            r3.clear()     // Catch:{ all -> 0x0044 }
            java.lang.Object r3 = r2.f21816f     // Catch:{ all -> 0x0044 }
            java.util.HashMap r3 = (java.util.HashMap) r3     // Catch:{ all -> 0x0044 }
            r3.clear()     // Catch:{ all -> 0x0044 }
            java.lang.Object r3 = new java.lang.Object     // Catch:{ all -> 0x0044 }
            r3.<init>()     // Catch:{ all -> 0x0044 }
            r2.f21817g = r3     // Catch:{ all -> 0x0044 }
        L_0x007b:
            java.lang.Object r3 = r2.f21817g     // Catch:{ all -> 0x0044 }
            java.lang.Object r5 = r2.f21812b     // Catch:{ all -> 0x0044 }
            java.util.HashMap r5 = (java.util.HashMap) r5     // Catch:{ all -> 0x0044 }
            boolean r5 = r5.containsKey(r1)     // Catch:{ all -> 0x0044 }
            r6 = 0
            if (r5 == 0) goto L_0x0099
            java.lang.Object r0 = r2.f21812b     // Catch:{ all -> 0x0044 }
            java.util.HashMap r0 = (java.util.HashMap) r0     // Catch:{ all -> 0x0044 }
            java.lang.Object r0 = r0.get(r1)     // Catch:{ all -> 0x0044 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0044 }
            if (r0 != 0) goto L_0x0095
            goto L_0x0096
        L_0x0095:
            r6 = r0
        L_0x0096:
            monitor-exit(r2)     // Catch:{ all -> 0x0044 }
            goto L_0x0114
        L_0x0099:
            monitor-exit(r2)     // Catch:{ all -> 0x0044 }
            android.net.Uri r8 = com.google.android.gms.internal.measurement.C0643z1.f13729a     // Catch:{ B1 -> 0x0114 }
            android.content.ContentProviderClient r0 = r0.acquireUnstableContentProviderClient(r8)     // Catch:{ B1 -> 0x0114 }
            if (r0 == 0) goto L_0x010c
            java.lang.String[] r11 = new java.lang.String[]{r1}     // Catch:{ RemoteException -> 0x00c3 }
            r9 = 0
            r10 = 0
            r12 = 0
            r7 = r0
            android.database.Cursor r5 = r7.query(r8, r9, r10, r11, r12)     // Catch:{ RemoteException -> 0x00c3 }
            if (r5 == 0) goto L_0x00ed
            boolean r7 = r5.moveToFirst()     // Catch:{ all -> 0x00c5 }
            if (r7 == 0) goto L_0x00c7
            java.lang.String r4 = r5.getString(r4)     // Catch:{ all -> 0x00c5 }
            r5.close()     // Catch:{ RemoteException -> 0x00c3 }
            r0.release()     // Catch:{ B1 -> 0x0114 }
            goto L_0x00ce
        L_0x00c1:
            r1 = move-exception
            goto L_0x0108
        L_0x00c3:
            r1 = move-exception
            goto L_0x0100
        L_0x00c5:
            r1 = move-exception
            goto L_0x00f5
        L_0x00c7:
            r5.close()     // Catch:{ RemoteException -> 0x00c3 }
            r0.release()     // Catch:{ B1 -> 0x0114 }
            r4 = r6
        L_0x00ce:
            if (r4 == 0) goto L_0x00d7
            boolean r0 = r4.equals(r6)
            if (r0 == 0) goto L_0x00d7
            r4 = r6
        L_0x00d7:
            monitor-enter(r2)
            java.lang.Object r0 = r2.f21817g     // Catch:{ all -> 0x00e4 }
            if (r3 != r0) goto L_0x00e6
            java.lang.Object r0 = r2.f21812b     // Catch:{ all -> 0x00e4 }
            java.util.HashMap r0 = (java.util.HashMap) r0     // Catch:{ all -> 0x00e4 }
            r0.put(r1, r4)     // Catch:{ all -> 0x00e4 }
            goto L_0x00e6
        L_0x00e4:
            r0 = move-exception
            goto L_0x00eb
        L_0x00e6:
            monitor-exit(r2)     // Catch:{ all -> 0x00e4 }
            if (r4 == 0) goto L_0x0114
            r6 = r4
            goto L_0x0114
        L_0x00eb:
            monitor-exit(r2)     // Catch:{ all -> 0x00e4 }
            throw r0
        L_0x00ed:
            com.google.android.gms.internal.measurement.B1 r1 = new com.google.android.gms.internal.measurement.B1     // Catch:{ all -> 0x00c5 }
            java.lang.String r2 = "ContentProvider query returned null cursor"
            r1.<init>(r2)     // Catch:{ all -> 0x00c5 }
            throw r1     // Catch:{ all -> 0x00c5 }
        L_0x00f5:
            if (r5 == 0) goto L_0x00ff
            r5.close()     // Catch:{ all -> 0x00fb }
            goto L_0x00ff
        L_0x00fb:
            r2 = move-exception
            r1.addSuppressed(r2)     // Catch:{ RemoteException -> 0x00c3 }
        L_0x00ff:
            throw r1     // Catch:{ RemoteException -> 0x00c3 }
        L_0x0100:
            com.google.android.gms.internal.measurement.B1 r2 = new com.google.android.gms.internal.measurement.B1     // Catch:{ all -> 0x00c1 }
            java.lang.String r3 = "ContentProvider query failed"
            r2.<init>(r3, r1)     // Catch:{ all -> 0x00c1 }
            throw r2     // Catch:{ all -> 0x00c1 }
        L_0x0108:
            r0.release()     // Catch:{ B1 -> 0x0114 }
            throw r1     // Catch:{ B1 -> 0x0114 }
        L_0x010c:
            com.google.android.gms.internal.measurement.B1 r0 = new com.google.android.gms.internal.measurement.B1     // Catch:{ B1 -> 0x0114 }
            java.lang.String r1 = "Unable to acquire ContentProviderClient"
            r0.<init>(r1)     // Catch:{ B1 -> 0x0114 }
            throw r0     // Catch:{ B1 -> 0x0114 }
        L_0x0114:
            return r6
        L_0x0115:
            monitor-exit(r2)     // Catch:{ all -> 0x0044 }
            throw r0
        L_0x0117:
            r2.getClass()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "ContentResolver needed with GservicesDelegateSupplier.init()"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C0611t.a():java.lang.Object");
    }

    public void b(C0606s sVar) {
        Iterator it = sVar.f13624a.iterator();
        while (it.hasNext()) {
            ((HashMap) this.f13627a).put(Integer.valueOf(((C0626w) it.next()).f13719a).toString(), sVar);
        }
    }

    public C0582n c(w wVar, C0582n nVar) {
        C0606s sVar;
        a.y(wVar);
        if (!(nVar instanceof C0587o)) {
            return nVar;
        }
        C0587o oVar = (C0587o) nVar;
        ArrayList arrayList = oVar.f13599b;
        HashMap hashMap = (HashMap) this.f13627a;
        String str = oVar.f13598a;
        if (hashMap.containsKey(str)) {
            sVar = (C0606s) hashMap.get(str);
        } else {
            sVar = (C0606s) this.f13628b;
        }
        return sVar.a(str, wVar, arrayList);
    }

    public void d(w wVar, c cVar) {
        int i6;
        W1 w12 = new W1(cVar);
        TreeMap treeMap = (TreeMap) this.f13627a;
        for (Integer num : treeMap.keySet()) {
            C0522b a3 = ((C0522b) cVar.f465d).clone();
            C0582n d9 = ((C0577m) treeMap.get(num)).d(wVar, Collections.singletonList(w12));
            if (d9 instanceof C0547g) {
                i6 = a.u(((C0547g) d9).f13540a.doubleValue());
            } else {
                i6 = -1;
            }
            if (i6 == 2 || i6 == -1) {
                cVar.f465d = a3;
            }
        }
        TreeMap treeMap2 = (TreeMap) this.f13628b;
        for (Integer num2 : treeMap2.keySet()) {
            C0582n d10 = ((C0577m) treeMap2.get(num2)).d(wVar, Collections.singletonList(w12));
            if (d10 instanceof C0547g) {
                a.u(((C0547g) d10).f13540a.doubleValue());
            }
        }
    }

    public C0611t(int i6) {
        switch (i6) {
            case 3:
                this.f13627a = new TreeMap();
                this.f13628b = new TreeMap();
                return;
            default:
                this.f13627a = new HashMap();
                this.f13628b = new C0606s(6);
                C0606s sVar = new C0606s(0);
                ArrayList arrayList = sVar.f13624a;
                arrayList.add(C0626w.BITWISE_AND);
                arrayList.add(C0626w.BITWISE_LEFT_SHIFT);
                arrayList.add(C0626w.BITWISE_NOT);
                arrayList.add(C0626w.BITWISE_OR);
                arrayList.add(C0626w.BITWISE_RIGHT_SHIFT);
                arrayList.add(C0626w.BITWISE_UNSIGNED_RIGHT_SHIFT);
                arrayList.add(C0626w.BITWISE_XOR);
                b(sVar);
                C0606s sVar2 = new C0606s(1);
                ArrayList arrayList2 = sVar2.f13624a;
                arrayList2.add(C0626w.EQUALS);
                arrayList2.add(C0626w.GREATER_THAN);
                arrayList2.add(C0626w.GREATER_THAN_EQUALS);
                arrayList2.add(C0626w.IDENTITY_EQUALS);
                arrayList2.add(C0626w.IDENTITY_NOT_EQUALS);
                arrayList2.add(C0626w.LESS_THAN);
                arrayList2.add(C0626w.LESS_THAN_EQUALS);
                arrayList2.add(C0626w.NOT_EQUALS);
                b(sVar2);
                C0606s sVar3 = new C0606s(2);
                ArrayList arrayList3 = sVar3.f13624a;
                arrayList3.add(C0626w.APPLY);
                arrayList3.add(C0626w.BLOCK);
                arrayList3.add(C0626w.BREAK);
                arrayList3.add(C0626w.CASE);
                arrayList3.add(C0626w.DEFAULT);
                arrayList3.add(C0626w.CONTINUE);
                arrayList3.add(C0626w.DEFINE_FUNCTION);
                arrayList3.add(C0626w.FN);
                arrayList3.add(C0626w.IF);
                arrayList3.add(C0626w.QUOTE);
                arrayList3.add(C0626w.RETURN);
                arrayList3.add(C0626w.SWITCH);
                arrayList3.add(C0626w.TERNARY);
                b(sVar3);
                C0606s sVar4 = new C0606s(3);
                ArrayList arrayList4 = sVar4.f13624a;
                arrayList4.add(C0626w.AND);
                arrayList4.add(C0626w.NOT);
                arrayList4.add(C0626w.OR);
                b(sVar4);
                C0606s sVar5 = new C0606s(4);
                ArrayList arrayList5 = sVar5.f13624a;
                arrayList5.add(C0626w.FOR_IN);
                arrayList5.add(C0626w.FOR_IN_CONST);
                arrayList5.add(C0626w.FOR_IN_LET);
                arrayList5.add(C0626w.FOR_LET);
                arrayList5.add(C0626w.FOR_OF);
                arrayList5.add(C0626w.FOR_OF_CONST);
                arrayList5.add(C0626w.FOR_OF_LET);
                arrayList5.add(C0626w.WHILE);
                b(sVar5);
                C0606s sVar6 = new C0606s(5);
                ArrayList arrayList6 = sVar6.f13624a;
                arrayList6.add(C0626w.ADD);
                arrayList6.add(C0626w.DIVIDE);
                arrayList6.add(C0626w.MODULUS);
                arrayList6.add(C0626w.MULTIPLY);
                arrayList6.add(C0626w.NEGATE);
                arrayList6.add(C0626w.POST_DECREMENT);
                arrayList6.add(C0626w.POST_INCREMENT);
                arrayList6.add(C0626w.PRE_DECREMENT);
                arrayList6.add(C0626w.PRE_INCREMENT);
                arrayList6.add(C0626w.SUBTRACT);
                b(sVar6);
                C0606s sVar7 = new C0606s(7);
                ArrayList arrayList7 = sVar7.f13624a;
                arrayList7.add(C0626w.ASSIGN);
                arrayList7.add(C0626w.CONST);
                arrayList7.add(C0626w.CREATE_ARRAY);
                arrayList7.add(C0626w.CREATE_OBJECT);
                arrayList7.add(C0626w.EXPRESSION_LIST);
                arrayList7.add(C0626w.GET);
                arrayList7.add(C0626w.GET_INDEX);
                arrayList7.add(C0626w.GET_PROPERTY);
                arrayList7.add(C0626w.NULL);
                arrayList7.add(C0626w.SET_PROPERTY);
                arrayList7.add(C0626w.TYPEOF);
                arrayList7.add(C0626w.UNDEFINED);
                arrayList7.add(C0626w.VAR);
                b(sVar7);
                return;
        }
    }
}
