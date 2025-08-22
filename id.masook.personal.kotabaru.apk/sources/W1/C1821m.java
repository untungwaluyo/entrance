package w1;

import java.util.Arrays;
import java.util.List;
import p1.h;
import p1.u;
import r1.c;
import r1.d;
import x1.b;

/* renamed from: w1.m  reason: case insensitive filesystem */
public final class C1821m implements C1810b {

    /* renamed from: a  reason: collision with root package name */
    public final String f23863a;

    /* renamed from: b  reason: collision with root package name */
    public final List f23864b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f23865c;

    public C1821m(String str, List list, boolean z9) {
        this.f23863a = str;
        this.f23864b = list;
        this.f23865c = z9;
    }

    public final c a(u uVar, h hVar, b bVar) {
        return new d(uVar, bVar, this, hVar);
    }

    public final String toString() {
        return "ShapeGroup{name='" + this.f23863a + "' Shapes: " + Arrays.toString(this.f23864b.toArray()) + '}';
    }
}
