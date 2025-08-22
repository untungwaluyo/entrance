package X0;

import A3.b;
import G3.f;
import I4.w;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import androidx.core.view.ViewCompat;
import androidx.datastore.preferences.protobuf.i0;
import io.sentry.hints.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import u.e;
import u.g;

public abstract class n implements Cloneable {

    /* renamed from: w  reason: collision with root package name */
    public static final Animator[] f6332w = new Animator[0];
    public static final int[] x = {2, 1, 3, 4};

    /* renamed from: y  reason: collision with root package name */
    public static final i f6333y = new i(16);

    /* renamed from: z  reason: collision with root package name */
    public static final ThreadLocal f6334z = new ThreadLocal();

    /* renamed from: a  reason: collision with root package name */
    public final String f6335a = getClass().getName();

    /* renamed from: b  reason: collision with root package name */
    public long f6336b = -1;

    /* renamed from: c  reason: collision with root package name */
    public long f6337c = -1;

    /* renamed from: d  reason: collision with root package name */
    public TimeInterpolator f6338d = null;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f6339e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f6340f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    public w f6341g = new w(8);

    /* renamed from: h  reason: collision with root package name */
    public w f6342h = new w(8);

    /* renamed from: i  reason: collision with root package name */
    public C0244a f6343i = null;
    public final int[] j = x;

    /* renamed from: k  reason: collision with root package name */
    public ArrayList f6344k;

    /* renamed from: l  reason: collision with root package name */
    public ArrayList f6345l;

    /* renamed from: m  reason: collision with root package name */
    public k[] f6346m;

    /* renamed from: n  reason: collision with root package name */
    public final ArrayList f6347n = new ArrayList();

    /* renamed from: o  reason: collision with root package name */
    public Animator[] f6348o = f6332w;

    /* renamed from: p  reason: collision with root package name */
    public int f6349p = 0;

    /* renamed from: q  reason: collision with root package name */
    public boolean f6350q = false;

    /* renamed from: r  reason: collision with root package name */
    public boolean f6351r = false;

    /* renamed from: s  reason: collision with root package name */
    public n f6352s = null;

    /* renamed from: t  reason: collision with root package name */
    public ArrayList f6353t = null;

    /* renamed from: u  reason: collision with root package name */
    public ArrayList f6354u = new ArrayList();

    /* renamed from: v  reason: collision with root package name */
    public i f6355v = f6333y;

    public static void b(w wVar, View view, v vVar) {
        ((e) wVar.f2683b).put(view, vVar);
        int id2 = view.getId();
        if (id2 >= 0) {
            SparseArray sparseArray = (SparseArray) wVar.f2684c;
            if (sparseArray.indexOfKey(id2) >= 0) {
                sparseArray.put(id2, (Object) null);
            } else {
                sparseArray.put(id2, view);
            }
        }
        String B9 = ViewCompat.B(view);
        if (B9 != null) {
            e eVar = (e) wVar.f2686e;
            if (eVar.containsKey(B9)) {
                eVar.put(B9, (Object) null);
            } else {
                eVar.put(B9, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                g gVar = (g) wVar.f2685d;
                if (gVar.f(itemIdAtPosition) >= 0) {
                    View view2 = (View) gVar.d(itemIdAtPosition);
                    if (view2 != null) {
                        view2.setHasTransientState(false);
                        gVar.h(itemIdAtPosition, (Object) null);
                        return;
                    }
                    return;
                }
                view.setHasTransientState(true);
                gVar.h(itemIdAtPosition, view);
            }
        }
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [u.i, java.lang.Object, u.e] */
    public static e o() {
        ThreadLocal threadLocal = f6334z;
        e eVar = (e) threadLocal.get();
        if (eVar != null) {
            return eVar;
        }
        ? iVar = new u.i(0);
        threadLocal.set(iVar);
        return iVar;
    }

    public static boolean v(v vVar, v vVar2, String str) {
        Object obj = vVar.f6366a.get(str);
        Object obj2 = vVar2.f6366a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A(View view) {
        if (this.f6350q) {
            if (!this.f6351r) {
                ArrayList arrayList = this.f6347n;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f6348o);
                this.f6348o = f6332w;
                for (int i6 = size - 1; i6 >= 0; i6--) {
                    Animator animator = animatorArr[i6];
                    animatorArr[i6] = null;
                    animator.resume();
                }
                this.f6348o = animatorArr;
                w(this, m.e0);
            }
            this.f6350q = false;
        }
    }

    public void B() {
        I();
        e o5 = o();
        Iterator it = this.f6354u.iterator();
        while (it.hasNext()) {
            Animator animator = (Animator) it.next();
            if (o5.containsKey(animator)) {
                I();
                if (animator != null) {
                    animator.addListener(new b(this, o5));
                    long j5 = this.f6337c;
                    if (j5 >= 0) {
                        animator.setDuration(j5);
                    }
                    long j9 = this.f6336b;
                    if (j9 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j9);
                    }
                    TimeInterpolator timeInterpolator = this.f6338d;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new f((Object) this, 6));
                    animator.start();
                }
            }
        }
        this.f6354u.clear();
        l();
    }

