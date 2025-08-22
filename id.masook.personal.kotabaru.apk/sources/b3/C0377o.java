package b3;

import A1.c;
import H0.C0010h;
import I2.D;
import M2.a;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Parcelable;
import android.os.SystemClock;
import android.support.v4.media.session.h;
import android.text.TextUtils;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.gms.internal.measurement.C0529c1;
import com.google.android.gms.internal.measurement.C0554h1;
import com.google.android.gms.internal.measurement.C0559i1;
import com.google.android.gms.internal.measurement.C0564j1;
import com.google.android.gms.internal.measurement.C0569k1;
import com.google.android.gms.internal.measurement.C0591o3;
import com.google.android.gms.internal.measurement.C0596p3;
import com.google.android.gms.internal.measurement.M3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* renamed from: b3.o  reason: case insensitive filesystem */
public final class C0377o extends F1 {

    /* renamed from: g  reason: collision with root package name */
    public static final String[] f8668g = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* renamed from: h  reason: collision with root package name */
    public static final String[] f8669h = {"associated_row_id", "ALTER TABLE upload_queue ADD COLUMN associated_row_id INTEGER;", "last_upload_timestamp", "ALTER TABLE upload_queue ADD COLUMN last_upload_timestamp INTEGER;"};

    /* renamed from: i  reason: collision with root package name */
    public static final String[] f8670i = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    public static final String[] j = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;", "daily_registered_triggers_count", "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;", "client_upload_eligibility", "ALTER TABLE apps ADD COLUMN client_upload_eligibility INTEGER;", "gmp_version_for_remote_config", "ALTER TABLE apps ADD COLUMN gmp_version_for_remote_config INTEGER;"};

