package b3;

import I2.D;
import I4.w;
import L1.c;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;

/* renamed from: b3.h0  reason: case insensitive filesystem */
public final class C0357h0 extends C0404z0 {

    /* renamed from: A  reason: collision with root package name */
    public static final Pair f8583A = new Pair("", 0L);

    /* renamed from: d  reason: collision with root package name */
    public SharedPreferences f8584d;

    /* renamed from: e  reason: collision with root package name */
    public SharedPreferences f8585e;

    /* renamed from: f  reason: collision with root package name */
    public c f8586f;

    /* renamed from: g  reason: collision with root package name */
    public final C0354g0 f8587g = new C0354g0(this, "first_open_time", 0);

    /* renamed from: h  reason: collision with root package name */
    public final E1.c f8588h;

    /* renamed from: i  reason: collision with root package name */
    public String f8589i;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public long f8590k;

    /* renamed from: l  reason: collision with root package name */
    public final C0354g0 f8591l = new C0354g0(this, "session_timeout", 1800000);

    /* renamed from: m  reason: collision with root package name */
    public final C0351f0 f8592m = new C0351f0(this, "start_new_session", true);

    /* renamed from: n  reason: collision with root package name */
    public final E1.c f8593n = new E1.c(this, "non_personalized_ads");

    /* renamed from: o  reason: collision with root package name */
    public final w f8594o = new w(this, "last_received_uri_timestamps_by_source");

    /* renamed from: p  reason: collision with root package name */
    public final C0351f0 f8595p = new C0351f0(this, "allow_remote_dynamite", false);

    /* renamed from: q  reason: collision with root package name */
    public final C0354g0 f8596q = new C0354g0(this, "last_pause_time", 0);

    /* renamed from: r  reason: collision with root package name */
    public final C0354g0 f8597r = new C0354g0(this, "session_id", 0);

    /* renamed from: s  reason: collision with root package name */
    public boolean f8598s;

    /* renamed from: t  reason: collision with root package name */
    public final C0351f0 f8599t;

    /* renamed from: u  reason: collision with root package name */
    public final C0351f0 f8600u;

    /* renamed from: v  reason: collision with root package name */
    public final C0354g0 f8601v;

    /* renamed from: w  reason: collision with root package name */
    public final E1.c f8602w;
    public final E1.c x;

    /* renamed from: y  reason: collision with root package name */
    public final C0354g0 f8603y;

    /* renamed from: z  reason: collision with root package name */
    public final w f8604z;

    public C0357h0(C0389s0 s0Var) {
        super(s0Var);
        D.d("app_install_time");
        this.f8588h = new E1.c(this, "app_instance_id");
        this.f8599t = new C0351f0(this, "app_backgrounded", false);
        this.f8600u = new C0351f0(this, "deep_link_retrieval_complete", false);
        this.f8601v = new C0354g0(this, "deep_link_retrieval_attempts", 0);
        this.f8602w = new E1.c(this, "firebase_feature_rollouts");
        this.x = new E1.c(this, "deferred_attribution_cache");
        this.f8603y = new C0354g0(this, "deferred_attribution_cache_timestamp", 0);
        this.f8604z = new w(this, "default_event_parameters");
    }

    public final boolean n() {
        return true;
    }

    public final SharedPreferences q() {
        m();
        o();
        D.g(this.f8584d);
        return this.f8584d;
    }

    public final SharedPreferences r() {
        m();
        o();
        if (this.f8585e == null) {
            C0389s0 s0Var = (C0389s0) this.f2148b;
            String valueOf = String.valueOf(s0Var.f8732a.getPackageName());
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            String concat = valueOf.concat("_preferences");
            y8.f8428o.b(concat, "Default prefs file");
            this.f8585e = s0Var.f8732a.getSharedPreferences(concat, 0);
        }
        return this.f8585e;
    }

    public final SparseArray s() {
        Bundle y8 = this.f8594o.y();
        int[] intArray = y8.getIntArray("uriSources");
        long[] longArray = y8.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray();
        }
        if (intArray.length != longArray.length) {
            Y y9 = ((C0389s0) this.f2148b).f8737f;
            C0389s0.l(y9);
            y9.f8421g.a("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray();
        }
        SparseArray sparseArray = new SparseArray();
        for (int i6 = 0; i6 < intArray.length; i6++) {
            sparseArray.put(intArray[i6], Long.valueOf(longArray[i6]));
        }
        return sparseArray;
    }

    public final E0 t() {
        m();
        return E0.c(q().getInt("consent_source", 100), q().getString("consent_settings", "G1"));
    }

    public final boolean u(w1 w1Var) {
        m();
        String string = q().getString("stored_tcf_param", "");
        String a3 = w1Var.a();
        if (a3.equals(string)) {
            return false;
        }
        SharedPreferences.Editor edit = q().edit();
        edit.putString("stored_tcf_param", a3);
        edit.apply();
        return true;
    }

    public final void v(boolean z9) {
        m();
        Y y8 = ((C0389s0) this.f2148b).f8737f;
        C0389s0.l(y8);
        y8.f8428o.b(Boolean.valueOf(z9), "App measurement setting deferred collection");
        SharedPreferences.Editor edit = q().edit();
        edit.putBoolean("deferred_analytics_collection", z9);
        edit.apply();
    }

    public final boolean w(long j5) {
        if (j5 - this.f8591l.a() > this.f8596q.a()) {
            return true;
        }
        return false;
    }
}
