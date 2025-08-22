package com.facetec.sdk;

import android.support.v4.media.session.h;
import com.facetec.sdk.ga;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

final class fy<T> extends ey<T> {

    /* renamed from: b  reason: collision with root package name */
    public static int f11434b;

    /* renamed from: c  reason: collision with root package name */
    public static int f11435c;

    /* renamed from: a  reason: collision with root package name */
    private final ea f11436a;

    /* renamed from: d  reason: collision with root package name */
    private final ey<T> f11437d;

    /* renamed from: e  reason: collision with root package name */
    private final Type f11438e;

    public fy(ea eaVar, ey<T> eyVar, Type type) {
        this.f11436a = eaVar;
        this.f11437d = eyVar;
        this.f11438e = type;
    }

    public static int c() {
        int i6 = f11434b;
        int i9 = i6 % 5917702;
        f11434b = i6 + 1;
        if (i9 != 0) {
            return f11435c;
        }
        int i10 = h.i(2113039429);
        f11435c = i10;
        return i10;
    }

    public final T b(gm gmVar) {
        return this.f11437d.b(gmVar);
    }

    public final void b(gr grVar, T t2) {
        ey<T> d9;
        ey<T> eyVar = this.f11437d;
        Type type = this.f11438e;
        if (t2 != null && ((type instanceof Class) || (type instanceof TypeVariable))) {
            type = t2.getClass();
        }
        if (type != this.f11438e) {
            eyVar = this.f11436a.d(gj.d(type));
            if (eyVar instanceof ga.d) {
                ey<T> eyVar2 = this.f11437d;
                while ((eyVar2 instanceof gc) && (d9 = ((gc) eyVar2).d()) != eyVar2) {
                    eyVar2 = d9;
                }
                if (!(eyVar2 instanceof ga.d)) {
                    eyVar = this.f11437d;
                }
            }
        }
        eyVar.b(grVar, t2);
    }
}
