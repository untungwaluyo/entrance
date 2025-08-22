package b4;

import Q2.e;
import java.util.Collections;
import java.util.HashSet;

/* renamed from: b4.a  reason: case insensitive filesystem */
public final class C0405a {

    /* renamed from: a  reason: collision with root package name */
    public String f8842a = null;

    /* renamed from: b  reason: collision with root package name */
    public final HashSet f8843b;

    /* renamed from: c  reason: collision with root package name */
    public final HashSet f8844c;

    /* renamed from: d  reason: collision with root package name */
    public int f8845d;

    /* renamed from: e  reason: collision with root package name */
    public int f8846e;

    /* renamed from: f  reason: collision with root package name */
    public d f8847f;

    /* renamed from: g  reason: collision with root package name */
    public final HashSet f8848g;

    public C0405a(Class cls, Class[] clsArr) {
        HashSet hashSet = new HashSet();
        this.f8843b = hashSet;
        this.f8844c = new HashSet();
        this.f8845d = 0;
        this.f8846e = 0;
        this.f8848g = new HashSet();
        hashSet.add(p.a(cls));
        for (Class cls2 : clsArr) {
            e.d(cls2, "Null interface");
            this.f8843b.add(p.a(cls2));
        }
    }

    public final void a(h hVar) {
        if (!this.f8843b.contains(hVar.f8869a)) {
            this.f8844c.add(hVar);
            return;
        }
        throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
    }

    public final C0406b b() {
        boolean z9;
        if (this.f8847f != null) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9) {
            return new C0406b(this.f8842a, new HashSet(this.f8843b), new HashSet(this.f8844c), this.f8845d, this.f8846e, this.f8847f, this.f8848g);
        }
        throw new IllegalStateException("Missing required property: factory.");
    }

    public final void c(int i6) {
        boolean z9;
        if (this.f8845d == 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9) {
            this.f8845d = i6;
            return;
        }
        throw new IllegalStateException("Instantiation type has already been set.");
    }

    public C0405a(p pVar, p[] pVarArr) {
        HashSet hashSet = new HashSet();
        this.f8843b = hashSet;
        this.f8844c = new HashSet();
        this.f8845d = 0;
        this.f8846e = 0;
        this.f8848g = new HashSet();
        hashSet.add(pVar);
        for (p d9 : pVarArr) {
            e.d(d9, "Null interface");
        }
        Collections.addAll(this.f8843b, pVarArr);
    }
}
