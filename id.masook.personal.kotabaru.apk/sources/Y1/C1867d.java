package y1;

import F0.d;
import H0.C0003a;
import H0.C0005c;
import H0.C0006d;
import H0.C0008f;
import H0.Z;
import H0.e0;
import H0.o0;
import H2.h;
import I2.C0081m;
import I2.S;
import O0.p;
import O0.q;
import O0.r;
import O0.s;
import Q1.C0152d;
import R0.b;
import R8.C0168d;
import R8.C0171g;
import R8.C0172h;
import R8.P;
import S0.e;
import S0.f;
import S0.g;
import T0.c;
import V1.a;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.profileinstaller.ProfileInstallReceiver;
import androidx.recyclerview.widget.RecyclerView;
import b3.B0;
import b3.C0357h0;
import b3.C0389s0;
import b3.E0;
import b3.R0;
import b3.Y;
import b3.v1;
import c5.C0459a;
import com.google.android.gms.location.LocationResult;
import d1.o;
import e2.C0863a;
import f3.C0926c;
import f3.C0928e;
import f3.C0929f;
import f3.C0930g;
import f8.C0952h;
import g6.C1000p;
import h4.k;
import h4.m;
import h8.z;
import id.masook.masookpersonal.ui.cuti.riwayat.approval.RiwayatApprovalActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import p.L0;

/* renamed from: y1.d  reason: case insensitive filesystem */
public final class C1867d implements L0, d, C0863a, b, C0171g, g, a, h, C0930g, C0929f, C0928e, C0926c, f4.a, z {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f24374a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f24375b;

    public /* synthetic */ C1867d(Object obj, int i6) {
        this.f24374a = i6;
        this.f24375b = obj;
    }

