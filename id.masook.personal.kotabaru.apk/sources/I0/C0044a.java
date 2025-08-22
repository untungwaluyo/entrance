package I0;

import L7.i;
import R0.b;
import S0.d;
import android.content.Context;
import android.content.Intent;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.k;

/* renamed from: I0.a  reason: case insensitive filesystem */
public final class C0044a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2259a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2260b;

    /* renamed from: c  reason: collision with root package name */
    public final d f2261c;

    /* renamed from: d  reason: collision with root package name */
    public final K f2262d;

    /* renamed from: e  reason: collision with root package name */
    public final List f2263e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f2264f;

    /* renamed from: g  reason: collision with root package name */
    public final J f2265g;

    /* renamed from: h  reason: collision with root package name */
    public final Executor f2266h;

    /* renamed from: i  reason: collision with root package name */
    public final Executor f2267i;
    public final Intent j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f2268k;

    /* renamed from: l  reason: collision with root package name */
    public final boolean f2269l;

    /* renamed from: m  reason: collision with root package name */
    public final Set f2270m;

    /* renamed from: n  reason: collision with root package name */
    public final String f2271n;

    /* renamed from: o  reason: collision with root package name */
    public final File f2272o;

    /* renamed from: p  reason: collision with root package name */
    public final Callable f2273p;

    /* renamed from: q  reason: collision with root package name */
    public final List f2274q;

    /* renamed from: r  reason: collision with root package name */
    public final List f2275r;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f2276s;

    /* renamed from: t  reason: collision with root package name */
    public final b f2277t;

    /* renamed from: u  reason: collision with root package name */
    public final i f2278u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f2279v = true;

    public C0044a(Context context, String str, d dVar, K k2, List list, boolean z9, J j5, Executor executor, Executor executor2, Intent intent, boolean z10, boolean z11, Set set, String str2, File file, Callable callable, List list2, List list3, boolean z12, b bVar, i iVar) {
        Executor executor3 = executor;
        Executor executor4 = executor2;
        List list4 = list2;
        List list5 = list3;
        k.f(context, "context");
        k.f(k2, "migrationContainer");
        k.f(executor3, "queryExecutor");
        k.f(executor4, "transactionExecutor");
        k.f(list4, "typeConverters");
        k.f(list5, "autoMigrationSpecs");
        this.f2259a = context;
        this.f2260b = str;
        this.f2261c = dVar;
        this.f2262d = k2;
        this.f2263e = list;
        this.f2264f = z9;
        this.f2265g = j5;
        this.f2266h = executor3;
        this.f2267i = executor4;
        this.j = intent;
        this.f2268k = z10;
        this.f2269l = z11;
        this.f2270m = set;
        this.f2271n = str2;
        this.f2272o = file;
        this.f2273p = callable;
        this.f2274q = list4;
        this.f2275r = list5;
        this.f2276s = z12;
        this.f2277t = bVar;
        this.f2278u = iVar;
    }
}