    /* renamed from: k  reason: collision with root package name */
    public static final String[] f8671k = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};

    /* renamed from: l  reason: collision with root package name */
    public static final String[] f8672l = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* renamed from: m  reason: collision with root package name */
    public static final String[] f8673m = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: n  reason: collision with root package name */
    public static final String[] f8674n = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: o  reason: collision with root package name */
    public static final String[] f8675o = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};

    /* renamed from: p  reason: collision with root package name */
    public static final String[] f8676p = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};

    /* renamed from: q  reason: collision with root package name */
    public static final String[] f8677q = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};

    /* renamed from: e  reason: collision with root package name */
    public final C0374n f8678e;

    /* renamed from: f  reason: collision with root package name */
    public final C0010h f8679f = new C0010h(((C0389s0) this.f2148b).f8741k);

    public C0377o(K1 k12) {
        super(k12);
        ((C0389s0) this.f2148b).getClass();
        this.f8678e = new C0374n(this, ((C0389s0) this.f2148b).f8732a);
    }

    public static final String R(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return "";
        }
        return c.k(" AND (upload_type IN (", TextUtils.join(", ", arrayList), "))");
    }

    public static final void Z(ContentValues contentValues, Object obj) {
        D.d("value");
        D.g(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else if (obj instanceof Double) {
            contentValues.put("value", (Double) obj);
        } else {
            throw new IllegalArgumentException("Invalid value type");
        }
    }

    public final long A(String str) {
        long j5;
        C0389s0 s0Var = (C0389s0) this.f2148b;
        D.d(str);
        D.d("first_open_count");
        m();
        n();
        SQLiteDatabase d02 = d0();
        d02.beginTransaction();
        long j9 = 0;
        try {
            StringBuilder sb = new StringBuilder(48);
            sb.append("select first_open_count from app2 where app_id=?");
            j5 = -1;
            long J9 = J(sb.toString(), new String[]{str}, -1);
            if (J9 == -1) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("app_id", str);
                contentValues.put("first_open_count", 0);
                contentValues.put("previous_install_count", 0);
                if (d02.insertWithOnConflict("app2", (String) null, contentValues, 5) == -1) {
                    Y y8 = s0Var.f8737f;
                    C0389s0.l(y8);
                    y8.f8421g.c(Y.u(str), "first_open_count", "Failed to insert column (got -1). appId");
                    d02.endTransaction();
                    return j5;
                }
                J9 = 0;
            }
            try {
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("app_id", str);
                contentValues2.put("first_open_count", Long.valueOf(1 + J9));
                if (((long) d02.update("app2", contentValues2, "app_id = ?", new String[]{str})) == 0) {
                    Y y9 = s0Var.f8737f;
                    C0389s0.l(y9);
                    y9.f8421g.c(Y.u(str), "first_open_count", "Failed to update column (got 0). appId");
                } else {
                    d02.setTransactionSuccessful();
                    j5 = J9;
                }
            } catch (SQLiteException e9) {
                e = e9;
                j9 = J9;
                try {
                    Y y10 = s0Var.f8737f;
                    C0389s0.l(y10);
                    y10.f8421g.d("Error inserting column. appId", Y.u(str), "first_open_count", e);
                    j5 = j9;
                    d02.endTransaction();
                    return j5;
                } catch (Throwable th) {
                    d02.endTransaction();
                    throw th;
                }
            }
        } catch (SQLiteException e10) {
            e = e10;
            Y y102 = s0Var.f8737f;
            C0389s0.l(y102);
            y102.f8421g.d("Error inserting column. appId", Y.u(str), "first_open_count", e);
            j5 = j9;
            d02.endTransaction();
            return j5;
        }
        d02.endTransaction();
        return j5;
    }

    public final boolean B(String str, String str2) {
        if (I("select count(1) from raw_events where app_id = ? and name = ?", new String[]{str, str2}) > 0) {
            return true;
        }
        return false;
    }

    public final void C(ArrayList arrayList) {
        D.g(arrayList);
        m();
        n();
        StringBuilder sb = new StringBuilder("rowid in (");
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            if (i6 != 0) {
                sb.append(",");
            }
            sb.append(((Long) arrayList.get(i6)).longValue());
        }
        sb.append(")");
        int delete = d0().delete("raw_events", sb.toString(), (String[]) null);
        if (delete != arrayList.size()) {
            Y y8 = ((C0389s0) this.f2148b).f8737f;
            C0389s0.l(y8);
            y8.f8421g.c(Integer.valueOf(delete), Integer.valueOf(arrayList.size()), "Deleted fewer rows from raw events table than expected");
        }
    }

    public final void D(String str) {
        try {
            d0().execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{str, str});
        } catch (SQLiteException e9) {
            Y y8 = ((C0389s0) this.f2148b).f8737f;
            C0389s0.l(y8);
            y8.f8421g.c(Y.u(str), e9, "Failed to remove unused event metadata. appId");
        }
    }

    public final long E(String str) {
        D.d(str);
        return J("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0);
    }

    public final void F(String str, Long l5, long j5, C0529c1 c1Var) {
        m();
        n();
        D.g(c1Var);
        D.d(str);
        byte[] a3 = c1Var.a();
        C0389s0 s0Var = (C0389s0) this.f2148b;
        Y y8 = s0Var.f8737f;
        Y y9 = s0Var.f8737f;
        C0389s0.l(y8);
        y8.f8428o.c(s0Var.j.a(str), Integer.valueOf(a3.length), "Saving complex main event, appId, data size");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l5);
        contentValues.put("children_to_process", Long.valueOf(j5));
        contentValues.put("main_event", a3);
        try {
            if (d0().insertWithOnConflict("main_event_params", (String) null, contentValues, 5) == -1) {
                C0389s0.l(y9);
                y9.f8421g.b(Y.u(str), "Failed to insert complex main event (got -1). appId");
            }
        } catch (SQLiteException e9) {
            C0389s0.l(y9);
            y9.f8421g.c(Y.u(str), e9, "Error storing complex main event. appId");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v27, resolved type: com.google.android.gms.internal.measurement.k1} */
    /* JADX WARNING: type inference failed for: r5v25 */
    /* JADX WARNING: type inference failed for: r5v28, types: [android.database.Cursor] */
    /* JADX WARNING: type inference failed for: r5v29 */
    /* JADX WARNING: type inference failed for: r5v30 */
    /* JADX WARNING: type inference failed for: r0v38, types: [com.google.android.gms.internal.measurement.h2] */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0085, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00b6, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00d4, code lost:
        r5 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x011b, code lost:
        r5.close();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0085 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:16:0x006a] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00ee  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x011b  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x013b  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x01cb  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x01dc  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x01e0  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x02a3 A[Catch:{ SQLiteException -> 0x02bd }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void G(java.lang.String r26, java.lang.Long r27, java.lang.String r28, android.os.Bundle r29) {
        /*
            r25 = this;
            r1 = r25
            r12 = r26
            I2.D.g(r29)
            r25.m()
            r25.n()
            if (r27 == 0) goto L_0x001a
            b3.m r0 = new b3.m
            long r2 = r27.longValue()
            r0.<init>(r1, r12, r2)
        L_0x0018:
            r13 = r0
            goto L_0x0020
        L_0x001a:
            b3.m r0 = new b3.m
            r0.<init>(r1, r12)
            goto L_0x0018
        L_0x0020:
            java.util.List r0 = r13.a()
        L_0x0024:
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L_0x02d7
            java.util.Iterator r14 = r0.iterator()
        L_0x002e:
            boolean r0 = r14.hasNext()
            if (r0 == 0) goto L_0x02cf
            java.lang.Object r0 = r14.next()
            r15 = r0
            b3.l r15 = (b3.C0368l) r15
            boolean r0 = android.text.TextUtils.isEmpty(r28)
            java.lang.Object r2 = r1.f2148b
            b3.s0 r2 = (b3.C0389s0) r2
            if (r0 != 0) goto L_0x0116
            long r3 = r15.f8632b
            r5 = 0
            android.database.sqlite.SQLiteDatabase r16 = r25.d0()     // Catch:{ SQLiteException -> 0x00da }
            java.lang.String r17 = "raw_events_metadata"
            java.lang.String r0 = "metadata"
            java.lang.String[] r18 = new java.lang.String[]{r0}     // Catch:{ SQLiteException -> 0x00da }
            java.lang.String r19 = "app_id = ? and metadata_fingerprint = ?"
            java.lang.String r0 = java.lang.Long.toString(r3)     // Catch:{ SQLiteException -> 0x00da }
            java.lang.String[] r20 = new java.lang.String[]{r12, r0}     // Catch:{ SQLiteException -> 0x00da }
            java.lang.String r23 = "rowid"
            java.lang.String r24 = "2"
            r21 = 0
            r22 = 0
            android.database.Cursor r3 = r16.query(r17, r18, r19, r20, r21, r22, r23, r24)     // Catch:{ SQLiteException -> 0x00da }
            boolean r0 = r3.moveToFirst()     // Catch:{ SQLiteException -> 0x0087, all -> 0x0085 }
            if (r0 != 0) goto L_0x0089
            b3.Y r0 = r2.f8737f     // Catch:{ SQLiteException -> 0x0087, all -> 0x0085 }
            b3.C0389s0.l(r0)     // Catch:{ SQLiteException -> 0x0087, all -> 0x0085 }
            b3.W r0 = r0.f8421g     // Catch:{ SQLiteException -> 0x0087, all -> 0x0085 }
            java.lang.String r4 = "Raw event metadata record is missing. appId"
            b3.X r6 = b3.Y.u(r26)     // Catch:{ SQLiteException -> 0x0087, all -> 0x0085 }
            r0.b(r6, r4)     // Catch:{ SQLiteException -> 0x0087, all -> 0x0085 }
        L_0x0080:
            r3.close()
            goto L_0x00f2
        L_0x0085:
            r0 = move-exception
            goto L_0x00d4
        L_0x0087:
            r0 = move-exception
            goto L_0x00d6
        L_0x0089:
            r0 = 0
            byte[] r0 = r3.getBlob(r0)     // Catch:{ SQLiteException -> 0x0087, all -> 0x0085 }
            com.google.android.gms.internal.measurement.j1 r4 = com.google.android.gms.internal.measurement.C0569k1.U()     // Catch:{ IOException -> 0x00c2 }
            com.google.android.gms.internal.measurement.g2 r0 = b3.C0342c0.Z(r4, r0)     // Catch:{ IOException -> 0x00c2 }
            com.google.android.gms.internal.measurement.j1 r0 = (com.google.android.gms.internal.measurement.C0564j1) r0     // Catch:{ IOException -> 0x00c2 }
            com.google.android.gms.internal.measurement.h2 r0 = r0.e()     // Catch:{ IOException -> 0x00c2 }
            r4 = r0
            com.google.android.gms.internal.measurement.k1 r4 = (com.google.android.gms.internal.measurement.C0569k1) r4     // Catch:{ IOException -> 0x00c2 }
            boolean r0 = r3.moveToNext()     // Catch:{ SQLiteException -> 0x00b6, all -> 0x0085 }
            if (r0 == 0) goto L_0x00b8
            b3.Y r0 = r2.f8737f     // Catch:{ SQLiteException -> 0x00b6, all -> 0x0085 }
            b3.C0389s0.l(r0)     // Catch:{ SQLiteException -> 0x00b6, all -> 0x0085 }
            b3.W r0 = r0.j     // Catch:{ SQLiteException -> 0x00b6, all -> 0x0085 }
            java.lang.String r5 = "Get multiple raw event metadata records, expected one. appId"
            b3.X r6 = b3.Y.u(r26)     // Catch:{ SQLiteException -> 0x00b6, all -> 0x0085 }
            r0.b(r6, r5)     // Catch:{ SQLiteException -> 0x00b6, all -> 0x0085 }
            goto L_0x00b8
        L_0x00b6:
            r0 = move-exception
            goto L_0x00c0
        L_0x00b8:
            r3.close()     // Catch:{ SQLiteException -> 0x00b6, all -> 0x0085 }
            r3.close()
        L_0x00be:
            r5 = r4
            goto L_0x00f2
        L_0x00c0:
            r5 = r3
            goto L_0x00dc
        L_0x00c2:
            r0 = move-exception
            b3.Y r4 = r2.f8737f     // Catch:{ SQLiteException -> 0x0087, all -> 0x0085 }
            b3.C0389s0.l(r4)     // Catch:{ SQLiteException -> 0x0087, all -> 0x0085 }
            b3.W r4 = r4.f8421g     // Catch:{ SQLiteException -> 0x0087, all -> 0x0085 }
            java.lang.String r6 = "Data loss. Failed to merge raw event metadata. appId"
            b3.X r7 = b3.Y.u(r26)     // Catch:{ SQLiteException -> 0x0087, all -> 0x0085 }
            r4.c(r7, r0, r6)     // Catch:{ SQLiteException -> 0x0087, all -> 0x0085 }
            goto L_0x0080
        L_0x00d4:
            r5 = r3
            goto L_0x0119
        L_0x00d6:
            r4 = r5
            goto L_0x00c0
        L_0x00d8:
            r0 = move-exception
            goto L_0x0119
        L_0x00da:
            r0 = move-exception
            r4 = r5
        L_0x00dc:
            b3.Y r3 = r2.f8737f     // Catch:{ all -> 0x00d8 }
            b3.C0389s0.l(r3)     // Catch:{ all -> 0x00d8 }
            b3.W r3 = r3.f8421g     // Catch:{ all -> 0x00d8 }
            java.lang.String r6 = "Data loss. Error selecting raw event. appId"
            b3.X r7 = b3.Y.u(r26)     // Catch:{ all -> 0x00d8 }
            r3.c(r7, r0, r6)     // Catch:{ all -> 0x00d8 }
            if (r5 == 0) goto L_0x00be
            r5.close()
            goto L_0x00be
        L_0x00f2:
            if (r5 == 0) goto L_0x0116
            com.google.android.gms.internal.measurement.n2 r0 = r5.U1()
            java.util.Iterator r0 = r0.iterator()
        L_0x00fc:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0116
            java.lang.Object r3 = r0.next()
            com.google.android.gms.internal.measurement.t1 r3 = (com.google.android.gms.internal.measurement.C0613t1) r3
            java.lang.String r3 = r3.r()
            r11 = r28
            boolean r3 = r3.equals(r11)
            if (r3 == 0) goto L_0x00fc
            goto L_0x002e
        L_0x0116:
            r11 = r28
            goto L_0x011f
        L_0x0119:
            if (r5 == 0) goto L_0x011e
            r5.close()
        L_0x011e:
            throw r0
        L_0x011f:
            b3.K1 r0 = r1.f8030c
            b3.c0 r3 = r0.f8242g
            b3.K1.S(r3)
            com.google.android.gms.internal.measurement.c1 r4 = r15.f8634d
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
            java.util.List r5 = r4.p()
            java.util.Iterator r5 = r5.iterator()
        L_0x0135:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x01bc
            java.lang.Object r6 = r5.next()
            com.google.android.gms.internal.measurement.f1 r6 = (com.google.android.gms.internal.measurement.C0544f1) r6
            boolean r7 = r6.x()
            if (r7 == 0) goto L_0x0157
            java.lang.String r7 = r6.q()
            r27 = r5
            double r5 = r6.y()
            r9.putDouble(r7, r5)
        L_0x0154:
            r5 = r27
            goto L_0x0135
        L_0x0157:
            r27 = r5
            boolean r5 = r6.v()
            if (r5 == 0) goto L_0x016b
            java.lang.String r5 = r6.q()
            float r6 = r6.w()
            r9.putFloat(r5, r6)
            goto L_0x0154
        L_0x016b:
            boolean r5 = r6.t()
            if (r5 == 0) goto L_0x017d
            java.lang.String r5 = r6.q()
            long r6 = r6.u()
            r9.putLong(r5, r6)
            goto L_0x0154
        L_0x017d:
            boolean r5 = r6.r()
            if (r5 == 0) goto L_0x018f
            java.lang.String r5 = r6.q()
            java.lang.String r6 = r6.s()
            r9.putString(r5, r6)
            goto L_0x0154
        L_0x018f:
            java.util.List r5 = r6.z()
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L_0x01ab
            java.lang.String r5 = r6.q()
            java.util.List r6 = r6.z()
            com.google.android.gms.internal.measurement.n2 r6 = (com.google.android.gms.internal.measurement.C0585n2) r6
            android.os.Bundle[] r6 = b3.C0342c0.b0(r6)
            r9.putParcelableArray(r5, r6)
            goto L_0x0154
        L_0x01ab:
            java.lang.Object r5 = r3.f2148b
            b3.s0 r5 = (b3.C0389s0) r5
            b3.Y r5 = r5.f8737f
            b3.C0389s0.l(r5)
            java.lang.String r7 = "Unexpected parameter type for parameter"
            b3.W r5 = r5.f8421g
            r5.b(r6, r7)
            goto L_0x0154
        L_0x01bc:
            java.lang.String r3 = "_o"
            java.lang.String r5 = r9.getString(r3)
            r9.remove(r3)
            java.lang.String r3 = r4.s()
            if (r5 != 0) goto L_0x01cd
            java.lang.String r5 = ""
        L_0x01cd:
            b3.P1 r6 = r2.f8740i
            b3.Y r10 = r2.f8737f
            b3.C0389s0.j(r6)
            java.lang.String r2 = "_cmp"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x01e0
            r2 = r29
            r7 = r2
            goto L_0x020b
        L_0x01e0:
            android.os.Bundle r2 = new android.os.Bundle
            r7 = r29
            r2.<init>(r7)
            java.util.Set r3 = r29.keySet()
            java.util.Iterator r3 = r3.iterator()
        L_0x01ef:
            boolean r8 = r3.hasNext()
            if (r8 == 0) goto L_0x020b
            java.lang.Object r8 = r3.next()
            java.lang.String r8 = (java.lang.String) r8
            r27 = r3
            java.lang.String r3 = "gad_"
            boolean r3 = r8.startsWith(r3)
            if (r3 == 0) goto L_0x0208
            r2.remove(r8)
        L_0x0208:
            r3 = r27
            goto L_0x01ef
        L_0x020b:
            r6.x(r9, r2)
            b3.s r8 = new b3.s
            java.lang.String r6 = r4.s()
            long r16 = r4.u()
            long r18 = r4.w()
            java.lang.Object r2 = r1.f2148b
            r3 = r2
            b3.s0 r3 = (b3.C0389s0) r3
            r2 = r8
            r4 = r5
            r5 = r26
            r1 = r8
            r7 = r16
            r16 = r9
            r27 = r10
            r9 = r18
            r11 = r16
            r2.<init>((b3.C0389s0) r3, (java.lang.String) r4, (java.lang.String) r5, (java.lang.String) r6, (long) r7, (long) r9, (android.os.Bundle) r11)
            long r2 = r15.f8631a
            r25.m()
            r25.n()
            java.lang.Object r4 = r1.f8723d
            java.lang.String r4 = (java.lang.String) r4
            I2.D.d(r4)
            b3.c0 r0 = r0.f8242g
            b3.K1.S(r0)
            com.google.android.gms.internal.measurement.c1 r0 = r0.O(r1)
            byte[] r0 = r0.a()
            android.content.ContentValues r5 = new android.content.ContentValues
            r5.<init>()
            java.lang.String r6 = "app_id"
            r5.put(r6, r4)
            java.lang.Object r6 = r1.f8724e
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r7 = "name"
            r5.put(r7, r6)
            long r6 = r1.f8721b
            java.lang.Long r1 = java.lang.Long.valueOf(r6)
            java.lang.String r6 = "timestamp"
            r5.put(r6, r1)
            long r6 = r15.f8632b
            java.lang.Long r1 = java.lang.Long.valueOf(r6)
            java.lang.String r6 = "metadata_fingerprint"
            r5.put(r6, r1)
            java.lang.String r1 = "data"
            r5.put(r1, r0)
            boolean r0 = r15.f8633c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "realtime"
            r5.put(r1, r0)
            android.database.sqlite.SQLiteDatabase r0 = r25.d0()     // Catch:{ SQLiteException -> 0x02bd }
            java.lang.String r1 = "raw_events"
            java.lang.String r6 = "rowid = ?"
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch:{ SQLiteException -> 0x02bd }
            java.lang.String[] r2 = new java.lang.String[]{r2}     // Catch:{ SQLiteException -> 0x02bd }
            int r0 = r0.update(r1, r5, r6, r2)     // Catch:{ SQLiteException -> 0x02bd }
            long r0 = (long) r0     // Catch:{ SQLiteException -> 0x02bd }
            r2 = 1
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 == 0) goto L_0x02b7
            b3.C0389s0.l(r27)     // Catch:{ SQLiteException -> 0x02bd }
            r2 = r27
            b3.W r3 = r2.f8421g     // Catch:{ SQLiteException -> 0x02bb }
            java.lang.String r5 = "Failed to update raw event. appId, updatedRows"
            b3.X r6 = b3.Y.u(r4)     // Catch:{ SQLiteException -> 0x02bb }
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch:{ SQLiteException -> 0x02bb }
            r3.c(r6, r0, r5)     // Catch:{ SQLiteException -> 0x02bb }
        L_0x02b7:
            r1 = r25
            goto L_0x002e
        L_0x02bb:
            r0 = move-exception
            goto L_0x02c0
        L_0x02bd:
            r0 = move-exception
            r2 = r27
        L_0x02c0:
            b3.C0389s0.l(r2)
            b3.X r1 = b3.Y.u(r4)
            b3.W r2 = r2.f8421g
            java.lang.String r3 = "Error updating raw event. appId"
            r2.c(r1, r0, r3)
            goto L_0x02b7
        L_0x02cf:
            java.util.List r0 = r13.a()
            r1 = r25
            goto L_0x0024
        L_0x02d7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0377o.G(java.lang.String, java.lang.Long, java.lang.String, android.os.Bundle):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: b3.E0} */
    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v1, types: [android.database.Cursor] */
    /* JADX WARNING: type inference failed for: r2v3 */
    /* JADX WARNING: type inference failed for: r2v4 */
    /* JADX WARNING: type inference failed for: r2v6 */
    /* JADX WARNING: type inference failed for: r2v7 */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0059, code lost:
        if (r5 != null) goto L_0x002e;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0064  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final b3.E0 H(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            I2.D.g(r5)
            r4.m()
            r4.n()
            java.lang.String[] r5 = new java.lang.String[]{r5}
            java.lang.String r1 = "select consent_state, consent_source from consent_settings where app_id=? limit 1;"
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r4.d0()     // Catch:{ SQLiteException -> 0x004a, all -> 0x0047 }
            android.database.Cursor r5 = r3.rawQuery(r1, r5)     // Catch:{ SQLiteException -> 0x004a, all -> 0x0047 }
            boolean r1 = r5.moveToFirst()     // Catch:{ SQLiteException -> 0x0034 }
            if (r1 != 0) goto L_0x0036
            b3.Y r1 = r0.f8737f     // Catch:{ SQLiteException -> 0x0034 }
            b3.C0389s0.l(r1)     // Catch:{ SQLiteException -> 0x0034 }
            b3.W r1 = r1.f8428o     // Catch:{ SQLiteException -> 0x0034 }
            java.lang.String r3 = "No data found"
            r1.a(r3)     // Catch:{ SQLiteException -> 0x0034 }
        L_0x002e:
            r5.close()
            goto L_0x005c
        L_0x0032:
            r0 = move-exception
            goto L_0x0045
        L_0x0034:
            r1 = move-exception
            goto L_0x004d
        L_0x0036:
            r1 = 0
            java.lang.String r1 = r5.getString(r1)     // Catch:{ SQLiteException -> 0x0034 }
            r3 = 1
            int r3 = r5.getInt(r3)     // Catch:{ SQLiteException -> 0x0034 }
            b3.E0 r2 = b3.E0.c(r3, r1)     // Catch:{ SQLiteException -> 0x0034 }
            goto L_0x002e
        L_0x0045:
            r2 = r5
            goto L_0x0062
        L_0x0047:
            r5 = move-exception
            r0 = r5
            goto L_0x0062
        L_0x004a:
            r5 = move-exception
            r1 = r5
            r5 = r2
        L_0x004d:
            b3.Y r0 = r0.f8737f     // Catch:{ all -> 0x0032 }
            b3.C0389s0.l(r0)     // Catch:{ all -> 0x0032 }
            b3.W r0 = r0.f8421g     // Catch:{ all -> 0x0032 }
            java.lang.String r3 = "Error querying database."
            r0.b(r1, r3)     // Catch:{ all -> 0x0032 }
            if (r5 == 0) goto L_0x005c
            goto L_0x002e
        L_0x005c:
            if (r2 != 0) goto L_0x0061
            b3.E0 r5 = b3.E0.f8071c
            return r5
        L_0x0061:
            return r2
        L_0x0062:
            if (r2 == 0) goto L_0x0067
            r2.close()
        L_0x0067:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0377o.H(java.lang.String):b3.E0");
    }

    public final long I(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            cursor = d0().rawQuery(str, strArr);
            if (cursor.moveToFirst()) {
                long j5 = cursor.getLong(0);
                cursor.close();
                return j5;
            }
            throw new SQLiteException("Database returned empty set");
        } catch (SQLiteException e9) {
            Y y8 = ((C0389s0) this.f2148b).f8737f;
            C0389s0.l(y8);
            y8.f8421g.c(str, e9, "Database error");
            throw e9;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final long J(String str, String[] strArr, long j5) {
        Cursor cursor = null;
        try {
            Cursor rawQuery = d0().rawQuery(str, strArr);
            if (rawQuery.moveToFirst()) {
                j5 = rawQuery.getLong(0);
            }
            rawQuery.close();
            return j5;
        } catch (SQLiteException e9) {
            Y y8 = ((C0389s0) this.f2148b).f8737f;
            C0389s0.l(y8);
            y8.f8421g.c(str, e9, "Database error");
            throw e9;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final String K(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            Cursor rawQuery = d0().rawQuery(str, strArr);
            if (rawQuery.moveToFirst()) {
                String string = rawQuery.getString(0);
                rawQuery.close();
                return string;
            }
            rawQuery.close();
            return "";
        } catch (SQLiteException e9) {
            Y y8 = ((C0389s0) this.f2148b).f8737f;
            C0389s0.l(y8);
            y8.f8421g.c(str, e9, "Database error");
            throw e9;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final void L(ContentValues contentValues) {
        C0389s0 s0Var = (C0389s0) this.f2148b;
        try {
            SQLiteDatabase d02 = d0();
            String asString = contentValues.getAsString("app_id");
            if (asString == null) {
                Y y8 = s0Var.f8737f;
                C0389s0.l(y8);
                y8.f8423i.b(Y.u("app_id"), "Value of the primary key is not set.");
                return;
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append("app_id = ?");
            if (((long) d02.update("consent_settings", contentValues, sb.toString(), new String[]{asString})) == 0 && d02.insertWithOnConflict("consent_settings", (String) null, contentValues, 5) == -1) {
                Y y9 = s0Var.f8737f;
                C0389s0.l(y9);
                y9.f8421g.c(Y.u("consent_settings"), Y.u("app_id"), "Failed to insert/update table (got -1). key");
            }
        } catch (SQLiteException e9) {
            Y y10 = s0Var.f8737f;
            C0389s0.l(y10);
            y10.f8421g.d("Error storing into table. key", Y.u("consent_settings"), Y.u("app_id"), e9);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:49:0x0129  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x012f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final b3.C0391t M(java.lang.String r31, java.lang.String r32, java.lang.String r33) {
        /*
            r30 = this;
            r1 = r30
            java.lang.Object r0 = r1.f2148b
            r2 = r0
            b3.s0 r2 = (b3.C0389s0) r2
            I2.D.d(r32)
            I2.D.d(r33)
            r30.m()
            r30.n()
            java.util.ArrayList r0 = new java.util.ArrayList
            java.lang.String r8 = "last_sampled_complex_event_id"
            java.lang.String r9 = "last_sampling_rate"
            java.lang.String r3 = "lifetime_count"
            java.lang.String r4 = "current_bundle_count"
            java.lang.String r5 = "last_fire_timestamp"
            java.lang.String r6 = "last_bundled_timestamp"
            java.lang.String r7 = "last_bundled_day"
            java.lang.String r10 = "last_exempt_from_sampling"
            java.lang.String r11 = "current_session_count"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4, r5, r6, r7, r8, r9, r10, r11}
            java.util.List r3 = java.util.Arrays.asList(r3)
            r0.<init>(r3)
            r3 = 0
            android.database.sqlite.SQLiteDatabase r4 = r30.d0()     // Catch:{ SQLiteException -> 0x010d, all -> 0x010b }
            r12 = 0
            java.lang.String[] r5 = new java.lang.String[r12]     // Catch:{ SQLiteException -> 0x010d, all -> 0x010b }
            java.lang.Object[] r0 = r0.toArray(r5)     // Catch:{ SQLiteException -> 0x010d, all -> 0x010b }
            r6 = r0
            java.lang.String[] r6 = (java.lang.String[]) r6     // Catch:{ SQLiteException -> 0x010d, all -> 0x010b }
            java.lang.String r7 = "app_id=? and name=?"
            java.lang.String[] r8 = new java.lang.String[]{r32, r33}     // Catch:{ SQLiteException -> 0x010d, all -> 0x010b }
            r11 = 0
            r9 = 0
            r10 = 0
            r5 = r31
            android.database.Cursor r4 = r4.query(r5, r6, r7, r8, r9, r10, r11)     // Catch:{ SQLiteException -> 0x010d, all -> 0x010b }
            boolean r0 = r4.moveToFirst()     // Catch:{ SQLiteException -> 0x0103 }
            if (r0 != 0) goto L_0x0058
            goto L_0x0127
        L_0x0058:
            long r16 = r4.getLong(r12)     // Catch:{ SQLiteException -> 0x0103 }
            r0 = 1
            long r18 = r4.getLong(r0)     // Catch:{ SQLiteException -> 0x0103 }
            r5 = 2
            long r22 = r4.getLong(r5)     // Catch:{ SQLiteException -> 0x0103 }
            r5 = 3
            boolean r6 = r4.isNull(r5)     // Catch:{ SQLiteException -> 0x0103 }
            r7 = 0
            if (r6 == 0) goto L_0x0072
            r24 = r7
            goto L_0x0078
        L_0x0072:
            long r5 = r4.getLong(r5)     // Catch:{ SQLiteException -> 0x0103 }
            r24 = r5
        L_0x0078:
            r5 = 4
            boolean r6 = r4.isNull(r5)     // Catch:{ SQLiteException -> 0x0103 }
            if (r6 == 0) goto L_0x0082
            r26 = r3
            goto L_0x008c
        L_0x0082:
            long r5 = r4.getLong(r5)     // Catch:{ SQLiteException -> 0x0103 }
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ SQLiteException -> 0x0103 }
            r26 = r5
        L_0x008c:
            r5 = 5
            boolean r6 = r4.isNull(r5)     // Catch:{ SQLiteException -> 0x0103 }
            if (r6 == 0) goto L_0x0096
            r27 = r3
            goto L_0x00a0
        L_0x0096:
            long r5 = r4.getLong(r5)     // Catch:{ SQLiteException -> 0x0103 }
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ SQLiteException -> 0x0103 }
            r27 = r5
        L_0x00a0:
            r5 = 6
            boolean r6 = r4.isNull(r5)     // Catch:{ SQLiteException -> 0x0103 }
            if (r6 == 0) goto L_0x00aa
            r28 = r3
            goto L_0x00b4
        L_0x00aa:
            long r5 = r4.getLong(r5)     // Catch:{ SQLiteException -> 0x0103 }
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ SQLiteException -> 0x0103 }
            r28 = r5
        L_0x00b4:
            r5 = 7
            boolean r6 = r4.isNull(r5)     // Catch:{ SQLiteException -> 0x0103 }
            if (r6 != 0) goto L_0x00cf
            long r5 = r4.getLong(r5)     // Catch:{ SQLiteException -> 0x0103 }
            r9 = 1
            int r11 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r11 != 0) goto L_0x00c6
            r12 = 1
        L_0x00c6:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r12)     // Catch:{ SQLiteException -> 0x0103 }
            r29 = r0
            goto L_0x00d1
        L_0x00cd:
            r0 = move-exception
            goto L_0x0109
        L_0x00cf:
            r29 = r3
        L_0x00d1:
            r0 = 8
            boolean r5 = r4.isNull(r0)     // Catch:{ SQLiteException -> 0x0103 }
            if (r5 == 0) goto L_0x00dc
            r20 = r7
            goto L_0x00e2
        L_0x00dc:
            long r5 = r4.getLong(r0)     // Catch:{ SQLiteException -> 0x0103 }
            r20 = r5
        L_0x00e2:
            b3.t r0 = new b3.t     // Catch:{ SQLiteException -> 0x0103 }
            r13 = r0
            r14 = r32
            r15 = r33
            r13.<init>(r14, r15, r16, r18, r20, r22, r24, r26, r27, r28, r29)     // Catch:{ SQLiteException -> 0x0103 }
            boolean r5 = r4.moveToNext()     // Catch:{ SQLiteException -> 0x0103 }
            if (r5 == 0) goto L_0x0105
            b3.Y r5 = r2.f8737f     // Catch:{ SQLiteException -> 0x0103 }
            b3.C0389s0.l(r5)     // Catch:{ SQLiteException -> 0x0103 }
            b3.W r5 = r5.f8421g     // Catch:{ SQLiteException -> 0x0103 }
            java.lang.String r6 = "Got multiple records for event aggregates, expected one. appId"
            b3.X r7 = b3.Y.u(r32)     // Catch:{ SQLiteException -> 0x0103 }
            r5.b(r7, r6)     // Catch:{ SQLiteException -> 0x0103 }
            goto L_0x0105
        L_0x0103:
            r0 = move-exception
            goto L_0x010f
        L_0x0105:
            r4.close()
            return r0
        L_0x0109:
            r3 = r4
            goto L_0x012d
        L_0x010b:
            r0 = move-exception
            goto L_0x012d
        L_0x010d:
            r0 = move-exception
            r4 = r3
        L_0x010f:
            b3.Y r5 = r2.f8737f     // Catch:{ all -> 0x00cd }
            b3.C0389s0.l(r5)     // Catch:{ all -> 0x00cd }
            b3.W r5 = r5.f8421g     // Catch:{ all -> 0x00cd }
            java.lang.String r6 = "Error querying events. appId"
            b3.X r7 = b3.Y.u(r32)     // Catch:{ all -> 0x00cd }
            b3.T r2 = r2.j     // Catch:{ all -> 0x00cd }
            r8 = r33
            java.lang.String r2 = r2.a(r8)     // Catch:{ all -> 0x00cd }
            r5.d(r6, r7, r2, r0)     // Catch:{ all -> 0x00cd }
        L_0x0127:
            if (r4 == 0) goto L_0x012c
            r4.close()
        L_0x012c:
            return r3
        L_0x012d:
            if (r3 == 0) goto L_0x0132
            r3.close()
        L_0x0132:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0377o.M(java.lang.String, java.lang.String, java.lang.String):b3.t");
    }

    public final void N(String str, C0391t tVar) {
        long j5;
        C0389s0 s0Var = (C0389s0) this.f2148b;
        D.g(tVar);
        m();
        n();
        ContentValues contentValues = new ContentValues();
        String str2 = tVar.f8759a;
        contentValues.put("app_id", str2);
        contentValues.put("name", tVar.f8760b);
        contentValues.put("lifetime_count", Long.valueOf(tVar.f8761c));
        contentValues.put("current_bundle_count", Long.valueOf(tVar.f8762d));
        contentValues.put("last_fire_timestamp", Long.valueOf(tVar.f8764f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(tVar.f8765g));
        contentValues.put("last_bundled_day", tVar.f8766h);
        contentValues.put("last_sampled_complex_event_id", tVar.f8767i);
        contentValues.put("last_sampling_rate", tVar.j);
        contentValues.put("current_session_count", Long.valueOf(tVar.f8763e));
        Boolean bool = tVar.f8768k;
        if (bool == null || !bool.booleanValue()) {
            j5 = null;
        } else {
            j5 = 1L;
        }
        contentValues.put("last_exempt_from_sampling", j5);
        try {
            if (d0().insertWithOnConflict(str, (String) null, contentValues, 5) == -1) {
                Y y8 = s0Var.f8737f;
                C0389s0.l(y8);
                y8.f8421g.b(Y.u(str2), "Failed to insert/update event aggregates (got -1). appId");
            }
        } catch (SQLiteException e9) {
            Y y9 = s0Var.f8737f;
            C0389s0.l(y9);
            y9.f8421g.c(Y.u(str2), e9, "Error storing event aggregates. appId");
        }
    }

    public final void O(String str, String str2) {
        D.d(str2);
        m();
        n();
        try {
            d0().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e9) {
            Y y8 = ((C0389s0) this.f2148b).f8737f;
            C0389s0.l(y8);
            y8.f8421g.c(Y.u(str2), e9, "Error deleting snapshot. appId");
        }
    }

    public final L1 P(String str, long j5, byte[] bArr, String str2, String str3, int i6, int i9, long j9, long j10, long j11) {
        C0389s0 s0Var;
        X0 x02;
        String str4 = str3;
        int i10 = i9;
        boolean isEmpty = TextUtils.isEmpty(str2);
        C0389s0 s0Var2 = (C0389s0) this.f2148b;
        if (isEmpty) {
            Y y8 = s0Var2.f8737f;
            C0389s0.l(y8);
            y8.f8427n.a("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
            return null;
        }
        try {
            C0554h1 h1Var = (C0554h1) C0342c0.Z(C0559i1.w(), bArr);
            X0[] values = X0.values();
            int length = values.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    x02 = X0.UNKNOWN;
                    break;
                }
                x02 = values[i11];
                if (x02.f8417a == i6) {
                    break;
                }
                i11++;
            }
            if (!(x02 == X0.GOOGLE_SIGNAL || x02 == X0.GOOGLE_SIGNAL_PENDING || i10 <= 0)) {
                ArrayList arrayList = new ArrayList();
                for (C0569k1 i12 : Collections.unmodifiableList(((C0559i1) h1Var.f13543b).p())) {
                    C0564j1 j1Var = (C0564j1) i12.i();
                    j1Var.b();
                    ((C0569k1) j1Var.f13543b).T0(i10);
                    arrayList.add((C0569k1) j1Var.e());
                }
                h1Var.b();
                ((C0559i1) h1Var.f13543b).B();
                h1Var.b();
                ((C0559i1) h1Var.f13543b).A(arrayList);
            }
            HashMap hashMap = new HashMap();
            if (str4 != null) {
                String[] split = str4.split("\r\n");
                int length2 = split.length;
                int i13 = 0;
                while (true) {
                    if (i13 >= length2) {
                        break;
                    }
                    String str5 = split[i13];
                    if (str5.isEmpty()) {
                        break;
                    }
                    String[] split2 = str5.split("=", 2);
                    if (split2.length != 2) {
                        Y y9 = s0Var2.f8737f;
                        C0389s0.l(y9);
                        y9.f8421g.b(str5, "Invalid upload header: ");
                        break;
                    }
                    hashMap.put(split2[0], split2[1]);
                    i13++;
                }
            }
            s0Var = s0Var2;
            try {
                L1 l12 = new L1(j5, (C0559i1) h1Var.e(), str2, hashMap, x02, j9, j10, j11, i9);
                return l12;
            } catch (IOException e9) {
                e = e9;
                Y y10 = s0Var.f8737f;
                C0389s0.l(y10);
                y10.f8421g.c(str, e, "Failed to queued MeasurementBatch from upload_queue. appId");
                return null;
            }
        } catch (IOException e10) {
            e = e10;
            s0Var = s0Var2;
            Y y102 = s0Var.f8737f;
            C0389s0.l(y102);
            y102.f8421g.c(str, e, "Failed to queued MeasurementBatch from upload_queue. appId");
            return null;
        }
    }

    public final String Q() {
        ((C0389s0) this.f2148b).f8741k.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        Locale locale = Locale.US;
        Long l5 = (Long) H.f8135T.a((Object) null);
        l5.getClass();
        String str = "(upload_type = 1 AND ABS(creation_timestamp - " + currentTimeMillis + ") > " + l5 + ")";
        long longValue = ((Long) H.f8133S.a((Object) null)).longValue();
        StringBuilder sb = new StringBuilder("(upload_type != 1 AND ABS(creation_timestamp - ");
        sb.append(currentTimeMillis);
        sb.append(") > ");
        String p5 = h.p(sb, longValue, ")");
        StringBuilder sb2 = new StringBuilder(str.length() + 5 + p5.length() + 1);
        c.p(sb2, "(", str, " OR ", p5);
        sb2.append(")");
        return sb2.toString();
    }

    public final void S(String str, z1 z1Var) {
        m();
        n();
        D.d(str);
        C0389s0 s0Var = (C0389s0) this.f2148b;
        s0Var.f8741k.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        G g5 = H.f8200w0;
        Y y8 = s0Var.f8737f;
        long j5 = z1Var.f8840b;
        if (j5 < currentTimeMillis - ((Long) g5.a((Object) null)).longValue() || j5 > ((Long) g5.a((Object) null)).longValue() + currentTimeMillis) {
            C0389s0.l(y8);
            y8.j.d("Storing trigger URI outside of the max retention time span. appId, now, timestamp", Y.u(str), Long.valueOf(currentTimeMillis), Long.valueOf(j5));
        }
        C0389s0.l(y8);
        y8.f8428o.a("Saving trigger URI");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("trigger_uri", z1Var.f8839a);
        contentValues.put("source", Integer.valueOf(z1Var.f8841c));
        contentValues.put("timestamp_millis", Long.valueOf(j5));
        try {
            if (d0().insert("trigger_uris", (String) null, contentValues) == -1) {
                C0389s0.l(y8);
                y8.f8421g.b(Y.u(str), "Failed to insert trigger URI (got -1). appId");
            }
        } catch (SQLiteException e9) {
            C0389s0.l(y8);
            y8.f8421g.c(Y.u(str), e9, "Error storing trigger URI. appId");
        }
    }

    public final void T(String str, E0 e0) {
        D.g(str);
        D.g(e0);
        m();
        n();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", e0.g());
        contentValues.put("consent_source", Integer.valueOf(e0.f8073b));
        L(contentValues);
    }

    public final void U(String str, E0 e0) {
        D.g(str);
        m();
        n();
        T(str, H(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("storage_consent_at_bundling", e0.g());
        L(contentValues);
    }

    public final E0 V(String str) {
        D.g(str);
        m();
        n();
        return E0.c(100, K("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}));
    }

    public final C0391t W(String str, C0529c1 c1Var, String str2) {
        C0391t M8 = M("events", str, c1Var.s());
        if (M8 == null) {
            C0389s0 s0Var = (C0389s0) this.f2148b;
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.j.c(Y.u(str), s0Var.j.a(str2), "Event aggregate wasn't created during raw event logging. appId, event");
            return new C0391t(str, c1Var.s(), 1, 1, 1, c1Var.u(), 0, (Long) null, (Long) null, (Long) null, (Boolean) null);
        }
        long j5 = M8.f8763e + 1;
        long j9 = M8.f8762d + 1;
        Long l5 = M8.f8766h;
        Long l7 = M8.f8767i;
        return new C0391t(M8.f8759a, M8.f8760b, M8.f8761c + 1, j9, j5, M8.f8764f, M8.f8765g, l5, l7, M8.j, M8.f8768k);
    }

    public final boolean X() {
        return ((C0389s0) this.f2148b).f8732a.getDatabasePath("google_app_measurement.db").exists();
    }

    /* JADX WARNING: Removed duplicated region for block: B:80:0x01f7  */
    /* JADX WARNING: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Y(java.lang.String r21, long r22, long r24, L1.c r26) {
        /*
            r20 = this;
            r1 = r20
            r2 = r26
            java.lang.Object r0 = r1.f2148b
            r3 = r0
            b3.s0 r3 = (b3.C0389s0) r3
            r20.m()
            r20.n()
            java.lang.String r0 = " order by rowid limit 1;"
            java.lang.String r4 = "select metadata_fingerprint from raw_events where app_id = ?"
            java.lang.String r5 = "app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;"
            java.lang.String r6 = "select app_id, metadata_fingerprint from raw_events where "
            r7 = 0
            android.database.sqlite.SQLiteDatabase r15 = r20.d0()     // Catch:{ SQLiteException -> 0x0039 }
            boolean r8 = android.text.TextUtils.isEmpty(r21)     // Catch:{ SQLiteException -> 0x0039 }
            r14 = 1
            java.lang.String r9 = ""
            r17 = -1
            r13 = 0
            if (r8 == 0) goto L_0x0085
            int r0 = (r24 > r17 ? 1 : (r24 == r17 ? 0 : -1))
            if (r0 == 0) goto L_0x003e
            java.lang.String r4 = java.lang.String.valueOf(r24)     // Catch:{ SQLiteException -> 0x0039 }
            java.lang.String r8 = java.lang.String.valueOf(r22)     // Catch:{ SQLiteException -> 0x0039 }
            java.lang.String[] r4 = new java.lang.String[]{r4, r8}     // Catch:{ SQLiteException -> 0x0039 }
            goto L_0x0046
        L_0x0039:
            r0 = move-exception
            r8 = r21
            goto L_0x01e4
        L_0x003e:
            java.lang.String r4 = java.lang.String.valueOf(r22)     // Catch:{ SQLiteException -> 0x0039 }
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch:{ SQLiteException -> 0x0039 }
        L_0x0046:
            if (r0 == 0) goto L_0x004a
            java.lang.String r9 = "rowid <= ? and "
        L_0x004a:
            int r0 = r9.length()     // Catch:{ SQLiteException -> 0x0039 }
            int r0 = r0 + 148
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x0039 }
            r8.<init>(r0)     // Catch:{ SQLiteException -> 0x0039 }
            r8.append(r6)     // Catch:{ SQLiteException -> 0x0039 }
            r8.append(r9)     // Catch:{ SQLiteException -> 0x0039 }
            r8.append(r5)     // Catch:{ SQLiteException -> 0x0039 }
            java.lang.String r0 = r8.toString()     // Catch:{ SQLiteException -> 0x0039 }
            android.database.Cursor r7 = r15.rawQuery(r0, r4)     // Catch:{ SQLiteException -> 0x0039 }
            boolean r0 = r7.moveToFirst()     // Catch:{ SQLiteException -> 0x0080 }
            if (r0 != 0) goto L_0x006e
            goto L_0x01f5
        L_0x006e:
            java.lang.String r4 = r7.getString(r13)     // Catch:{ SQLiteException -> 0x0080 }
            java.lang.String r0 = r7.getString(r14)     // Catch:{ SQLiteException -> 0x007d }
            r7.close()     // Catch:{ SQLiteException -> 0x007d }
            goto L_0x00ca
        L_0x007a:
            r0 = move-exception
            goto L_0x01fb
        L_0x007d:
            r0 = move-exception
            goto L_0x01e5
        L_0x0080:
            r0 = move-exception
            r4 = r21
            goto L_0x01e5
        L_0x0085:
            int r5 = (r24 > r17 ? 1 : (r24 == r17 ? 0 : -1))
            if (r5 == 0) goto L_0x0094
            java.lang.String r6 = java.lang.String.valueOf(r24)     // Catch:{ SQLiteException -> 0x0039 }
            r8 = r21
            java.lang.String[] r6 = new java.lang.String[]{r8, r6}     // Catch:{ SQLiteException -> 0x01e3 }
            goto L_0x009a
        L_0x0094:
            r8 = r21
            java.lang.String[] r6 = new java.lang.String[]{r21}     // Catch:{ SQLiteException -> 0x01e3 }
        L_0x009a:
            if (r5 == 0) goto L_0x009e
            java.lang.String r9 = " and rowid <= ?"
        L_0x009e:
            int r5 = r9.length()     // Catch:{ SQLiteException -> 0x01e3 }
            int r5 = r5 + 84
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x01e3 }
            r10.<init>(r5)     // Catch:{ SQLiteException -> 0x01e3 }
            r10.append(r4)     // Catch:{ SQLiteException -> 0x01e3 }
            r10.append(r9)     // Catch:{ SQLiteException -> 0x01e3 }
            r10.append(r0)     // Catch:{ SQLiteException -> 0x01e3 }
            java.lang.String r0 = r10.toString()     // Catch:{ SQLiteException -> 0x01e3 }
            android.database.Cursor r7 = r15.rawQuery(r0, r6)     // Catch:{ SQLiteException -> 0x01e3 }
            boolean r0 = r7.moveToFirst()     // Catch:{ SQLiteException -> 0x01e3 }
            if (r0 != 0) goto L_0x00c2
            goto L_0x01f5
        L_0x00c2:
            java.lang.String r0 = r7.getString(r13)     // Catch:{ SQLiteException -> 0x01e3 }
            r7.close()     // Catch:{ SQLiteException -> 0x01e3 }
            r4 = r8
        L_0x00ca:
            java.lang.String r9 = "raw_events_metadata"
            java.lang.String r5 = "metadata"
            java.lang.String[] r10 = new java.lang.String[]{r5}     // Catch:{ SQLiteException -> 0x007d }
            java.lang.String r11 = "app_id = ? and metadata_fingerprint = ?"
            java.lang.String[] r12 = new java.lang.String[]{r4, r0}     // Catch:{ SQLiteException -> 0x007d }
            java.lang.String r5 = "rowid"
            java.lang.String r16 = "2"
            r6 = 0
            r19 = 0
            r8 = r15
            r1 = 0
            r13 = r6
            r6 = 1
            r14 = r19
            r19 = r15
            r15 = r5
            android.database.Cursor r7 = r8.query(r9, r10, r11, r12, r13, r14, r15, r16)     // Catch:{ SQLiteException -> 0x007d }
            boolean r5 = r7.moveToFirst()     // Catch:{ SQLiteException -> 0x007d }
            if (r5 != 0) goto L_0x0104
            b3.Y r0 = r3.f8737f     // Catch:{ SQLiteException -> 0x007d }
            b3.C0389s0.l(r0)     // Catch:{ SQLiteException -> 0x007d }
            b3.W r0 = r0.f8421g     // Catch:{ SQLiteException -> 0x007d }
            java.lang.String r1 = "Raw event metadata record is missing. appId"
            b3.X r2 = b3.Y.u(r4)     // Catch:{ SQLiteException -> 0x007d }
            r0.b(r2, r1)     // Catch:{ SQLiteException -> 0x007d }
            goto L_0x01f5
        L_0x0104:
            byte[] r5 = r7.getBlob(r1)     // Catch:{ SQLiteException -> 0x007d }
            com.google.android.gms.internal.measurement.j1 r8 = com.google.android.gms.internal.measurement.C0569k1.U()     // Catch:{ IOException -> 0x01d1 }
            com.google.android.gms.internal.measurement.g2 r5 = b3.C0342c0.Z(r8, r5)     // Catch:{ IOException -> 0x01d1 }
            com.google.android.gms.internal.measurement.j1 r5 = (com.google.android.gms.internal.measurement.C0564j1) r5     // Catch:{ IOException -> 0x01d1 }
            com.google.android.gms.internal.measurement.h2 r5 = r5.e()     // Catch:{ IOException -> 0x01d1 }
            com.google.android.gms.internal.measurement.k1 r5 = (com.google.android.gms.internal.measurement.C0569k1) r5     // Catch:{ IOException -> 0x01d1 }
            boolean r8 = r7.moveToNext()     // Catch:{ SQLiteException -> 0x007d }
            if (r8 == 0) goto L_0x012e
            b3.Y r8 = r3.f8737f     // Catch:{ SQLiteException -> 0x007d }
            b3.C0389s0.l(r8)     // Catch:{ SQLiteException -> 0x007d }
            b3.W r8 = r8.j     // Catch:{ SQLiteException -> 0x007d }
            java.lang.String r9 = "Get multiple raw event metadata records, expected one. appId"
            b3.X r10 = b3.Y.u(r4)     // Catch:{ SQLiteException -> 0x007d }
            r8.b(r10, r9)     // Catch:{ SQLiteException -> 0x007d }
        L_0x012e:
            r7.close()     // Catch:{ SQLiteException -> 0x007d }
            r2.f3689b = r5     // Catch:{ SQLiteException -> 0x007d }
            int r5 = (r24 > r17 ? 1 : (r24 == r17 ? 0 : -1))
            if (r5 == 0) goto L_0x0144
            java.lang.String r5 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?"
            java.lang.String r8 = java.lang.String.valueOf(r24)     // Catch:{ SQLiteException -> 0x007d }
            java.lang.String[] r0 = new java.lang.String[]{r4, r0, r8}     // Catch:{ SQLiteException -> 0x007d }
        L_0x0141:
            r12 = r0
            r11 = r5
            goto L_0x014b
        L_0x0144:
            java.lang.String r5 = "app_id = ? and metadata_fingerprint = ?"
            java.lang.String[] r0 = new java.lang.String[]{r4, r0}     // Catch:{ SQLiteException -> 0x007d }
            goto L_0x0141
        L_0x014b:
            java.lang.String r9 = "raw_events"
            java.lang.String r0 = "rowid"
            java.lang.String r5 = "name"
            java.lang.String r8 = "timestamp"
            java.lang.String r10 = "data"
            java.lang.String[] r10 = new java.lang.String[]{r0, r5, r8, r10}     // Catch:{ SQLiteException -> 0x007d }
            java.lang.String r15 = "rowid"
            r13 = 0
            r14 = 0
            r16 = 0
            r8 = r19
            android.database.Cursor r7 = r8.query(r9, r10, r11, r12, r13, r14, r15, r16)     // Catch:{ SQLiteException -> 0x007d }
            boolean r0 = r7.moveToFirst()     // Catch:{ SQLiteException -> 0x007d }
            if (r0 == 0) goto L_0x01c0
        L_0x016b:
            long r8 = r7.getLong(r1)     // Catch:{ SQLiteException -> 0x007d }
            r0 = 3
            byte[] r0 = r7.getBlob(r0)     // Catch:{ SQLiteException -> 0x007d }
            com.google.android.gms.internal.measurement.b1 r5 = com.google.android.gms.internal.measurement.C0529c1.z()     // Catch:{ IOException -> 0x01a8 }
            com.google.android.gms.internal.measurement.g2 r0 = b3.C0342c0.Z(r5, r0)     // Catch:{ IOException -> 0x01a8 }
            com.google.android.gms.internal.measurement.b1 r0 = (com.google.android.gms.internal.measurement.C0524b1) r0     // Catch:{ IOException -> 0x01a8 }
            java.lang.String r5 = r7.getString(r6)     // Catch:{ SQLiteException -> 0x007d }
            r0.b()     // Catch:{ SQLiteException -> 0x007d }
            com.google.android.gms.internal.measurement.h2 r10 = r0.f13543b     // Catch:{ SQLiteException -> 0x007d }
            com.google.android.gms.internal.measurement.c1 r10 = (com.google.android.gms.internal.measurement.C0529c1) r10     // Catch:{ SQLiteException -> 0x007d }
            r10.F(r5)     // Catch:{ SQLiteException -> 0x007d }
            r5 = 2
            long r10 = r7.getLong(r5)     // Catch:{ SQLiteException -> 0x007d }
            r0.b()     // Catch:{ SQLiteException -> 0x007d }
            com.google.android.gms.internal.measurement.h2 r5 = r0.f13543b     // Catch:{ SQLiteException -> 0x007d }
            com.google.android.gms.internal.measurement.c1 r5 = (com.google.android.gms.internal.measurement.C0529c1) r5     // Catch:{ SQLiteException -> 0x007d }
            r5.G(r10)     // Catch:{ SQLiteException -> 0x007d }
            com.google.android.gms.internal.measurement.h2 r0 = r0.e()     // Catch:{ SQLiteException -> 0x007d }
            com.google.android.gms.internal.measurement.c1 r0 = (com.google.android.gms.internal.measurement.C0529c1) r0     // Catch:{ SQLiteException -> 0x007d }
            boolean r0 = r2.d(r8, r0)     // Catch:{ SQLiteException -> 0x007d }
            if (r0 != 0) goto L_0x01b9
            goto L_0x01f5
        L_0x01a8:
            r0 = move-exception
            b3.Y r5 = r3.f8737f     // Catch:{ SQLiteException -> 0x007d }
            b3.C0389s0.l(r5)     // Catch:{ SQLiteException -> 0x007d }
            b3.W r5 = r5.f8421g     // Catch:{ SQLiteException -> 0x007d }
            java.lang.String r8 = "Data loss. Failed to merge raw event. appId"
            b3.X r9 = b3.Y.u(r4)     // Catch:{ SQLiteException -> 0x007d }
            r5.c(r9, r0, r8)     // Catch:{ SQLiteException -> 0x007d }
        L_0x01b9:
            boolean r0 = r7.moveToNext()     // Catch:{ SQLiteException -> 0x007d }
            if (r0 != 0) goto L_0x016b
            goto L_0x01f5
        L_0x01c0:
            b3.Y r0 = r3.f8737f     // Catch:{ SQLiteException -> 0x007d }
            b3.C0389s0.l(r0)     // Catch:{ SQLiteException -> 0x007d }
            b3.W r0 = r0.j     // Catch:{ SQLiteException -> 0x007d }
            java.lang.String r1 = "Raw event data disappeared while in transaction. appId"
            b3.X r2 = b3.Y.u(r4)     // Catch:{ SQLiteException -> 0x007d }
            r0.b(r2, r1)     // Catch:{ SQLiteException -> 0x007d }
            goto L_0x01f5
        L_0x01d1:
            r0 = move-exception
            b3.Y r1 = r3.f8737f     // Catch:{ SQLiteException -> 0x007d }
            b3.C0389s0.l(r1)     // Catch:{ SQLiteException -> 0x007d }
            b3.W r1 = r1.f8421g     // Catch:{ SQLiteException -> 0x007d }
            java.lang.String r2 = "Data loss. Failed to merge raw event metadata. appId"
            b3.X r5 = b3.Y.u(r4)     // Catch:{ SQLiteException -> 0x007d }
            r1.c(r5, r0, r2)     // Catch:{ SQLiteException -> 0x007d }
            goto L_0x01f5
        L_0x01e3:
            r0 = move-exception
        L_0x01e4:
            r4 = r8
        L_0x01e5:
            b3.Y r1 = r3.f8737f     // Catch:{ all -> 0x007a }
            b3.C0389s0.l(r1)     // Catch:{ all -> 0x007a }
            b3.W r1 = r1.f8421g     // Catch:{ all -> 0x007a }
            java.lang.String r2 = "Data loss. Error selecting raw event. appId"
            b3.X r3 = b3.Y.u(r4)     // Catch:{ all -> 0x007a }
            r1.c(r3, r0, r2)     // Catch:{ all -> 0x007a }
        L_0x01f5:
            if (r7 == 0) goto L_0x01fa
            r7.close()
        L_0x01fa:
            return
        L_0x01fb:
            if (r7 == 0) goto L_0x0200
            r7.close()
        L_0x0200:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0377o.Y(java.lang.String, long, long, L1.c):void");
    }

    public final void a0() {
        n();
        d0().beginTransaction();
    }

    public final void b0() {
        n();
        d0().setTransactionSuccessful();
    }

    public final void c0() {
        n();
        d0().endTransaction();
    }

    public final SQLiteDatabase d0() {
        m();
        try {
            return this.f8678e.getWritableDatabase();
        } catch (SQLiteException e9) {
            Y y8 = ((C0389s0) this.f2148b).f8737f;
            C0389s0.l(y8);
            y8.j.b(e9, "Error opening database");
            throw e9;
        }
    }

    public final void e0(String str) {
        C0391t M8;
        O("events_snapshot", str);
        Cursor cursor = null;
        try {
            cursor = d0().query("events", (String[]) Collections.singletonList("name").toArray(new String[0]), "app_id=?", new String[]{str}, (String) null, (String) null, (String) null);
            if (cursor.moveToFirst()) {
                do {
                    String string = cursor.getString(0);
                    if (!(string == null || (M8 = M("events", str, string)) == null)) {
                        N("events_snapshot", M8);
                    }
                } while (cursor.moveToNext());
            }
        } catch (SQLiteException e9) {
            Y y8 = ((C0389s0) this.f2148b).f8737f;
            C0389s0.l(y8);
            y8.f8421g.c(Y.u(str), e9, "Error creating snapshot. appId");
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (cursor != null) {
            cursor.close();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00c1, code lost:
        if (r8 != null) goto L_0x005b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0059, code lost:
        if (r8 != null) goto L_0x005b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x005b, code lost:
        N("events", r8);
     */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00cb  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00d0 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f0(java.lang.String r20) {
        /*
            r19 = this;
            r1 = r19
            r2 = r20
            java.lang.String r3 = "events_snapshot"
            java.util.ArrayList r0 = new java.util.ArrayList
            java.lang.String r4 = "lifetime_count"
            java.lang.String r5 = "name"
            java.lang.String[] r4 = new java.lang.String[]{r5, r4}
            java.util.List r4 = java.util.Arrays.asList(r4)
            r0.<init>(r4)
            java.lang.String r4 = "events"
            java.lang.String r5 = "_f"
            b3.t r6 = r1.M(r4, r2, r5)
            java.lang.String r7 = "_v"
            b3.t r8 = r1.M(r4, r2, r7)
            r1.O(r4, r2)
            r9 = 0
            r10 = 0
            android.database.sqlite.SQLiteDatabase r11 = r19.d0()     // Catch:{ SQLiteException -> 0x009e, all -> 0x009b }
            java.lang.String r12 = "events_snapshot"
            java.lang.String[] r13 = new java.lang.String[r10]     // Catch:{ SQLiteException -> 0x009e, all -> 0x009b }
            java.lang.Object[] r0 = r0.toArray(r13)     // Catch:{ SQLiteException -> 0x009e, all -> 0x009b }
            r13 = r0
            java.lang.String[] r13 = (java.lang.String[]) r13     // Catch:{ SQLiteException -> 0x009e, all -> 0x009b }
            java.lang.String r14 = "app_id=?"
            java.lang.String[] r15 = new java.lang.String[]{r20}     // Catch:{ SQLiteException -> 0x009e, all -> 0x009b }
            r18 = 0
            r16 = 0
            r17 = 0
            android.database.Cursor r9 = r11.query(r12, r13, r14, r15, r16, r17, r18)     // Catch:{ SQLiteException -> 0x009e, all -> 0x009b }
            boolean r0 = r9.moveToFirst()     // Catch:{ SQLiteException -> 0x009e, all -> 0x009b }
            if (r0 != 0) goto L_0x0060
            r9.close()
            if (r6 == 0) goto L_0x0059
        L_0x0054:
            r1.N(r4, r6)
            goto L_0x00c4
        L_0x0059:
            if (r8 == 0) goto L_0x00c4
        L_0x005b:
            r1.N(r4, r8)
            goto L_0x00c4
        L_0x0060:
            r11 = 0
            r12 = 0
        L_0x0062:
            java.lang.String r0 = r9.getString(r10)     // Catch:{ SQLiteException -> 0x008e, all -> 0x008c }
            r13 = 1
            long r14 = r9.getLong(r13)     // Catch:{ SQLiteException -> 0x008e, all -> 0x008c }
            r16 = 1
            int r18 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r18 < 0) goto L_0x0080
            boolean r14 = r5.equals(r0)     // Catch:{ SQLiteException -> 0x008e, all -> 0x008c }
            if (r14 == 0) goto L_0x0079
            r11 = 1
            goto L_0x0080
        L_0x0079:
            boolean r14 = r7.equals(r0)     // Catch:{ SQLiteException -> 0x008e, all -> 0x008c }
            if (r14 == 0) goto L_0x0080
            r12 = 1
        L_0x0080:
            if (r0 == 0) goto L_0x0090
            b3.t r0 = r1.M(r3, r2, r0)     // Catch:{ SQLiteException -> 0x008e, all -> 0x008c }
            if (r0 == 0) goto L_0x0090
            r1.N(r4, r0)     // Catch:{ SQLiteException -> 0x008e, all -> 0x008c }
            goto L_0x0090
        L_0x008c:
            r0 = move-exception
            goto L_0x0097
        L_0x008e:
            r0 = move-exception
            goto L_0x0099
        L_0x0090:
            boolean r0 = r9.moveToNext()     // Catch:{ SQLiteException -> 0x008e, all -> 0x008c }
            if (r0 != 0) goto L_0x0062
            goto L_0x00b5
        L_0x0097:
            r10 = r11
            goto L_0x00c9
        L_0x0099:
            r10 = r11
            goto L_0x00a0
        L_0x009b:
            r0 = move-exception
            r12 = 0
            goto L_0x00c9
        L_0x009e:
            r0 = move-exception
            r12 = 0
        L_0x00a0:
            java.lang.Object r5 = r1.f2148b     // Catch:{ all -> 0x00c8 }
            b3.s0 r5 = (b3.C0389s0) r5     // Catch:{ all -> 0x00c8 }
            b3.Y r5 = r5.f8737f     // Catch:{ all -> 0x00c8 }
            b3.C0389s0.l(r5)     // Catch:{ all -> 0x00c8 }
            b3.W r5 = r5.f8421g     // Catch:{ all -> 0x00c8 }
            java.lang.String r7 = "Error querying snapshot. appId"
            b3.X r11 = b3.Y.u(r20)     // Catch:{ all -> 0x00c8 }
            r5.c(r11, r0, r7)     // Catch:{ all -> 0x00c8 }
            r11 = r10
        L_0x00b5:
            if (r9 == 0) goto L_0x00ba
            r9.close()
        L_0x00ba:
            if (r11 != 0) goto L_0x00bf
            if (r6 == 0) goto L_0x00bf
            goto L_0x0054
        L_0x00bf:
            if (r12 != 0) goto L_0x00c4
            if (r8 == 0) goto L_0x00c4
            goto L_0x005b
        L_0x00c4:
            r1.O(r3, r2)
            return
        L_0x00c8:
            r0 = move-exception
        L_0x00c9:
            if (r9 == 0) goto L_0x00ce
            r9.close()
        L_0x00ce:
            if (r10 != 0) goto L_0x00d7
            if (r6 != 0) goto L_0x00d3
            goto L_0x00d7
        L_0x00d3:
            r1.N(r4, r6)
            goto L_0x00de
        L_0x00d7:
            if (r12 != 0) goto L_0x00de
            if (r8 == 0) goto L_0x00de
            r1.N(r4, r8)
        L_0x00de:
            r1.O(r3, r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0377o.f0(java.lang.String):void");
    }

    public final void g0(String str, String str2) {
        D.d(str);
        D.d(str2);
        m();
        n();
        try {
            d0().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e9) {
            C0389s0 s0Var = (C0389s0) this.f2148b;
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.f8421g.d("Error deleting user property. appId", Y.u(str), s0Var.j.c(str2), e9);
        }
    }

    public final boolean h0(N1 n1) {
        m();
        n();
        String str = n1.f8290a;
        String str2 = n1.f8292c;
        N1 i02 = i0(str, str2);
        C0389s0 s0Var = (C0389s0) this.f2148b;
        String str3 = n1.f8291b;
        if (i02 == null) {
            if (P1.l0(str2)) {
                if (I("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{str}) >= ((long) Math.max(Math.min(s0Var.f8735d.u(str, H.f8141W), 100), 25))) {
                    return false;
                }
            } else if (!"_npa".equals(str2)) {
                long I5 = I("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{str, str3});
                s0Var.getClass();
                if (I5 >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", str3);
        contentValues.put("name", str2);
        contentValues.put("set_timestamp", Long.valueOf(n1.f8293d));
        Z(contentValues, n1.f8294e);
        try {
            if (d0().insertWithOnConflict("user_attributes", (String) null, contentValues, 5) != -1) {
                return true;
            }
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.f8421g.b(Y.u(str), "Failed to insert/update user property (got -1). appId");
            return true;
        } catch (SQLiteException e9) {
            Y y9 = s0Var.f8737f;
            C0389s0.l(y9);
            y9.f8421g.c(Y.u(str), e9, "Error storing user property. appId");
            return true;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0093  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final b3.N1 i0(java.lang.String r12, java.lang.String r13) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            I2.D.d(r12)
            I2.D.d(r13)
            r11.m()
            r11.n()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r11.d0()     // Catch:{ SQLiteException -> 0x0072, all -> 0x0070 }
            java.lang.String r3 = "user_attributes"
            java.lang.String r4 = "set_timestamp"
            java.lang.String r5 = "value"
            java.lang.String r6 = "origin"
            java.lang.String[] r4 = new java.lang.String[]{r4, r5, r6}     // Catch:{ SQLiteException -> 0x0072, all -> 0x0070 }
            java.lang.String r5 = "app_id=? and name=?"
            java.lang.String[] r6 = new java.lang.String[]{r12, r13}     // Catch:{ SQLiteException -> 0x0072, all -> 0x0070 }
            r9 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ SQLiteException -> 0x0072, all -> 0x0070 }
            boolean r3 = r2.moveToFirst()     // Catch:{ SQLiteException -> 0x0068 }
            if (r3 != 0) goto L_0x0035
            goto L_0x008b
        L_0x0035:
            r3 = 0
            long r8 = r2.getLong(r3)     // Catch:{ SQLiteException -> 0x0068 }
            r3 = 1
            java.lang.Object r10 = r11.z(r2, r3)     // Catch:{ SQLiteException -> 0x0068 }
            if (r10 != 0) goto L_0x0042
            goto L_0x008b
        L_0x0042:
            r3 = 2
            java.lang.String r6 = r2.getString(r3)     // Catch:{ SQLiteException -> 0x0068 }
            b3.N1 r3 = new b3.N1     // Catch:{ SQLiteException -> 0x0068 }
            r4 = r3
            r5 = r12
            r7 = r13
            r4.<init>(r5, r6, r7, r8, r10)     // Catch:{ SQLiteException -> 0x0068 }
            boolean r4 = r2.moveToNext()     // Catch:{ SQLiteException -> 0x0068 }
            if (r4 == 0) goto L_0x006a
            b3.Y r4 = r0.f8737f     // Catch:{ SQLiteException -> 0x0068 }
            b3.C0389s0.l(r4)     // Catch:{ SQLiteException -> 0x0068 }
            b3.W r4 = r4.f8421g     // Catch:{ SQLiteException -> 0x0068 }
            java.lang.String r5 = "Got multiple records for user property, expected one. appId"
            b3.X r6 = b3.Y.u(r12)     // Catch:{ SQLiteException -> 0x0068 }
            r4.b(r6, r5)     // Catch:{ SQLiteException -> 0x0068 }
            goto L_0x006a
        L_0x0066:
            r12 = move-exception
            goto L_0x006e
        L_0x0068:
            r3 = move-exception
            goto L_0x0075
        L_0x006a:
            r2.close()
            return r3
        L_0x006e:
            r1 = r2
            goto L_0x0091
        L_0x0070:
            r12 = move-exception
            goto L_0x0091
        L_0x0072:
            r2 = move-exception
            r3 = r2
            r2 = r1
        L_0x0075:
            b3.Y r4 = r0.f8737f     // Catch:{ all -> 0x0066 }
            b3.C0389s0.l(r4)     // Catch:{ all -> 0x0066 }
            b3.W r4 = r4.f8421g     // Catch:{ all -> 0x0066 }
            java.lang.String r5 = "Error querying user property. appId"
            b3.X r12 = b3.Y.u(r12)     // Catch:{ all -> 0x0066 }
            b3.T r0 = r0.j     // Catch:{ all -> 0x0066 }
            java.lang.String r13 = r0.c(r13)     // Catch:{ all -> 0x0066 }
            r4.d(r5, r12, r13, r3)     // Catch:{ all -> 0x0066 }
        L_0x008b:
            if (r2 == 0) goto L_0x0090
            r2.close()
        L_0x0090:
            return r1
        L_0x0091:
            if (r1 == 0) goto L_0x0096
            r1.close()
        L_0x0096:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0377o.i0(java.lang.String, java.lang.String):b3.N1");
    }

    public final List j0(String str) {
        List list;
        C0389s0 s0Var = (C0389s0) this.f2148b;
        D.d(str);
        m();
        n();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            s0Var.getClass();
            cursor = d0().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, (String) null, (String) null, "rowid", "1000");
            list = arrayList;
            if (cursor.moveToFirst()) {
                do {
                    String string = cursor.getString(0);
                    String string2 = cursor.getString(1);
                    if (string2 == null) {
                        string2 = "";
                    }
                    String str2 = string2;
                    long j5 = cursor.getLong(2);
                    Object z9 = z(cursor, 3);
                    if (z9 == null) {
                        Y y8 = s0Var.f8737f;
                        C0389s0.l(y8);
                        y8.f8421g.b(Y.u(str), "Read invalid user property value, ignoring it. appId");
                    } else {
                        arrayList.add(new N1(str, str2, string, j5, z9));
                    }
                } while (cursor.moveToNext());
                list = arrayList;
            }
        } catch (SQLiteException e9) {
            Y y9 = s0Var.f8737f;
            C0389s0.l(y9);
            y9.f8421g.c(Y.u(str), e9, "Error querying user properties. appId");
            list = Collections.emptyList();
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (cursor != null) {
            cursor.close();
        }
        return list;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        b3.C0389s0.l(r7);
        r7.f8421g.b(java.lang.Integer.valueOf(com.facebook.stetho.websocket.CloseCodes.NORMAL_CLOSURE), "Read more than the max allowed user properties, ignoring excess");
        r3 = r3;
     */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0123  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0129  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List k0(java.lang.String r23, java.lang.String r24, java.lang.String r25) {
        /*
            r22 = this;
            r1 = r22
            r0 = r25
            java.lang.Object r2 = r1.f2148b
            b3.s0 r2 = (b3.C0389s0) r2
            I2.D.d(r23)
            r22.m()
            r22.n()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.String r12 = "1001"
            java.lang.String r4 = "*"
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            r14 = 3
            r5.<init>(r14)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            r15 = r23
            r5.add(r15)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            java.lang.String r7 = "app_id=?"
            r6.<init>(r7)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            boolean r7 = android.text.TextUtils.isEmpty(r24)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            if (r7 != 0) goto L_0x0043
            r11 = r24
            r5.add(r11)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            java.lang.String r7 = " and origin=?"
            r6.append(r7)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            goto L_0x0045
        L_0x003d:
            r0 = move-exception
            goto L_0x0108
        L_0x0040:
            r0 = move-exception
            goto L_0x010a
        L_0x0043:
            r11 = r24
        L_0x0045:
            boolean r7 = android.text.TextUtils.isEmpty(r25)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            r10 = 1
            if (r7 != 0) goto L_0x006c
            java.lang.String r7 = java.lang.String.valueOf(r25)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            int r7 = r7.length()     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            int r7 = r7 + r10
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            r8.<init>(r7)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            r8.append(r0)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            r8.append(r4)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            java.lang.String r4 = r8.toString()     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            r5.add(r4)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            java.lang.String r4 = " and name glob ?"
            r6.append(r4)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
        L_0x006c:
            int r4 = r5.size()     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            java.lang.String[] r4 = new java.lang.String[r4]     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            java.lang.Object[] r4 = r5.toArray(r4)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            r8 = r4
            java.lang.String[] r8 = (java.lang.String[]) r8     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            android.database.sqlite.SQLiteDatabase r4 = r22.d0()     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            java.lang.String r5 = "user_attributes"
            java.lang.String r7 = "name"
            java.lang.String r9 = "set_timestamp"
            java.lang.String r10 = "value"
            java.lang.String r13 = "origin"
            java.lang.String[] r7 = new java.lang.String[]{r7, r9, r10, r13}     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            java.lang.String r9 = r6.toString()     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            java.lang.String r13 = "rowid"
            r2.getClass()     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            r10 = 0
            r18 = 0
            r6 = r7
            r7 = r9
            r9 = r10
            r14 = 1
            r10 = r18
            r11 = r13
            android.database.Cursor r13 = r4.query(r5, r6, r7, r8, r9, r10, r11, r12)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            boolean r4 = r13.moveToFirst()     // Catch:{ SQLiteException -> 0x0104 }
            if (r4 != 0) goto L_0x00aa
            goto L_0x0121
        L_0x00aa:
            r4 = r24
        L_0x00ac:
            int r5 = r3.size()     // Catch:{ SQLiteException -> 0x00c7 }
            r6 = 1000(0x3e8, float:1.401E-42)
            b3.Y r7 = r2.f8737f
            if (r5 < r6) goto L_0x00c9
            b3.C0389s0.l(r7)     // Catch:{ SQLiteException -> 0x00c7 }
            b3.W r0 = r7.f8421g     // Catch:{ SQLiteException -> 0x00c7 }
            java.lang.String r5 = "Read more than the max allowed user properties, ignoring excess"
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ SQLiteException -> 0x00c7 }
            r0.b(r6, r5)     // Catch:{ SQLiteException -> 0x00c7 }
            goto L_0x0121
        L_0x00c5:
            r0 = move-exception
            goto L_0x0127
        L_0x00c7:
            r0 = move-exception
            goto L_0x010d
        L_0x00c9:
            r5 = 0
            java.lang.String r18 = r13.getString(r5)     // Catch:{ SQLiteException -> 0x00c7 }
            long r19 = r13.getLong(r14)     // Catch:{ SQLiteException -> 0x00c7 }
            r5 = 2
            java.lang.Object r21 = r1.z(r13, r5)     // Catch:{ SQLiteException -> 0x00c7 }
            r5 = 3
            java.lang.String r4 = r13.getString(r5)     // Catch:{ SQLiteException -> 0x00c7 }
            if (r21 != 0) goto L_0x00ed
            b3.C0389s0.l(r7)     // Catch:{ SQLiteException -> 0x00c7 }
            b3.W r6 = r7.f8421g     // Catch:{ SQLiteException -> 0x00c7 }
            java.lang.String r7 = "(2)Read invalid user property value, ignoring it"
            b3.X r8 = b3.Y.u(r23)     // Catch:{ SQLiteException -> 0x00c7 }
            r6.d(r7, r8, r4, r0)     // Catch:{ SQLiteException -> 0x00c7 }
            goto L_0x00fa
        L_0x00ed:
            b3.N1 r6 = new b3.N1     // Catch:{ SQLiteException -> 0x00c7 }
            r15 = r6
            r16 = r23
            r17 = r4
            r15.<init>(r16, r17, r18, r19, r21)     // Catch:{ SQLiteException -> 0x00c7 }
            r3.add(r6)     // Catch:{ SQLiteException -> 0x00c7 }
        L_0x00fa:
            boolean r6 = r13.moveToNext()     // Catch:{ SQLiteException -> 0x00c7 }
            if (r6 != 0) goto L_0x0101
            goto L_0x0121
        L_0x0101:
            r15 = r23
            goto L_0x00ac
        L_0x0104:
            r0 = move-exception
            r4 = r24
            goto L_0x010d
        L_0x0108:
            r13 = 0
            goto L_0x0127
        L_0x010a:
            r4 = r24
            r13 = 0
        L_0x010d:
            b3.Y r2 = r2.f8737f     // Catch:{ all -> 0x00c5 }
            b3.C0389s0.l(r2)     // Catch:{ all -> 0x00c5 }
            b3.W r2 = r2.f8421g     // Catch:{ all -> 0x00c5 }
            java.lang.String r3 = "(2)Error querying user properties"
            b3.X r5 = b3.Y.u(r23)     // Catch:{ all -> 0x00c5 }
            r2.d(r3, r5, r4, r0)     // Catch:{ all -> 0x00c5 }
            java.util.List r3 = java.util.Collections.emptyList()     // Catch:{ all -> 0x00c5 }
        L_0x0121:
            if (r13 == 0) goto L_0x0126
            r13.close()
        L_0x0126:
            return r3
        L_0x0127:
            if (r13 == 0) goto L_0x012c
            r13.close()
        L_0x012c:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0377o.k0(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    public final boolean l0(C0347e eVar) {
        m();
        n();
        String str = eVar.f8538a;
        D.g(str);
        N1 i02 = i0(str, eVar.f8540c.f8281b);
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (i02 == null) {
            long I5 = I("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            s0Var.getClass();
            if (I5 >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", eVar.f8539b);
        contentValues.put("name", eVar.f8540c.f8281b);
        Object a3 = eVar.f8540c.a();
        D.g(a3);
        Z(contentValues, a3);
        contentValues.put("active", Boolean.valueOf(eVar.f8542e));
        contentValues.put("trigger_event_name", eVar.f8543f);
        contentValues.put("trigger_timeout", Long.valueOf(eVar.f8545h));
        P1 p12 = s0Var.f8740i;
        Y y8 = s0Var.f8737f;
        C0389s0.j(p12);
        contentValues.put("timed_out_event", P1.R(eVar.f8544g));
        contentValues.put("creation_timestamp", Long.valueOf(eVar.f8541d));
        C0389s0.j(s0Var.f8740i);
        contentValues.put("triggered_event", P1.R(eVar.f8546i));
        contentValues.put("triggered_timestamp", Long.valueOf(eVar.f8540c.f8282c));
        contentValues.put("time_to_live", Long.valueOf(eVar.j));
        contentValues.put("expired_event", P1.R(eVar.f8547k));
        try {
            if (d0().insertWithOnConflict("conditional_properties", (String) null, contentValues, 5) != -1) {
                return true;
            }
            C0389s0.l(y8);
            y8.f8421g.b(Y.u(str), "Failed to insert/update conditional user property (got -1)");
            return true;
        } catch (SQLiteException e9) {
            C0389s0.l(y8);
            y8.f8421g.c(Y.u(str), e9, "Error storing conditional user property");
            return true;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0112  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0118  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final b3.C0347e m0(java.lang.String r28, java.lang.String r29) {
        /*
            r27 = this;
            r1 = r27
            r8 = r29
            java.lang.Object r0 = r1.f2148b
            r9 = r0
            b3.s0 r9 = (b3.C0389s0) r9
            I2.D.d(r28)
            I2.D.d(r29)
            r27.m()
            r27.n()
            r10 = 0
            android.database.sqlite.SQLiteDatabase r11 = r27.d0()     // Catch:{ SQLiteException -> 0x00f8, all -> 0x00f6 }
            java.lang.String r12 = "conditional_properties"
            java.lang.String r13 = "origin"
            java.lang.String r14 = "value"
            java.lang.String r15 = "active"
            java.lang.String r16 = "trigger_event_name"
            java.lang.String r17 = "trigger_timeout"
            java.lang.String r18 = "timed_out_event"
            java.lang.String r19 = "creation_timestamp"
            java.lang.String r20 = "triggered_event"
            java.lang.String r21 = "triggered_timestamp"
            java.lang.String r22 = "time_to_live"
            java.lang.String r23 = "expired_event"
            java.lang.String[] r13 = new java.lang.String[]{r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23}     // Catch:{ SQLiteException -> 0x00f8, all -> 0x00f6 }
            java.lang.String r14 = "app_id=? and name=?"
            java.lang.String[] r15 = new java.lang.String[]{r28, r29}     // Catch:{ SQLiteException -> 0x00f8, all -> 0x00f6 }
            r18 = 0
            r16 = 0
            r17 = 0
            android.database.Cursor r11 = r11.query(r12, r13, r14, r15, r16, r17, r18)     // Catch:{ SQLiteException -> 0x00f8, all -> 0x00f6 }
            boolean r0 = r11.moveToFirst()     // Catch:{ SQLiteException -> 0x00ee }
            if (r0 != 0) goto L_0x004e
            goto L_0x0110
        L_0x004e:
            r0 = 0
            java.lang.String r2 = r11.getString(r0)     // Catch:{ SQLiteException -> 0x00ee }
            if (r2 != 0) goto L_0x0057
            java.lang.String r2 = ""
        L_0x0057:
            r14 = r2
            goto L_0x005c
        L_0x0059:
            r0 = move-exception
            goto L_0x00f4
        L_0x005c:
            r2 = 1
            java.lang.Object r5 = r1.z(r11, r2)     // Catch:{ SQLiteException -> 0x00ee }
            r3 = 2
            int r3 = r11.getInt(r3)     // Catch:{ SQLiteException -> 0x00ee }
            if (r3 == 0) goto L_0x006b
            r18 = 1
            goto L_0x006d
        L_0x006b:
            r18 = 0
        L_0x006d:
            r0 = 3
            java.lang.String r19 = r11.getString(r0)     // Catch:{ SQLiteException -> 0x00ee }
            r0 = 4
            long r21 = r11.getLong(r0)     // Catch:{ SQLiteException -> 0x00ee }
            b3.K1 r0 = r1.f8030c     // Catch:{ SQLiteException -> 0x00ee }
            b3.c0 r0 = r0.f8242g     // Catch:{ SQLiteException -> 0x00ee }
            b3.K1.S(r0)     // Catch:{ SQLiteException -> 0x00ee }
            r2 = 5
            byte[] r2 = r11.getBlob(r2)     // Catch:{ SQLiteException -> 0x00ee }
            android.os.Parcelable$Creator<b3.w> r3 = b3.C0397w.CREATOR     // Catch:{ SQLiteException -> 0x00ee }
            android.os.Parcelable r2 = r0.R(r2, r3)     // Catch:{ SQLiteException -> 0x00ee }
            r20 = r2
            b3.w r20 = (b3.C0397w) r20     // Catch:{ SQLiteException -> 0x00ee }
            r2 = 6
            long r16 = r11.getLong(r2)     // Catch:{ SQLiteException -> 0x00ee }
            b3.K1.S(r0)     // Catch:{ SQLiteException -> 0x00ee }
            r2 = 7
            byte[] r2 = r11.getBlob(r2)     // Catch:{ SQLiteException -> 0x00ee }
            android.os.Parcelable r2 = r0.R(r2, r3)     // Catch:{ SQLiteException -> 0x00ee }
            r23 = r2
            b3.w r23 = (b3.C0397w) r23     // Catch:{ SQLiteException -> 0x00ee }
            r2 = 8
            long r6 = r11.getLong(r2)     // Catch:{ SQLiteException -> 0x00ee }
            r2 = 9
            long r24 = r11.getLong(r2)     // Catch:{ SQLiteException -> 0x00ee }
            b3.K1.S(r0)     // Catch:{ SQLiteException -> 0x00ee }
            r2 = 10
            byte[] r2 = r11.getBlob(r2)     // Catch:{ SQLiteException -> 0x00ee }
            android.os.Parcelable r0 = r0.R(r2, r3)     // Catch:{ SQLiteException -> 0x00ee }
            r26 = r0
            b3.w r26 = (b3.C0397w) r26     // Catch:{ SQLiteException -> 0x00ee }
            b3.M1 r15 = new b3.M1     // Catch:{ SQLiteException -> 0x00ee }
            r2 = r15
            r3 = r6
            r6 = r29
            r7 = r14
            r2.<init>(r3, r5, r6, r7)     // Catch:{ SQLiteException -> 0x00ee }
            b3.e r0 = new b3.e     // Catch:{ SQLiteException -> 0x00ee }
            r12 = r0
            r13 = r28
            r12.<init>(r13, r14, r15, r16, r18, r19, r20, r21, r23, r24, r26)     // Catch:{ SQLiteException -> 0x00ee }
            boolean r2 = r11.moveToNext()     // Catch:{ SQLiteException -> 0x00ee }
            if (r2 == 0) goto L_0x00f0
            b3.Y r2 = r9.f8737f     // Catch:{ SQLiteException -> 0x00ee }
            b3.C0389s0.l(r2)     // Catch:{ SQLiteException -> 0x00ee }
            b3.W r2 = r2.f8421g     // Catch:{ SQLiteException -> 0x00ee }
            java.lang.String r3 = "Got multiple records for conditional property, expected one"
            b3.X r4 = b3.Y.u(r28)     // Catch:{ SQLiteException -> 0x00ee }
            b3.T r5 = r9.j     // Catch:{ SQLiteException -> 0x00ee }
            java.lang.String r5 = r5.c(r8)     // Catch:{ SQLiteException -> 0x00ee }
            r2.c(r4, r5, r3)     // Catch:{ SQLiteException -> 0x00ee }
            goto L_0x00f0
        L_0x00ee:
            r0 = move-exception
            goto L_0x00fa
        L_0x00f0:
            r11.close()
            return r0
        L_0x00f4:
            r10 = r11
            goto L_0x0116
        L_0x00f6:
            r0 = move-exception
            goto L_0x0116
        L_0x00f8:
            r0 = move-exception
            r11 = r10
        L_0x00fa:
            b3.Y r2 = r9.f8737f     // Catch:{ all -> 0x0059 }
            b3.C0389s0.l(r2)     // Catch:{ all -> 0x0059 }
            b3.W r2 = r2.f8421g     // Catch:{ all -> 0x0059 }
            java.lang.String r3 = "Error querying conditional property"
            b3.X r4 = b3.Y.u(r28)     // Catch:{ all -> 0x0059 }
            b3.T r5 = r9.j     // Catch:{ all -> 0x0059 }
            java.lang.String r5 = r5.c(r8)     // Catch:{ all -> 0x0059 }
            r2.d(r3, r4, r5, r0)     // Catch:{ all -> 0x0059 }
        L_0x0110:
            if (r11 == 0) goto L_0x0115
            r11.close()
        L_0x0115:
            return r10
        L_0x0116:
            if (r10 == 0) goto L_0x011b
            r10.close()
        L_0x011b:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0377o.m0(java.lang.String, java.lang.String):b3.e");
    }

    public final void n0(String str, String str2) {
        D.d(str);
        D.d(str2);
        m();
        n();
        try {
            d0().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e9) {
            C0389s0 s0Var = (C0389s0) this.f2148b;
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.f8421g.d("Error deleting conditional property", Y.u(str), s0Var.j.c(str2), e9);
        }
    }

    public final List o0(String str, String str2, String str3) {
        D.d(str);
        m();
        n();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb.append(" and name glob ?");
        }
        return p0(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final List p0(String str, String[] strArr) {
        List list;
        boolean z9;
        C0389s0 s0Var = (C0389s0) this.f2148b;
        m();
        n();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            s0Var.getClass();
            cursor = d0().query("conditional_properties", new String[]{"app_id", "origin", "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, str, strArr, (String) null, (String) null, "rowid", "1001");
            list = arrayList;
            if (cursor.moveToFirst()) {
                while (true) {
                    if (arrayList.size() < 1000) {
                        String string = cursor.getString(0);
                        String string2 = cursor.getString(1);
                        String string3 = cursor.getString(2);
                        Object z10 = z(cursor, 3);
                        if (cursor.getInt(4) != 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        String string4 = cursor.getString(5);
                        long j5 = cursor.getLong(6);
                        C0342c0 c0Var = this.f8030c.f8242g;
                        K1.S(c0Var);
                        byte[] blob = cursor.getBlob(7);
                        Parcelable.Creator<C0397w> creator = C0397w.CREATOR;
                        long j9 = cursor.getLong(8);
                        K1.S(c0Var);
                        long j10 = cursor.getLong(10);
                        long j11 = cursor.getLong(11);
                        K1.S(c0Var);
                        arrayList.add(new C0347e(string, string2, new M1(j10, z10, string3, string2), j9, z9, string4, (C0397w) c0Var.R(blob, creator), j5, (C0397w) c0Var.R(cursor.getBlob(9), creator), j11, (C0397w) c0Var.R(cursor.getBlob(12), creator)));
                        if (!cursor.moveToNext()) {
                            list = arrayList;
                            break;
                        }
                    } else {
                        Y y8 = s0Var.f8737f;
                        C0389s0.l(y8);
                        y8.f8421g.b(Integer.valueOf(CloseCodes.NORMAL_CLOSURE), "Read more than the max allowed conditional properties, ignoring extra");
                        list = arrayList;
                        break;
                    }
                }
            }
        } catch (SQLiteException e9) {
            Y y9 = s0Var.f8737f;
            C0389s0.l(y9);
            y9.f8421g.b(e9, "Error querying conditional user property value");
            list = Collections.emptyList();
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (cursor != null) {
            cursor.close();
        }
        return list;
    }

    public final long q(String str, C0559i1 i1Var, String str2, Map map, X0 x02, Long l5) {
        int delete;
        String str3 = str;
        Long l7 = l5;
        m();
        n();
        D.g(i1Var);
        D.d(str);
        m();
        n();
        boolean X2 = X();
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (X2) {
            K1 k12 = this.f8030c;
            long a3 = k12.f8244i.f8701g.a();
            s0Var.f8741k.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - a3) > ((Long) H.f8124N.a((Object) null)).longValue()) {
                k12.f8244i.f8701g.b(elapsedRealtime);
                m();
                n();
                boolean X7 = X();
                Y y8 = s0Var.f8737f;
                if (X7 && (delete = d0().delete("upload_queue", Q(), new String[0])) > 0) {
                    C0389s0.l(y8);
                    y8.f8428o.b(Integer.valueOf(delete), "Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted");
                }
                D.d(str);
                m();
                n();
                try {
                    int u9 = s0Var.f8735d.u(str3, H.f8098A);
                    if (u9 > 0) {
                        d0().delete("upload_queue", "rowid in (SELECT rowid FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?)", new String[]{str3, String.valueOf(u9)});
                    }
                } catch (SQLiteException e9) {
                    C0389s0.l(y8);
                    y8.f8421g.c(Y.u(str), e9, "Error deleting over the limit queued batches. appId");
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str4 = (String) entry.getKey();
            String str5 = (String) entry.getValue();
            StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str5).length());
            sb.append(str4);
            sb.append("=");
            sb.append(str5);
            arrayList.add(sb.toString());
        }
        byte[] a7 = i1Var.a();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str3);
        contentValues.put("measurement_batch", a7);
        contentValues.put("upload_uri", str2);
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            while (true) {
                sb2.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb2.append("\r\n");
            }
        }
        contentValues.put("upload_headers", sb2.toString());
        contentValues.put("upload_type", Integer.valueOf(x02.f8417a));
        a aVar = s0Var.f8741k;
        Y y9 = s0Var.f8737f;
        aVar.getClass();
        contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("retry_count", 0);
        if (l7 != null) {
            contentValues.put("associated_row_id", l7);
        }
        try {
            long insert = d0().insert("upload_queue", (String) null, contentValues);
            if (insert != -1) {
                return insert;
            }
            C0389s0.l(y9);
            y9.f8421g.b(str3, "Failed to insert MeasurementBatch (got -1) to upload_queue. appId");
            return -1;
        } catch (SQLiteException e10) {
            C0389s0.l(y9);
            y9.f8421g.c(str3, e10, "Error storing MeasurementBatch to upload_queue. appId");
            return -1;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:125:0x03eb  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x03f4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final b3.C0345d0 q0(java.lang.String r53) {
        /*
            r52 = this;
            r1 = r52
            r2 = r53
            java.lang.Object r3 = r1.f2148b
            b3.s0 r3 = (b3.C0389s0) r3
            I2.D.d(r53)
            r52.m()
            r52.n()
            r4 = 0
            android.database.sqlite.SQLiteDatabase r5 = r52.d0()     // Catch:{ SQLiteException -> 0x03d6, all -> 0x03d3 }
            java.lang.String r6 = "apps"
            java.lang.String r7 = "app_instance_id"
            java.lang.String r8 = "gmp_app_id"
            java.lang.String r9 = "resettable_device_id_hash"
            java.lang.String r10 = "last_bundle_index"
            java.lang.String r11 = "last_bundle_start_timestamp"
            java.lang.String r12 = "last_bundle_end_timestamp"
            java.lang.String r13 = "app_version"
            java.lang.String r14 = "app_store"
            java.lang.String r15 = "gmp_version"
            java.lang.String r16 = "dev_cert_hash"
            java.lang.String r17 = "measurement_enabled"
            java.lang.String r18 = "day"
            java.lang.String r19 = "daily_public_events_count"
            java.lang.String r20 = "daily_events_count"
            java.lang.String r21 = "daily_conversions_count"
            java.lang.String r22 = "config_fetched_time"
            java.lang.String r23 = "failed_config_fetch_time"
            java.lang.String r24 = "app_version_int"
            java.lang.String r25 = "firebase_instance_id"
            java.lang.String r26 = "daily_error_events_count"
            java.lang.String r27 = "daily_realtime_events_count"
            java.lang.String r28 = "health_monitor_sample"
            java.lang.String r29 = "android_id"
            java.lang.String r30 = "adid_reporting_enabled"
            java.lang.String r31 = "admob_app_id"
            java.lang.String r32 = "dynamite_version"
            java.lang.String r33 = "safelisted_events"
            java.lang.String r34 = "ga_app_id"
            java.lang.String r35 = "session_stitching_token"
            java.lang.String r36 = "sgtm_upload_enabled"
            java.lang.String r37 = "target_os_version"
            java.lang.String r38 = "session_stitching_token_hash"
            java.lang.String r39 = "ad_services_version"
            java.lang.String r40 = "unmatched_first_open_without_ad_id"
            java.lang.String r41 = "npa_metadata_value"
            java.lang.String r42 = "attribution_eligibility_status"
            java.lang.String r43 = "sgtm_preview_key"
            java.lang.String r44 = "dma_consent_state"
            java.lang.String r45 = "daily_realtime_dcu_count"
            java.lang.String r46 = "bundle_delivery_index"
            java.lang.String r47 = "serialized_npa_metadata"
            java.lang.String r48 = "unmatched_pfo"
            java.lang.String r49 = "unmatched_uwa"
            java.lang.String r50 = "ad_campaign_info"
            java.lang.String r51 = "client_upload_eligibility"
            java.lang.String[] r7 = new java.lang.String[]{r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51}     // Catch:{ SQLiteException -> 0x03d6, all -> 0x03d3 }
            java.lang.String r8 = "app_id=?"
            java.lang.String[] r9 = new java.lang.String[]{r53}     // Catch:{ SQLiteException -> 0x03d6, all -> 0x03d3 }
            r12 = 0
            r10 = 0
            r11 = 0
            android.database.Cursor r5 = r5.query(r6, r7, r8, r9, r10, r11, r12)     // Catch:{ SQLiteException -> 0x03d6, all -> 0x03d3 }
            boolean r6 = r5.moveToFirst()     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r6 != 0) goto L_0x008b
            goto L_0x03e9
        L_0x008b:
            b3.d0 r6 = new b3.d0     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.K1 r7 = r1.f8030c     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.s0 r8 = r7.f8246l     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.<init>(r8, r2)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.s0 r8 = r6.f8507a     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.E0 r9 = r7.b(r2)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.D0 r10 = b3.D0.ANALYTICS_STORAGE     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            boolean r9 = r9.i(r10)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r11 = 0
            if (r9 == 0) goto L_0x00af
            java.lang.String r9 = r5.getString(r11)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.F(r9)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            goto L_0x00af
        L_0x00ab:
            r0 = move-exception
        L_0x00ac:
            r2 = r0
            goto L_0x03d1
        L_0x00af:
            r9 = 1
            java.lang.String r12 = r5.getString(r9)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.H(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.E0 r12 = r7.b(r2)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.D0 r13 = b3.D0.AD_STORAGE     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            boolean r12 = r12.i(r13)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r12 == 0) goto L_0x00cb
            r12 = 2
            java.lang.String r12 = r5.getString(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.I(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
        L_0x00cb:
            r12 = 3
            long r12 = r5.getLong(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.e(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = 4
            long r12 = r5.getLong(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.L(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = 5
            long r12 = r5.getLong(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.M(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = 6
            java.lang.String r12 = r5.getString(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.O(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = 7
            java.lang.String r12 = r5.getString(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.R(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = 8
            long r12 = r5.getLong(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.S(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = 9
            long r12 = r5.getLong(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.a(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = 10
            boolean r13 = r5.isNull(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r13 != 0) goto L_0x0113
            int r12 = r5.getInt(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r12 == 0) goto L_0x0115
        L_0x0113:
            r12 = 1
            goto L_0x0116
        L_0x0115:
            r12 = 0
        L_0x0116:
            r6.d(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = 11
            long r12 = r5.getLong(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.i(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = 12
            long r12 = r5.getLong(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.j(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = 13
            long r12 = r5.getLong(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.k(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = 14
            long r12 = r5.getLong(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.l(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = 15
            long r12 = r5.getLong(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.f(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = 16
            long r12 = r5.getLong(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.g(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = 17
            boolean r13 = r5.isNull(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r13 == 0) goto L_0x015b
            r12 = -2147483648(0xffffffff80000000, double:NaN)
            goto L_0x0160
        L_0x015b:
            int r12 = r5.getInt(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            long r12 = (long) r12     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
        L_0x0160:
            r6.Q(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = 18
            java.lang.String r12 = r5.getString(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.K(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = 19
            long r12 = r5.getLong(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.n(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = 20
            long r12 = r5.getLong(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.m(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = 21
            java.lang.String r12 = r5.getString(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.v(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = 23
            boolean r13 = r5.isNull(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r13 != 0) goto L_0x0195
            int r12 = r5.getInt(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r12 == 0) goto L_0x0197
        L_0x0195:
            r12 = 1
            goto L_0x0198
        L_0x0197:
            r12 = 0
        L_0x0198:
            b3.p0 r13 = r8.f8738g     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.C0389s0.l(r13)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r13.m()     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            boolean r13 = r6.Q     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            boolean r14 = r6.f8521p     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r14 == r12) goto L_0x01a8
            r14 = 1
            goto L_0x01a9
        L_0x01a8:
            r14 = 0
        L_0x01a9:
            r13 = r13 | r14
            r6.Q = r13     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.f8521p = r12     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = 25
            boolean r13 = r5.isNull(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r13 == 0) goto L_0x01b9
            r12 = 0
            goto L_0x01bd
        L_0x01b9:
            long r12 = r5.getLong(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
        L_0x01bd:
            r6.c(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = 26
            boolean r13 = r5.isNull(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r13 != 0) goto L_0x01da
            java.lang.String r12 = r5.getString(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            java.lang.String r13 = ","
            r14 = -1
            java.lang.String[] r12 = r12.split(r13, r14)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            java.util.List r12 = java.util.Arrays.asList(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.x(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
        L_0x01da:
            b3.E0 r7 = r7.b(r2)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            boolean r7 = r7.i(r10)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r7 == 0) goto L_0x0206
            r7 = 28
            java.lang.String r7 = r5.getString(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.p0 r10 = r8.f8738g     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.C0389s0.l(r10)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r10.m()     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            boolean r10 = r6.Q     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            java.lang.String r12 = r6.f8525t     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            boolean r12 = java.util.Objects.equals(r12, r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = r12 ^ r9
            r10 = r10 | r12
            r6.Q = r10     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.f8525t = r7     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            goto L_0x0206
        L_0x0201:
            r6 = r0
            goto L_0x03d9
        L_0x0204:
            r0 = move-exception
            goto L_0x0201
        L_0x0206:
            r7 = 29
            boolean r10 = r5.isNull(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r10 != 0) goto L_0x0216
            int r7 = r5.getInt(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r7 == 0) goto L_0x0216
            r7 = 1
            goto L_0x0217
        L_0x0216:
            r7 = 0
        L_0x0217:
            b3.p0 r10 = r8.f8738g     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.C0389s0.l(r10)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r10.m()     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            boolean r10 = r6.Q     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            boolean r12 = r6.f8526u     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r12 == r7) goto L_0x0227
            r12 = 1
            goto L_0x0228
        L_0x0227:
            r12 = 0
        L_0x0228:
            r10 = r10 | r12
            r6.Q = r10     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.f8526u = r7     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r7 = 39
            long r12 = r5.getLong(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.r(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r7 = 36
            java.lang.String r7 = r5.getString(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.p0 r10 = r8.f8738g     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.C0389s0.l(r10)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r10.m()     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            boolean r10 = r6.Q     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            java.lang.String r12 = r6.f8491C     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r12 == r7) goto L_0x024c
            r12 = 1
            goto L_0x024d
        L_0x024c:
            r12 = 0
        L_0x024d:
            r10 = r10 | r12
            r6.Q = r10     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.f8491C = r7     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r7 = 30
            long r12 = r5.getLong(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.z(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r7 = 31
            long r12 = r5.getLong(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.A(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            com.google.android.gms.internal.measurement.M3.a()     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.g r7 = r3.f8735d     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.G r10 = b3.H.f8130Q0     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            boolean r7 = r7.w(r2, r10)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r7 == 0) goto L_0x0296
            r7 = 32
            int r7 = r5.getInt(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.p0 r10 = r8.f8738g     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.C0389s0.l(r10)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r10.m()     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            boolean r10 = r6.Q     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            int r12 = r6.x     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r12 == r7) goto L_0x0287
            r12 = 1
            goto L_0x0288
        L_0x0287:
            r12 = 0
        L_0x0288:
            r10 = r10 | r12
            r6.Q = r10     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.x = r7     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r7 = 35
            long r12 = r5.getLong(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.B(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
        L_0x0296:
            r7 = 33
            boolean r10 = r5.isNull(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r10 != 0) goto L_0x02a6
            int r7 = r5.getInt(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r7 == 0) goto L_0x02a6
            r7 = 1
            goto L_0x02a7
        L_0x02a6:
            r7 = 0
        L_0x02a7:
            b3.p0 r10 = r8.f8738g     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.C0389s0.l(r10)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r10.m()     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            boolean r10 = r6.Q     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            boolean r12 = r6.f8529y     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r12 == r7) goto L_0x02b7
            r12 = 1
            goto L_0x02b8
        L_0x02b7:
            r12 = 0
        L_0x02b8:
            r10 = r10 | r12
            r6.Q = r10     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.f8529y = r7     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r7 = 34
            boolean r10 = r5.isNull(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r10 == 0) goto L_0x02c7
            r7 = r4
            goto L_0x02d4
        L_0x02c7:
            int r7 = r5.getInt(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r7 == 0) goto L_0x02cf
            r7 = 1
            goto L_0x02d0
        L_0x02cf:
            r7 = 0
        L_0x02d0:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
        L_0x02d4:
            b3.p0 r10 = r8.f8738g     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.C0389s0.l(r10)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r10.m()     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            boolean r10 = r6.Q     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            java.lang.Boolean r12 = r6.f8522q     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            boolean r12 = java.util.Objects.equals(r12, r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = r12 ^ r9
            r10 = r10 | r12
            r6.Q = r10     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.f8522q = r7     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r7 = 37
            int r7 = r5.getInt(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.p(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r7 = 38
            int r7 = r5.getInt(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.q(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r7 = 40
            boolean r10 = r5.isNull(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r10 == 0) goto L_0x0307
            java.lang.String r7 = ""
            goto L_0x030e
        L_0x0307:
            java.lang.String r7 = r5.getString(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            I2.D.g(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
        L_0x030e:
            b3.p0 r10 = r8.f8738g     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.C0389s0.l(r10)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r10.m()     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            boolean r10 = r6.Q     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            java.lang.String r12 = r6.f8495G     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r12 == r7) goto L_0x031e
            r12 = 1
            goto L_0x031f
        L_0x031e:
            r12 = 0
        L_0x031f:
            r10 = r10 | r12
            r6.Q = r10     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.f8495G = r7     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r7 = 41
            boolean r10 = r5.isNull(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r10 != 0) goto L_0x034a
            long r12 = r5.getLong(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            java.lang.Long r7 = java.lang.Long.valueOf(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.p0 r10 = r8.f8738g     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.C0389s0.l(r10)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r10.m()     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            boolean r10 = r6.Q     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            java.lang.Long r12 = r6.f8530z     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            boolean r12 = java.util.Objects.equals(r12, r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = r12 ^ r9
            r10 = r10 | r12
            r6.Q = r10     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.f8530z = r7     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
        L_0x034a:
            r7 = 42
            boolean r10 = r5.isNull(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r10 != 0) goto L_0x0370
            long r12 = r5.getLong(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            java.lang.Long r7 = java.lang.Long.valueOf(r12)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.p0 r10 = r8.f8738g     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.C0389s0.l(r10)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r10.m()     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            boolean r10 = r6.Q     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            java.lang.Long r12 = r6.f8489A     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            boolean r12 = java.util.Objects.equals(r12, r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r12 = r12 ^ r9
            r10 = r10 | r12
            r6.Q = r10     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.f8489A = r7     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
        L_0x0370:
            r7 = 43
            byte[] r7 = r5.getBlob(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.p0 r10 = r8.f8738g     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.C0389s0.l(r10)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r10.m()     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            boolean r10 = r6.Q     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            byte[] r12 = r6.f8496H     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r12 == r7) goto L_0x0386
            r12 = 1
            goto L_0x0387
        L_0x0386:
            r12 = 0
        L_0x0387:
            r10 = r10 | r12
            r6.Q = r10     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.f8496H = r7     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r7 = 44
            boolean r10 = r5.isNull(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r10 != 0) goto L_0x03ad
            int r7 = r5.getInt(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.p0 r10 = r8.f8738g     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.C0389s0.l(r10)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r10.m()     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            boolean r10 = r6.Q     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            int r12 = r6.f8497I     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r12 == r7) goto L_0x03a7
            goto L_0x03a8
        L_0x03a7:
            r9 = 0
        L_0x03a8:
            r9 = r9 | r10
            r6.Q = r9     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.f8497I = r7     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
        L_0x03ad:
            b3.p0 r7 = r8.f8738g     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.C0389s0.l(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r7.m()     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r6.Q = r11     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            boolean r7 = r5.moveToNext()     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            if (r7 == 0) goto L_0x03cd
            b3.Y r7 = r3.f8737f     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.C0389s0.l(r7)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            b3.W r7 = r7.f8421g     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            java.lang.String r8 = "Got multiple records for app, expected one. appId"
            b3.X r9 = b3.Y.u(r53)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
            r7.b(r9, r8)     // Catch:{ SQLiteException -> 0x0204, all -> 0x00ab }
        L_0x03cd:
            r5.close()
            return r6
        L_0x03d1:
            r4 = r5
            goto L_0x03f2
        L_0x03d3:
            r0 = move-exception
            r2 = r0
            goto L_0x03f2
        L_0x03d6:
            r0 = move-exception
            r6 = r0
            r5 = r4
        L_0x03d9:
            b3.Y r3 = r3.f8737f     // Catch:{ all -> 0x03ef }
            b3.C0389s0.l(r3)     // Catch:{ all -> 0x03ef }
            b3.W r3 = r3.f8421g     // Catch:{ all -> 0x03ef }
            java.lang.String r7 = "Error querying app. appId"
            b3.X r2 = b3.Y.u(r53)     // Catch:{ all -> 0x03ef }
            r3.c(r2, r6, r7)     // Catch:{ all -> 0x03ef }
        L_0x03e9:
            if (r5 == 0) goto L_0x03ee
            r5.close()
        L_0x03ee:
            return r4
        L_0x03ef:
            r0 = move-exception
            goto L_0x00ac
        L_0x03f2:
            if (r4 == 0) goto L_0x03f7
            r4.close()
        L_0x03f7:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0377o.q0(java.lang.String):b3.d0");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v3, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v4, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: java.util.ArrayList} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00e0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List r(java.lang.String r19, b3.D1 r20, int r21) {
        /*
            r18 = this;
            I2.D.d(r19)
            r18.m()
            r18.n()
            java.lang.String r0 = " AND NOT "
            java.lang.String r1 = "app_id=?"
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r18.d0()     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            java.lang.String r4 = "upload_queue"
            java.lang.String r5 = "rowId"
            java.lang.String r6 = "app_id"
            java.lang.String r7 = "measurement_batch"
            java.lang.String r8 = "upload_uri"
            java.lang.String r9 = "upload_headers"
            java.lang.String r10 = "upload_type"
            java.lang.String r11 = "retry_count"
            java.lang.String r12 = "creation_timestamp"
            java.lang.String r13 = "associated_row_id"
            java.lang.String r14 = "last_upload_timestamp"
            java.lang.String[] r5 = new java.lang.String[]{r5, r6, r7, r8, r9, r10, r11, r12, r13, r14}     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r6 = r20
            java.util.ArrayList r6 = r6.f8070a     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            java.lang.String r6 = R(r6)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            java.lang.String r7 = r18.Q()     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            int r8 = r6.length()     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            int r8 = r8 + 17
            int r9 = r7.length()     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            int r8 = r8 + r9
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r9.<init>(r8)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r9.append(r1)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r9.append(r6)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r9.append(r0)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r9.append(r7)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            java.lang.String r6 = r9.toString()     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            java.lang.String[] r7 = new java.lang.String[]{r19}     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            java.lang.String r10 = "creation_timestamp ASC"
            if (r21 <= 0) goto L_0x0066
            java.lang.String r0 = java.lang.String.valueOf(r21)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r11 = r0
            goto L_0x0067
        L_0x0066:
            r11 = r2
        L_0x0067:
            r8 = 0
            r9 = 0
            android.database.Cursor r2 = r3.query(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r0.<init>()     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
        L_0x0072:
            boolean r1 = r2.moveToNext()     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            if (r1 == 0) goto L_0x00b9
            r1 = 0
            long r5 = r2.getLong(r1)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r1 = 2
            byte[] r7 = r2.getBlob(r1)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r1 = 3
            java.lang.String r8 = r2.getString(r1)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r1 = 4
            java.lang.String r9 = r2.getString(r1)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r1 = 5
            int r10 = r2.getInt(r1)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r1 = 6
            int r11 = r2.getInt(r1)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r1 = 7
            long r12 = r2.getLong(r1)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r1 = 8
            long r14 = r2.getLong(r1)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r1 = 9
            long r16 = r2.getLong(r1)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r3 = r18
            r4 = r19
            b3.L1 r1 = r3.P(r4, r5, r7, r8, r9, r10, r11, r12, r14, r16)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            if (r1 == 0) goto L_0x0072
            r0.add(r1)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            goto L_0x0072
        L_0x00b5:
            r0 = move-exception
            goto L_0x00bc
        L_0x00b7:
            r0 = move-exception
            goto L_0x00bf
        L_0x00b9:
            r1 = r18
            goto L_0x00d7
        L_0x00bc:
            r1 = r18
            goto L_0x00de
        L_0x00bf:
            r1 = r18
            java.lang.Object r3 = r1.f2148b     // Catch:{ all -> 0x00dd }
            b3.s0 r3 = (b3.C0389s0) r3     // Catch:{ all -> 0x00dd }
            b3.Y r3 = r3.f8737f     // Catch:{ all -> 0x00dd }
            b3.C0389s0.l(r3)     // Catch:{ all -> 0x00dd }
            b3.W r3 = r3.f8421g     // Catch:{ all -> 0x00dd }
            java.lang.String r4 = "Error to querying MeasurementBatch from upload_queue. appId"
            r5 = r19
            r3.c(r5, r0, r4)     // Catch:{ all -> 0x00dd }
            java.util.List r0 = java.util.Collections.emptyList()     // Catch:{ all -> 0x00dd }
        L_0x00d7:
            if (r2 == 0) goto L_0x00dc
            r2.close()
        L_0x00dc:
            return r0
        L_0x00dd:
            r0 = move-exception
        L_0x00de:
            if (r2 == 0) goto L_0x00e3
            r2.close()
        L_0x00e3:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0377o.r(java.lang.String, b3.D1, int):java.util.List");
    }

    public final void r0(C0345d0 d0Var, boolean z9) {
        m();
        n();
        String D9 = d0Var.D();
        D.g(D9);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", D9);
        D0 d02 = D0.ANALYTICS_STORAGE;
        K1 k12 = this.f8030c;
        if (z9) {
            contentValues.put("app_instance_id", (String) null);
        } else if (k12.b(D9).i(d02)) {
            contentValues.put("app_instance_id", d0Var.E());
        }
        contentValues.put("gmp_app_id", d0Var.G());
        boolean i6 = k12.b(D9).i(D0.AD_STORAGE);
        C0389s0 s0Var = d0Var.f8507a;
        if (i6) {
            C0381p0 p0Var = s0Var.f8738g;
            C0389s0.l(p0Var);
            p0Var.m();
            contentValues.put("resettable_device_id_hash", d0Var.f8511e);
        }
        C0381p0 p0Var2 = s0Var.f8738g;
        C0389s0.l(p0Var2);
        p0Var2.m();
        contentValues.put("last_bundle_index", Long.valueOf(d0Var.f8513g));
        C0381p0 p0Var3 = s0Var.f8738g;
        C0389s0.l(p0Var3);
        p0Var3.m();
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(d0Var.f8514h));
        C0381p0 p0Var4 = s0Var.f8738g;
        C0389s0.l(p0Var4);
        p0Var4.m();
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(d0Var.f8515i));
        contentValues.put("app_version", d0Var.N());
        C0381p0 p0Var5 = s0Var.f8738g;
        C0389s0.l(p0Var5);
        p0Var5.m();
        contentValues.put("app_store", d0Var.f8517l);
        C0381p0 p0Var6 = s0Var.f8738g;
        C0389s0.l(p0Var6);
        p0Var6.m();
        contentValues.put("gmp_version", Long.valueOf(d0Var.f8518m));
        C0381p0 p0Var7 = s0Var.f8738g;
        C0389s0.l(p0Var7);
        p0Var7.m();
        contentValues.put("dev_cert_hash", Long.valueOf(d0Var.f8519n));
        C0381p0 p0Var8 = s0Var.f8738g;
        C0389s0.l(p0Var8);
        p0Var8.m();
        contentValues.put("measurement_enabled", Boolean.valueOf(d0Var.f8520o));
        C0381p0 p0Var9 = s0Var.f8738g;
        C0389s0.l(p0Var9);
        p0Var9.m();
        contentValues.put("day", Long.valueOf(d0Var.f8498J));
        C0381p0 p0Var10 = s0Var.f8738g;
        C0389s0.l(p0Var10);
        p0Var10.m();
        contentValues.put("daily_public_events_count", Long.valueOf(d0Var.f8499K));
        C0389s0.l(p0Var10);
        p0Var10.m();
        contentValues.put("daily_events_count", Long.valueOf(d0Var.f8500L));
        C0389s0.l(p0Var10);
        p0Var10.m();
        contentValues.put("daily_conversions_count", Long.valueOf(d0Var.f8501M));
        C0381p0 p0Var11 = s0Var.f8738g;
        C0389s0.l(p0Var11);
        p0Var11.m();
        contentValues.put("config_fetched_time", Long.valueOf(d0Var.f8505R));
        C0381p0 p0Var12 = s0Var.f8738g;
        C0389s0.l(p0Var12);
        p0Var12.m();
        contentValues.put("failed_config_fetch_time", Long.valueOf(d0Var.f8506S));
        contentValues.put("app_version_int", Long.valueOf(d0Var.P()));
        contentValues.put("firebase_instance_id", d0Var.J());
        C0389s0.l(p0Var10);
        p0Var10.m();
        contentValues.put("daily_error_events_count", Long.valueOf(d0Var.f8502N));
        C0389s0.l(p0Var10);
        p0Var10.m();
        contentValues.put("daily_realtime_events_count", Long.valueOf(d0Var.f8503O));
        C0389s0.l(p0Var10);
        p0Var10.m();
        contentValues.put("health_monitor_sample", d0Var.f8504P);
        contentValues.put("android_id", 0L);
        C0381p0 p0Var13 = s0Var.f8738g;
        C0389s0.l(p0Var13);
        p0Var13.m();
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(d0Var.f8521p));
        contentValues.put("dynamite_version", Long.valueOf(d0Var.b()));
        if (k12.b(D9).i(d02)) {
            C0381p0 p0Var14 = s0Var.f8738g;
            C0389s0.l(p0Var14);
            p0Var14.m();
            contentValues.put("session_stitching_token", d0Var.f8525t);
        }
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(d0Var.y()));
        C0381p0 p0Var15 = s0Var.f8738g;
        C0389s0.l(p0Var15);
        p0Var15.m();
        contentValues.put("target_os_version", Long.valueOf(d0Var.f8527v));
        C0381p0 p0Var16 = s0Var.f8738g;
        C0389s0.l(p0Var16);
        p0Var16.m();
        contentValues.put("session_stitching_token_hash", Long.valueOf(d0Var.f8528w));
        M3.a();
        C0389s0 s0Var2 = (C0389s0) this.f2148b;
        if (s0Var2.f8735d.w(D9, H.f8130Q0)) {
            C0381p0 p0Var17 = s0Var.f8738g;
            C0389s0.l(p0Var17);
            p0Var17.m();
            contentValues.put("ad_services_version", Integer.valueOf(d0Var.x));
            C0381p0 p0Var18 = s0Var.f8738g;
            C0389s0.l(p0Var18);
            p0Var18.m();
            contentValues.put("attribution_eligibility_status", Long.valueOf(d0Var.f8490B));
        }
        C0381p0 p0Var19 = s0Var.f8738g;
        C0389s0.l(p0Var19);
        p0Var19.m();
        contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(d0Var.f8529y));
        contentValues.put("npa_metadata_value", d0Var.w());
        C0381p0 p0Var20 = s0Var.f8738g;
        C0389s0.l(p0Var20);
        p0Var20.m();
        contentValues.put("bundle_delivery_index", Long.valueOf(d0Var.f8494F));
        contentValues.put("sgtm_preview_key", d0Var.C());
        C0389s0.l(p0Var10);
        p0Var10.m();
        contentValues.put("dma_consent_state", Integer.valueOf(d0Var.f8492D));
        C0389s0.l(p0Var10);
        p0Var10.m();
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(d0Var.f8493E));
        contentValues.put("serialized_npa_metadata", d0Var.s());
        contentValues.put("client_upload_eligibility", Integer.valueOf(d0Var.t()));
        C0381p0 p0Var21 = s0Var.f8738g;
        C0389s0.l(p0Var21);
        p0Var21.m();
        ArrayList arrayList = d0Var.f8524s;
        Y y8 = s0Var2.f8737f;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                C0389s0.l(y8);
                y8.j.b(D9, "Safelisted events should not be an empty list. appId");
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", arrayList));
            }
        }
        C0596p3 p3Var = (C0596p3) C0591o3.f13602b.f13603a.f5284a;
        if (s0Var2.f8735d.w((String) null, H.f8121L0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        C0381p0 p0Var22 = s0Var.f8738g;
        C0389s0.l(p0Var22);
        p0Var22.m();
        contentValues.put("unmatched_pfo", d0Var.f8530z);
        C0381p0 p0Var23 = s0Var.f8738g;
        C0389s0.l(p0Var23);
        p0Var23.m();
        contentValues.put("unmatched_uwa", d0Var.f8489A);
        C0381p0 p0Var24 = s0Var.f8738g;
        C0389s0.l(p0Var24);
        p0Var24.m();
        contentValues.put("ad_campaign_info", d0Var.f8496H);
        try {
            SQLiteDatabase d03 = d0();
            if (((long) d03.update("apps", contentValues, "app_id = ?", new String[]{D9})) == 0 && d03.insertWithOnConflict("apps", (String) null, contentValues, 5) == -1) {
                C0389s0.l(y8);
                y8.f8421g.b(Y.u(D9), "Failed to insert/update app (got -1). appId");
            }
        } catch (SQLiteException e9) {
            C0389s0.l(y8);
            y8.f8421g.c(Y.u(D9), e9, "Error storing app. appId");
        }
    }

    public final boolean s(String str) {
        X0[] x0Arr = {X0.GOOGLE_SIGNAL};
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(x0Arr[0].f8417a));
        String R4 = R(arrayList);
        String Q = Q();
        StringBuilder sb = new StringBuilder(R4.length() + 61 + Q.length());
        sb.append("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?");
        sb.append(R4);
        sb.append(" AND NOT ");
        sb.append(Q);
        if (I(sb.toString(), new String[]{str}) != 0) {
            return true;
        }
        return false;
    }

    public final C0365k s0(long j5, String str, boolean z9, boolean z10, boolean z11, boolean z12) {
        return t0(j5, str, 1, false, false, z9, false, z10, z11, z12);
    }

    public final void t(Long l5) {
        C0389s0 s0Var = (C0389s0) this.f2148b;
        m();
        n();
        try {
            if (d0().delete("upload_queue", "rowid=?", new String[]{l5.toString()}) != 1) {
                Y y8 = s0Var.f8737f;
                C0389s0.l(y8);
                y8.j.a("Deleted fewer rows from upload_queue than expected");
            }
        } catch (SQLiteException e9) {
            Y y9 = s0Var.f8737f;
            C0389s0.l(y9);
            y9.f8421g.b(e9, "Failed to delete a MeasurementBatch in a upload_queue table");
            throw e9;
        }
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [b3.k, java.lang.Object] */
    public final C0365k t0(long j5, String str, long j9, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        C0389s0 s0Var = (C0389s0) this.f2148b;
        D.d(str);
        m();
        n();
        String[] strArr = {str};
        ? obj = new Object();
        Cursor cursor = null;
        try {
            SQLiteDatabase d02 = d0();
            cursor = d02.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count", "daily_registered_triggers_count"}, "app_id=?", new String[]{str}, (String) null, (String) null, (String) null);
            if (!cursor.moveToFirst()) {
                Y y8 = s0Var.f8737f;
                C0389s0.l(y8);
                y8.j.b(Y.u(str), "Not updating daily counts, app is not known. appId");
            } else {
                if (cursor.getLong(0) == j5) {
                    obj.f8619b = cursor.getLong(1);
                    obj.f8618a = cursor.getLong(2);
                    obj.f8620c = cursor.getLong(3);
                    obj.f8621d = cursor.getLong(4);
                    obj.f8622e = cursor.getLong(5);
                    obj.f8623f = cursor.getLong(6);
                    obj.f8624g = cursor.getLong(7);
                }
                if (z9) {
                    obj.f8619b += j9;
                }
                if (z10) {
                    obj.f8618a += j9;
                }
                if (z11) {
                    obj.f8620c += j9;
                }
                if (z12) {
                    obj.f8621d += j9;
                }
                if (z13) {
                    obj.f8622e += j9;
                }
                if (z14) {
                    obj.f8623f += j9;
                }
                if (z15) {
                    obj.f8624g += j9;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j5));
                contentValues.put("daily_public_events_count", Long.valueOf(obj.f8618a));
                contentValues.put("daily_events_count", Long.valueOf(obj.f8619b));
                contentValues.put("daily_conversions_count", Long.valueOf(obj.f8620c));
                contentValues.put("daily_error_events_count", Long.valueOf(obj.f8621d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(obj.f8622e));
                contentValues.put("daily_realtime_dcu_count", Long.valueOf(obj.f8623f));
                contentValues.put("daily_registered_triggers_count", Long.valueOf(obj.f8624g));
                d02.update("apps", contentValues, "app_id=?", strArr);
            }
        } catch (SQLiteException e9) {
            Y y9 = s0Var.f8737f;
            C0389s0.l(y9);
            y9.f8421g.c(Y.u(str), e9, "Error updating daily counts. appId");
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (cursor != null) {
            cursor.close();
        }
        return obj;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x003f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String u() {
        /*
            r6 = this;
            android.database.sqlite.SQLiteDatabase r0 = r6.d0()
            r1 = 0
            java.lang.String r2 = "select app_id from queue order by has_realtime desc, rowid asc limit 1;"
            android.database.Cursor r0 = r0.rawQuery(r2, r1)     // Catch:{ SQLiteException -> 0x0024, all -> 0x0022 }
            boolean r2 = r0.moveToFirst()     // Catch:{ SQLiteException -> 0x001c }
            if (r2 == 0) goto L_0x0037
            r2 = 0
            java.lang.String r1 = r0.getString(r2)     // Catch:{ SQLiteException -> 0x001c }
            r0.close()
            return r1
        L_0x001a:
            r1 = move-exception
            goto L_0x001e
        L_0x001c:
            r2 = move-exception
            goto L_0x0027
        L_0x001e:
            r5 = r1
            r1 = r0
            r0 = r5
            goto L_0x003d
        L_0x0022:
            r0 = move-exception
            goto L_0x003d
        L_0x0024:
            r0 = move-exception
            r2 = r0
            r0 = r1
        L_0x0027:
            java.lang.Object r3 = r6.f2148b     // Catch:{ all -> 0x001a }
            b3.s0 r3 = (b3.C0389s0) r3     // Catch:{ all -> 0x001a }
            b3.Y r3 = r3.f8737f     // Catch:{ all -> 0x001a }
            b3.C0389s0.l(r3)     // Catch:{ all -> 0x001a }
            b3.W r3 = r3.f8421g     // Catch:{ all -> 0x001a }
            java.lang.String r4 = "Database error getting next bundle app id"
            r3.b(r2, r4)     // Catch:{ all -> 0x001a }
        L_0x0037:
            if (r0 == 0) goto L_0x003c
            r0.close()
        L_0x003c:
            return r1
        L_0x003d:
            if (r1 == 0) goto L_0x0042
            r1.close()
        L_0x0042:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0377o.u():java.lang.String");
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0089  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final C.c u0(java.lang.String r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            I2.D.d(r11)
            r10.m()
            r10.n()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r10.d0()     // Catch:{ SQLiteException -> 0x006e, all -> 0x006c }
            java.lang.String r3 = "apps"
            java.lang.String r4 = "remote_config"
            java.lang.String r5 = "config_last_modified_time"
            java.lang.String r6 = "e_tag"
            java.lang.String[] r4 = new java.lang.String[]{r4, r5, r6}     // Catch:{ SQLiteException -> 0x006e, all -> 0x006c }
            java.lang.String r5 = "app_id=?"
            java.lang.String[] r6 = new java.lang.String[]{r11}     // Catch:{ SQLiteException -> 0x006e, all -> 0x006c }
            r9 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ SQLiteException -> 0x006e, all -> 0x006c }
            boolean r3 = r2.moveToFirst()     // Catch:{ SQLiteException -> 0x005a }
            if (r3 != 0) goto L_0x0032
            goto L_0x0081
        L_0x0032:
            r3 = 0
            byte[] r3 = r2.getBlob(r3)     // Catch:{ SQLiteException -> 0x005a }
            r4 = 1
            java.lang.String r4 = r2.getString(r4)     // Catch:{ SQLiteException -> 0x005a }
            r5 = 2
            java.lang.String r5 = r2.getString(r5)     // Catch:{ SQLiteException -> 0x005a }
            boolean r6 = r2.moveToNext()     // Catch:{ SQLiteException -> 0x005a }
            if (r6 == 0) goto L_0x005c
            b3.Y r6 = r0.f8737f     // Catch:{ SQLiteException -> 0x005a }
            b3.C0389s0.l(r6)     // Catch:{ SQLiteException -> 0x005a }
            b3.W r6 = r6.f8421g     // Catch:{ SQLiteException -> 0x005a }
            java.lang.String r7 = "Got multiple records for app config, expected one. appId"
            b3.X r8 = b3.Y.u(r11)     // Catch:{ SQLiteException -> 0x005a }
            r6.b(r8, r7)     // Catch:{ SQLiteException -> 0x005a }
            goto L_0x005c
        L_0x0058:
            r11 = move-exception
            goto L_0x006a
        L_0x005a:
            r3 = move-exception
            goto L_0x0071
        L_0x005c:
            if (r3 != 0) goto L_0x005f
            goto L_0x0081
        L_0x005f:
            C.c r6 = new C.c     // Catch:{ SQLiteException -> 0x005a }
            r7 = 19
            r6.<init>(r3, r4, r5, r7)     // Catch:{ SQLiteException -> 0x005a }
            r2.close()
            return r6
        L_0x006a:
            r1 = r2
            goto L_0x0087
        L_0x006c:
            r11 = move-exception
            goto L_0x0087
        L_0x006e:
            r2 = move-exception
            r3 = r2
            r2 = r1
        L_0x0071:
            b3.Y r0 = r0.f8737f     // Catch:{ all -> 0x0058 }
            b3.C0389s0.l(r0)     // Catch:{ all -> 0x0058 }
            b3.W r0 = r0.f8421g     // Catch:{ all -> 0x0058 }
            java.lang.String r4 = "Error querying remote config. appId"
            b3.X r11 = b3.Y.u(r11)     // Catch:{ all -> 0x0058 }
            r0.c(r11, r3, r4)     // Catch:{ all -> 0x0058 }
        L_0x0081:
            if (r2 == 0) goto L_0x0086
            r2.close()
        L_0x0086:
            return r1
        L_0x0087:
            if (r1 == 0) goto L_0x008c
            r1.close()
        L_0x008c:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0377o.u0(java.lang.String):C.c");
    }

    public final void v(long j5) {
        m();
        n();
        try {
            if (d0().delete("queue", "rowid=?", new String[]{String.valueOf(j5)}) != 1) {
                throw new SQLiteException("Deleted fewer rows from queue than expected");
            }
        } catch (SQLiteException e9) {
            Y y8 = ((C0389s0) this.f2148b).f8737f;
            C0389s0.l(y8);
            y8.f8421g.b(e9, "Failed to delete a bundle in a queue table");
            throw e9;
        }
    }

    public final void v0(C0569k1 k1Var, boolean z9) {
        m();
        n();
        D.d(k1Var.p());
        if (k1Var.b2()) {
            w();
            C0389s0 s0Var = (C0389s0) this.f2148b;
            s0Var.f8741k.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            long c22 = k1Var.c2();
            G g5 = H.f8133S;
            Y y8 = s0Var.f8737f;
            if (c22 < currentTimeMillis - ((Long) g5.a((Object) null)).longValue() || k1Var.c2() > ((Long) g5.a((Object) null)).longValue() + currentTimeMillis) {
                C0389s0.l(y8);
                y8.j.d("Storing bundle outside of the max uploading time span. appId, now, timestamp", Y.u(k1Var.p()), Long.valueOf(currentTimeMillis), Long.valueOf(k1Var.c2()));
            }
            byte[] a3 = k1Var.a();
            try {
                C0342c0 c0Var = this.f8030c.f8242g;
                K1.S(c0Var);
                byte[] Y8 = c0Var.Y(a3);
                C0389s0.l(y8);
                y8.f8428o.b(Integer.valueOf(Y8.length), "Saving bundle, size");
                ContentValues contentValues = new ContentValues();
                contentValues.put("app_id", k1Var.p());
                contentValues.put("bundle_end_timestamp", Long.valueOf(k1Var.c2()));
                contentValues.put("data", Y8);
                contentValues.put("has_realtime", Integer.valueOf(z9 ? 1 : 0));
                if (k1Var.p0()) {
                    contentValues.put("retry_count", Integer.valueOf(k1Var.q0()));
                }
                try {
                    if (d0().insert("queue", (String) null, contentValues) == -1) {
                        C0389s0.l(y8);
                        y8.f8421g.b(Y.u(k1Var.p()), "Failed to insert bundle (got -1). appId");
                    }
                } catch (SQLiteException e9) {
                    C0389s0.l(y8);
                    y8.f8421g.c(Y.u(k1Var.p()), e9, "Error storing bundle. appId");
                }
            } catch (IOException e10) {
                C0389s0.l(y8);
                y8.f8421g.c(Y.u(k1Var.p()), e10, "Data loss. Failed to serialize bundle. appId");
            }
        } else {
            throw new IllegalStateException();
        }
    }

    public final void w() {
        m();
        n();
        if (X()) {
            K1 k12 = this.f8030c;
            long a3 = k12.f8244i.f8700f.a();
            C0389s0 s0Var = (C0389s0) this.f2148b;
            s0Var.f8741k.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - a3) > ((Long) H.f8124N.a((Object) null)).longValue()) {
                k12.f8244i.f8700f.b(elapsedRealtime);
                m();
                n();
                if (X()) {
                    SQLiteDatabase d02 = d0();
                    s0Var.f8741k.getClass();
                    int delete = d02.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(((Long) H.f8133S.a((Object) null)).longValue())});
                    if (delete > 0) {
                        Y y8 = s0Var.f8737f;
                        C0389s0.l(y8);
                        y8.f8428o.b(Integer.valueOf(delete), "Deleted stale rows. rowsDeleted");
                    }
                }
            }
        }
    }

    public final void x(ArrayList arrayList) {
        m();
        n();
        D.g(arrayList);
        if (arrayList.size() == 0) {
            throw new IllegalArgumentException("Given Integer is zero");
        } else if (X()) {
            String join = TextUtils.join(",", arrayList);
            StringBuilder sb = new StringBuilder(String.valueOf(join).length() + 2);
            sb.append("(");
            sb.append(join);
            sb.append(")");
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder(sb2.length() + 80);
            sb3.append("SELECT COUNT(1) FROM queue WHERE rowid IN ");
            sb3.append(sb2);
            sb3.append(" AND retry_count =  2147483647 LIMIT 1");
            long I5 = I(sb3.toString(), (String[]) null);
            C0389s0 s0Var = (C0389s0) this.f2148b;
            if (I5 > 0) {
                Y y8 = s0Var.f8737f;
                C0389s0.l(y8);
                y8.j.a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase d02 = d0();
                StringBuilder sb4 = new StringBuilder(sb2.length() + 127);
                sb4.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb4.append(sb2);
                sb4.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
                d02.execSQL(sb4.toString());
            } catch (SQLiteException e9) {
                Y y9 = s0Var.f8737f;
                C0389s0.l(y9);
                y9.f8421g.b(e9, "Error incrementing retry count. error");
            }
        }
    }

    public final void y(Long l5) {
        m();
        n();
        if (X()) {
            StringBuilder sb = new StringBuilder(l5.toString().length() + 86);
            sb.append("SELECT COUNT(1) FROM upload_queue WHERE rowid = ");
            sb.append(l5);
            sb.append(" AND retry_count =  2147483647 LIMIT 1");
            long I5 = I(sb.toString(), (String[]) null);
            C0389s0 s0Var = (C0389s0) this.f2148b;
            if (I5 > 0) {
                Y y8 = s0Var.f8737f;
                C0389s0.l(y8);
                y8.j.a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase d02 = d0();
                s0Var.f8741k.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                StringBuilder sb2 = new StringBuilder(String.valueOf(currentTimeMillis).length() + 60);
                sb2.append(" SET retry_count = retry_count + 1, last_upload_timestamp = ");
                sb2.append(currentTimeMillis);
                String sb3 = sb2.toString();
                StringBuilder sb4 = new StringBuilder(sb3.length() + 34 + l5.toString().length() + 29);
                sb4.append("UPDATE upload_queue");
                sb4.append(sb3);
                sb4.append(" WHERE rowid = ");
                sb4.append(l5);
                sb4.append(" AND retry_count < 2147483647");
                d02.execSQL(sb4.toString());
            } catch (SQLiteException e9) {
                Y y9 = s0Var.f8737f;
                C0389s0.l(y9);
                y9.f8421g.b(e9, "Error incrementing retry count. error");
            }
        }
    }

    public final Object z(Cursor cursor, int i6) {
        int type = cursor.getType(i6);
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (type == 0) {
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.f8421g.a("Loaded invalid null value from database");
            return null;
        } else if (type == 1) {
            return Long.valueOf(cursor.getLong(i6));
        } else {
            if (type == 2) {
                return Double.valueOf(cursor.getDouble(i6));
            }
            if (type == 3) {
                return cursor.getString(i6);
            }
            if (type != 4) {
                Y y9 = s0Var.f8737f;
                C0389s0.l(y9);
                y9.f8421g.b(Integer.valueOf(type), "Loaded invalid unknown value type, ignoring it");
                return null;
            }
            Y y10 = s0Var.f8737f;
            C0389s0.l(y10);
            y10.f8421g.a("Loaded invalid blob type value, ignoring it");
            return null;
        }
    }

    public final void p() {
    }
}