    public static B2.a C(c cVar) {
        c cVar2 = cVar;
        HashMap hashMap = new HashMap(2);
        hashMap.put("work_spec_id", new p("work_spec_id", "TEXT", true, 1, (String) null, 1));
        hashMap.put("prerequisite_id", new p("prerequisite_id", "TEXT", true, 2, (String) null, 1));
        HashSet hashSet = new HashSet(2);
        hashSet.add(new q("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"id"})));
        hashSet.add(new q("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"prerequisite_id"}), Arrays.asList(new String[]{"id"})));
        HashSet hashSet2 = new HashSet(2);
        hashSet2.add(new r("index_Dependency_work_spec_id", false, Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"ASC"})));
        hashSet2.add(new r("index_Dependency_prerequisite_id", false, Arrays.asList(new String[]{"prerequisite_id"}), Arrays.asList(new String[]{"ASC"})));
        s sVar = new s("Dependency", hashMap, hashSet, hashSet2);
        s a3 = s.a(cVar2, "Dependency");
        if (!sVar.equals(a3)) {
            return new B2.a(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + sVar + "\n Found:\n" + a3, 2);
        }
        HashMap hashMap2 = new HashMap(32);
        hashMap2.put("id", new p("id", "TEXT", true, 1, (String) null, 1));
        hashMap2.put("state", new p("state", "INTEGER", true, 0, (String) null, 1));
        hashMap2.put("worker_class_name", new p("worker_class_name", "TEXT", true, 0, (String) null, 1));
        hashMap2.put("input_merger_class_name", new p("input_merger_class_name", "TEXT", true, 0, (String) null, 1));
        hashMap2.put("input", new p("input", "BLOB", true, 0, (String) null, 1));
        hashMap2.put("output", new p("output", "BLOB", true, 0, (String) null, 1));
        hashMap2.put("initial_delay", new p("initial_delay", "INTEGER", true, 0, (String) null, 1));
        hashMap2.put("interval_duration", new p("interval_duration", "INTEGER", true, 0, (String) null, 1));
        hashMap2.put("flex_duration", new p("flex_duration", "INTEGER", true, 0, (String) null, 1));
        hashMap2.put("run_attempt_count", new p("run_attempt_count", "INTEGER", true, 0, (String) null, 1));
        hashMap2.put("backoff_policy", new p("backoff_policy", "INTEGER", true, 0, (String) null, 1));
        hashMap2.put("backoff_delay_duration", new p("backoff_delay_duration", "INTEGER", true, 0, (String) null, 1));
        hashMap2.put("last_enqueue_time", new p("last_enqueue_time", "INTEGER", true, 0, "-1", 1));
        hashMap2.put("minimum_retention_duration", new p("minimum_retention_duration", "INTEGER", true, 0, (String) null, 1));
        hashMap2.put("schedule_requested_at", new p("schedule_requested_at", "INTEGER", true, 0, (String) null, 1));
        hashMap2.put("run_in_foreground", new p("run_in_foreground", "INTEGER", true, 0, (String) null, 1));
        hashMap2.put("out_of_quota_policy", new p("out_of_quota_policy", "INTEGER", true, 0, (String) null, 1));
        hashMap2.put("period_count", new p("period_count", "INTEGER", true, 0, "0", 1));
        hashMap2.put("generation", new p("generation", "INTEGER", true, 0, "0", 1));
        hashMap2.put("next_schedule_time_override", new p("next_schedule_time_override", "INTEGER", true, 0, "9223372036854775807", 1));
        hashMap2.put("next_schedule_time_override_generation", new p("next_schedule_time_override_generation", "INTEGER", true, 0, "0", 1));
        hashMap2.put("stop_reason", new p("stop_reason", "INTEGER", true, 0, "-256", 1));
        hashMap2.put("trace_tag", new p("trace_tag", "TEXT", false, 0, (String) null, 1));
        hashMap2.put("required_network_type", new p("required_network_type", "INTEGER", true, 0, (String) null, 1));
        hashMap2.put("required_network_request", new p("required_network_request", "BLOB", true, 0, "x''", 1));
        hashMap2.put("requires_charging", new p("requires_charging", "INTEGER", true, 0, (String) null, 1));
        hashMap2.put("requires_device_idle", new p("requires_device_idle", "INTEGER", true, 0, (String) null, 1));
        hashMap2.put("requires_battery_not_low", new p("requires_battery_not_low", "INTEGER", true, 0, (String) null, 1));
        hashMap2.put("requires_storage_not_low", new p("requires_storage_not_low", "INTEGER", true, 0, (String) null, 1));
        hashMap2.put("trigger_content_update_delay", new p("trigger_content_update_delay", "INTEGER", true, 0, (String) null, 1));
        hashMap2.put("trigger_max_content_delay", new p("trigger_max_content_delay", "INTEGER", true, 0, (String) null, 1));
        hashMap2.put("content_uri_triggers", new p("content_uri_triggers", "BLOB", true, 0, (String) null, 1));
        HashSet hashSet3 = new HashSet(0);
        HashSet hashSet4 = new HashSet(2);
        hashSet4.add(new r("index_WorkSpec_schedule_requested_at", false, Arrays.asList(new String[]{"schedule_requested_at"}), Arrays.asList(new String[]{"ASC"})));
        hashSet4.add(new r("index_WorkSpec_last_enqueue_time", false, Arrays.asList(new String[]{"last_enqueue_time"}), Arrays.asList(new String[]{"ASC"})));
        s sVar2 = new s("WorkSpec", hashMap2, hashSet3, hashSet4);
        s a7 = s.a(cVar2, "WorkSpec");
        if (!sVar2.equals(a7)) {
            return new B2.a(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + sVar2 + "\n Found:\n" + a7, 2);
        }
        HashMap hashMap3 = new HashMap(2);
        hashMap3.put("tag", new p("tag", "TEXT", true, 1, (String) null, 1));
        hashMap3.put("work_spec_id", new p("work_spec_id", "TEXT", true, 2, (String) null, 1));
        HashSet hashSet5 = new HashSet(1);
        hashSet5.add(new q("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"id"})));
        HashSet hashSet6 = new HashSet(1);
        hashSet6.add(new r("index_WorkTag_work_spec_id", false, Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"ASC"})));
        s sVar3 = new s("WorkTag", hashMap3, hashSet5, hashSet6);
        s a9 = s.a(cVar2, "WorkTag");
        if (!sVar3.equals(a9)) {
            return new B2.a(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + sVar3 + "\n Found:\n" + a9, 2);
        }
        HashMap hashMap4 = new HashMap(3);
        hashMap4.put("work_spec_id", new p("work_spec_id", "TEXT", true, 1, (String) null, 1));
        hashMap4.put("generation", new p("generation", "INTEGER", true, 2, "0", 1));
        hashMap4.put("system_id", new p("system_id", "INTEGER", true, 0, (String) null, 1));
        HashSet hashSet7 = new HashSet(1);
        hashSet7.add(new q("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"id"})));
        s sVar4 = new s("SystemIdInfo", hashMap4, hashSet7, new HashSet(0));
        s a10 = s.a(cVar2, "SystemIdInfo");
        if (!sVar4.equals(a10)) {
            return new B2.a(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + sVar4 + "\n Found:\n" + a10, 2);
        }
        HashMap hashMap5 = new HashMap(2);
        hashMap5.put("name", new p("name", "TEXT", true, 1, (String) null, 1));
        hashMap5.put("work_spec_id", new p("work_spec_id", "TEXT", true, 2, (String) null, 1));
        HashSet hashSet8 = new HashSet(1);
        hashSet8.add(new q("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"id"})));
        HashSet hashSet9 = new HashSet(1);
        hashSet9.add(new r("index_WorkName_work_spec_id", false, Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"ASC"})));
        s sVar5 = new s("WorkName", hashMap5, hashSet8, hashSet9);
        s a11 = s.a(cVar2, "WorkName");
        if (!sVar5.equals(a11)) {
            return new B2.a(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + sVar5 + "\n Found:\n" + a11, 2);
        }
        HashMap hashMap6 = new HashMap(2);
        hashMap6.put("work_spec_id", new p("work_spec_id", "TEXT", true, 1, (String) null, 1));
        hashMap6.put("progress", new p("progress", "BLOB", true, 0, (String) null, 1));
        HashSet hashSet10 = new HashSet(1);
        hashSet10.add(new q("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"id"})));
        s sVar6 = new s("WorkProgress", hashMap6, hashSet10, new HashSet(0));
        s a12 = s.a(cVar2, "WorkProgress");
        if (!sVar6.equals(a12)) {
            return new B2.a(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + sVar6 + "\n Found:\n" + a12, 2);
        }
        HashMap hashMap7 = new HashMap(2);
        hashMap7.put("key", new p("key", "TEXT", true, 1, (String) null, 1));
        hashMap7.put("long_value", new p("long_value", "INTEGER", false, 0, (String) null, 1));
        s sVar7 = new s("Preference", hashMap7, new HashSet(0), new HashSet(0));
        s a13 = s.a(cVar2, "Preference");
        if (sVar7.equals(a13)) {
            return new B2.a(true, (String) null, 2);
        }
        return new B2.a(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + sVar7 + "\n Found:\n" + a13, 2);
    }

    public static C1867d J(String str) {
        B0 b02;
        if (TextUtils.isEmpty(str) || str.length() > 1) {
            b02 = B0.UNINITIALIZED;
        } else {
            b02 = E0.e(str.charAt(0));
        }
        return new C1867d(b02, 21);
    }

    public static void r(c cVar) {
        cVar.K("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.K("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
        cVar.K("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
        cVar.K("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x'', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
        cVar.K("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
        cVar.K("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
        cVar.K("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.K("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
        cVar.K("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.K("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.K("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
        cVar.K("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.K("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        cVar.K("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        cVar.K("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
    }

    public static String u(String str, C1866c cVar, boolean z9) {
        String str2 = cVar.f24373a;
        if (z9) {
            str2 = ".temp".concat(str2);
        }
        String replaceAll = str.replaceAll("\\W+", "");
        int length = 242 - str2.length();
        if (replaceAll.length() > length) {
            try {
                byte[] digest = MessageDigest.getInstance("MD5").digest(replaceAll.getBytes());
                StringBuilder sb = new StringBuilder();
                for (int i6 = 0; i6 < digest.length; i6++) {
                    sb.append(String.format("%02x", new Object[]{Byte.valueOf(digest[i6])}));
                }
                replaceAll = sb.toString();
            } catch (NoSuchAlgorithmException unused) {
                replaceAll = replaceAll.substring(0, length);
            }
        }
        return A1.c.k("lottie_cache_", replaceAll, str2);
    }

    public void A(int i6, int i9) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        RecyclerView recyclerView = (RecyclerView) this.f24375b;
        int v9 = recyclerView.f7761f.v();
        int i17 = -1;
        if (i6 < i9) {
            i12 = i6;
            i11 = i9;
            i10 = -1;
        } else {
            i11 = i6;
            i12 = i9;
            i10 = 1;
        }
        for (int i18 = 0; i18 < v9; i18++) {
            o0 L9 = RecyclerView.L(recyclerView.f7761f.t(i18));
            if (L9 != null && (i16 = L9.f1739c) >= i12 && i16 <= i11) {
                if (RecyclerView.f7711P0) {
                    L9.toString();
                }
                if (L9.f1739c == i6) {
                    L9.m(i9 - i6, false);
                } else {
                    L9.m(i10, false);
                }
                recyclerView.v0.f1693f = true;
            }
        }
        e0 e0Var = recyclerView.f7758c;
        e0Var.getClass();
        if (i6 < i9) {
            i14 = i6;
            i13 = i9;
        } else {
            i13 = i6;
            i14 = i9;
            i17 = 1;
        }
        ArrayList arrayList = e0Var.f1644c;
        int size = arrayList.size();
        for (int i19 = 0; i19 < size; i19++) {
            o0 o0Var = (o0) arrayList.get(i19);
            if (o0Var != null && (i15 = o0Var.f1739c) >= i14 && i15 <= i13) {
                if (i15 == i6) {
                    o0Var.m(i9 - i6, false);
                } else {
                    o0Var.m(i17, false);
                }
                if (RecyclerView.f7711P0) {
                    o0Var.toString();
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.f7787y0 = true;
    }

    public void B(C1000p pVar, Thread thread, Throwable th) {
        m mVar = (m) this.f24375b;
        synchronized (mVar) {
            Objects.toString(th);
            thread.getName();
            Log.isLoggable("FirebaseCrashlytics", 3);
            try {
                h4.z.a(mVar.f16968e.f17438a.b(new k(mVar, System.currentTimeMillis(), th, thread, pVar)));
            } catch (Exception | TimeoutException unused) {
            }
        }
    }

    public File D() {
        o oVar = (o) this.f24375b;
        oVar.getClass();
        File file = new File(oVar.f15627a.getCacheDir(), "lottie_network_cache");
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0036, code lost:
        if (r0.f13580f == null) goto L_0x003e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r0.f13580f.registerOnMeasurementEventListener(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void E(Y3.b r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.f24375b
            com.google.android.gms.internal.measurement.l0 r0 = (com.google.android.gms.internal.measurement.C0573l0) r0
            r0.getClass()
            java.util.ArrayList r1 = r0.f13577c
            monitor-enter(r1)
            r2 = 0
        L_0x000b:
            int r3 = r1.size()     // Catch:{ all -> 0x0021 }
            if (r2 >= r3) goto L_0x0026
            java.lang.Object r3 = r1.get(r2)     // Catch:{ all -> 0x0021 }
            android.util.Pair r3 = (android.util.Pair) r3     // Catch:{ all -> 0x0021 }
            java.lang.Object r3 = r3.first     // Catch:{ all -> 0x0021 }
            boolean r3 = r5.equals(r3)     // Catch:{ all -> 0x0021 }
            if (r3 == 0) goto L_0x0023
            monitor-exit(r1)     // Catch:{ all -> 0x0021 }
            goto L_0x0046
        L_0x0021:
            r5 = move-exception
            goto L_0x0047
        L_0x0023:
            int r2 = r2 + 1
            goto L_0x000b
        L_0x0026:
            com.google.android.gms.internal.measurement.i0 r2 = new com.google.android.gms.internal.measurement.i0     // Catch:{ all -> 0x0021 }
            r2.<init>(r5)     // Catch:{ all -> 0x0021 }
            android.util.Pair r3 = new android.util.Pair     // Catch:{ all -> 0x0021 }
            r3.<init>(r5, r2)     // Catch:{ all -> 0x0021 }
            r1.add(r3)     // Catch:{ all -> 0x0021 }
            monitor-exit(r1)     // Catch:{ all -> 0x0021 }
            com.google.android.gms.internal.measurement.J r5 = r0.f13580f
            if (r5 == 0) goto L_0x003e
            com.google.android.gms.internal.measurement.J r5 = r0.f13580f     // Catch:{ BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException -> 0x003e }
            r5.registerOnMeasurementEventListener(r2)     // Catch:{ BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException -> 0x003e }
            goto L_0x0046
        L_0x003e:
            com.google.android.gms.internal.measurement.Y r5 = new com.google.android.gms.internal.measurement.Y
            r5.<init>((com.google.android.gms.internal.measurement.C0573l0) r0, (com.google.android.gms.internal.measurement.C0558i0) r2)
            r0.a(r5)
        L_0x0046:
            return
        L_0x0047:
            monitor-exit(r1)     // Catch:{ all -> 0x0021 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: y1.C1867d.E(Y3.b):void");
    }

    /* JADX WARNING: CFG modification limit reached, blocks count: 112 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void F(F1.c r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            r0 = 0
            r2.f1106b = r0     // Catch:{ all -> 0x0011 }
            r2.f1107c = r0     // Catch:{ all -> 0x0011 }
            java.lang.Object r0 = r1.f24375b     // Catch:{ all -> 0x0011 }
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0     // Catch:{ all -> 0x0011 }
            r0.offer(r2)     // Catch:{ all -> 0x0011 }
            monitor-exit(r1)
            return
        L_0x000f:
            monitor-exit(r1)     // Catch:{ all -> 0x0011 }
            throw r2
        L_0x0011:
            r2 = move-exception
            goto L_0x000f
        */
        throw new UnsupportedOperationException("Method not decompiled: y1.C1867d.F(F1.c):void");
    }

    public File G(String str, InputStream inputStream, C1866c cVar) {
        FileOutputStream fileOutputStream;
        File file = new File(D(), u(str, cVar, true));
        try {
            fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    inputStream.close();
                    return file;
                }
            }
        } catch (Throwable th) {
            inputStream.close();
            throw th;
        }
    }

    public void H() {
        v1 v1Var = (v1) this.f24375b;
        v1Var.m();
        C0389s0 s0Var = (C0389s0) v1Var.f2148b;
        C0357h0 h0Var = s0Var.f8736e;
        C0389s0.j(h0Var);
        M2.a aVar = s0Var.f8741k;
        aVar.getClass();
        if (h0Var.w(System.currentTimeMillis())) {
            C0357h0 h0Var2 = s0Var.f8736e;
            C0389s0.j(h0Var2);
            h0Var2.f8592m.b(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                Y y8 = s0Var.f8737f;
                C0389s0.l(y8);
                y8.f8428o.a("Detected application was in foreground");
                aVar.getClass();
                K(System.currentTimeMillis());
            }
        }
    }

    public void I(long j) {
        v1 v1Var = (v1) this.f24375b;
        v1Var.m();
        v1Var.q();
        C0389s0 s0Var = (C0389s0) v1Var.f2148b;
        C0357h0 h0Var = s0Var.f8736e;
        C0389s0.j(h0Var);
        boolean w7 = h0Var.w(j);
        C0357h0 h0Var2 = s0Var.f8736e;
        if (w7) {
            C0389s0.j(h0Var2);
            h0Var2.f8592m.b(true);
            s0Var.q().r();
        }
        C0389s0.j(h0Var2);
        h0Var2.f8596q.b(j);
        if (h0Var2.f8592m.a()) {
            K(j);
        }
    }

    public void K(long j) {
        v1 v1Var = (v1) this.f24375b;
        v1Var.m();
        C0389s0 s0Var = (C0389s0) v1Var.f2148b;
        if (s0Var.b()) {
            C0357h0 h0Var = s0Var.f8736e;
            C0389s0.j(h0Var);
            h0Var.f8596q.b(j);
            s0Var.f8741k.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.f8428o.b(Long.valueOf(elapsedRealtime), "Session started, time");
            long j5 = j / 1000;
            Long valueOf = Long.valueOf(j5);
            R0 r02 = s0Var.f8743m;
            C0389s0.k(r02);
            r02.x(j, valueOf, "auto", "_sid");
            C0389s0.j(h0Var);
            h0Var.f8597r.b(j5);
            h0Var.f8592m.b(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j5);
            C0389s0.k(r02);
            r02.u(j, bundle, "auto", "_s");
            String r7 = h0Var.f8602w.r();
            if (!TextUtils.isEmpty(r7)) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("_ffr", r7);
                C0389s0.k(r02);
                r02.u(j, bundle2, "auto", "_ssr");
            }
        }
    }

    public R0.a a(String str) {
        kotlin.jvm.internal.k.f(str, "fileName");
        return new L0.a(((e) this.f24375b).i0());
    }

    public void b() {
        Parcel g5;
        switch (this.f24374a) {
            case 17:
                try {
                    S s3 = (S) ((C0081m) this.f24375b);
                    g5 = s3.g();
                    s3.f5270h.transact(2, g5, (Parcel) null, 1);
                    g5.recycle();
                    return;
                } catch (RemoteException unused) {
                    return;
                } catch (Throwable th) {
                    g5.recycle();
                    throw th;
                }
            default:
                ((CountDownLatch) this.f24375b).countDown();
                return;
        }
    }

    public /* synthetic */ void c(Y2.b bVar) {
        bVar.a((LocationResult) this.f24375b);
    }

    public Object create() {
        E4.b bVar = (E4.b) this.f24375b;
        return new J1.k((F2.h) bVar.f1010c, (C.c) bVar.f1011d);
    }

    public void d(int i6, Serializable serializable) {
        if (i6 == 6 || i6 == 7 || i6 == 8) {
            Throwable th = (Throwable) serializable;
        }
        ((ProfileInstallReceiver) this.f24375b).setResultCode(i6);
    }

    public String e() {
        return (String) this.f24375b;
    }

    public boolean f(Throwable th) {
        return ((h8.b) this.f24375b).f((Throwable) null);
    }

    public boolean g(int i6, int i9) {
        C0006d dVar = (C0006d) this.f24375b;
        Object obj = ((List) dVar.f1634c).get(i6);
        Object obj2 = ((List) dVar.f1635d).get(i9);
        if (obj != null && obj2 != null) {
            return ((C0005c) ((C0008f) dVar.f1636e).f1652b.f18996c).a(obj, obj2);
        }
        if (obj == null && obj2 == null) {
            return true;
        }
        throw new AssertionError();
    }

    public void h(Bundle bundle) {
        ((X3.b) ((X3.a) this.f24375b)).a("clx", "_ae", bundle);
    }

    public void i(Object obj) {
        ((CountDownLatch) this.f24375b).countDown();
    }

    public Object j(L7.d dVar, Object obj) {
        return ((h8.b) this.f24375b).j(dVar, obj);
    }

    public Object k(Object obj) {
        throw null;
    }

    public void l(C0168d dVar, P p5) {
        switch (this.f24374a) {
            case 11:
                ((C0172h) this.f24375b).complete(p5);
                return;
            default:
                kotlin.jvm.internal.k.f(dVar, "call");
                ((C0952h) this.f24375b).h(p5);
                return;
        }
    }

    public J1.z n(J1.z zVar, H1.h hVar) {
        if (zVar == null) {
            return null;
        }
        return new C0152d((Resources) this.f24375b, zVar);
    }

    public void o(Exception exc) {
        ((CountDownLatch) this.f24375b).countDown();
    }

    public boolean onQueryTextChange(String str) {
        RiwayatApprovalActivity riwayatApprovalActivity = (RiwayatApprovalActivity) this.f24375b;
        A6.d dVar = riwayatApprovalActivity.f17755D;
        if (dVar != null) {
            dVar.m(str, riwayatApprovalActivity.f17756E);
            return true;
        }
        kotlin.jvm.internal.k.m("approvalAdapter");
        throw null;
    }

    public boolean onQueryTextSubmit(String str) {
        RiwayatApprovalActivity riwayatApprovalActivity = (RiwayatApprovalActivity) this.f24375b;
        A6.d dVar = riwayatApprovalActivity.f17755D;
        if (dVar != null) {
            dVar.m(str, riwayatApprovalActivity.f17756E);
            return true;
        }
        kotlin.jvm.internal.k.m("approvalAdapter");
        throw null;
    }

    public boolean q(int i6, int i9) {
        C0006d dVar = (C0006d) this.f24375b;
        Object obj = ((List) dVar.f1634c).get(i6);
        Object obj2 = ((List) dVar.f1635d).get(i9);
        if (obj != null && obj2 != null) {
            return ((C0005c) ((C0008f) dVar.f1636e).f1652b.f18996c).b(obj, obj2);
        }
        if (obj == null && obj2 == null) {
            return true;
        }
        return false;
    }

    public void s(C0003a aVar) {
        int i6 = aVar.f1615a;
        RecyclerView recyclerView = (RecyclerView) this.f24375b;
        if (i6 == 1) {
            recyclerView.f7768n.X(aVar.f1616b, aVar.f1618d);
        } else if (i6 == 2) {
            recyclerView.f7768n.a0(aVar.f1616b, aVar.f1618d);
        } else if (i6 == 4) {
            recyclerView.f7768n.b0(aVar.f1616b, aVar.f1618d);
        } else if (i6 == 8) {
            recyclerView.f7768n.Z(aVar.f1616b, aVar.f1618d);
        }
    }

    public void t(C0168d dVar, Throwable th) {
        switch (this.f24374a) {
            case 11:
                ((C0172h) this.f24375b).completeExceptionally(th);
                return;
            default:
                kotlin.jvm.internal.k.f(dVar, "call");
                ((C0952h) this.f24375b).h(com.bumptech.glide.c.f(th));
                return;
        }
    }

    public o0 v(int i6) {
        RecyclerView recyclerView = (RecyclerView) this.f24375b;
        int v9 = recyclerView.f7761f.v();
        int i9 = 0;
        o0 o0Var = null;
        while (true) {
            if (i9 >= v9) {
                break;
            }
            o0 L9 = RecyclerView.L(recyclerView.f7761f.t(i9));
            if (L9 != null && !L9.i() && L9.f1739c == i6) {
                if (!((ArrayList) recyclerView.f7761f.f463b).contains(L9.f1737a)) {
                    o0Var = L9;
                    break;
                }
                o0Var = L9;
            }
            i9++;
        }
        if (o0Var == null) {
            return null;
        }
        if (!((ArrayList) recyclerView.f7761f.f463b).contains(o0Var.f1737a)) {
            return o0Var;
        }
        boolean z9 = RecyclerView.f7710O0;
        return null;
    }

    public File w(String str) {
        File file = new File(D(), u(str, C1866c.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(D(), u(str, C1866c.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        File file3 = new File(D(), u(str, C1866c.GZIP, false));
        if (file3.exists()) {
            return file3;
        }
        return null;
    }

    public void x(int i6, int i9) {
        C0006d dVar = (C0006d) this.f24375b;
        Object obj = ((List) dVar.f1634c).get(i6);
        Object obj2 = ((List) dVar.f1635d).get(i9);
        if (obj == null || obj2 == null) {
            throw new AssertionError();
        }
        Object obj3 = ((C0008f) dVar.f1636e).f1652b.f18996c;
    }

    public void y(int i6, int i9, C0459a aVar) {
        int i10;
        int i11;
        RecyclerView recyclerView = (RecyclerView) this.f24375b;
        int v9 = recyclerView.f7761f.v();
        int i12 = i9 + i6;
        for (int i13 = 0; i13 < v9; i13++) {
            View t2 = recyclerView.f7761f.t(i13);
            o0 L9 = RecyclerView.L(t2);
            if (L9 != null && !L9.p() && (i11 = L9.f1739c) >= i6 && i11 < i12) {
                L9.a(2);
                if (aVar == null) {
                    L9.a(1024);
                } else if ((1024 & L9.j) == 0) {
                    if (L9.f1746k == null) {
                        ArrayList arrayList = new ArrayList();
                        L9.f1746k = arrayList;
                        L9.f1747l = Collections.unmodifiableList(arrayList);
                    }
                    L9.f1746k.add(aVar);
                }
                ((Z) t2.getLayoutParams()).f1613c = true;
            }
        }
        e0 e0Var = recyclerView.f7758c;
        ArrayList arrayList2 = e0Var.f1644c;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            o0 o0Var = (o0) arrayList2.get(size);
            if (o0Var != null && (i10 = o0Var.f1739c) >= i6 && i10 < i12) {
                o0Var.a(2);
                e0Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    public void z(int i6, int i9) {
        RecyclerView recyclerView = (RecyclerView) this.f24375b;
        int v9 = recyclerView.f7761f.v();
        for (int i10 = 0; i10 < v9; i10++) {
            o0 L9 = RecyclerView.L(recyclerView.f7761f.t(i10));
            if (L9 != null && !L9.p() && L9.f1739c >= i6) {
                if (RecyclerView.f7711P0) {
                    L9.toString();
                }
                L9.m(i9, false);
                recyclerView.v0.f1693f = true;
            }
        }
        ArrayList arrayList = recyclerView.f7758c.f1644c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            o0 o0Var = (o0) arrayList.get(i11);
            if (o0Var != null && o0Var.f1739c >= i6) {
                if (RecyclerView.f7711P0) {
                    o0Var.toString();
                }
                o0Var.m(i9, false);
            }
        }
        recyclerView.requestLayout();
        recyclerView.f7787y0 = true;
    }

    public C1867d(v1 v1Var) {
        this.f24374a = 22;
        Objects.requireNonNull(v1Var);
        this.f24375b = v1Var;
    }

    public C1867d(e eVar) {
        this.f24374a = 8;
        kotlin.jvm.internal.k.f(eVar, "openHelper");
        this.f24375b = eVar;
    }

    public C1867d(Context context) {
        this.f24374a = 9;
        this.f24375b = new L1.d(context);
    }

    public C1867d(int i6) {
        this.f24374a = i6;
        switch (i6) {
            case 14:
                char[] cArr = d2.m.f15672a;
                this.f24375b = new ArrayDeque(0);
                return;
            case 18:
                this.f24375b = new ArrayList();
                return;
            case 24:
                this.f24375b = new AtomicInteger(0);
                return;
            case 25:
                this.f24375b = new CountDownLatch(1);
                return;
            case 29:
                this.f24375b = new h8.b();
                return;
            default:
                this.f24375b = new HashMap();
                return;
        }
    }

    public void p(f fVar) {
    }
}
