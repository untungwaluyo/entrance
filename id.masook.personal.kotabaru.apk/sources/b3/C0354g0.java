package b3;

import I2.D;
import android.content.SharedPreferences;
import java.io.File;
import java.util.HashMap;
import java.util.Objects;

/* renamed from: b3.g0  reason: case insensitive filesystem */
public final class C0354g0 {

    /* renamed from: a  reason: collision with root package name */
    public final long f8563a;

    /* renamed from: b  reason: collision with root package name */
    public long f8564b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f8565c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f8566d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f8567e;

    public C0354g0(C0357h0 h0Var, String str, long j) {
        Objects.requireNonNull(h0Var);
        this.f8567e = h0Var;
        D.d(str);
        this.f8566d = str;
        this.f8563a = j;
    }

    public long a() {
        if (!this.f8565c) {
            this.f8565c = true;
            this.f8564b = ((C0357h0) this.f8567e).q().getLong((String) this.f8566d, this.f8563a);
        }
        return this.f8564b;
    }

    public void b(long j) {
        SharedPreferences.Editor edit = ((C0357h0) this.f8567e).q().edit();
        edit.putLong((String) this.f8566d, j);
        edit.apply();
        this.f8564b = j;
    }

    public C0354g0(long j, long j5, boolean z9, File file, HashMap hashMap) {
        this.f8563a = j;
        this.f8566d = file;
        this.f8564b = j5;
        this.f8567e = hashMap;
        this.f8565c = z9;
    }
}
