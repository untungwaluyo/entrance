package g6;

import I0.Q;
import S0.h;
import android.database.Cursor;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.C;
import androidx.work.impl.WorkDatabase_Impl;
import c1.C0432a;
import c1.C0436e;
import c1.C0443l;
import c1.E;
import c1.I;
import c1.x;
import com.google.android.gms.internal.measurement.C0540e2;
import com.google.android.gms.internal.measurement.J1;
import i8.C1136g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import k4.u0;
import kotlin.jvm.internal.k;
import l1.C1390c;
import l1.i;
import l1.p;
import l1.q;
import l1.r;
import l1.s;
import l1.t;
import l1.w;
import m1.f;
import w.C1807a;
import z.e;

/* renamed from: g6.j  reason: case insensitive filesystem */
public final class C0994j implements r {

    /* renamed from: a  reason: collision with root package name */
    public final Object f16607a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f16608b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f16609c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f16610d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f16611e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f16612f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f16613g;

    /* renamed from: h  reason: collision with root package name */
    public final Object f16614h;

    /* renamed from: i  reason: collision with root package name */
    public final Object f16615i;
    public final Object j;

    /* renamed from: k  reason: collision with root package name */
    public final Object f16616k;

    /* renamed from: l  reason: collision with root package name */
    public final Object f16617l;

    /* renamed from: m  reason: collision with root package name */
    public final Object f16618m;

    /* renamed from: n  reason: collision with root package name */
    public final Object f16619n;

    /* renamed from: o  reason: collision with root package name */
    public final Object f16620o;

    /* renamed from: p  reason: collision with root package name */
    public final Object f16621p;

    /* renamed from: q  reason: collision with root package name */
    public final Object f16622q;

    /* renamed from: r  reason: collision with root package name */
    public final Object f16623r;

    public C0994j(WorkDatabase_Impl workDatabase_Impl) {
        this.f16607a = workDatabase_Impl;
        this.f16608b = new C1390c(workDatabase_Impl, 5);
        this.f16609c = new i(workDatabase_Impl, 12);
        this.f16610d = new i(workDatabase_Impl, 13);
        this.f16611e = new i(workDatabase_Impl, 14);
        this.f16612f = new i(workDatabase_Impl, 15);
        this.f16613g = new i(workDatabase_Impl, 16);
        this.f16614h = new i(workDatabase_Impl, 17);
        this.f16615i = new i(workDatabase_Impl, 18);
        this.j = new i(workDatabase_Impl, 19);
        this.f16616k = new i(workDatabase_Impl, 4);
        this.f16617l = new i(workDatabase_Impl, 5);
        this.f16618m = new i(workDatabase_Impl, 6);
        this.f16619n = new i(workDatabase_Impl, 7);
        this.f16620o = new i(workDatabase_Impl, 8);
        this.f16621p = new i(workDatabase_Impl, 9);
        this.f16622q = new i(workDatabase_Impl, 10);
        this.f16623r = new i(workDatabase_Impl, 11);
    }

