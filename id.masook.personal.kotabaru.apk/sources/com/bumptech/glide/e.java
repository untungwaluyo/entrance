package com.bumptech.glide;

import F2.h;
import J1.n;
import K1.f;
import Z1.a;
import android.content.Context;
import android.content.ContextWrapper;
import b2.C0333b;
import b3.C;
import com.google.android.gms.internal.measurement.I1;
import d4.C0846b;
import java.util.List;

public final class e extends ContextWrapper {

    /* renamed from: k  reason: collision with root package name */
    public static final a f9232k;

    /* renamed from: a  reason: collision with root package name */
    public final f f9233a;

    /* renamed from: b  reason: collision with root package name */
    public final h f9234b;

    /* renamed from: c  reason: collision with root package name */
    public final C0846b f9235c;

    /* renamed from: d  reason: collision with root package name */
    public final C f9236d;

    /* renamed from: e  reason: collision with root package name */
    public final List f9237e;

    /* renamed from: f  reason: collision with root package name */
    public final u.e f9238f;

    /* renamed from: g  reason: collision with root package name */
    public final n f9239g;

    /* renamed from: h  reason: collision with root package name */
    public final f f9240h;

    /* renamed from: i  reason: collision with root package name */
    public final int f9241i = 4;
    public Z1.f j;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.bumptech.glide.a, java.lang.Object] */
    static {
        ? obj = new Object();
        obj.f9214a = C0333b.f7981a;
        f9232k = obj;
    }

    public e(Context context, f fVar, I1 i12, C0846b bVar, C c9, u.e eVar, List list, n nVar, f fVar2) {
        super(context.getApplicationContext());
        this.f9233a = fVar;
        this.f9235c = bVar;
        this.f9236d = c9;
        this.f9237e = list;
        this.f9238f = eVar;
        this.f9239g = nVar;
        this.f9240h = fVar2;
        this.f9234b = new h((Object) i12);
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [Z1.a, Z1.f] */
    public final synchronized Z1.f a() {
        try {
            if (this.j == null) {
                this.f9236d.getClass();
                ? aVar = new a();
                aVar.f6591n = true;
                this.j = aVar;
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return this.j;
    }

    public final i b() {
        return (i) this.f9234b.get();
    }
}
