package s0;

import R.c;
import android.animation.Animator;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.view.ViewCompat;
import b3.B;
import i.C1093t;
import id.masook.personal.kotabaru.R;
import io.sentry.C1219j1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.internal.j;
import q4.C1613b;
import z.e;

/* renamed from: s0.h  reason: case insensitive filesystem */
public final class C1700h {

    /* renamed from: a  reason: collision with root package name */
    public final ViewGroup f23033a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f23034b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f23035c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public boolean f23036d = false;

    /* renamed from: e  reason: collision with root package name */
    public boolean f23037e = false;

    public C1700h(ViewGroup viewGroup) {
        this.f23033a = viewGroup;
    }

    public static C1700h f(ViewGroup viewGroup, B b9) {
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof C1700h) {
            return (C1700h) tag;
        }
        b9.getClass();
        C1700h hVar = new C1700h(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, hVar);
        return hVar;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [R.c, java.lang.Object] */
    public final void a(int i6, int i9, K k2) {
        synchronized (this.f23034b) {
            try {
                ? obj = new Object();
                P d9 = d(k2.f22961c);
                if (d9 != null) {
                    d9.c(i6, i9);
                    return;
                }
                P p5 = new P(i6, i9, k2, obj);
                this.f23034b.add(p5);
                p5.f22984d.add(new O(this, p5, 0));
                p5.f22984d.add(new O(this, p5, 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r10v10, types: [R.c, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r13v17, types: [s0.f, java.lang.Object, i.t] */
    /* JADX WARNING: type inference failed for: r10v11, types: [R.c, java.lang.Object] */
    public final void b(ArrayList arrayList, boolean z9) {
        int i6;
        HashMap hashMap;
        Iterator it;
        ArrayList arrayList2;
        boolean z10;
        ArrayList arrayList3 = arrayList;
        boolean z11 = z9;
        Iterator it2 = arrayList.iterator();
        P p5 = null;
        P p7 = null;
        while (true) {
            i6 = 2;
            if (!it2.hasNext()) {
                break;
            }
            P p9 = (P) it2.next();
            int c9 = j.c(p9.f22983c.f23076G);
            int d9 = e.d(p9.f22981a);
            if (d9 != 0) {
                if (d9 != 1) {
                    if (!(d9 == 2 || d9 == 3)) {
                    }
                } else if (c9 != 2) {
                    p7 = p9;
                }
            }
            if (c9 == 2 && p5 == null) {
                p5 = p9;
            }
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(p5);
            Objects.toString(p7);
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList(arrayList3);
        C1709q qVar = ((P) arrayList3.get(arrayList.size() - 1)).f22983c;
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            C1708p pVar = ((P) it3.next()).f22983c.f23079J;
            C1708p pVar2 = qVar.f23079J;
            pVar.f23060b = pVar2.f23060b;
            pVar.f23061c = pVar2.f23061c;
            pVar.f23062d = pVar2.f23062d;
            pVar.f23063e = pVar2.f23063e;
        }
        Iterator it4 = arrayList.iterator();
        while (true) {
            boolean z12 = false;
            if (!it4.hasNext()) {
                break;
            }
            P p10 = (P) it4.next();
            ? obj = new Object();
            p10.d();
            HashSet hashSet = p10.f22985e;
            hashSet.add(obj);
            ? tVar = new C1093t(p10, obj);
            tVar.f23031d = false;
            tVar.f23030c = z11;
            arrayList4.add(tVar);
            ? obj2 = new Object();
            p10.d();
            hashSet.add(obj2);
            if (!z11 ? p10 == p7 : p10 == p5) {
                z12 = true;
            }
            C1093t tVar2 = new C1093t(p10, obj2);
            int i9 = p10.f22981a;
            C1709q qVar2 = p10.f22983c;
            if (i9 == 2) {
                if (z11) {
                    C1708p pVar3 = qVar2.f23079J;
                } else {
                    qVar2.getClass();
                }
                if (z11) {
                    C1708p pVar4 = qVar2.f23079J;
                } else {
                    C1708p pVar5 = qVar2.f23079J;
                }
            } else if (z11) {
                C1708p pVar6 = qVar2.f23079J;
            } else {
                qVar2.getClass();
            }
            if (z12) {
                if (z11) {
                    C1708p pVar7 = qVar2.f23079J;
                } else {
                    qVar2.getClass();
                }
            }
            arrayList5.add(tVar2);
            E2.j jVar = r10;
            E2.j jVar2 = new E2.j(this, arrayList6, p10, 14, false);
            p10.f22984d.add(jVar);
            arrayList6 = arrayList6;
        }
        ArrayList arrayList7 = arrayList6;
        HashMap hashMap2 = new HashMap();
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            P p11 = (P) ((C1699g) it5.next()).f17340a;
            int c10 = j.c(p11.f22983c.f23076G);
            int i10 = p11.f22981a;
        }
        Iterator it6 = arrayList5.iterator();
        while (it6.hasNext()) {
            C1699g gVar = (C1699g) it6.next();
            hashMap2.put((P) gVar.f17340a, Boolean.FALSE);
            gVar.d();
        }
        boolean containsValue = hashMap2.containsValue(Boolean.TRUE);
        ViewGroup viewGroup = this.f23033a;
        Context context = viewGroup.getContext();
        ArrayList arrayList8 = new ArrayList();
        Iterator it7 = arrayList4.iterator();
        boolean z13 = false;
        while (it7.hasNext()) {
            C1698f fVar = (C1698f) it7.next();
            P p12 = (P) fVar.f17340a;
            int c11 = j.c(p12.f22983c.f23076G);
            int i11 = p12.f22981a;
            if (c11 == i11 || !(c11 == i6 || i11 == i6)) {
                hashMap = hashMap2;
                it = it7;
                arrayList2 = arrayList7;
                fVar.d();
                arrayList7 = arrayList2;
                it7 = it;
                i6 = 2;
            } else {
                C1219j1 j = fVar.j(context);
                if (j == null) {
                    fVar.d();
                } else {
                    Animator animator = (Animator) j.f19016c;
                    if (animator == null) {
                        arrayList8.add(fVar);
                    } else {
                        P p13 = (P) fVar.f17340a;
                        boolean equals = Boolean.TRUE.equals(hashMap2.get(p13));
                        C1709q qVar3 = p13.f22983c;
                        if (equals) {
                            if (Log.isLoggable("FragmentManager", 2)) {
                                Objects.toString(qVar3);
                            }
                            fVar.d();
                        } else {
                            if (p13.f22981a == 3) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            hashMap = hashMap2;
                            ArrayList arrayList9 = arrayList7;
                            if (z10) {
                                arrayList9.remove(p13);
                            }
                            View view = qVar3.f23076G;
                            viewGroup.startViewTransition(view);
                            Iterator it8 = it7;
                            P p14 = p13;
                            Animator animator2 = animator;
                            C1698f fVar2 = fVar;
                            animator2.addListener(new C1696d(viewGroup, view, z10, p14, fVar2));
                            animator2.setTarget(view);
                            animator2.start();
                            if (Log.isLoggable("FragmentManager", 2)) {
                                p14.toString();
                            }
                            ((c) fVar2.f17341b).a(new C1219j1(18, animator2, p14, false));
                            arrayList7 = arrayList9;
                            it7 = it8;
                            i6 = 2;
                            z13 = true;
                        }
                    }
                }
                hashMap = hashMap2;
                it = it7;
                arrayList2 = arrayList7;
                arrayList7 = arrayList2;
                it7 = it;
                i6 = 2;
            }
            hashMap2 = hashMap;
        }
        ArrayList arrayList10 = arrayList7;
        Iterator it9 = arrayList8.iterator();
        while (it9.hasNext()) {
            C1698f fVar3 = (C1698f) it9.next();
            P p15 = (P) fVar3.f17340a;
            C1709q qVar4 = p15.f22983c;
            if (containsValue) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Objects.toString(qVar4);
                }
                fVar3.d();
            } else if (z13) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Objects.toString(qVar4);
                }
                fVar3.d();
            } else {
                View view2 = qVar4.f23076G;
                C1219j1 j5 = fVar3.j(context);
                j5.getClass();
                Animation animation = (Animation) j5.f19015b;
                animation.getClass();
                if (p15.f22981a != 1) {
                    view2.startAnimation(animation);
                    fVar3.d();
                } else {
                    viewGroup.startViewTransition(view2);
                    t tVar3 = new t(animation, viewGroup, view2);
                    tVar3.setAnimationListener(new C1697e(p15, viewGroup, view2, fVar3));
                    view2.startAnimation(tVar3);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        p15.toString();
                    }
                }
                ((c) fVar3.f17341b).a(new C1613b(view2, viewGroup, fVar3, p15));
            }
        }
        Iterator it10 = arrayList10.iterator();
        while (it10.hasNext()) {
            P p16 = (P) it10.next();
            j.a(p16.f22983c.f23076G, p16.f22981a);
        }
        arrayList10.clear();
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(p5);
            Objects.toString(p7);
        }
    }

    public final void c() {
        if (!this.f23037e) {
            if (!ViewCompat.H(this.f23033a)) {
                e();
                this.f23036d = false;
                return;
            }
            synchronized (this.f23034b) {
                try {
                    if (!this.f23034b.isEmpty()) {
                        ArrayList arrayList = new ArrayList(this.f23035c);
                        this.f23035c.clear();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            P p5 = (P) it.next();
                            if (Log.isLoggable("FragmentManager", 2)) {
                                Objects.toString(p5);
                            }
                            p5.a();
                            if (!p5.f22987g) {
                                this.f23035c.add(p5);
                            }
                        }
                        g();
                        ArrayList arrayList2 = new ArrayList(this.f23034b);
                        this.f23034b.clear();
                        this.f23035c.addAll(arrayList2);
                        Log.isLoggable("FragmentManager", 2);
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            ((P) it2.next()).d();
                        }
                        b(arrayList2, this.f23036d);
                        this.f23036d = false;
                        Log.isLoggable("FragmentManager", 2);
                    }
                } finally {
                }
            }
        }
    }

    public final P d(C1709q qVar) {
        Iterator it = this.f23034b.iterator();
        while (it.hasNext()) {
            P p5 = (P) it.next();
            if (p5.f22983c.equals(qVar) && !p5.f22986f) {
                return p5;
            }
        }
        return null;
    }

    public final void e() {
        Log.isLoggable("FragmentManager", 2);
        boolean H8 = ViewCompat.H(this.f23033a);
        synchronized (this.f23034b) {
            try {
                g();
                Iterator it = this.f23034b.iterator();
                while (it.hasNext()) {
                    ((P) it.next()).d();
                }
                Iterator it2 = new ArrayList(this.f23035c).iterator();
                while (it2.hasNext()) {
                    P p5 = (P) it2.next();
                    if (Log.isLoggable("FragmentManager", 2)) {
                        if (!H8) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("Container ");
                            sb.append(this.f23033a);
                            sb.append(" is not attached to window. ");
                        }
                        Objects.toString(p5);
                    }
                    p5.a();
                }
                Iterator it3 = new ArrayList(this.f23034b).iterator();
                while (it3.hasNext()) {
                    P p7 = (P) it3.next();
                    if (Log.isLoggable("FragmentManager", 2)) {
                        if (!H8) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Container ");
                            sb2.append(this.f23033a);
                            sb2.append(" is not attached to window. ");
                        }
                        Objects.toString(p7);
                    }
                    p7.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        Iterator it = this.f23034b.iterator();
        while (it.hasNext()) {
            P p5 = (P) it.next();
            if (p5.f22982b == 2) {
                p5.c(j.b(p5.f22983c.S().getVisibility()), 1);
            }
        }
    }
}