    public void C(long j5) {
        this.f6337c = j5;
    }

    public void E(TimeInterpolator timeInterpolator) {
        this.f6338d = timeInterpolator;
    }

    public void F(i iVar) {
        if (iVar == null) {
            this.f6355v = f6333y;
        } else {
            this.f6355v = iVar;
        }
    }

    public void H(long j5) {
        this.f6336b = j5;
    }

    public final void I() {
        if (this.f6349p == 0) {
            w(this, m.f6328a0);
            this.f6351r = false;
        }
        this.f6349p++;
    }

    public String J(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.f6337c != -1) {
            sb.append("dur(");
            sb.append(this.f6337c);
            sb.append(") ");
        }
        if (this.f6336b != -1) {
            sb.append("dly(");
            sb.append(this.f6336b);
            sb.append(") ");
        }
        if (this.f6338d != null) {
            sb.append("interp(");
            sb.append(this.f6338d);
            sb.append(") ");
        }
        ArrayList arrayList = this.f6339e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f6340f;
        if (size > 0 || arrayList2.size() > 0) {
            sb.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    if (i6 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList.get(i6));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                    if (i9 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList2.get(i9));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    public void a(k kVar) {
        if (this.f6353t == null) {
            this.f6353t = new ArrayList();
        }
        this.f6353t.add(kVar);
    }

    public abstract void c(v vVar);

    public void cancel() {
        ArrayList arrayList = this.f6347n;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f6348o);
        this.f6348o = f6332w;
        for (int i6 = size - 1; i6 >= 0; i6--) {
            Animator animator = animatorArr[i6];
            animatorArr[i6] = null;
            animator.cancel();
        }
        this.f6348o = animatorArr;
        w(this, m.f6330c0);
    }

    public final void d(View view, boolean z9) {
        if (view != null) {
            view.getId();
            if (view.getParent() instanceof ViewGroup) {
                v vVar = new v(view);
                if (z9) {
                    f(vVar);
                } else {
                    c(vVar);
                }
                vVar.f6368c.add(this);
                e(vVar);
                if (z9) {
                    b(this.f6341g, view, vVar);
                } else {
                    b(this.f6342h, view, vVar);
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                    d(viewGroup.getChildAt(i6), z9);
                }
            }
        }
    }

    public abstract void f(v vVar);

