package l1;

import I0.Q;
import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import c1.C0432a;
import c1.C0436e;
import c1.C0443l;
import c1.I;
import c1.x;
import com.google.android.gms.internal.measurement.C0540e2;
import g6.C0994j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Callable;
import m1.f;

public final class t implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20408a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Q f20409b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0994j f20410c;

    public /* synthetic */ t(C0994j jVar, Q q5, int i6) {
        this.f20408a = i6;
        this.f20410c = jVar;
        this.f20409b = q5;
    }

    private final Object a() {
        Cursor z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        C0994j jVar = this.f20410c;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) jVar.f16607a;
        workDatabase_Impl.c();
        try {
            z9 = C0540e2.z(workDatabase_Impl, this.f20409b, true);
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            while (z9.moveToNext()) {
                String string = z9.getString(0);
                if (!hashMap.containsKey(string)) {
                    hashMap.put(string, new ArrayList());
                }
                String string2 = z9.getString(0);
                if (!hashMap2.containsKey(string2)) {
                    hashMap2.put(string2, new ArrayList());
                }
            }
            z9.moveToPosition(-1);
            jVar.b(hashMap);
            jVar.a(hashMap2);
            ArrayList arrayList = new ArrayList(z9.getCount());
            while (z9.moveToNext()) {
                String string3 = z9.getString(0);
                I intToState = w.intToState(z9.getInt(1));
                C0443l fromByteArray = C0443l.fromByteArray(z9.getBlob(2));
                int i6 = z9.getInt(3);
                int i9 = z9.getInt(4);
                long j = z9.getLong(14);
                long j5 = z9.getLong(15);
                long j9 = z9.getLong(16);
                C0432a intToBackoffPolicy = w.intToBackoffPolicy(z9.getInt(17));
                long j10 = z9.getLong(18);
                long j11 = z9.getLong(19);
                int i10 = z9.getInt(20);
                long j12 = z9.getLong(21);
                int i11 = z9.getInt(22);
                x intToNetworkType = w.intToNetworkType(z9.getInt(5));
                f networkRequest$work_runtime_release = w.toNetworkRequest$work_runtime_release(z9.getBlob(6));
                if (z9.getInt(7) != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z9.getInt(8) != 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z9.getInt(9) != 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z9.getInt(10) != 0) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                arrayList.add(new p(string3, intToState, fromByteArray, j, j5, j9, new C0436e(networkRequest$work_runtime_release, intToNetworkType, z10, z11, z12, z13, z9.getLong(11), z9.getLong(12), w.byteArrayToSetOfTriggers(z9.getBlob(13))), i6, intToBackoffPolicy, j10, j11, i10, i9, j12, i11, (ArrayList) hashMap.get(z9.getString(0)), (ArrayList) hashMap2.get(z9.getString(0))));
            }
            workDatabase_Impl.t();
            z9.close();
            workDatabase_Impl.g();
            return arrayList;
        } catch (Throwable th) {
            workDatabase_Impl.g();
            throw th;
        }
    }

    public final Object call() {
        Cursor z9;
        Cursor z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        Cursor z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        Cursor z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        Cursor z25;
        boolean z26;
        boolean z27;
        boolean z28;
        boolean z29;
        Cursor z30;
        boolean z31;
        boolean z32;
        boolean z33;
        boolean z34;
        Boolean bool;
        switch (this.f20408a) {
            case 0:
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f20410c.f16607a;
                workDatabase_Impl.c();
                try {
                    z9 = C0540e2.z(workDatabase_Impl, this.f20409b, false);
                    ArrayList arrayList = new ArrayList(z9.getCount());
                    while (z9.moveToNext()) {
                        arrayList.add(z9.getString(0));
                    }
                    workDatabase_Impl.t();
                    z9.close();
                    workDatabase_Impl.g();
                    return arrayList;
                } catch (Throwable th) {
                    workDatabase_Impl.g();
                    throw th;
                }
            case 1:
                C0994j jVar = this.f20410c;
                WorkDatabase_Impl workDatabase_Impl2 = (WorkDatabase_Impl) jVar.f16607a;
                workDatabase_Impl2.c();
                try {
                    z10 = C0540e2.z(workDatabase_Impl2, this.f20409b, true);
                    HashMap hashMap = new HashMap();
                    HashMap hashMap2 = new HashMap();
                    while (z10.moveToNext()) {
                        String string = z10.getString(0);
                        if (!hashMap.containsKey(string)) {
                            hashMap.put(string, new ArrayList());
                        }
                        String string2 = z10.getString(0);
                        if (!hashMap2.containsKey(string2)) {
                            hashMap2.put(string2, new ArrayList());
                        }
                    }
                    z10.moveToPosition(-1);
                    jVar.b(hashMap);
                    jVar.a(hashMap2);
                    ArrayList arrayList2 = new ArrayList(z10.getCount());
                    while (z10.moveToNext()) {
                        String string3 = z10.getString(0);
                        I intToState = w.intToState(z10.getInt(1));
                        C0443l fromByteArray = C0443l.fromByteArray(z10.getBlob(2));
                        int i6 = z10.getInt(3);
                        int i9 = z10.getInt(4);
                        long j = z10.getLong(14);
                        long j5 = z10.getLong(15);
                        long j9 = z10.getLong(16);
                        C0432a intToBackoffPolicy = w.intToBackoffPolicy(z10.getInt(17));
                        long j10 = z10.getLong(18);
                        long j11 = z10.getLong(19);
                        int i10 = z10.getInt(20);
                        long j12 = z10.getLong(21);
                        int i11 = z10.getInt(22);
                        x intToNetworkType = w.intToNetworkType(z10.getInt(5));
                        f networkRequest$work_runtime_release = w.toNetworkRequest$work_runtime_release(z10.getBlob(6));
                        if (z10.getInt(7) != 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z10.getInt(8) != 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z10.getInt(9) != 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z10.getInt(10) != 0) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        arrayList2.add(new p(string3, intToState, fromByteArray, j, j5, j9, new C0436e(networkRequest$work_runtime_release, intToNetworkType, z11, z12, z13, z14, z10.getLong(11), z10.getLong(12), w.byteArrayToSetOfTriggers(z10.getBlob(13))), i6, intToBackoffPolicy, j10, j11, i10, i9, j12, i11, (ArrayList) hashMap.get(z10.getString(0)), (ArrayList) hashMap2.get(z10.getString(0))));
                    }
                    workDatabase_Impl2.t();
                    z10.close();
                    workDatabase_Impl2.g();
                    return arrayList2;
                } catch (Throwable th2) {
                    workDatabase_Impl2.g();
                    throw th2;
                }
            case 2:
                C0994j jVar2 = this.f20410c;
                WorkDatabase_Impl workDatabase_Impl3 = (WorkDatabase_Impl) jVar2.f16607a;
                workDatabase_Impl3.c();
                try {
                    z15 = C0540e2.z(workDatabase_Impl3, this.f20409b, true);
                    HashMap hashMap3 = new HashMap();
                    HashMap hashMap4 = new HashMap();
                    while (z15.moveToNext()) {
                        String string4 = z15.getString(0);
                        if (!hashMap3.containsKey(string4)) {
                            hashMap3.put(string4, new ArrayList());
                        }
                        String string5 = z15.getString(0);
                        if (!hashMap4.containsKey(string5)) {
                            hashMap4.put(string5, new ArrayList());
                        }
                    }
                    z15.moveToPosition(-1);
                    jVar2.b(hashMap3);
                    jVar2.a(hashMap4);
                    ArrayList arrayList3 = new ArrayList(z15.getCount());
                    while (z15.moveToNext()) {
                        String string6 = z15.getString(0);
                        I intToState2 = w.intToState(z15.getInt(1));
                        C0443l fromByteArray2 = C0443l.fromByteArray(z15.getBlob(2));
                        int i12 = z15.getInt(3);
                        int i13 = z15.getInt(4);
                        long j13 = z15.getLong(14);
                        long j14 = z15.getLong(15);
                        long j15 = z15.getLong(16);
                        C0432a intToBackoffPolicy2 = w.intToBackoffPolicy(z15.getInt(17));
                        long j16 = z15.getLong(18);
                        long j17 = z15.getLong(19);
                        int i14 = z15.getInt(20);
                        long j18 = z15.getLong(21);
                        int i15 = z15.getInt(22);
                        x intToNetworkType2 = w.intToNetworkType(z15.getInt(5));
                        f networkRequest$work_runtime_release2 = w.toNetworkRequest$work_runtime_release(z15.getBlob(6));
                        if (z15.getInt(7) != 0) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        if (z15.getInt(8) != 0) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        if (z15.getInt(9) != 0) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        if (z15.getInt(10) != 0) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        arrayList3.add(new p(string6, intToState2, fromByteArray2, j13, j14, j15, new C0436e(networkRequest$work_runtime_release2, intToNetworkType2, z16, z17, z18, z19, z15.getLong(11), z15.getLong(12), w.byteArrayToSetOfTriggers(z15.getBlob(13))), i12, intToBackoffPolicy2, j16, j17, i14, i13, j18, i15, (ArrayList) hashMap3.get(z15.getString(0)), (ArrayList) hashMap4.get(z15.getString(0))));
                    }
                    workDatabase_Impl3.t();
                    z15.close();
                    workDatabase_Impl3.g();
                    return arrayList3;
                } catch (Throwable th3) {
                    workDatabase_Impl3.g();
                    throw th3;
                }
            case 3:
                C0994j jVar3 = this.f20410c;
                WorkDatabase_Impl workDatabase_Impl4 = (WorkDatabase_Impl) jVar3.f16607a;
                workDatabase_Impl4.c();
                try {
                    z20 = C0540e2.z(workDatabase_Impl4, this.f20409b, true);
                    HashMap hashMap5 = new HashMap();
                    HashMap hashMap6 = new HashMap();
                    while (z20.moveToNext()) {
                        String string7 = z20.getString(0);
                        if (!hashMap5.containsKey(string7)) {
                            hashMap5.put(string7, new ArrayList());
                        }
                        String string8 = z20.getString(0);
                        if (!hashMap6.containsKey(string8)) {
                            hashMap6.put(string8, new ArrayList());
                        }
                    }
                    z20.moveToPosition(-1);
                    jVar3.b(hashMap5);
                    jVar3.a(hashMap6);
                    ArrayList arrayList4 = new ArrayList(z20.getCount());
                    while (z20.moveToNext()) {
                        String string9 = z20.getString(0);
                        I intToState3 = w.intToState(z20.getInt(1));
                        C0443l fromByteArray3 = C0443l.fromByteArray(z20.getBlob(2));
                        int i16 = z20.getInt(3);
                        int i17 = z20.getInt(4);
                        long j19 = z20.getLong(14);
                        long j20 = z20.getLong(15);
                        long j21 = z20.getLong(16);
                        C0432a intToBackoffPolicy3 = w.intToBackoffPolicy(z20.getInt(17));
                        long j22 = z20.getLong(18);
                        long j23 = z20.getLong(19);
                        int i18 = z20.getInt(20);
                        long j24 = z20.getLong(21);
                        int i19 = z20.getInt(22);
                        x intToNetworkType3 = w.intToNetworkType(z20.getInt(5));
                        f networkRequest$work_runtime_release3 = w.toNetworkRequest$work_runtime_release(z20.getBlob(6));
                        if (z20.getInt(7) != 0) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        if (z20.getInt(8) != 0) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (z20.getInt(9) != 0) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        if (z20.getInt(10) != 0) {
                            z24 = true;
                        } else {
                            z24 = false;
                        }
                        arrayList4.add(new p(string9, intToState3, fromByteArray3, j19, j20, j21, new C0436e(networkRequest$work_runtime_release3, intToNetworkType3, z21, z22, z23, z24, z20.getLong(11), z20.getLong(12), w.byteArrayToSetOfTriggers(z20.getBlob(13))), i16, intToBackoffPolicy3, j22, j23, i18, i17, j24, i19, (ArrayList) hashMap5.get(z20.getString(0)), (ArrayList) hashMap6.get(z20.getString(0))));
                    }
                    workDatabase_Impl4.t();
                    z20.close();
                    workDatabase_Impl4.g();
                    return arrayList4;
                } catch (Throwable th4) {
                    workDatabase_Impl4.g();
                    throw th4;
                }
            case 4:
                C0994j jVar4 = this.f20410c;
                WorkDatabase_Impl workDatabase_Impl5 = (WorkDatabase_Impl) jVar4.f16607a;
                workDatabase_Impl5.c();
                try {
                    z25 = C0540e2.z(workDatabase_Impl5, this.f20409b, true);
                    HashMap hashMap7 = new HashMap();
                    HashMap hashMap8 = new HashMap();
                    while (z25.moveToNext()) {
                        String string10 = z25.getString(0);
                        if (!hashMap7.containsKey(string10)) {
                            hashMap7.put(string10, new ArrayList());
                        }
                        String string11 = z25.getString(0);
                        if (!hashMap8.containsKey(string11)) {
                            hashMap8.put(string11, new ArrayList());
                        }
                    }
                    z25.moveToPosition(-1);
                    jVar4.b(hashMap7);
                    jVar4.a(hashMap8);
                    ArrayList arrayList5 = new ArrayList(z25.getCount());
                    while (z25.moveToNext()) {
                        String string12 = z25.getString(0);
                        I intToState4 = w.intToState(z25.getInt(1));
                        C0443l fromByteArray4 = C0443l.fromByteArray(z25.getBlob(2));
                        int i20 = z25.getInt(3);
                        int i21 = z25.getInt(4);
                        long j25 = z25.getLong(14);
                        long j26 = z25.getLong(15);
                        long j27 = z25.getLong(16);
                        C0432a intToBackoffPolicy4 = w.intToBackoffPolicy(z25.getInt(17));
                        long j28 = z25.getLong(18);
                        long j29 = z25.getLong(19);
                        int i22 = z25.getInt(20);
                        long j30 = z25.getLong(21);
                        int i23 = z25.getInt(22);
                        x intToNetworkType4 = w.intToNetworkType(z25.getInt(5));
                        f networkRequest$work_runtime_release4 = w.toNetworkRequest$work_runtime_release(z25.getBlob(6));
                        if (z25.getInt(7) != 0) {
                            z26 = true;
                        } else {
                            z26 = false;
                        }
                        if (z25.getInt(8) != 0) {
                            z27 = true;
                        } else {
                            z27 = false;
                        }
                        if (z25.getInt(9) != 0) {
                            z28 = true;
                        } else {
                            z28 = false;
                        }
                        if (z25.getInt(10) != 0) {
                            z29 = true;
                        } else {
                            z29 = false;
                        }
                        arrayList5.add(new p(string12, intToState4, fromByteArray4, j25, j26, j27, new C0436e(networkRequest$work_runtime_release4, intToNetworkType4, z26, z27, z28, z29, z25.getLong(11), z25.getLong(12), w.byteArrayToSetOfTriggers(z25.getBlob(13))), i20, intToBackoffPolicy4, j28, j29, i22, i21, j30, i23, (ArrayList) hashMap7.get(z25.getString(0)), (ArrayList) hashMap8.get(z25.getString(0))));
                    }
                    workDatabase_Impl5.t();
                    z25.close();
                    workDatabase_Impl5.g();
                    return arrayList5;
                } catch (Throwable th5) {
                    workDatabase_Impl5.g();
                    throw th5;
                }
            case 5:
                C0994j jVar5 = this.f20410c;
                WorkDatabase_Impl workDatabase_Impl6 = (WorkDatabase_Impl) jVar5.f16607a;
                workDatabase_Impl6.c();
                try {
                    z30 = C0540e2.z(workDatabase_Impl6, this.f20409b, true);
                    HashMap hashMap9 = new HashMap();
                    HashMap hashMap10 = new HashMap();
                    while (z30.moveToNext()) {
                        String string13 = z30.getString(0);
                        if (!hashMap9.containsKey(string13)) {
                            hashMap9.put(string13, new ArrayList());
                        }
                        String string14 = z30.getString(0);
                        if (!hashMap10.containsKey(string14)) {
                            hashMap10.put(string14, new ArrayList());
                        }
                    }
                    z30.moveToPosition(-1);
                    jVar5.b(hashMap9);
                    jVar5.a(hashMap10);
                    ArrayList arrayList6 = new ArrayList(z30.getCount());
                    while (z30.moveToNext()) {
                        String string15 = z30.getString(0);
                        I intToState5 = w.intToState(z30.getInt(1));
                        C0443l fromByteArray5 = C0443l.fromByteArray(z30.getBlob(2));
                        int i24 = z30.getInt(3);
                        int i25 = z30.getInt(4);
                        long j31 = z30.getLong(14);
                        long j32 = z30.getLong(15);
                        long j33 = z30.getLong(16);
                        C0432a intToBackoffPolicy5 = w.intToBackoffPolicy(z30.getInt(17));
                        long j34 = z30.getLong(18);
                        long j35 = z30.getLong(19);
                        int i26 = z30.getInt(20);
                        long j36 = z30.getLong(21);
                        int i27 = z30.getInt(22);
                        x intToNetworkType5 = w.intToNetworkType(z30.getInt(5));
                        f networkRequest$work_runtime_release5 = w.toNetworkRequest$work_runtime_release(z30.getBlob(6));
                        if (z30.getInt(7) != 0) {
                            z31 = true;
                        } else {
                            z31 = false;
                        }
                        if (z30.getInt(8) != 0) {
                            z32 = true;
                        } else {
                            z32 = false;
                        }
                        if (z30.getInt(9) != 0) {
                            z33 = true;
                        } else {
                            z33 = false;
                        }
                        if (z30.getInt(10) != 0) {
                            z34 = true;
                        } else {
                            z34 = false;
                        }
                        arrayList6.add(new p(string15, intToState5, fromByteArray5, j31, j32, j33, new C0436e(networkRequest$work_runtime_release5, intToNetworkType5, z31, z32, z33, z34, z30.getLong(11), z30.getLong(12), w.byteArrayToSetOfTriggers(z30.getBlob(13))), i24, intToBackoffPolicy5, j34, j35, i26, i25, j36, i27, (ArrayList) hashMap9.get(z30.getString(0)), (ArrayList) hashMap10.get(z30.getString(0))));
                    }
                    workDatabase_Impl6.t();
                    z30.close();
                    workDatabase_Impl6.g();
                    return arrayList6;
                } catch (Throwable th6) {
                    workDatabase_Impl6.g();
                    throw th6;
                }
            case 6:
                return a();
            case 7:
                boolean z35 = false;
                Cursor z36 = C0540e2.z((WorkDatabase_Impl) this.f20410c.f16607a, this.f20409b, false);
                try {
                    if (z36.moveToFirst()) {
                        if (z36.getInt(0) != 0) {
                            z35 = true;
                        }
                        bool = Boolean.valueOf(z35);
                    } else {
                        bool = Boolean.FALSE;
                    }
                    return bool;
                } finally {
                    z36.close();
                }
            default:
                Cursor z37 = C0540e2.z((WorkDatabase_Impl) this.f20410c.f16607a, this.f20409b, false);
                try {
                    Long l5 = null;
                    if (z37.moveToFirst()) {
                        if (!z37.isNull(0)) {
                            l5 = Long.valueOf(z37.getLong(0));
                        }
                    }
                    return l5;
                } finally {
                    z37.close();
                }
        }
    }

    public final void finalize() {
        switch (this.f20408a) {
            case 0:
                this.f20409b.b();
                return;
            case 1:
                this.f20409b.b();
                return;
            case 2:
                this.f20409b.b();
                return;
            case 3:
                this.f20409b.b();
                return;
            case 4:
                this.f20409b.b();
                return;
            case 5:
                this.f20409b.b();
                return;
            case 6:
                this.f20409b.b();
                return;
            case 7:
                this.f20409b.b();
                return;
            default:
                this.f20409b.b();
                return;
        }
    }
}
