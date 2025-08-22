package c1;

import java.util.LinkedHashSet;
import java.util.UUID;
import kotlin.jvm.internal.k;
import l1.q;

public abstract class L {

    /* renamed from: a  reason: collision with root package name */
    public final UUID f8994a;

    /* renamed from: b  reason: collision with root package name */
    public final q f8995b;

    /* renamed from: c  reason: collision with root package name */
    public final LinkedHashSet f8996c;

    public L(UUID uuid, q qVar, LinkedHashSet linkedHashSet) {
        k.f(uuid, "id");
        k.f(qVar, "workSpec");
        k.f(linkedHashSet, "tags");
        this.f8994a = uuid;
        this.f8995b = qVar;
        this.f8996c = linkedHashSet;
    }
}