    public void a(HashMap hashMap) {
        Set<String> keySet = hashMap.keySet();
        if (!keySet.isEmpty()) {
            if (hashMap.size() > 999) {
                u0.x(hashMap, new s(this, 1));
                return;
            }
            StringBuilder b9 = e.b("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
            int size = keySet.size();
            C1807a.b(size, b9);
            b9.append(")");
            Q a3 = Q.a(size, b9.toString());
            int i6 = 1;
            for (String g5 : keySet) {
                a3.g(i6, g5);
                i6++;
            }
            Cursor z9 = C0540e2.z((WorkDatabase_Impl) this.f16607a, a3, false);
            try {
                int h5 = J1.h(z9, "work_spec_id");
                if (h5 != -1) {
                    while (z9.moveToNext()) {
                        ArrayList arrayList = (ArrayList) hashMap.get(z9.getString(h5));
                        if (arrayList != null) {
                            arrayList.add(C0443l.fromByteArray(z9.getBlob(0)));
                        }
                    }
                    z9.close();
                }
            } finally {
                z9.close();
            }
        }
    }

    public void b(HashMap hashMap) {
        Set<String> keySet = hashMap.keySet();
        if (!keySet.isEmpty()) {
            if (hashMap.size() > 999) {
                u0.x(hashMap, new s(this, 0));
                return;
            }
            StringBuilder b9 = e.b("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
            int size = keySet.size();
            C1807a.b(size, b9);
            b9.append(")");
            Q a3 = Q.a(size, b9.toString());
            int i6 = 1;
            for (String g5 : keySet) {
                a3.g(i6, g5);
                i6++;
            }
            Cursor z9 = C0540e2.z((WorkDatabase_Impl) this.f16607a, a3, false);
            try {
                int h5 = J1.h(z9, "work_spec_id");
                if (h5 != -1) {
                    while (z9.moveToNext()) {
                        ArrayList arrayList = (ArrayList) hashMap.get(z9.getString(h5));
                        if (arrayList != null) {
                            arrayList.add(z9.getString(0));
                        }
                    }
                    z9.close();
                }
            } finally {
                z9.close();
            }
        }
    }

    public int countNonFinishedContentUriTriggerWorkers() {
        int i6 = 0;
        Q a3 = Q.a(0, "Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        Cursor z9 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            if (z9.moveToFirst()) {
                i6 = z9.getInt(0);
            }
            return i6;
        } finally {
            z9.close();
            a3.b();
        }
    }

    public void delete(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        i iVar = (i) this.f16610d;
        h a3 = iVar.a();
        a3.g(1, str);
        try {
            workDatabase_Impl.c();
            a3.M();
            workDatabase_Impl.t();
            workDatabase_Impl.g();
            iVar.f(a3);
        } catch (Throwable th) {
            iVar.f(a3);
            throw th;
        }
    }

    public List getAllEligibleWorkSpecsForScheduling(int i6) {
        Q q5;
        boolean z9;
        int i9;
        String string;
        boolean z10;
        int i10;
        boolean z11;
        int i11;
        boolean z12;
        int i12;
        boolean z13;
        int i13;
        Q a3 = Q.a(1, "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
        a3.l(1, (long) i6);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        Cursor z14 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            int i14 = J1.i(z14, "id");
            int i15 = J1.i(z14, "state");
            int i16 = J1.i(z14, "worker_class_name");
            int i17 = J1.i(z14, "input_merger_class_name");
            int i18 = J1.i(z14, "input");
            int i19 = J1.i(z14, "output");
            int i20 = J1.i(z14, "initial_delay");
            int i21 = J1.i(z14, "interval_duration");
            int i22 = J1.i(z14, "flex_duration");
            int i23 = J1.i(z14, "run_attempt_count");
            int i24 = J1.i(z14, "backoff_policy");
            int i25 = J1.i(z14, "backoff_delay_duration");
            int i26 = J1.i(z14, "last_enqueue_time");
            int i27 = J1.i(z14, "minimum_retention_duration");
            q5 = a3;
            try {
                int i28 = J1.i(z14, "schedule_requested_at");
                int i29 = J1.i(z14, "run_in_foreground");
                int i30 = J1.i(z14, "out_of_quota_policy");
                int i31 = J1.i(z14, "period_count");
                int i32 = J1.i(z14, "generation");
                int i33 = J1.i(z14, "next_schedule_time_override");
                int i34 = J1.i(z14, "next_schedule_time_override_generation");
                int i35 = J1.i(z14, "stop_reason");
                int i36 = J1.i(z14, "trace_tag");
                int i37 = J1.i(z14, "required_network_type");
                int i38 = J1.i(z14, "required_network_request");
                int i39 = J1.i(z14, "requires_charging");
                int i40 = J1.i(z14, "requires_device_idle");
                int i41 = J1.i(z14, "requires_battery_not_low");
                int i42 = J1.i(z14, "requires_storage_not_low");
                int i43 = J1.i(z14, "trigger_content_update_delay");
                int i44 = J1.i(z14, "trigger_max_content_delay");
                int i45 = J1.i(z14, "content_uri_triggers");
                int i46 = i27;
                ArrayList arrayList = new ArrayList(z14.getCount());
                while (z14.moveToNext()) {
                    String string2 = z14.getString(i14);
                    I intToState = w.intToState(z14.getInt(i15));
                    String string3 = z14.getString(i16);
                    String string4 = z14.getString(i17);
                    C0443l fromByteArray = C0443l.fromByteArray(z14.getBlob(i18));
                    C0443l fromByteArray2 = C0443l.fromByteArray(z14.getBlob(i19));
                    long j5 = z14.getLong(i20);
                    long j9 = z14.getLong(i21);
                    long j10 = z14.getLong(i22);
                    int i47 = z14.getInt(i23);
                    C0432a intToBackoffPolicy = w.intToBackoffPolicy(z14.getInt(i24));
                    long j11 = z14.getLong(i25);
                    long j12 = z14.getLong(i26);
                    int i48 = i46;
                    long j13 = z14.getLong(i48);
                    int i49 = i14;
                    int i50 = i28;
                    long j14 = z14.getLong(i50);
                    i28 = i50;
                    int i51 = i29;
                    if (z14.getInt(i51) != 0) {
                        i29 = i51;
                        i9 = i30;
                        z9 = true;
                    } else {
                        i29 = i51;
                        i9 = i30;
                        z9 = false;
                    }
                    E intToOutOfQuotaPolicy = w.intToOutOfQuotaPolicy(z14.getInt(i9));
                    i30 = i9;
                    int i52 = i31;
                    int i53 = z14.getInt(i52);
                    i31 = i52;
                    int i54 = i32;
                    int i55 = z14.getInt(i54);
                    i32 = i54;
                    int i56 = i33;
                    long j15 = z14.getLong(i56);
                    i33 = i56;
                    int i57 = i34;
                    int i58 = z14.getInt(i57);
                    i34 = i57;
                    int i59 = i35;
                    int i60 = z14.getInt(i59);
                    i35 = i59;
                    int i61 = i36;
                    if (z14.isNull(i61)) {
                        string = null;
                    } else {
                        string = z14.getString(i61);
                    }
                    String str = string;
                    i36 = i61;
                    int i62 = i37;
                    x intToNetworkType = w.intToNetworkType(z14.getInt(i62));
                    i37 = i62;
                    int i63 = i38;
                    f networkRequest$work_runtime_release = w.toNetworkRequest$work_runtime_release(z14.getBlob(i63));
                    i38 = i63;
                    int i64 = i39;
                    if (z14.getInt(i64) != 0) {
                        i39 = i64;
                        i10 = i40;
                        z10 = true;
                    } else {
                        i39 = i64;
                        i10 = i40;
                        z10 = false;
                    }
                    if (z14.getInt(i10) != 0) {
                        i40 = i10;
                        i11 = i41;
                        z11 = true;
                    } else {
                        i40 = i10;
                        i11 = i41;
                        z11 = false;
                    }
                    if (z14.getInt(i11) != 0) {
                        i41 = i11;
                        i12 = i42;
                        z12 = true;
                    } else {
                        i41 = i11;
                        i12 = i42;
                        z12 = false;
                    }
                    if (z14.getInt(i12) != 0) {
                        i42 = i12;
                        i13 = i43;
                        z13 = true;
                    } else {
                        i42 = i12;
                        i13 = i43;
                        z13 = false;
                    }
                    long j16 = z14.getLong(i13);
                    i43 = i13;
                    int i65 = i44;
                    long j17 = z14.getLong(i65);
                    i44 = i65;
                    int i66 = i45;
                    i45 = i66;
                    arrayList.add(new q(string2, intToState, string3, string4, fromByteArray, fromByteArray2, j5, j9, j10, new C0436e(networkRequest$work_runtime_release, intToNetworkType, z10, z11, z12, z13, j16, j17, w.byteArrayToSetOfTriggers(z14.getBlob(i66))), i47, intToBackoffPolicy, j11, j12, j13, j14, z9, intToOutOfQuotaPolicy, i53, i55, j15, i58, i60, str));
                    i14 = i49;
                    i46 = i48;
                }
                z14.close();
                q5.b();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                z14.close();
                q5.b();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            q5 = a3;
            z14.close();
            q5.b();
            throw th;
        }
    }

    public List getAllUnfinishedWork() {
        Q a3 = Q.a(0, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        Cursor z9 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            ArrayList arrayList = new ArrayList(z9.getCount());
            while (z9.moveToNext()) {
                arrayList.add(z9.getString(0));
            }
            return arrayList;
        } finally {
            z9.close();
            a3.b();
        }
    }

    public List getAllWorkSpecIds() {
        Q a3 = Q.a(0, "SELECT id FROM workspec");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        Cursor z9 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            ArrayList arrayList = new ArrayList(z9.getCount());
            while (z9.moveToNext()) {
                arrayList.add(z9.getString(0));
            }
            return arrayList;
        } finally {
            z9.close();
            a3.b();
        }
    }

    public C getAllWorkSpecIdsLiveData() {
        return ((WorkDatabase_Impl) this.f16607a).j().c(new String[]{"workspec"}, true, new t(this, Q.a(0, "SELECT id FROM workspec"), 0));
    }

    public List getEligibleWorkForScheduling(int i6) {
        Q q5;
        boolean z9;
        int i9;
        String string;
        boolean z10;
        int i10;
        boolean z11;
        int i11;
        boolean z12;
        int i12;
        boolean z13;
        int i13;
        Q a3 = Q.a(1, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))");
        a3.l(1, (long) i6);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        Cursor z14 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            int i14 = J1.i(z14, "id");
            int i15 = J1.i(z14, "state");
            int i16 = J1.i(z14, "worker_class_name");
            int i17 = J1.i(z14, "input_merger_class_name");
            int i18 = J1.i(z14, "input");
            int i19 = J1.i(z14, "output");
            int i20 = J1.i(z14, "initial_delay");
            int i21 = J1.i(z14, "interval_duration");
            int i22 = J1.i(z14, "flex_duration");
            int i23 = J1.i(z14, "run_attempt_count");
            int i24 = J1.i(z14, "backoff_policy");
            int i25 = J1.i(z14, "backoff_delay_duration");
            int i26 = J1.i(z14, "last_enqueue_time");
            int i27 = J1.i(z14, "minimum_retention_duration");
            q5 = a3;
            try {
                int i28 = J1.i(z14, "schedule_requested_at");
                int i29 = J1.i(z14, "run_in_foreground");
                int i30 = J1.i(z14, "out_of_quota_policy");
                int i31 = J1.i(z14, "period_count");
                int i32 = J1.i(z14, "generation");
                int i33 = J1.i(z14, "next_schedule_time_override");
                int i34 = J1.i(z14, "next_schedule_time_override_generation");
                int i35 = J1.i(z14, "stop_reason");
                int i36 = J1.i(z14, "trace_tag");
                int i37 = J1.i(z14, "required_network_type");
                int i38 = J1.i(z14, "required_network_request");
                int i39 = J1.i(z14, "requires_charging");
                int i40 = J1.i(z14, "requires_device_idle");
                int i41 = J1.i(z14, "requires_battery_not_low");
                int i42 = J1.i(z14, "requires_storage_not_low");
                int i43 = J1.i(z14, "trigger_content_update_delay");
                int i44 = J1.i(z14, "trigger_max_content_delay");
                int i45 = J1.i(z14, "content_uri_triggers");
                int i46 = i27;
                ArrayList arrayList = new ArrayList(z14.getCount());
                while (z14.moveToNext()) {
                    String string2 = z14.getString(i14);
                    I intToState = w.intToState(z14.getInt(i15));
                    String string3 = z14.getString(i16);
                    String string4 = z14.getString(i17);
                    C0443l fromByteArray = C0443l.fromByteArray(z14.getBlob(i18));
                    C0443l fromByteArray2 = C0443l.fromByteArray(z14.getBlob(i19));
                    long j5 = z14.getLong(i20);
                    long j9 = z14.getLong(i21);
                    long j10 = z14.getLong(i22);
                    int i47 = z14.getInt(i23);
                    C0432a intToBackoffPolicy = w.intToBackoffPolicy(z14.getInt(i24));
                    long j11 = z14.getLong(i25);
                    long j12 = z14.getLong(i26);
                    int i48 = i46;
                    long j13 = z14.getLong(i48);
                    int i49 = i14;
                    int i50 = i28;
                    long j14 = z14.getLong(i50);
                    i28 = i50;
                    int i51 = i29;
                    if (z14.getInt(i51) != 0) {
                        i29 = i51;
                        i9 = i30;
                        z9 = true;
                    } else {
                        i29 = i51;
                        i9 = i30;
                        z9 = false;
                    }
                    E intToOutOfQuotaPolicy = w.intToOutOfQuotaPolicy(z14.getInt(i9));
                    i30 = i9;
                    int i52 = i31;
                    int i53 = z14.getInt(i52);
                    i31 = i52;
                    int i54 = i32;
                    int i55 = z14.getInt(i54);
                    i32 = i54;
                    int i56 = i33;
                    long j15 = z14.getLong(i56);
                    i33 = i56;
                    int i57 = i34;
                    int i58 = z14.getInt(i57);
                    i34 = i57;
                    int i59 = i35;
                    int i60 = z14.getInt(i59);
                    i35 = i59;
                    int i61 = i36;
                    if (z14.isNull(i61)) {
                        string = null;
                    } else {
                        string = z14.getString(i61);
                    }
                    String str = string;
                    i36 = i61;
                    int i62 = i37;
                    x intToNetworkType = w.intToNetworkType(z14.getInt(i62));
                    i37 = i62;
                    int i63 = i38;
                    f networkRequest$work_runtime_release = w.toNetworkRequest$work_runtime_release(z14.getBlob(i63));
                    i38 = i63;
                    int i64 = i39;
                    if (z14.getInt(i64) != 0) {
                        i39 = i64;
                        i10 = i40;
                        z10 = true;
                    } else {
                        i39 = i64;
                        i10 = i40;
                        z10 = false;
                    }
                    if (z14.getInt(i10) != 0) {
                        i40 = i10;
                        i11 = i41;
                        z11 = true;
                    } else {
                        i40 = i10;
                        i11 = i41;
                        z11 = false;
                    }
                    if (z14.getInt(i11) != 0) {
                        i41 = i11;
                        i12 = i42;
                        z12 = true;
                    } else {
                        i41 = i11;
                        i12 = i42;
                        z12 = false;
                    }
                    if (z14.getInt(i12) != 0) {
                        i42 = i12;
                        i13 = i43;
                        z13 = true;
                    } else {
                        i42 = i12;
                        i13 = i43;
                        z13 = false;
                    }
                    long j16 = z14.getLong(i13);
                    i43 = i13;
                    int i65 = i44;
                    long j17 = z14.getLong(i65);
                    i44 = i65;
                    int i66 = i45;
                    i45 = i66;
                    arrayList.add(new q(string2, intToState, string3, string4, fromByteArray, fromByteArray2, j5, j9, j10, new C0436e(networkRequest$work_runtime_release, intToNetworkType, z10, z11, z12, z13, j16, j17, w.byteArrayToSetOfTriggers(z14.getBlob(i66))), i47, intToBackoffPolicy, j11, j12, j13, j14, z9, intToOutOfQuotaPolicy, i53, i55, j15, i58, i60, str));
                    i14 = i49;
                    i46 = i48;
                }
                z14.close();
                q5.b();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                z14.close();
                q5.b();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            q5 = a3;
            z14.close();
            q5.b();
            throw th;
        }
    }

