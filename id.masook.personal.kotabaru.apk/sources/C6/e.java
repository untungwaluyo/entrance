package c6;

import L7.d;
import M5.b;
import N7.j;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import f8.C0966w;
import id.masook.masookpersonal.data.remote.api.APIServices;
import java.util.HashMap;
import java.util.List;
import k8.o;
import kotlin.jvm.internal.k;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final b f9163a;

    /* renamed from: b  reason: collision with root package name */
    public final APIServices f9164b;

    /* renamed from: c  reason: collision with root package name */
    public final J5.b f9165c;

    /* renamed from: d  reason: collision with root package name */
    public final F f9166d = new C();

    /* renamed from: e  reason: collision with root package name */
    public final F f9167e = new C();

    /* renamed from: f  reason: collision with root package name */
    public final F f9168f = new C();

    /* renamed from: g  reason: collision with root package name */
    public final F f9169g = new C();

    /* JADX WARNING: type inference failed for: r2v1, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v2, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v3, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v4, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    public e(J5.b bVar, b bVar2, APIServices aPIServices) {
        k.f(bVar2, "sessionManager");
        k.f(aPIServices, "apiServices");
        k.f(bVar, "localDBManager");
        this.f9163a = bVar2;
        this.f9164b = aPIServices;
        this.f9165c = bVar;
    }

    /* JADX WARNING: type inference failed for: r8v0, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r6v0, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r5v0, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r10v0, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r7v0, types: [kotlin.jvm.internal.r, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r9v0, types: [kotlin.jvm.internal.r, java.lang.Object] */
    public final Object a(String str, List list, j jVar) {
        HashMap hashMap = new HashMap();
        ? c9 = new C();
        ? c10 = new C();
        ? c11 = new C();
        ? c12 = new C();
        ? obj = new Object();
        ? obj2 = new Object();
        m8.e eVar = f8.F.f16199a;
        return C0966w.z(o.f20302a, new d(list, hashMap, this, str, c11, c10, obj, c9, obj2, c12, (d) null), jVar);
    }
}
