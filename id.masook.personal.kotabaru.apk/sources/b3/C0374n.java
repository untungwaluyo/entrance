package b3;

import H0.C0010h;
import I.y;
import M2.a;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.SystemClock;
import com.google.android.gms.internal.measurement.C0576l3;
import com.google.android.gms.internal.measurement.C0581m3;
import com.google.android.gms.internal.measurement.M3;
import java.util.Objects;

/* renamed from: b3.n  reason: case insensitive filesystem */
public final class C0374n extends SQLiteOpenHelper {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8655a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ y f8656b;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C0374n(C0377o oVar, Context context) {
        this(context, "google_app_measurement.db");
        this.f8655a = 0;
        Objects.requireNonNull(oVar);
        this.f8656b = oVar;
    }

    public final SQLiteDatabase getWritableDatabase() {
        switch (this.f8655a) {
            case 0:
                C0377o oVar = (C0377o) this.f8656b;
                ((C0389s0) oVar.f2148b).getClass();
                C0010h hVar = oVar.f8679f;
                if (hVar.f1665b != 0) {
                    ((a) hVar.f1666c).getClass();
                    if (SystemClock.elapsedRealtime() - hVar.f1665b < 3600000) {
                        throw new SQLiteException("Database open failed");
                    }
                }
                try {
                    return super.getWritableDatabase();
                } catch (SQLiteException unused) {
                    ((a) hVar.f1666c).getClass();
                    hVar.f1665b = SystemClock.elapsedRealtime();
                    C0389s0 s0Var = (C0389s0) oVar.f2148b;
                    Y y8 = s0Var.f8737f;
                    C0389s0.l(y8);
                    y8.f8421g.a("Opening the database failed, dropping and recreating it");
                    if (!s0Var.f8732a.getDatabasePath("google_app_measurement.db").delete()) {
                        Y y9 = s0Var.f8737f;
                        C0389s0.l(y9);
                        y9.f8421g.b("google_app_measurement.db", "Failed to delete corrupted db file");
                    }
                    try {
                        SQLiteDatabase writableDatabase = super.getWritableDatabase();
                        hVar.f1665b = 0;
                        return writableDatabase;
                    } catch (SQLiteException e9) {
                        Y y10 = s0Var.f8737f;
                        C0389s0.l(y10);
                        y10.f8421g.b(e9, "Failed to open freshly created database");
                        throw e9;
                    }
                }
            default:
                try {
                    return super.getWritableDatabase();
                } catch (SQLiteDatabaseLockedException e10) {
                    throw e10;
                } catch (SQLiteException unused2) {
                    S s3 = (S) this.f8656b;
                    C0389s0 s0Var2 = (C0389s0) s3.f2148b;
                    Y y11 = s0Var2.f8737f;
                    C0389s0.l(y11);
                    y11.f8421g.a("Opening the local database failed, dropping and recreating it");
                    if (!s0Var2.f8732a.getDatabasePath("google_app_measurement_local.db").delete()) {
                        Y y12 = s0Var2.f8737f;
                        C0389s0.l(y12);
                        y12.f8421g.b("google_app_measurement_local.db", "Failed to delete corrupted local db file");
                    }
                    try {
                        return super.getWritableDatabase();
                    } catch (SQLiteException e11) {
                        Y y13 = ((C0389s0) s3.f2148b).f8737f;
                        C0389s0.l(y13);
                        y13.f8421g.b(e11, "Failed to open local database. Events will bypass local storage");
                        return null;
                    }
                }
        }
    }

    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        switch (this.f8655a) {
            case 0:
                Y y8 = ((C0389s0) ((C0377o) this.f8656b).f2148b).f8737f;
                C0389s0.l(y8);
                F0.f(y8, sQLiteDatabase);
                return;
            default:
                Y y9 = ((C0389s0) ((S) this.f8656b).f2148b).f8737f;
                C0389s0.l(y9);
                F0.f(y9, sQLiteDatabase);
                return;
        }
    }

    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i6, int i9) {
        int i10 = this.f8655a;
    }

    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        switch (this.f8655a) {
            case 0:
                String[] strArr = C0377o.f8668g;
                C0389s0 s0Var = (C0389s0) ((C0377o) this.f8656b).f2148b;
                Y y8 = s0Var.f8737f;
                C0389s0.l(y8);
                F0.d(y8, sQLiteDatabase, "events", "CREATE TABLE IF NOT EXISTS events ( app_id TEXT NOT NULL, name TEXT NOT NULL, lifetime_count INTEGER NOT NULL, current_bundle_count INTEGER NOT NULL, last_fire_timestamp INTEGER NOT NULL, PRIMARY KEY (app_id, name)) ;", "app_id,name,lifetime_count,current_bundle_count,last_fire_timestamp", strArr);
                Y y9 = s0Var.f8737f;
                C0389s0.l(y9);
                F0.d(y9, sQLiteDatabase, "events_snapshot", "CREATE TABLE IF NOT EXISTS events_snapshot ( app_id TEXT NOT NULL, name TEXT NOT NULL, lifetime_count INTEGER NOT NULL, current_bundle_count INTEGER NOT NULL, last_fire_timestamp INTEGER NOT NULL, last_bundled_timestamp INTEGER, last_bundled_day INTEGER, last_sampled_complex_event_id INTEGER, last_sampling_rate INTEGER, last_exempt_from_sampling INTEGER, current_session_count INTEGER, PRIMARY KEY (app_id, name)) ;", "app_id,name,lifetime_count,current_bundle_count,last_fire_timestamp,last_bundled_timestamp,last_bundled_day,last_sampled_complex_event_id,last_sampling_rate,last_exempt_from_sampling,current_session_count", (String[]) null);
                C0389s0.l(y9);
                F0.d(y9, sQLiteDatabase, "conditional_properties", "CREATE TABLE IF NOT EXISTS conditional_properties ( app_id TEXT NOT NULL, origin TEXT NOT NULL, name TEXT NOT NULL, value BLOB NOT NULL, creation_timestamp INTEGER NOT NULL, active INTEGER NOT NULL, trigger_event_name TEXT, trigger_timeout INTEGER NOT NULL, timed_out_event BLOB,triggered_event BLOB, triggered_timestamp INTEGER NOT NULL, time_to_live INTEGER NOT NULL, expired_event BLOB, PRIMARY KEY (app_id, name)) ;", "app_id,origin,name,value,active,trigger_event_name,trigger_timeout,creation_timestamp,timed_out_event,triggered_event,triggered_timestamp,time_to_live,expired_event", (String[]) null);
                String[] strArr2 = C0377o.f8670i;
                C0389s0.l(y9);
                F0.d(y9, sQLiteDatabase, "user_attributes", "CREATE TABLE IF NOT EXISTS user_attributes ( app_id TEXT NOT NULL, name TEXT NOT NULL, set_timestamp INTEGER NOT NULL, value BLOB NOT NULL, PRIMARY KEY (app_id, name)) ;", "app_id,name,set_timestamp,value", strArr2);
                String[] strArr3 = C0377o.j;
                C0389s0.l(y9);
                F0.d(y9, sQLiteDatabase, "apps", "CREATE TABLE IF NOT EXISTS apps ( app_id TEXT NOT NULL, app_instance_id TEXT, gmp_app_id TEXT, resettable_device_id_hash TEXT, last_bundle_index INTEGER NOT NULL, last_bundle_end_timestamp INTEGER NOT NULL, PRIMARY KEY (app_id)) ;", "app_id,app_instance_id,gmp_app_id,resettable_device_id_hash,last_bundle_index,last_bundle_end_timestamp", strArr3);
                String[] strArr4 = C0377o.f8672l;
                C0389s0.l(y9);
                F0.d(y9, sQLiteDatabase, "queue", "CREATE TABLE IF NOT EXISTS queue ( app_id TEXT NOT NULL, bundle_end_timestamp INTEGER NOT NULL, data BLOB NOT NULL);", "app_id,bundle_end_timestamp,data", strArr4);
                C0389s0.l(y9);
                F0.d(y9, sQLiteDatabase, "raw_events_metadata", "CREATE TABLE IF NOT EXISTS raw_events_metadata ( app_id TEXT NOT NULL, metadata_fingerprint INTEGER NOT NULL, metadata BLOB NOT NULL, PRIMARY KEY (app_id, metadata_fingerprint));", "app_id,metadata_fingerprint,metadata", (String[]) null);
                String[] strArr5 = C0377o.f8671k;
                C0389s0.l(y9);
                F0.d(y9, sQLiteDatabase, "raw_events", "CREATE TABLE IF NOT EXISTS raw_events ( app_id TEXT NOT NULL, name TEXT NOT NULL, timestamp INTEGER NOT NULL, metadata_fingerprint INTEGER NOT NULL, data BLOB NOT NULL);", "app_id,name,timestamp,metadata_fingerprint,data", strArr5);
                String[] strArr6 = C0377o.f8673m;
                C0389s0.l(y9);
                F0.d(y9, sQLiteDatabase, "event_filters", "CREATE TABLE IF NOT EXISTS event_filters ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, filter_id INTEGER NOT NULL, event_name TEXT NOT NULL, data BLOB NOT NULL, PRIMARY KEY (app_id, event_name, audience_id, filter_id));", "app_id,audience_id,filter_id,event_name,data", strArr6);
                String[] strArr7 = C0377o.f8674n;
                C0389s0.l(y9);
                F0.d(y9, sQLiteDatabase, "property_filters", "CREATE TABLE IF NOT EXISTS property_filters ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, filter_id INTEGER NOT NULL, property_name TEXT NOT NULL, data BLOB NOT NULL, PRIMARY KEY (app_id, property_name, audience_id, filter_id));", "app_id,audience_id,filter_id,property_name,data", strArr7);
                C0389s0.l(y9);
                F0.d(y9, sQLiteDatabase, "audience_filter_values", "CREATE TABLE IF NOT EXISTS audience_filter_values ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, current_results BLOB, PRIMARY KEY (app_id, audience_id));", "app_id,audience_id,current_results", (String[]) null);
                String[] strArr8 = C0377o.f8675o;
                C0389s0.l(y9);
                F0.d(y9, sQLiteDatabase, "app2", "CREATE TABLE IF NOT EXISTS app2 ( app_id TEXT NOT NULL, first_open_count INTEGER NOT NULL, PRIMARY KEY (app_id));", "app_id,first_open_count", strArr8);
                C0389s0.l(y9);
                F0.d(y9, sQLiteDatabase, "main_event_params", "CREATE TABLE IF NOT EXISTS main_event_params ( app_id TEXT NOT NULL, event_id TEXT NOT NULL, children_to_process INTEGER NOT NULL, main_event BLOB NOT NULL, PRIMARY KEY (app_id));", "app_id,event_id,children_to_process,main_event", (String[]) null);
                C0389s0.l(y9);
                F0.d(y9, sQLiteDatabase, "default_event_params", "CREATE TABLE IF NOT EXISTS default_event_params ( app_id TEXT NOT NULL, parameters BLOB NOT NULL, PRIMARY KEY (app_id));", "app_id,parameters", (String[]) null);
                String[] strArr9 = C0377o.f8676p;
                C0389s0.l(y9);
                F0.d(y9, sQLiteDatabase, "consent_settings", "CREATE TABLE IF NOT EXISTS consent_settings ( app_id TEXT NOT NULL, consent_state TEXT NOT NULL, PRIMARY KEY (app_id));", "app_id,consent_state", strArr9);
                M3.a();
                String[] strArr10 = C0377o.f8677q;
                C0389s0.l(y9);
                F0.d(y9, sQLiteDatabase, "trigger_uris", "CREATE TABLE IF NOT EXISTS trigger_uris ( app_id TEXT NOT NULL, trigger_uri TEXT NOT NULL, timestamp_millis INTEGER NOT NULL, source INTEGER NOT NULL);", "app_id,trigger_uri,source,timestamp_millis", strArr10);
                C0389s0.l(y9);
                F0.d(y9, sQLiteDatabase, "upload_queue", "CREATE TABLE IF NOT EXISTS upload_queue ( app_id TEXT NOT NULL, upload_uri TEXT NOT NULL, upload_headers TEXT NOT NULL, upload_type INTEGER NOT NULL, measurement_batch BLOB NOT NULL, retry_count INTEGER NOT NULL, creation_timestamp INTEGER NOT NULL );", "app_id,upload_uri,upload_headers,upload_type,measurement_batch,retry_count,creation_timestamp", C0377o.f8669h);
                C0581m3 m3Var = (C0581m3) C0576l3.f13581b.f13582a.f5284a;
                C0389s0.l(y9);
                F0.d(y9, sQLiteDatabase, "no_data_mode_events", "CREATE TABLE IF NOT EXISTS no_data_mode_events ( app_id TEXT NOT NULL, name TEXT NOT NULL, data BLOB NOT NULL, timestamp_millis INTEGER NOT NULL);", "app_id,name,data,timestamp_millis", (String[]) null);
                return;
            default:
                String[] strArr11 = S.f8376f;
                Y y10 = ((C0389s0) ((S) this.f8656b).f2148b).f8737f;
                C0389s0.l(y10);
                F0.d(y10, sQLiteDatabase, "messages", "create table if not exists messages ( type INTEGER NOT NULL, entry BLOB NOT NULL)", "type,entry", strArr11);
                return;
        }
    }

    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i6, int i9) {
        int i10 = this.f8655a;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C0374n(S s3, Context context) {
        this(context, "google_app_measurement_local.db");
        this.f8655a = 1;
        Objects.requireNonNull(s3);
        this.f8656b = s3;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0374n(Context context, String str) {
        super(context, true == str.equals("") ? null : str, (SQLiteDatabase.CursorFactory) null, 1);
    }

    private final void a(SQLiteDatabase sQLiteDatabase, int i6, int i9) {
    }

    private final void b(SQLiteDatabase sQLiteDatabase, int i6, int i9) {
    }

    private final void c(SQLiteDatabase sQLiteDatabase, int i6, int i9) {
    }

    private final void d(SQLiteDatabase sQLiteDatabase, int i6, int i9) {
    }
}