    public final void g(ViewGroup viewGroup, boolean z9) {
        h(z9);
        ArrayList arrayList = this.f6339e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f6340f;
        if (size > 0 || arrayList2.size() > 0) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                View findViewById = viewGroup.findViewById(((Integer) arrayList.get(i6)).intValue());
                if (findViewById != null) {
                    v vVar = new v(findViewById);
                    if (z9) {
                        f(vVar);
                    } else {
                        c(vVar);
                    }
                    vVar.f6368c.add(this);
                    e(vVar);
                    if (z9) {
                        b(this.f6341g, findViewById, vVar);
                    } else {
                        b(this.f6342h, findViewById, vVar);
                    }
                }
            }
            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                View view = (View) arrayList2.get(i9);
                v vVar2 = new v(view);
                if (z9) {
                    f(vVar2);
                } else {
                    c(vVar2);
                }
                vVar2.f6368c.add(this);
                e(vVar2);
                if (z9) {
                    b(this.f6341g, view, vVar2);
                } else {
                    b(this.f6342h, view, vVar2);
                }
            }
            return;
        }
        d(viewGroup, z9);
    }

    public final void h(boolean z9) {
        if (z9) {
            ((e) this.f6341g.f2683b).clear();
            ((SparseArray) this.f6341g.f2684c).clear();
            ((g) this.f6341g.f2685d).b();
            return;
        }
        ((e) this.f6342h.f2683b).clear();
        ((SparseArray) this.f6342h.f2684c).clear();
        ((g) this.f6342h.f2685d).b();
    }

    /* renamed from: i */
    public n clone() {
        try {
            n nVar = (n) super.clone();
            nVar.f6354u = new ArrayList();
            nVar.f6341g = new w(8);
            nVar.f6342h = new w(8);
            nVar.f6344k = null;
            nVar.f6345l = null;
            nVar.f6352s = this;
            nVar.f6353t = null;
            return nVar;
        } catch (CloneNotSupportedException e9) {
            throw new RuntimeException(e9);
        }
    }

    public Animator j(ViewGroup viewGroup, v vVar, v vVar2) {
        return null;
    }

    /* JADX WARNING: type inference failed for: r3v11, types: [java.lang.Object, X0.j] */
    public void k(ViewGroup viewGroup, w wVar, w wVar2, ArrayList arrayList, ArrayList arrayList2) {
        int i6;
        v vVar;
        View view;
        v vVar2;
        Animator animator;
        e o5 = o();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        n().getClass();
        int i9 = 0;
        while (i9 < size) {
            v vVar3 = (v) arrayList.get(i9);
            v vVar4 = (v) arrayList2.get(i9);
            if (vVar3 != null && !vVar3.f6368c.contains(this)) {
                vVar3 = null;
            }
            if (vVar4 != null && !vVar4.f6368c.contains(this)) {
                vVar4 = null;
            }
            if (!(vVar3 == null && vVar4 == null) && (vVar3 == null || vVar4 == null || s(vVar3, vVar4))) {
                Animator j5 = j(viewGroup, vVar3, vVar4);
                if (j5 != null) {
                    String str = this.f6335a;
                    if (vVar4 != null) {
                        String[] p5 = p();
                        view = vVar4.f6367b;
                        if (p5 != null && p5.length > 0) {
                            vVar2 = new v(view);
                            v vVar5 = (v) ((e) wVar2.f2683b).get(view);
                            i6 = size;
                            if (vVar5 != null) {
                                int i10 = 0;
                                while (i10 < p5.length) {
                                    HashMap hashMap = vVar2.f6366a;
                                    String str2 = p5[i10];
                                    hashMap.put(str2, vVar5.f6366a.get(str2));
                                    i10++;
                                    ArrayList arrayList3 = arrayList;
                                    p5 = p5;
                                }
                            }
                            int i11 = o5.f23408c;
                            int i12 = 0;
                            while (true) {
                                if (i12 >= i11) {
                                    animator = j5;
                                    break;
                                }
                                j jVar = (j) o5.get((Animator) o5.f(i12));
                                if (jVar.f6323c != null && jVar.f6321a == view && jVar.f6322b.equals(str) && jVar.f6323c.equals(vVar2)) {
                                    animator = null;
                                    break;
                                }
                                i12++;
                            }
                        } else {
                            w wVar3 = wVar2;
                            i6 = size;
                            animator = j5;
                            vVar2 = null;
                        }
                        j5 = animator;
                        vVar = vVar2;
                    } else {
                        w wVar4 = wVar2;
                        i6 = size;
                        view = vVar3.f6367b;
                        vVar = null;
                    }
                    if (j5 != null) {
                        WindowId windowId = viewGroup.getWindowId();
                        ? obj = new Object();
                        obj.f6321a = view;
                        obj.f6322b = str;
                        obj.f6323c = vVar;
                        obj.f6324d = windowId;
                        obj.f6325e = this;
                        obj.f6326f = j5;
                        o5.put(j5, obj);
                        this.f6354u.add(j5);
                    }
                    i9++;
                    size = i6;
                }
            } else {
                ViewGroup viewGroup2 = viewGroup;
            }
            w wVar5 = wVar2;
            i6 = size;
            i9++;
            size = i6;
        }
        if (sparseIntArray.size() != 0) {
            for (int i13 = 0; i13 < sparseIntArray.size(); i13++) {
                j jVar2 = (j) o5.get((Animator) this.f6354u.get(sparseIntArray.keyAt(i13)));
                long startDelay = jVar2.f6326f.getStartDelay();
                jVar2.f6326f.setStartDelay(startDelay + (((long) sparseIntArray.valueAt(i13)) - Long.MAX_VALUE));
            }
        }
    }

    public final void l() {
        int i6 = this.f6349p - 1;
        this.f6349p = i6;
        if (i6 == 0) {
            w(this, m.f6329b0);
            for (int i9 = 0; i9 < ((g) this.f6341g.f2685d).i(); i9++) {
                View view = (View) ((g) this.f6341g.f2685d).j(i9);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i10 = 0; i10 < ((g) this.f6342h.f2685d).i(); i10++) {
                View view2 = (View) ((g) this.f6342h.f2685d).j(i10);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.f6351r = true;
        }
    }

    public final v m(View view, boolean z9) {
        ArrayList arrayList;
        ArrayList arrayList2;
        C0244a aVar = this.f6343i;
        if (aVar != null) {
            return aVar.m(view, z9);
        }
        if (z9) {
            arrayList = this.f6344k;
        } else {
            arrayList = this.f6345l;
        }
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                i6 = -1;
                break;
            }
            v vVar = (v) arrayList.get(i6);
            if (vVar == null) {
                return null;
            }
            if (vVar.f6367b == view) {
                break;
            }
            i6++;
        }
        if (i6 < 0) {
            return null;
        }
        if (z9) {
            arrayList2 = this.f6345l;
        } else {
            arrayList2 = this.f6344k;
        }
        return (v) arrayList2.get(i6);
    }

    public final n n() {
        C0244a aVar = this.f6343i;
        if (aVar != null) {
            return aVar.n();
        }
        return this;
    }

    public String[] p() {
        return null;
    }

    public final v q(View view, boolean z9) {
        w wVar;
        C0244a aVar = this.f6343i;
        if (aVar != null) {
            return aVar.q(view, z9);
        }
        if (z9) {
            wVar = this.f6341g;
        } else {
            wVar = this.f6342h;
        }
        return (v) ((e) wVar.f2683b).get(view);
    }

    public boolean s(v vVar, v vVar2) {
        if (vVar == null || vVar2 == null) {
            return false;
        }
        String[] p5 = p();
        if (p5 != null) {
            int length = p5.length;
            int i6 = 0;
            while (i6 < length) {
                if (!v(vVar, vVar2, p5[i6])) {
                    i6++;
                }
            }
            return false;
        }
        for (String v9 : vVar.f6366a.keySet()) {
            if (v(vVar, vVar2, v9)) {
            }
        }
        return false;
        return true;
    }

    public final boolean t(View view) {
        int id2 = view.getId();
        ArrayList arrayList = this.f6339e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f6340f;
        if ((size != 0 || arrayList2.size() != 0) && !arrayList.contains(Integer.valueOf(id2)) && !arrayList2.contains(view)) {
            return false;
        }
        return true;
    }

    public final String toString() {
        return J("");
    }

    public final void w(n nVar, m mVar) {
        n nVar2 = this.f6352s;
        if (nVar2 != null) {
            nVar2.w(nVar, mVar);
        }
        ArrayList arrayList = this.f6353t;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.f6353t.size();
            k[] kVarArr = this.f6346m;
            if (kVarArr == null) {
                kVarArr = new k[size];
            }
            this.f6346m = null;
            k[] kVarArr2 = (k[]) this.f6353t.toArray(kVarArr);
            for (int i6 = 0; i6 < size; i6++) {
                mVar.j(kVarArr2[i6], nVar);
                kVarArr2[i6] = null;
            }
            this.f6346m = kVarArr2;
        }
    }

    public void y(ViewGroup viewGroup) {
        if (!this.f6351r) {
            ArrayList arrayList = this.f6347n;
            int size = arrayList.size();
            Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f6348o);
            this.f6348o = f6332w;
            for (int i6 = size - 1; i6 >= 0; i6--) {
                Animator animator = animatorArr[i6];
                animatorArr[i6] = null;
                animator.pause();
            }
            this.f6348o = animatorArr;
            w(this, m.f6331d0);
            this.f6350q = true;
        }
    }

    public n z(k kVar) {
        n nVar;
        ArrayList arrayList = this.f6353t;
        if (arrayList == null) {
            return this;
        }
        if (!arrayList.remove(kVar) && (nVar = this.f6352s) != null) {
            nVar.z(kVar);
        }
        if (this.f6353t.size() == 0) {
            this.f6353t = null;
        }
        return this;
    }

    public void G() {
    }

    public void D(i0 i0Var) {
    }

    public void e(v vVar) {
    }
}