    public List getEligibleWorkForSchedulingWithContentUris() {
        Q q5;
        boolean z9;
        int i6;
        String string;
        boolean z10;
        int i9;
        boolean z11;
        int i10;
        boolean z12;
        int i11;
        boolean z13;
        int i12;
        Q a3 = Q.a(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        Cursor z14 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            int i13 = J1.i(z14, "id");
            int i14 = J1.i(z14, "state");
            int i15 = J1.i(z14, "worker_class_name");
            int i16 = J1.i(z14, "input_merger_class_name");
            int i17 = J1.i(z14, "input");
            int i18 = J1.i(z14, "output");
            int i19 = J1.i(z14, "initial_delay");
            int i20 = J1.i(z14, "interval_duration");
            int i21 = J1.i(z14, "flex_duration");
            int i22 = J1.i(z14, "run_attempt_count");
            int i23 = J1.i(z14, "backoff_policy");
            int i24 = J1.i(z14, "backoff_delay_duration");
            int i25 = J1.i(z14, "last_enqueue_time");
            int i26 = J1.i(z14, "minimum_retention_duration");
            q5 = a3;
            try {
                int i27 = J1.i(z14, "schedule_requested_at");
                int i28 = J1.i(z14, "run_in_foreground");
                int i29 = J1.i(z14, "out_of_quota_policy");
                int i30 = J1.i(z14, "period_count");
                int i31 = J1.i(z14, "generation");
                int i32 = J1.i(z14, "next_schedule_time_override");
                int i33 = J1.i(z14, "next_schedule_time_override_generation");
                int i34 = J1.i(z14, "stop_reason");
                int i35 = J1.i(z14, "trace_tag");
                int i36 = J1.i(z14, "required_network_type");
                int i37 = J1.i(z14, "required_network_request");
                int i38 = J1.i(z14, "requires_charging");
                int i39 = J1.i(z14, "requires_device_idle");
                int i40 = J1.i(z14, "requires_battery_not_low");
                int i41 = J1.i(z14, "requires_storage_not_low");
                int i42 = J1.i(z14, "trigger_content_update_delay");
                int i43 = J1.i(z14, "trigger_max_content_delay");
                int i44 = J1.i(z14, "content_uri_triggers");
                int i45 = i26;
                ArrayList arrayList = new ArrayList(z14.getCount());
                while (z14.moveToNext()) {
                    String string2 = z14.getString(i13);
                    I intToState = w.intToState(z14.getInt(i14));
                    String string3 = z14.getString(i15);
                    String string4 = z14.getString(i16);
                    C0443l fromByteArray = C0443l.fromByteArray(z14.getBlob(i17));
                    C0443l fromByteArray2 = C0443l.fromByteArray(z14.getBlob(i18));
                    long j5 = z14.getLong(i19);
                    long j9 = z14.getLong(i20);
                    long j10 = z14.getLong(i21);
                    int i46 = z14.getInt(i22);
                    C0432a intToBackoffPolicy = w.intToBackoffPolicy(z14.getInt(i23));
                    long j11 = z14.getLong(i24);
                    long j12 = z14.getLong(i25);
                    int i47 = i45;
                    long j13 = z14.getLong(i47);
                    int i48 = i13;
                    int i49 = i27;
                    long j14 = z14.getLong(i49);
                    i27 = i49;
                    int i50 = i28;
                    if (z14.getInt(i50) != 0) {
                        i28 = i50;
                        i6 = i29;
                        z9 = true;
                    } else {
                        i28 = i50;
                        i6 = i29;
                        z9 = false;
                    }
                    E intToOutOfQuotaPolicy = w.intToOutOfQuotaPolicy(z14.getInt(i6));
                    i29 = i6;
                    int i51 = i30;
                    int i52 = z14.getInt(i51);
                    i30 = i51;
                    int i53 = i31;
                    int i54 = z14.getInt(i53);
                    i31 = i53;
                    int i55 = i32;
                    long j15 = z14.getLong(i55);
                    i32 = i55;
                    int i56 = i33;
                    int i57 = z14.getInt(i56);
                    i33 = i56;
                    int i58 = i34;
                    int i59 = z14.getInt(i58);
                    i34 = i58;
                    int i60 = i35;
                    if (z14.isNull(i60)) {
                        string = null;
                    } else {
                        string = z14.getString(i60);
                    }
                    String str = string;
                    i35 = i60;
                    int i61 = i36;
                    x intToNetworkType = w.intToNetworkType(z14.getInt(i61));
                    i36 = i61;
                    int i62 = i37;
                    f networkRequest$work_runtime_release = w.toNetworkRequest$work_runtime_release(z14.getBlob(i62));
                    i37 = i62;
                    int i63 = i38;
                    if (z14.getInt(i63) != 0) {
                        i38 = i63;
                        i9 = i39;
                        z10 = true;
                    } else {
                        i38 = i63;
                        i9 = i39;
                        z10 = false;
                    }
                    if (z14.getInt(i9) != 0) {
                        i39 = i9;
                        i10 = i40;
                        z11 = true;
                    } else {
                        i39 = i9;
                        i10 = i40;
                        z11 = false;
                    }
                    if (z14.getInt(i10) != 0) {
                        i40 = i10;
                        i11 = i41;
                        z12 = true;
                    } else {
                        i40 = i10;
                        i11 = i41;
                        z12 = false;
                    }
                    if (z14.getInt(i11) != 0) {
                        i41 = i11;
                        i12 = i42;
                        z13 = true;
                    } else {
                        i41 = i11;
                        i12 = i42;
                        z13 = false;
                    }
                    long j16 = z14.getLong(i12);
                    i42 = i12;
                    int i64 = i43;
                    long j17 = z14.getLong(i64);
                    i43 = i64;
                    int i65 = i44;
                    i44 = i65;
                    arrayList.add(new q(string2, intToState, string3, string4, fromByteArray, fromByteArray2, j5, j9, j10, new C0436e(networkRequest$work_runtime_release, intToNetworkType, z10, z11, z12, z13, j16, j17, w.byteArrayToSetOfTriggers(z14.getBlob(i65))), i46, intToBackoffPolicy, j11, j12, j13, j14, z9, intToOutOfQuotaPolicy, i52, i54, j15, i57, i59, str));
                    i13 = i48;
                    i45 = i47;
                }
                z14.close();
                q5.b();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                z14.close();
                q5.b();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            q5 = a3;
            z14.close();
            q5.b();
            throw th;
        }
    }

    public List getInputsFromPrerequisites(String str) {
        Q a3 = Q.a(1, "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
        a3.g(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        Cursor z9 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            ArrayList arrayList = new ArrayList(z9.getCount());
            while (z9.moveToNext()) {
                arrayList.add(C0443l.fromByteArray(z9.getBlob(0)));
            }
            return arrayList;
        } finally {
            z9.close();
            a3.b();
        }
    }

    public List getRecentlyCompletedWork(long j5) {
        Q q5;
        boolean z9;
        int i6;
        String string;
        boolean z10;
        int i9;
        boolean z11;
        int i10;
        boolean z12;
        int i11;
        boolean z13;
        int i12;
        Q a3 = Q.a(1, "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
        a3.l(1, j5);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        Cursor z14 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            int i13 = J1.i(z14, "id");
            int i14 = J1.i(z14, "state");
            int i15 = J1.i(z14, "worker_class_name");
            int i16 = J1.i(z14, "input_merger_class_name");
            int i17 = J1.i(z14, "input");
            int i18 = J1.i(z14, "output");
            int i19 = J1.i(z14, "initial_delay");
            int i20 = J1.i(z14, "interval_duration");
            int i21 = J1.i(z14, "flex_duration");
            int i22 = J1.i(z14, "run_attempt_count");
            int i23 = J1.i(z14, "backoff_policy");
            int i24 = J1.i(z14, "backoff_delay_duration");
            int i25 = J1.i(z14, "last_enqueue_time");
            int i26 = J1.i(z14, "minimum_retention_duration");
            q5 = a3;
            try {
                int i27 = J1.i(z14, "schedule_requested_at");
                int i28 = J1.i(z14, "run_in_foreground");
                int i29 = J1.i(z14, "out_of_quota_policy");
                int i30 = J1.i(z14, "period_count");
                int i31 = J1.i(z14, "generation");
                int i32 = J1.i(z14, "next_schedule_time_override");
                int i33 = J1.i(z14, "next_schedule_time_override_generation");
                int i34 = J1.i(z14, "stop_reason");
                int i35 = J1.i(z14, "trace_tag");
                int i36 = J1.i(z14, "required_network_type");
                int i37 = J1.i(z14, "required_network_request");
                int i38 = J1.i(z14, "requires_charging");
                int i39 = J1.i(z14, "requires_device_idle");
                int i40 = J1.i(z14, "requires_battery_not_low");
                int i41 = J1.i(z14, "requires_storage_not_low");
                int i42 = J1.i(z14, "trigger_content_update_delay");
                int i43 = J1.i(z14, "trigger_max_content_delay");
                int i44 = J1.i(z14, "content_uri_triggers");
                int i45 = i26;
                ArrayList arrayList = new ArrayList(z14.getCount());
                while (z14.moveToNext()) {
                    String string2 = z14.getString(i13);
                    I intToState = w.intToState(z14.getInt(i14));
                    String string3 = z14.getString(i15);
                    String string4 = z14.getString(i16);
                    C0443l fromByteArray = C0443l.fromByteArray(z14.getBlob(i17));
                    C0443l fromByteArray2 = C0443l.fromByteArray(z14.getBlob(i18));
                    long j9 = z14.getLong(i19);
                    long j10 = z14.getLong(i20);
                    long j11 = z14.getLong(i21);
                    int i46 = z14.getInt(i22);
                    C0432a intToBackoffPolicy = w.intToBackoffPolicy(z14.getInt(i23));
                    long j12 = z14.getLong(i24);
                    long j13 = z14.getLong(i25);
                    int i47 = i45;
                    long j14 = z14.getLong(i47);
                    int i48 = i13;
                    int i49 = i27;
                    long j15 = z14.getLong(i49);
                    i27 = i49;
                    int i50 = i28;
                    if (z14.getInt(i50) != 0) {
                        i28 = i50;
                        i6 = i29;
                        z9 = true;
                    } else {
                        i28 = i50;
                        i6 = i29;
                        z9 = false;
                    }
                    E intToOutOfQuotaPolicy = w.intToOutOfQuotaPolicy(z14.getInt(i6));
                    i29 = i6;
                    int i51 = i30;
                    int i52 = z14.getInt(i51);
                    i30 = i51;
                    int i53 = i31;
                    int i54 = z14.getInt(i53);
                    i31 = i53;
                    int i55 = i32;
                    long j16 = z14.getLong(i55);
                    i32 = i55;
                    int i56 = i33;
                    int i57 = z14.getInt(i56);
                    i33 = i56;
                    int i58 = i34;
                    int i59 = z14.getInt(i58);
                    i34 = i58;
                    int i60 = i35;
                    if (z14.isNull(i60)) {
                        string = null;
                    } else {
                        string = z14.getString(i60);
                    }
                    String str = string;
                    i35 = i60;
                    int i61 = i36;
                    x intToNetworkType = w.intToNetworkType(z14.getInt(i61));
                    i36 = i61;
                    int i62 = i37;
                    f networkRequest$work_runtime_release = w.toNetworkRequest$work_runtime_release(z14.getBlob(i62));
                    i37 = i62;
                    int i63 = i38;
                    if (z14.getInt(i63) != 0) {
                        i38 = i63;
                        i9 = i39;
                        z10 = true;
                    } else {
                        i38 = i63;
                        i9 = i39;
                        z10 = false;
                    }
                    if (z14.getInt(i9) != 0) {
                        i39 = i9;
                        i10 = i40;
                        z11 = true;
                    } else {
                        i39 = i9;
                        i10 = i40;
                        z11 = false;
                    }
                    if (z14.getInt(i10) != 0) {
                        i40 = i10;
                        i11 = i41;
                        z12 = true;
                    } else {
                        i40 = i10;
                        i11 = i41;
                        z12 = false;
                    }
                    if (z14.getInt(i11) != 0) {
                        i41 = i11;
                        i12 = i42;
                        z13 = true;
                    } else {
                        i41 = i11;
                        i12 = i42;
                        z13 = false;
                    }
                    long j17 = z14.getLong(i12);
                    i42 = i12;
                    int i64 = i43;
                    long j18 = z14.getLong(i64);
                    i43 = i64;
                    int i65 = i44;
                    i44 = i65;
                    arrayList.add(new q(string2, intToState, string3, string4, fromByteArray, fromByteArray2, j9, j10, j11, new C0436e(networkRequest$work_runtime_release, intToNetworkType, z10, z11, z12, z13, j17, j18, w.byteArrayToSetOfTriggers(z14.getBlob(i65))), i46, intToBackoffPolicy, j12, j13, j14, j15, z9, intToOutOfQuotaPolicy, i52, i54, j16, i57, i59, str));
                    i13 = i48;
                    i45 = i47;
                }
                z14.close();
                q5.b();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                z14.close();
                q5.b();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            q5 = a3;
            z14.close();
            q5.b();
            throw th;
        }
    }

    public List getRunningWork() {
        Q q5;
        boolean z9;
        int i6;
        String string;
        boolean z10;
        int i9;
        boolean z11;
        int i10;
        boolean z12;
        int i11;
        boolean z13;
        int i12;
        Q a3 = Q.a(0, "SELECT * FROM workspec WHERE state=1");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        Cursor z14 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            int i13 = J1.i(z14, "id");
            int i14 = J1.i(z14, "state");
            int i15 = J1.i(z14, "worker_class_name");
            int i16 = J1.i(z14, "input_merger_class_name");
            int i17 = J1.i(z14, "input");
            int i18 = J1.i(z14, "output");
            int i19 = J1.i(z14, "initial_delay");
            int i20 = J1.i(z14, "interval_duration");
            int i21 = J1.i(z14, "flex_duration");
            int i22 = J1.i(z14, "run_attempt_count");
            int i23 = J1.i(z14, "backoff_policy");
            int i24 = J1.i(z14, "backoff_delay_duration");
            int i25 = J1.i(z14, "last_enqueue_time");
            int i26 = J1.i(z14, "minimum_retention_duration");
            q5 = a3;
            try {
                int i27 = J1.i(z14, "schedule_requested_at");
                int i28 = J1.i(z14, "run_in_foreground");
                int i29 = J1.i(z14, "out_of_quota_policy");
                int i30 = J1.i(z14, "period_count");
                int i31 = J1.i(z14, "generation");
                int i32 = J1.i(z14, "next_schedule_time_override");
                int i33 = J1.i(z14, "next_schedule_time_override_generation");
                int i34 = J1.i(z14, "stop_reason");
                int i35 = J1.i(z14, "trace_tag");
                int i36 = J1.i(z14, "required_network_type");
                int i37 = J1.i(z14, "required_network_request");
                int i38 = J1.i(z14, "requires_charging");
                int i39 = J1.i(z14, "requires_device_idle");
                int i40 = J1.i(z14, "requires_battery_not_low");
                int i41 = J1.i(z14, "requires_storage_not_low");
                int i42 = J1.i(z14, "trigger_content_update_delay");
                int i43 = J1.i(z14, "trigger_max_content_delay");
                int i44 = J1.i(z14, "content_uri_triggers");
                int i45 = i26;
                ArrayList arrayList = new ArrayList(z14.getCount());
                while (z14.moveToNext()) {
                    String string2 = z14.getString(i13);
                    I intToState = w.intToState(z14.getInt(i14));
                    String string3 = z14.getString(i15);
                    String string4 = z14.getString(i16);
                    C0443l fromByteArray = C0443l.fromByteArray(z14.getBlob(i17));
                    C0443l fromByteArray2 = C0443l.fromByteArray(z14.getBlob(i18));
                    long j5 = z14.getLong(i19);
                    long j9 = z14.getLong(i20);
                    long j10 = z14.getLong(i21);
                    int i46 = z14.getInt(i22);
                    C0432a intToBackoffPolicy = w.intToBackoffPolicy(z14.getInt(i23));
                    long j11 = z14.getLong(i24);
                    long j12 = z14.getLong(i25);
                    int i47 = i45;
                    long j13 = z14.getLong(i47);
                    int i48 = i13;
                    int i49 = i27;
                    long j14 = z14.getLong(i49);
                    i27 = i49;
                    int i50 = i28;
                    if (z14.getInt(i50) != 0) {
                        i28 = i50;
                        i6 = i29;
                        z9 = true;
                    } else {
                        i28 = i50;
                        i6 = i29;
                        z9 = false;
                    }
                    E intToOutOfQuotaPolicy = w.intToOutOfQuotaPolicy(z14.getInt(i6));
                    i29 = i6;
                    int i51 = i30;
                    int i52 = z14.getInt(i51);
                    i30 = i51;
                    int i53 = i31;
                    int i54 = z14.getInt(i53);
                    i31 = i53;
                    int i55 = i32;
                    long j15 = z14.getLong(i55);
                    i32 = i55;
                    int i56 = i33;
                    int i57 = z14.getInt(i56);
                    i33 = i56;
                    int i58 = i34;
                    int i59 = z14.getInt(i58);
                    i34 = i58;
                    int i60 = i35;
                    if (z14.isNull(i60)) {
                        string = null;
                    } else {
                        string = z14.getString(i60);
                    }
                    String str = string;
                    i35 = i60;
                    int i61 = i36;
                    x intToNetworkType = w.intToNetworkType(z14.getInt(i61));
                    i36 = i61;
                    int i62 = i37;
                    f networkRequest$work_runtime_release = w.toNetworkRequest$work_runtime_release(z14.getBlob(i62));
                    i37 = i62;
                    int i63 = i38;
                    if (z14.getInt(i63) != 0) {
                        i38 = i63;
                        i9 = i39;
                        z10 = true;
                    } else {
                        i38 = i63;
                        i9 = i39;
                        z10 = false;
                    }
                    if (z14.getInt(i9) != 0) {
                        i39 = i9;
                        i10 = i40;
                        z11 = true;
                    } else {
                        i39 = i9;
                        i10 = i40;
                        z11 = false;
                    }
                    if (z14.getInt(i10) != 0) {
                        i40 = i10;
                        i11 = i41;
                        z12 = true;
                    } else {
                        i40 = i10;
                        i11 = i41;
                        z12 = false;
                    }
                    if (z14.getInt(i11) != 0) {
                        i41 = i11;
                        i12 = i42;
                        z13 = true;
                    } else {
                        i41 = i11;
                        i12 = i42;
                        z13 = false;
                    }
                    long j16 = z14.getLong(i12);
                    i42 = i12;
                    int i64 = i43;
                    long j17 = z14.getLong(i64);
                    i43 = i64;
                    int i65 = i44;
                    i44 = i65;
                    arrayList.add(new q(string2, intToState, string3, string4, fromByteArray, fromByteArray2, j5, j9, j10, new C0436e(networkRequest$work_runtime_release, intToNetworkType, z10, z11, z12, z13, j16, j17, w.byteArrayToSetOfTriggers(z14.getBlob(i65))), i46, intToBackoffPolicy, j11, j12, j13, j14, z9, intToOutOfQuotaPolicy, i52, i54, j15, i57, i59, str));
                    i13 = i48;
                    i45 = i47;
                }
                z14.close();
                q5.b();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                z14.close();
                q5.b();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            q5 = a3;
            z14.close();
            q5.b();
            throw th;
        }
    }

    public C getScheduleRequestedAtLiveData(String str) {
        Q a3 = Q.a(1, "SELECT schedule_requested_at FROM workspec WHERE id=?");
        a3.g(1, str);
        return ((WorkDatabase_Impl) this.f16607a).j().c(new String[]{"workspec"}, false, new t(this, a3, 8));
    }

    public List getScheduledWork() {
        Q q5;
        boolean z9;
        int i6;
        String string;
        boolean z10;
        int i9;
        boolean z11;
        int i10;
        boolean z12;
        int i11;
        boolean z13;
        int i12;
        Q a3 = Q.a(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        Cursor z14 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            int i13 = J1.i(z14, "id");
            int i14 = J1.i(z14, "state");
            int i15 = J1.i(z14, "worker_class_name");
            int i16 = J1.i(z14, "input_merger_class_name");
            int i17 = J1.i(z14, "input");
            int i18 = J1.i(z14, "output");
            int i19 = J1.i(z14, "initial_delay");
            int i20 = J1.i(z14, "interval_duration");
            int i21 = J1.i(z14, "flex_duration");
            int i22 = J1.i(z14, "run_attempt_count");
            int i23 = J1.i(z14, "backoff_policy");
            int i24 = J1.i(z14, "backoff_delay_duration");
            int i25 = J1.i(z14, "last_enqueue_time");
            int i26 = J1.i(z14, "minimum_retention_duration");
            q5 = a3;
            try {
                int i27 = J1.i(z14, "schedule_requested_at");
                int i28 = J1.i(z14, "run_in_foreground");
                int i29 = J1.i(z14, "out_of_quota_policy");
                int i30 = J1.i(z14, "period_count");
                int i31 = J1.i(z14, "generation");
                int i32 = J1.i(z14, "next_schedule_time_override");
                int i33 = J1.i(z14, "next_schedule_time_override_generation");
                int i34 = J1.i(z14, "stop_reason");
                int i35 = J1.i(z14, "trace_tag");
                int i36 = J1.i(z14, "required_network_type");
                int i37 = J1.i(z14, "required_network_request");
                int i38 = J1.i(z14, "requires_charging");
                int i39 = J1.i(z14, "requires_device_idle");
                int i40 = J1.i(z14, "requires_battery_not_low");
                int i41 = J1.i(z14, "requires_storage_not_low");
                int i42 = J1.i(z14, "trigger_content_update_delay");
                int i43 = J1.i(z14, "trigger_max_content_delay");
                int i44 = J1.i(z14, "content_uri_triggers");
                int i45 = i26;
                ArrayList arrayList = new ArrayList(z14.getCount());
                while (z14.moveToNext()) {
                    String string2 = z14.getString(i13);
                    I intToState = w.intToState(z14.getInt(i14));
                    String string3 = z14.getString(i15);
                    String string4 = z14.getString(i16);
                    C0443l fromByteArray = C0443l.fromByteArray(z14.getBlob(i17));
                    C0443l fromByteArray2 = C0443l.fromByteArray(z14.getBlob(i18));
                    long j5 = z14.getLong(i19);
                    long j9 = z14.getLong(i20);
                    long j10 = z14.getLong(i21);
                    int i46 = z14.getInt(i22);
                    C0432a intToBackoffPolicy = w.intToBackoffPolicy(z14.getInt(i23));
                    long j11 = z14.getLong(i24);
                    long j12 = z14.getLong(i25);
                    int i47 = i45;
                    long j13 = z14.getLong(i47);
                    int i48 = i13;
                    int i49 = i27;
                    long j14 = z14.getLong(i49);
                    i27 = i49;
                    int i50 = i28;
                    if (z14.getInt(i50) != 0) {
                        i28 = i50;
                        i6 = i29;
                        z9 = true;
                    } else {
                        i28 = i50;
                        i6 = i29;
                        z9 = false;
                    }
                    E intToOutOfQuotaPolicy = w.intToOutOfQuotaPolicy(z14.getInt(i6));
                    i29 = i6;
                    int i51 = i30;
                    int i52 = z14.getInt(i51);
                    i30 = i51;
                    int i53 = i31;
                    int i54 = z14.getInt(i53);
                    i31 = i53;
                    int i55 = i32;
                    long j15 = z14.getLong(i55);
                    i32 = i55;
                    int i56 = i33;
                    int i57 = z14.getInt(i56);
                    i33 = i56;
                    int i58 = i34;
                    int i59 = z14.getInt(i58);
                    i34 = i58;
                    int i60 = i35;
                    if (z14.isNull(i60)) {
                        string = null;
                    } else {
                        string = z14.getString(i60);
                    }
                    String str = string;
                    i35 = i60;
                    int i61 = i36;
                    x intToNetworkType = w.intToNetworkType(z14.getInt(i61));
                    i36 = i61;
                    int i62 = i37;
                    f networkRequest$work_runtime_release = w.toNetworkRequest$work_runtime_release(z14.getBlob(i62));
                    i37 = i62;
                    int i63 = i38;
                    if (z14.getInt(i63) != 0) {
                        i38 = i63;
                        i9 = i39;
                        z10 = true;
                    } else {
                        i38 = i63;
                        i9 = i39;
                        z10 = false;
                    }
                    if (z14.getInt(i9) != 0) {
                        i39 = i9;
                        i10 = i40;
                        z11 = true;
                    } else {
                        i39 = i9;
                        i10 = i40;
                        z11 = false;
                    }
                    if (z14.getInt(i10) != 0) {
                        i40 = i10;
                        i11 = i41;
                        z12 = true;
                    } else {
                        i40 = i10;
                        i11 = i41;
                        z12 = false;
                    }
                    if (z14.getInt(i11) != 0) {
                        i41 = i11;
                        i12 = i42;
                        z13 = true;
                    } else {
                        i41 = i11;
                        i12 = i42;
                        z13 = false;
                    }
                    long j16 = z14.getLong(i12);
                    i42 = i12;
                    int i64 = i43;
                    long j17 = z14.getLong(i64);
                    i43 = i64;
                    int i65 = i44;
                    i44 = i65;
                    arrayList.add(new q(string2, intToState, string3, string4, fromByteArray, fromByteArray2, j5, j9, j10, new C0436e(networkRequest$work_runtime_release, intToNetworkType, z10, z11, z12, z13, j16, j17, w.byteArrayToSetOfTriggers(z14.getBlob(i65))), i46, intToBackoffPolicy, j11, j12, j13, j14, z9, intToOutOfQuotaPolicy, i52, i54, j15, i57, i59, str));
                    i13 = i48;
                    i45 = i47;
                }
                z14.close();
                q5.b();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                z14.close();
                q5.b();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            q5 = a3;
            z14.close();
            q5.b();
            throw th;
        }
    }

    public I getState(String str) {
        Integer num;
        Q a3 = Q.a(1, "SELECT state FROM workspec WHERE id=?");
        a3.g(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        Cursor z9 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            I i6 = null;
            if (z9.moveToFirst()) {
                if (z9.isNull(0)) {
                    num = null;
                } else {
                    num = Integer.valueOf(z9.getInt(0));
                }
                if (num != null) {
                    i6 = w.intToState(num.intValue());
                }
            }
            return i6;
        } finally {
            z9.close();
            a3.b();
        }
    }

    public List getUnfinishedWorkWithName(String str) {
        Q a3 = Q.a(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        a3.g(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        Cursor z9 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            ArrayList arrayList = new ArrayList(z9.getCount());
            while (z9.moveToNext()) {
                arrayList.add(z9.getString(0));
            }
            return arrayList;
        } finally {
            z9.close();
            a3.b();
        }
    }

    public List getUnfinishedWorkWithTag(String str) {
        Q a3 = Q.a(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
        a3.g(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        Cursor z9 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            ArrayList arrayList = new ArrayList(z9.getCount());
            while (z9.moveToNext()) {
                arrayList.add(z9.getString(0));
            }
            return arrayList;
        } finally {
            z9.close();
            a3.b();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v0, resolved type: l1.q} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v1, resolved type: l1.q} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v3, resolved type: l1.q} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r68v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v4, resolved type: l1.q} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v1, resolved type: l1.q} */
    /* JADX WARNING: type inference failed for: r35v2, types: [java.lang.String] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public l1.q getWorkSpec(java.lang.String r82) {
        /*
            r81 = this;
            java.lang.String r0 = "SELECT * FROM workspec WHERE id=?"
            r1 = 1
            I0.Q r2 = I0.Q.a(r1, r0)
            r0 = r82
            r2.g(r1, r0)
            r3 = r81
            java.lang.Object r0 = r3.f16607a
            androidx.work.impl.WorkDatabase_Impl r0 = (androidx.work.impl.WorkDatabase_Impl) r0
            r0.b()
            r4 = 0
            android.database.Cursor r5 = com.google.android.gms.internal.measurement.C0540e2.z(r0, r2, r4)
            java.lang.String r0 = "id"
            int r0 = com.google.android.gms.internal.measurement.J1.i(r5, r0)     // Catch:{ all -> 0x0217 }
            java.lang.String r6 = "state"
            int r6 = com.google.android.gms.internal.measurement.J1.i(r5, r6)     // Catch:{ all -> 0x0217 }
            java.lang.String r7 = "worker_class_name"
            int r7 = com.google.android.gms.internal.measurement.J1.i(r5, r7)     // Catch:{ all -> 0x0217 }
            java.lang.String r8 = "input_merger_class_name"
            int r8 = com.google.android.gms.internal.measurement.J1.i(r5, r8)     // Catch:{ all -> 0x0217 }
            java.lang.String r9 = "input"
            int r9 = com.google.android.gms.internal.measurement.J1.i(r5, r9)     // Catch:{ all -> 0x0217 }
            java.lang.String r10 = "output"
            int r10 = com.google.android.gms.internal.measurement.J1.i(r5, r10)     // Catch:{ all -> 0x0217 }
            java.lang.String r11 = "initial_delay"
            int r11 = com.google.android.gms.internal.measurement.J1.i(r5, r11)     // Catch:{ all -> 0x0217 }
            java.lang.String r12 = "interval_duration"
            int r12 = com.google.android.gms.internal.measurement.J1.i(r5, r12)     // Catch:{ all -> 0x0217 }
            java.lang.String r13 = "flex_duration"
            int r13 = com.google.android.gms.internal.measurement.J1.i(r5, r13)     // Catch:{ all -> 0x0217 }
            java.lang.String r14 = "run_attempt_count"
            int r14 = com.google.android.gms.internal.measurement.J1.i(r5, r14)     // Catch:{ all -> 0x0217 }
            java.lang.String r15 = "backoff_policy"
            int r15 = com.google.android.gms.internal.measurement.J1.i(r5, r15)     // Catch:{ all -> 0x0217 }
            java.lang.String r1 = "backoff_delay_duration"
            int r1 = com.google.android.gms.internal.measurement.J1.i(r5, r1)     // Catch:{ all -> 0x0217 }
            java.lang.String r4 = "last_enqueue_time"
            int r4 = com.google.android.gms.internal.measurement.J1.i(r5, r4)     // Catch:{ all -> 0x0217 }
            java.lang.String r3 = "minimum_retention_duration"
            int r3 = com.google.android.gms.internal.measurement.J1.i(r5, r3)     // Catch:{ all -> 0x0217 }
            r16 = r2
            java.lang.String r2 = "schedule_requested_at"
            int r2 = com.google.android.gms.internal.measurement.J1.i(r5, r2)     // Catch:{ all -> 0x020e }
            r17 = r2
            java.lang.String r2 = "run_in_foreground"
            int r2 = com.google.android.gms.internal.measurement.J1.i(r5, r2)     // Catch:{ all -> 0x020e }
            r18 = r2
            java.lang.String r2 = "out_of_quota_policy"
            int r2 = com.google.android.gms.internal.measurement.J1.i(r5, r2)     // Catch:{ all -> 0x020e }
            r19 = r2
            java.lang.String r2 = "period_count"
            int r2 = com.google.android.gms.internal.measurement.J1.i(r5, r2)     // Catch:{ all -> 0x020e }
            r20 = r2
            java.lang.String r2 = "generation"
            int r2 = com.google.android.gms.internal.measurement.J1.i(r5, r2)     // Catch:{ all -> 0x020e }
            r21 = r2
            java.lang.String r2 = "next_schedule_time_override"
            int r2 = com.google.android.gms.internal.measurement.J1.i(r5, r2)     // Catch:{ all -> 0x020e }
            r22 = r2
            java.lang.String r2 = "next_schedule_time_override_generation"
            int r2 = com.google.android.gms.internal.measurement.J1.i(r5, r2)     // Catch:{ all -> 0x020e }
            r23 = r2
            java.lang.String r2 = "stop_reason"
            int r2 = com.google.android.gms.internal.measurement.J1.i(r5, r2)     // Catch:{ all -> 0x020e }
            r24 = r2
            java.lang.String r2 = "trace_tag"
            int r2 = com.google.android.gms.internal.measurement.J1.i(r5, r2)     // Catch:{ all -> 0x020e }
            r25 = r2
            java.lang.String r2 = "required_network_type"
            int r2 = com.google.android.gms.internal.measurement.J1.i(r5, r2)     // Catch:{ all -> 0x020e }
            r26 = r2
            java.lang.String r2 = "required_network_request"
            int r2 = com.google.android.gms.internal.measurement.J1.i(r5, r2)     // Catch:{ all -> 0x020e }
            r27 = r2
            java.lang.String r2 = "requires_charging"
            int r2 = com.google.android.gms.internal.measurement.J1.i(r5, r2)     // Catch:{ all -> 0x020e }
            r28 = r2
            java.lang.String r2 = "requires_device_idle"
            int r2 = com.google.android.gms.internal.measurement.J1.i(r5, r2)     // Catch:{ all -> 0x020e }
            r29 = r2
            java.lang.String r2 = "requires_battery_not_low"
            int r2 = com.google.android.gms.internal.measurement.J1.i(r5, r2)     // Catch:{ all -> 0x020e }
            r30 = r2
            java.lang.String r2 = "requires_storage_not_low"
            int r2 = com.google.android.gms.internal.measurement.J1.i(r5, r2)     // Catch:{ all -> 0x020e }
            r31 = r2
            java.lang.String r2 = "trigger_content_update_delay"
            int r2 = com.google.android.gms.internal.measurement.J1.i(r5, r2)     // Catch:{ all -> 0x020e }
            r32 = r2
            java.lang.String r2 = "trigger_max_content_delay"
            int r2 = com.google.android.gms.internal.measurement.J1.i(r5, r2)     // Catch:{ all -> 0x020e }
            r33 = r2
            java.lang.String r2 = "content_uri_triggers"
            int r2 = com.google.android.gms.internal.measurement.J1.i(r5, r2)     // Catch:{ all -> 0x020e }
            boolean r34 = r5.moveToFirst()     // Catch:{ all -> 0x020e }
            r35 = 0
            if (r34 == 0) goto L_0x0210
            java.lang.String r37 = r5.getString(r0)     // Catch:{ all -> 0x020e }
            int r0 = r5.getInt(r6)     // Catch:{ all -> 0x020e }
            c1.I r38 = l1.w.intToState(r0)     // Catch:{ all -> 0x020e }
            java.lang.String r39 = r5.getString(r7)     // Catch:{ all -> 0x020e }
            java.lang.String r40 = r5.getString(r8)     // Catch:{ all -> 0x020e }
            byte[] r0 = r5.getBlob(r9)     // Catch:{ all -> 0x020e }
            c1.l r41 = c1.C0443l.fromByteArray(r0)     // Catch:{ all -> 0x020e }
            byte[] r0 = r5.getBlob(r10)     // Catch:{ all -> 0x020e }
            c1.l r42 = c1.C0443l.fromByteArray(r0)     // Catch:{ all -> 0x020e }
            long r43 = r5.getLong(r11)     // Catch:{ all -> 0x020e }
            long r45 = r5.getLong(r12)     // Catch:{ all -> 0x020e }
            long r47 = r5.getLong(r13)     // Catch:{ all -> 0x020e }
            int r50 = r5.getInt(r14)     // Catch:{ all -> 0x020e }
            int r0 = r5.getInt(r15)     // Catch:{ all -> 0x020e }
            c1.a r51 = l1.w.intToBackoffPolicy(r0)     // Catch:{ all -> 0x020e }
            long r52 = r5.getLong(r1)     // Catch:{ all -> 0x020e }
            long r54 = r5.getLong(r4)     // Catch:{ all -> 0x020e }
            long r56 = r5.getLong(r3)     // Catch:{ all -> 0x020e }
            r0 = r17
            long r58 = r5.getLong(r0)     // Catch:{ all -> 0x020e }
            r0 = r18
            int r0 = r5.getInt(r0)     // Catch:{ all -> 0x020e }
            if (r0 == 0) goto L_0x0161
            r0 = r19
            r60 = 1
            goto L_0x0165
        L_0x0161:
            r0 = r19
            r60 = 0
        L_0x0165:
            int r0 = r5.getInt(r0)     // Catch:{ all -> 0x020e }
            c1.E r61 = l1.w.intToOutOfQuotaPolicy(r0)     // Catch:{ all -> 0x020e }
            r0 = r20
            int r62 = r5.getInt(r0)     // Catch:{ all -> 0x020e }
            r0 = r21
            int r63 = r5.getInt(r0)     // Catch:{ all -> 0x020e }
            r0 = r22
            long r64 = r5.getLong(r0)     // Catch:{ all -> 0x020e }
            r0 = r23
            int r66 = r5.getInt(r0)     // Catch:{ all -> 0x020e }
            r0 = r24
            int r67 = r5.getInt(r0)     // Catch:{ all -> 0x020e }
            r0 = r25
            boolean r1 = r5.isNull(r0)     // Catch:{ all -> 0x020e }
            if (r1 == 0) goto L_0x0198
        L_0x0193:
            r0 = r26
            r68 = r35
            goto L_0x019d
        L_0x0198:
            java.lang.String r35 = r5.getString(r0)     // Catch:{ all -> 0x020e }
            goto L_0x0193
        L_0x019d:
            int r0 = r5.getInt(r0)     // Catch:{ all -> 0x020e }
            c1.x r71 = l1.w.intToNetworkType(r0)     // Catch:{ all -> 0x020e }
            r0 = r27
            byte[] r0 = r5.getBlob(r0)     // Catch:{ all -> 0x020e }
            m1.f r70 = l1.w.toNetworkRequest$work_runtime_release(r0)     // Catch:{ all -> 0x020e }
            r0 = r28
            int r0 = r5.getInt(r0)     // Catch:{ all -> 0x020e }
            if (r0 == 0) goto L_0x01bc
            r0 = r29
            r72 = 1
            goto L_0x01c0
        L_0x01bc:
            r0 = r29
            r72 = 0
        L_0x01c0:
            int r0 = r5.getInt(r0)     // Catch:{ all -> 0x020e }
            if (r0 == 0) goto L_0x01cb
            r0 = r30
            r73 = 1
            goto L_0x01cf
        L_0x01cb:
            r0 = r30
            r73 = 0
        L_0x01cf:
            int r0 = r5.getInt(r0)     // Catch:{ all -> 0x020e }
            if (r0 == 0) goto L_0x01da
            r0 = r31
            r74 = 1
            goto L_0x01de
        L_0x01da:
            r0 = r31
            r74 = 0
        L_0x01de:
            int r0 = r5.getInt(r0)     // Catch:{ all -> 0x020e }
            if (r0 == 0) goto L_0x01e9
            r0 = r32
            r75 = 1
            goto L_0x01ed
        L_0x01e9:
            r0 = r32
            r75 = 0
        L_0x01ed:
            long r76 = r5.getLong(r0)     // Catch:{ all -> 0x020e }
            r0 = r33
            long r78 = r5.getLong(r0)     // Catch:{ all -> 0x020e }
            byte[] r0 = r5.getBlob(r2)     // Catch:{ all -> 0x020e }
            java.util.Set r80 = l1.w.byteArrayToSetOfTriggers(r0)     // Catch:{ all -> 0x020e }
            c1.e r49 = new c1.e     // Catch:{ all -> 0x020e }
            r69 = r49
            r69.<init>(r70, r71, r72, r73, r74, r75, r76, r78, r80)     // Catch:{ all -> 0x020e }
            l1.q r35 = new l1.q     // Catch:{ all -> 0x020e }
            r36 = r35
            r36.<init>((java.lang.String) r37, (c1.I) r38, (java.lang.String) r39, (java.lang.String) r40, (c1.C0443l) r41, (c1.C0443l) r42, (long) r43, (long) r45, (long) r47, (c1.C0436e) r49, (int) r50, (c1.C0432a) r51, (long) r52, (long) r54, (long) r56, (long) r58, (boolean) r60, (c1.E) r61, (int) r62, (int) r63, (long) r64, (int) r66, (int) r67, (java.lang.String) r68)     // Catch:{ all -> 0x020e }
            goto L_0x0210
        L_0x020e:
            r0 = move-exception
            goto L_0x021a
        L_0x0210:
            r5.close()
            r16.b()
            return r35
        L_0x0217:
            r0 = move-exception
            r16 = r2
        L_0x021a:
            r5.close()
            r16.b()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g6.C0994j.getWorkSpec(java.lang.String):l1.q");
    }

    /* JADX WARNING: type inference failed for: r6v0, types: [l1.o, java.lang.Object] */
    public List getWorkSpecIdAndStatesForName(String str) {
        Q a3 = Q.a(1, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        a3.g(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        Cursor z9 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            ArrayList arrayList = new ArrayList(z9.getCount());
            while (z9.moveToNext()) {
                String string = z9.getString(0);
                I intToState = w.intToState(z9.getInt(1));
                k.f(string, "id");
                k.f(intToState, "state");
                ? obj = new Object();
                obj.f20365a = string;
                obj.f20366b = intToState;
                arrayList.add(obj);
            }
            return arrayList;
        } finally {
            z9.close();
            a3.b();
        }
    }

    public C1136g getWorkStatusPojoFlowDataForIds(List list) {
        StringBuilder b9 = e.b("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int size = list.size();
        C1807a.b(size, b9);
        b9.append(")");
        Q a3 = Q.a(size, b9.toString());
        Iterator it = list.iterator();
        int i6 = 1;
        while (it.hasNext()) {
            a3.g(i6, (String) it.next());
            i6++;
        }
        t tVar = new t(this, a3, 2);
        return J1.c((WorkDatabase_Impl) this.f16607a, true, new String[]{"WorkTag", "WorkProgress", "workspec"}, tVar);
    }

    public C1136g getWorkStatusPojoFlowForName(String str) {
        Q a3 = Q.a(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        a3.g(1, str);
        t tVar = new t(this, a3, 6);
        return J1.c((WorkDatabase_Impl) this.f16607a, true, new String[]{"WorkTag", "WorkProgress", "workspec", "workname"}, tVar);
    }

    public C1136g getWorkStatusPojoFlowForTag(String str) {
        Q a3 = Q.a(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)");
        a3.g(1, str);
        t tVar = new t(this, a3, 3);
        return J1.c((WorkDatabase_Impl) this.f16607a, true, new String[]{"WorkTag", "WorkProgress", "workspec", "worktag"}, tVar);
    }

    public p getWorkStatusPojoForId(String str) {
        Cursor z9;
        p pVar;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        Q a3 = Q.a(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id=?");
        a3.g(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            z9 = C0540e2.z(workDatabase_Impl, a3, true);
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
            b(hashMap);
            a(hashMap2);
            if (z9.moveToFirst()) {
                String string3 = z9.getString(0);
                I intToState = w.intToState(z9.getInt(1));
                C0443l fromByteArray = C0443l.fromByteArray(z9.getBlob(2));
                int i6 = z9.getInt(3);
                int i9 = z9.getInt(4);
                long j5 = z9.getLong(14);
                long j9 = z9.getLong(15);
                long j10 = z9.getLong(16);
                C0432a intToBackoffPolicy = w.intToBackoffPolicy(z9.getInt(17));
                long j11 = z9.getLong(18);
                long j12 = z9.getLong(19);
                int i10 = z9.getInt(20);
                long j13 = z9.getLong(21);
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
                pVar = new p(string3, intToState, fromByteArray, j5, j9, j10, new C0436e(networkRequest$work_runtime_release, intToNetworkType, z10, z11, z12, z13, z9.getLong(11), z9.getLong(12), w.byteArrayToSetOfTriggers(z9.getBlob(13))), i6, intToBackoffPolicy, j11, j12, i10, i9, j13, i11, (ArrayList) hashMap.get(z9.getString(0)), (ArrayList) hashMap2.get(z9.getString(0)));
            } else {
                pVar = null;
            }
            workDatabase_Impl.t();
            z9.close();
            a3.b();
            workDatabase_Impl.g();
            return pVar;
        } catch (Throwable th) {
            workDatabase_Impl.g();
            throw th;
        }
    }

    public List getWorkStatusPojoForIds(List list) {
        Cursor z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        StringBuilder b9 = e.b("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int size = list.size();
        C1807a.b(size, b9);
        b9.append(")");
        Q a3 = Q.a(size, b9.toString());
        Iterator it = list.iterator();
        int i6 = 1;
        while (it.hasNext()) {
            a3.g(i6, (String) it.next());
            i6++;
        }
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            z9 = C0540e2.z(workDatabase_Impl, a3, true);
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
            b(hashMap);
            a(hashMap2);
            ArrayList arrayList = new ArrayList(z9.getCount());
            while (z9.moveToNext()) {
                String string3 = z9.getString(0);
                I intToState = w.intToState(z9.getInt(1));
                C0443l fromByteArray = C0443l.fromByteArray(z9.getBlob(2));
                int i9 = z9.getInt(3);
                int i10 = z9.getInt(4);
                long j5 = z9.getLong(14);
                long j9 = z9.getLong(15);
                long j10 = z9.getLong(16);
                C0432a intToBackoffPolicy = w.intToBackoffPolicy(z9.getInt(17));
                long j11 = z9.getLong(18);
                long j12 = z9.getLong(19);
                int i11 = z9.getInt(20);
                long j13 = z9.getLong(21);
                int i12 = z9.getInt(22);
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
                arrayList.add(new p(string3, intToState, fromByteArray, j5, j9, j10, new C0436e(networkRequest$work_runtime_release, intToNetworkType, z10, z11, z12, z13, z9.getLong(11), z9.getLong(12), w.byteArrayToSetOfTriggers(z9.getBlob(13))), i9, intToBackoffPolicy, j11, j12, i11, i10, j13, i12, (ArrayList) hashMap.get(z9.getString(0)), (ArrayList) hashMap2.get(z9.getString(0))));
            }
            workDatabase_Impl.t();
            z9.close();
            a3.b();
            workDatabase_Impl.g();
            return arrayList;
        } catch (Throwable th) {
            workDatabase_Impl.g();
            throw th;
        }
    }

    public List getWorkStatusPojoForName(String str) {
        Cursor z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        Q a3 = Q.a(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        a3.g(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            z9 = C0540e2.z(workDatabase_Impl, a3, true);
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
            b(hashMap);
            a(hashMap2);
            ArrayList arrayList = new ArrayList(z9.getCount());
            while (z9.moveToNext()) {
                String string3 = z9.getString(0);
                I intToState = w.intToState(z9.getInt(1));
                C0443l fromByteArray = C0443l.fromByteArray(z9.getBlob(2));
                int i6 = z9.getInt(3);
                int i9 = z9.getInt(4);
                long j5 = z9.getLong(14);
                long j9 = z9.getLong(15);
                long j10 = z9.getLong(16);
                C0432a intToBackoffPolicy = w.intToBackoffPolicy(z9.getInt(17));
                long j11 = z9.getLong(18);
                long j12 = z9.getLong(19);
                int i10 = z9.getInt(20);
                long j13 = z9.getLong(21);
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
                arrayList.add(new p(string3, intToState, fromByteArray, j5, j9, j10, new C0436e(networkRequest$work_runtime_release, intToNetworkType, z10, z11, z12, z13, z9.getLong(11), z9.getLong(12), w.byteArrayToSetOfTriggers(z9.getBlob(13))), i6, intToBackoffPolicy, j11, j12, i10, i9, j13, i11, (ArrayList) hashMap.get(z9.getString(0)), (ArrayList) hashMap2.get(z9.getString(0))));
            }
            workDatabase_Impl.t();
            z9.close();
            a3.b();
            workDatabase_Impl.g();
            return arrayList;
        } catch (Throwable th) {
            workDatabase_Impl.g();
            throw th;
        }
    }

    public List getWorkStatusPojoForTag(String str) {
        Cursor z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        Q a3 = Q.a(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)");
        a3.g(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            z9 = C0540e2.z(workDatabase_Impl, a3, true);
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
            b(hashMap);
            a(hashMap2);
            ArrayList arrayList = new ArrayList(z9.getCount());
            while (z9.moveToNext()) {
                String string3 = z9.getString(0);
                I intToState = w.intToState(z9.getInt(1));
                C0443l fromByteArray = C0443l.fromByteArray(z9.getBlob(2));
                int i6 = z9.getInt(3);
                int i9 = z9.getInt(4);
                long j5 = z9.getLong(14);
                long j9 = z9.getLong(15);
                long j10 = z9.getLong(16);
                C0432a intToBackoffPolicy = w.intToBackoffPolicy(z9.getInt(17));
                long j11 = z9.getLong(18);
                long j12 = z9.getLong(19);
                int i10 = z9.getInt(20);
                long j13 = z9.getLong(21);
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
                arrayList.add(new p(string3, intToState, fromByteArray, j5, j9, j10, new C0436e(networkRequest$work_runtime_release, intToNetworkType, z10, z11, z12, z13, z9.getLong(11), z9.getLong(12), w.byteArrayToSetOfTriggers(z9.getBlob(13))), i6, intToBackoffPolicy, j11, j12, i10, i9, j13, i11, (ArrayList) hashMap.get(z9.getString(0)), (ArrayList) hashMap2.get(z9.getString(0))));
            }
            workDatabase_Impl.t();
            z9.close();
            a3.b();
            workDatabase_Impl.g();
            return arrayList;
        } catch (Throwable th) {
            workDatabase_Impl.g();
            throw th;
        }
    }

    public C getWorkStatusPojoLiveDataForIds(List list) {
        StringBuilder b9 = e.b("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int size = list.size();
        C1807a.b(size, b9);
        b9.append(")");
        Q a3 = Q.a(size, b9.toString());
        Iterator it = list.iterator();
        int i6 = 1;
        while (it.hasNext()) {
            a3.g(i6, (String) it.next());
            i6++;
        }
        return ((WorkDatabase_Impl) this.f16607a).j().c(new String[]{"WorkTag", "WorkProgress", "workspec"}, true, new t(this, a3, 1));
    }

    public C getWorkStatusPojoLiveDataForName(String str) {
        Q a3 = Q.a(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        a3.g(1, str);
        return ((WorkDatabase_Impl) this.f16607a).j().c(new String[]{"WorkTag", "WorkProgress", "workspec", "workname"}, true, new t(this, a3, 5));
    }

    public C getWorkStatusPojoLiveDataForTag(String str) {
        Q a3 = Q.a(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)");
        a3.g(1, str);
        return ((WorkDatabase_Impl) this.f16607a).j().c(new String[]{"WorkTag", "WorkProgress", "workspec", "worktag"}, true, new t(this, a3, 4));
    }

    public C1136g hasUnfinishedWorkFlow() {
        t tVar = new t(this, Q.a(0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1"), 7);
        return J1.c((WorkDatabase_Impl) this.f16607a, false, new String[]{"workspec"}, tVar);
    }

    public void incrementGeneration(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        i iVar = (i) this.f16622q;
        h a3 = iVar.a();
        a3.g(1, str);
        try {
            workDatabase_Impl.c();
            a3.M();
            workDatabase_Impl.t();
            workDatabase_Impl.g();
            iVar.f(a3);
        } catch (Throwable th) {
            iVar.f(a3);
            throw th;
        }
    }

    public void incrementPeriodCount(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        i iVar = (i) this.f16613g;
        h a3 = iVar.a();
        a3.g(1, str);
        try {
            workDatabase_Impl.c();
            a3.M();
            workDatabase_Impl.t();
            workDatabase_Impl.g();
            iVar.f(a3);
        } catch (Throwable th) {
            iVar.f(a3);
            throw th;
        }
    }

    public int incrementWorkSpecRunAttemptCount(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        i iVar = (i) this.j;
        h a3 = iVar.a();
        a3.g(1, str);
        try {
            workDatabase_Impl.c();
            int M8 = a3.M();
            workDatabase_Impl.t();
            workDatabase_Impl.g();
            iVar.f(a3);
            return M8;
        } catch (Throwable th) {
            iVar.f(a3);
            throw th;
        }
    }

    public void insertWorkSpec(q qVar) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            ((C1390c) this.f16608b).h(qVar);
            workDatabase_Impl.t();
        } finally {
            workDatabase_Impl.g();
        }
    }

    public int markWorkSpecScheduled(String str, long j5) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        i iVar = (i) this.f16619n;
        h a3 = iVar.a();
        a3.l(1, j5);
        a3.g(2, str);
        try {
            workDatabase_Impl.c();
            int M8 = a3.M();
            workDatabase_Impl.t();
            workDatabase_Impl.g();
            iVar.f(a3);
            return M8;
        } catch (Throwable th) {
            iVar.f(a3);
            throw th;
        }
    }

    public void pruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast() {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        i iVar = (i) this.f16621p;
        h a3 = iVar.a();
        try {
            workDatabase_Impl.c();
            a3.M();
            workDatabase_Impl.t();
            workDatabase_Impl.g();
            iVar.f(a3);
        } catch (Throwable th) {
            iVar.f(a3);
            throw th;
        }
    }

    public int resetScheduledState() {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        i iVar = (i) this.f16620o;
        h a3 = iVar.a();
        try {
            workDatabase_Impl.c();
            int M8 = a3.M();
            workDatabase_Impl.t();
            workDatabase_Impl.g();
            iVar.f(a3);
            return M8;
        } catch (Throwable th) {
            iVar.f(a3);
            throw th;
        }
    }

    public void resetWorkSpecNextScheduleTimeOverride(String str, int i6) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        i iVar = (i) this.f16618m;
        h a3 = iVar.a();
        a3.g(1, str);
        a3.l(2, (long) i6);
        try {
            workDatabase_Impl.c();
            a3.M();
            workDatabase_Impl.t();
            workDatabase_Impl.g();
            iVar.f(a3);
        } catch (Throwable th) {
            iVar.f(a3);
            throw th;
        }
    }

    public int resetWorkSpecRunAttemptCount(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        i iVar = (i) this.f16616k;
        h a3 = iVar.a();
        a3.g(1, str);
        try {
            workDatabase_Impl.c();
            int M8 = a3.M();
            workDatabase_Impl.t();
            workDatabase_Impl.g();
            iVar.f(a3);
            return M8;
        } catch (Throwable th) {
            iVar.f(a3);
            throw th;
        }
    }

    public int setCancelledState(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        i iVar = (i) this.f16612f;
        h a3 = iVar.a();
        a3.g(1, str);
        try {
            workDatabase_Impl.c();
            int M8 = a3.M();
            workDatabase_Impl.t();
            workDatabase_Impl.g();
            iVar.f(a3);
            return M8;
        } catch (Throwable th) {
            iVar.f(a3);
            throw th;
        }
    }

    public void setLastEnqueueTime(String str, long j5) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        i iVar = (i) this.f16615i;
        h a3 = iVar.a();
        a3.l(1, j5);
        a3.g(2, str);
        try {
            workDatabase_Impl.c();
            a3.M();
            workDatabase_Impl.t();
            workDatabase_Impl.g();
            iVar.f(a3);
        } catch (Throwable th) {
            iVar.f(a3);
            throw th;
        }
    }

    public void setNextScheduleTimeOverride(String str, long j5) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        i iVar = (i) this.f16617l;
        h a3 = iVar.a();
        a3.l(1, j5);
        a3.g(2, str);
        try {
            workDatabase_Impl.c();
            a3.M();
            workDatabase_Impl.t();
            workDatabase_Impl.g();
            iVar.f(a3);
        } catch (Throwable th) {
            iVar.f(a3);
            throw th;
        }
    }

    public void setOutput(String str, C0443l lVar) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        i iVar = (i) this.f16614h;
        h a3 = iVar.a();
        a3.B(C0443l.toByteArrayInternalV1(lVar), 1);
        a3.g(2, str);
        try {
            workDatabase_Impl.c();
            a3.M();
            workDatabase_Impl.t();
            workDatabase_Impl.g();
            iVar.f(a3);
        } catch (Throwable th) {
            iVar.f(a3);
            throw th;
        }
    }

    public int setState(I i6, String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        i iVar = (i) this.f16611e;
        h a3 = iVar.a();
        a3.l(1, (long) w.stateToInt(i6));
        a3.g(2, str);
        try {
            workDatabase_Impl.c();
            int M8 = a3.M();
            workDatabase_Impl.t();
            workDatabase_Impl.g();
            iVar.f(a3);
            return M8;
        } catch (Throwable th) {
            iVar.f(a3);
            throw th;
        }
    }

    public void setStopReason(String str, int i6) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        i iVar = (i) this.f16623r;
        h a3 = iVar.a();
        a3.l(1, (long) i6);
        a3.g(2, str);
        try {
            workDatabase_Impl.c();
            a3.M();
            workDatabase_Impl.t();
            workDatabase_Impl.g();
            iVar.f(a3);
        } catch (Throwable th) {
            iVar.f(a3);
            throw th;
        }
    }

    public void updateWorkSpec(q qVar) {
        i iVar;
        h a3;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f16607a;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            iVar = (i) this.f16609c;
            a3 = iVar.a();
            iVar.g(a3, qVar);
            a3.M();
            iVar.f(a3);
            workDatabase_Impl.t();
            workDatabase_Impl.g();
        } catch (Throwable th) {
            workDatabase_Impl.g();
            throw th;
        }
    }

    public C0994j(ConstraintLayout constraintLayout, AppCompatButton appCompatButton, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, AppCompatEditText appCompatEditText, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout5, AppCompatSpinner appCompatSpinner, AppCompatTextView appCompatTextView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8) {
        this.f16607a = appCompatButton;
        this.f16608b = constraintLayout2;
        this.f16609c = constraintLayout3;
        this.f16610d = constraintLayout4;
        this.f16612f = appCompatEditText;
        this.f16613g = imageView;
        this.f16614h = imageView2;
        this.f16611e = constraintLayout5;
        this.f16615i = appCompatSpinner;
        this.j = appCompatTextView;
        this.f16616k = textView;
        this.f16617l = textView2;
        this.f16618m = textView3;
        this.f16619n = textView4;
        this.f16620o = textView5;
        this.f16621p = textView6;
        this.f16622q = textView7;
        this.f16623r = textView8;
    }
}
