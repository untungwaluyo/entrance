package N0;

import I0.C0045b;
import K5.s;
import S0.a;
import S0.e;
import kotlin.jvm.internal.k;

public final class h implements e, C0045b {

    /* renamed from: a  reason: collision with root package name */
    public final e f4186a;

    /* renamed from: b  reason: collision with root package name */
    public final b f4187b;

    /* renamed from: c  reason: collision with root package name */
    public final e f4188c;

    public h(e eVar, b bVar) {
        k.f(eVar, "delegate");
        this.f4186a = eVar;
        this.f4187b = bVar;
        this.f4188c = new e(bVar);
        if (!(eVar instanceof h)) {
            bVar.f4165a = eVar;
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public final e b() {
        return this.f4186a;
    }

    public final void close() {
        this.f4188c.close();
    }

    public final String getDatabaseName() {
        return this.f4186a.getDatabaseName();
    }

    public final a i0() {
        s sVar = new s(12);
        e eVar = this.f4188c;
        eVar.f4176a.b(sVar);
        return eVar;
    }

    public final void setWriteAheadLoggingEnabled(boolean z9) {
        this.f4186a.setWriteAheadLoggingEnabled(z9);
    }
}
