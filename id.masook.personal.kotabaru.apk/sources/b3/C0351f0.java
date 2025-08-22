package b3;

import I2.D;
import android.content.SharedPreferences;
import java.util.Objects;

/* renamed from: b3.f0  reason: case insensitive filesystem */
public final class C0351f0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f8552a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f8553b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f8554c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f8555d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0357h0 f8556e;

    public C0351f0(C0357h0 h0Var, String str, boolean z9) {
        Objects.requireNonNull(h0Var);
        this.f8556e = h0Var;
        D.d(str);
        this.f8552a = str;
        this.f8553b = z9;
    }

    public final boolean a() {
        if (!this.f8554c) {
            this.f8554c = true;
            this.f8555d = this.f8556e.q().getBoolean(this.f8552a, this.f8553b);
        }
        return this.f8555d;
    }

    public final void b(boolean z9) {
        SharedPreferences.Editor edit = this.f8556e.q().edit();
        edit.putBoolean(this.f8552a, z9);
        edit.apply();
        this.f8555d = z9;
    }
}
