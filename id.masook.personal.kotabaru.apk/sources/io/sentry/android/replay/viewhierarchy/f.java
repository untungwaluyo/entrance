package io.sentry.android.replay.viewhierarchy;

import C0.b;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Iterator;

public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    public final int f18813a;

    /* renamed from: b  reason: collision with root package name */
    public final int f18814b;

    /* renamed from: c  reason: collision with root package name */
    public final float f18815c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f18816d;

    /* renamed from: e  reason: collision with root package name */
    public final Rect f18817e;

    /* renamed from: f  reason: collision with root package name */
    public ArrayList f18818f;

    public f(int i6, int i9, float f9, f fVar, boolean z9, Rect rect) {
        this.f18813a = i6;
        this.f18814b = i9;
        this.f18815c = f9;
        this.f18816d = z9;
        this.f18817e = rect;
    }

    public final void a(b bVar) {
        ArrayList arrayList;
        if (((Boolean) bVar.invoke(this)).booleanValue() && (arrayList = this.f18818f) != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((f) it.next()).a(bVar);
            }
        }
    }
}
