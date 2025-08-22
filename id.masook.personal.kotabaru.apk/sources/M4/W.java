package M4;

import d8.s;
import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.internal.k;

public final class W {

    /* renamed from: a  reason: collision with root package name */
    public final h0 f3997a;

    /* renamed from: b  reason: collision with root package name */
    public final i0 f3998b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3999c = a();

    /* renamed from: d  reason: collision with root package name */
    public int f4000d = -1;

    /* renamed from: e  reason: collision with root package name */
    public N f4001e;

    public W(h0 h0Var, i0 i0Var) {
        k.f(h0Var, "timeProvider");
        k.f(i0Var, "uuidGenerator");
        this.f3997a = h0Var;
        this.f3998b = i0Var;
    }

    public final String a() {
        this.f3998b.getClass();
        UUID randomUUID = UUID.randomUUID();
        k.e(randomUUID, "randomUUID()");
        String uuid = randomUUID.toString();
        k.e(uuid, "uuidGenerator.next().toString()");
        String lowerCase = s.y(uuid, "-", "").toLowerCase(Locale.ROOT);
        k.e(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
