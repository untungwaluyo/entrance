package X0;

import I4.w;
import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import androidx.datastore.preferences.protobuf.i0;
import io.sentry.hints.i;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.j;
import z.e;

/* renamed from: X0.a  reason: case insensitive filesystem */
public final class C0244a extends n {

    /* renamed from: A  reason: collision with root package name */
    public ArrayList f6296A = new ArrayList();

    /* renamed from: B  reason: collision with root package name */
    public boolean f6297B = true;

    /* renamed from: C  reason: collision with root package name */
    public int f6298C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f6299D = false;

    /* renamed from: E  reason: collision with root package name */
    public int f6300E = 0;

    public C0244a() {
        N(1);
        K(new C0251h(2));
        K(new n());
        K(new C0251h(1));
    }

    public final void A(View view) {
        super.A(view);
        int size = this.f6296A.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((n) this.f6296A.get(i6)).A(view);
        }
    }

    public final void B() {
        if (this.f6296A.isEmpty()) {
            I();
            l();
            return;
        }
        s sVar = new s();
        sVar.f6364b = this;
        Iterator it = this.f6296A.iterator();
        while (it.hasNext()) {
            ((n) it.next()).a(sVar);
        }
        this.f6298C = this.f6296A.size();
        if (!this.f6297B) {
            for (int i6 = 1; i6 < this.f6296A.size(); i6++) {
                ((n) this.f6296A.get(i6 - 1)).a(new s((n) this.f6296A.get(i6)));
            }
            n nVar = (n) this.f6296A.get(0);
            if (nVar != null) {
                nVar.B();
                return;
            }
            return;
        }
        Iterator it2 = this.f6296A.iterator();
        while (it2.hasNext()) {
            ((n) it2.next()).B();
        }
    }

    public final void D(i0 i0Var) {
        this.f6300E |= 8;
        int size = this.f6296A.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((n) this.f6296A.get(i6)).D(i0Var);
        }
    }

    public final void F(i iVar) {
        super.F(iVar);
        this.f6300E |= 4;
        if (this.f6296A != null) {
            for (int i6 = 0; i6 < this.f6296A.size(); i6++) {
                ((n) this.f6296A.get(i6)).F(iVar);
            }
        }
    }

    public final void G() {
        this.f6300E |= 2;
        int size = this.f6296A.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((n) this.f6296A.get(i6)).G();
        }
    }

    public final void H(long j) {
        this.f6336b = j;
    }

    public final String J(String str) {
        String J9 = super.J(str);
        for (int i6 = 0; i6 < this.f6296A.size(); i6++) {
            StringBuilder c9 = e.c(J9, "\n");
            c9.append(((n) this.f6296A.get(i6)).J(str + "  "));
            J9 = c9.toString();
        }
        return J9;
    }

    public final void K(n nVar) {
        this.f6296A.add(nVar);
        nVar.f6343i = this;
        long j = this.f6337c;
        if (j >= 0) {
            nVar.C(j);
        }
        if ((this.f6300E & 1) != 0) {
            nVar.E(this.f6338d);
        }
        if ((this.f6300E & 2) != 0) {
            nVar.G();
        }
        if ((this.f6300E & 4) != 0) {
            nVar.F(this.f6355v);
        }
        if ((this.f6300E & 8) != 0) {
            nVar.D((i0) null);
        }
    }

    /* renamed from: L */
    public final void C(long j) {
        ArrayList arrayList;
        this.f6337c = j;
        if (j >= 0 && (arrayList = this.f6296A) != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((n) this.f6296A.get(i6)).C(j);
            }
        }
    }

    /* renamed from: M */
    public final void E(TimeInterpolator timeInterpolator) {
        this.f6300E |= 1;
        ArrayList arrayList = this.f6296A;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((n) this.f6296A.get(i6)).E(timeInterpolator);
            }
        }
        this.f6338d = timeInterpolator;
    }

    public final void N(int i6) {
        if (i6 == 0) {
            this.f6297B = true;
        } else if (i6 == 1) {
            this.f6297B = false;
        } else {
            throw new AndroidRuntimeException(j.e(i6, "Invalid parameter for TransitionSet ordering: "));
        }
    }

    public final void c(v vVar) {
        if (t(vVar.f6367b)) {
            Iterator it = this.f6296A.iterator();
            while (it.hasNext()) {
                n nVar = (n) it.next();
                if (nVar.t(vVar.f6367b)) {
                    nVar.c(vVar);
                    vVar.f6368c.add(nVar);
                }
            }
        }
    }

    public final void cancel() {
        super.cancel();
        int size = this.f6296A.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((n) this.f6296A.get(i6)).cancel();
        }
    }

    public final void e(v vVar) {
        int size = this.f6296A.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((n) this.f6296A.get(i6)).e(vVar);
        }
    }

    public final void f(v vVar) {
        if (t(vVar.f6367b)) {
            Iterator it = this.f6296A.iterator();
            while (it.hasNext()) {
                n nVar = (n) it.next();
                if (nVar.t(vVar.f6367b)) {
                    nVar.f(vVar);
                    vVar.f6368c.add(nVar);
                }
            }
        }
    }

    /* renamed from: i */
    public final n clone() {
        C0244a aVar = (C0244a) super.clone();
        aVar.f6296A = new ArrayList();
        int size = this.f6296A.size();
        for (int i6 = 0; i6 < size; i6++) {
            n i9 = ((n) this.f6296A.get(i6)).clone();
            aVar.f6296A.add(i9);
            i9.f6343i = aVar;
        }
        return aVar;
    }

    public final void k(ViewGroup viewGroup, w wVar, w wVar2, ArrayList arrayList, ArrayList arrayList2) {
        long j = this.f6336b;
        int size = this.f6296A.size();
        for (int i6 = 0; i6 < size; i6++) {
            n nVar = (n) this.f6296A.get(i6);
            if (j > 0 && (this.f6297B || i6 == 0)) {
                long j5 = nVar.f6336b;
                if (j5 > 0) {
                    nVar.H(j5 + j);
                } else {
                    nVar.H(j);
                }
            }
            nVar.k(viewGroup, wVar, wVar2, arrayList, arrayList2);
        }
    }

    public final void y(ViewGroup viewGroup) {
        super.y(viewGroup);
        int size = this.f6296A.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((n) this.f6296A.get(i6)).y(viewGroup);
        }
    }

    public final n z(k kVar) {
        super.z(kVar);
        return this;
    }
}
