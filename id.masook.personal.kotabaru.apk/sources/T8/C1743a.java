package t8;

import kotlin.jvm.internal.k;

/* renamed from: t8.a  reason: case insensitive filesystem */
public abstract class C1743a {

    /* renamed from: a  reason: collision with root package name */
    public final String f23362a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f23363b = true;

    /* renamed from: c  reason: collision with root package name */
    public C1744b f23364c;

    /* renamed from: d  reason: collision with root package name */
    public long f23365d = -1;

    public C1743a(String str) {
        k.f(str, "name");
        this.f23362a = str;
    }

    public abstract long a();

    public final String toString() {
        return this.f23362a;
    }
}
