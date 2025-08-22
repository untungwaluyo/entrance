package T0;

import A6.f;
import H7.j;
import H7.p;
import S0.a;
import S0.b;
import S0.e;
import android.content.Context;
import kotlin.jvm.internal.k;

public final class h implements e {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5440a;

    /* renamed from: b  reason: collision with root package name */
    public final String f5441b;

    /* renamed from: c  reason: collision with root package name */
    public final b f5442c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f5443d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f5444e;

    /* renamed from: f  reason: collision with root package name */
    public final j f5445f = new j(new f(this, 14));

    /* renamed from: g  reason: collision with root package name */
    public boolean f5446g;

    public h(Context context, String str, b bVar, boolean z9, boolean z10) {
        k.f(context, "context");
        k.f(bVar, "callback");
        this.f5440a = context;
        this.f5441b = str;
        this.f5442c = bVar;
        this.f5443d = z9;
        this.f5444e = z10;
    }

    public final void close() {
        if (this.f5445f.f2051b != p.f2054a) {
            ((g) this.f5445f.getValue()).close();
        }
    }

    public final String getDatabaseName() {
        return this.f5441b;
    }

    public final a i0() {
        return ((g) this.f5445f.getValue()).a(true);
    }

    public final void setWriteAheadLoggingEnabled(boolean z9) {
        if (this.f5445f.f2051b != p.f2054a) {
            ((g) this.f5445f.getValue()).setWriteAheadLoggingEnabled(z9);
        }
        this.f5446g = z9;
    }
}
