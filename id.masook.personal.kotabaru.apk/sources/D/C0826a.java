package d;

import V.C0212w;
import android.support.v4.media.session.h;
import android.window.BackEvent;
import kotlin.jvm.internal.k;

/* renamed from: d.a  reason: case insensitive filesystem */
public final class C0826a {

    /* renamed from: a  reason: collision with root package name */
    public final float f15468a;

    /* renamed from: b  reason: collision with root package name */
    public final float f15469b;

    /* renamed from: c  reason: collision with root package name */
    public final float f15470c;

    /* renamed from: d  reason: collision with root package name */
    public final int f15471d;

    public C0826a(BackEvent backEvent) {
        k.f(backEvent, "backEvent");
        float m4 = C0212w.m(backEvent);
        float n5 = C0212w.n(backEvent);
        float j = C0212w.j(backEvent);
        int l5 = C0212w.l(backEvent);
        this.f15468a = m4;
        this.f15469b = n5;
        this.f15470c = j;
        this.f15471d = l5;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackEventCompat{touchX=");
        sb.append(this.f15468a);
        sb.append(", touchY=");
        sb.append(this.f15469b);
        sb.append(", progress=");
        sb.append(this.f15470c);
        sb.append(", swipeEdge=");
        return h.o(sb, this.f15471d, '}');
    }
}
