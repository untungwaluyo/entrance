package C;

import A1.c;
import B.d;
import B.e;
import B.j;
import java.io.PrintStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import z.C1894c;

public final class o {

    /* renamed from: f  reason: collision with root package name */
    public static int f495f;

    /* renamed from: a  reason: collision with root package name */
    public ArrayList f496a;

    /* renamed from: b  reason: collision with root package name */
    public int f497b;

    /* renamed from: c  reason: collision with root package name */
    public int f498c;

    /* renamed from: d  reason: collision with root package name */
    public ArrayList f499d;

    /* renamed from: e  reason: collision with root package name */
    public int f500e;

    public final void a(ArrayList arrayList) {
        int size = this.f496a.size();
        if (this.f500e != -1 && size > 0) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                o oVar = (o) arrayList.get(i6);
                if (this.f500e == oVar.f497b) {
                    c(this.f498c, oVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(C1894c cVar, int i6) {
        int n5;
        int n9;
        ArrayList arrayList = this.f496a;
        if (arrayList.size() == 0) {
            return 0;
        }
        e eVar = (e) ((d) arrayList.get(0)).f208T;
        cVar.t();
        eVar.b(cVar, false);
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            ((d) arrayList.get(i9)).b(cVar, false);
        }
        if (i6 == 0 && eVar.z0 > 0) {
            j.a(eVar, cVar, arrayList, 0);
        }
        if (i6 == 1 && eVar.f253A0 > 0) {
            j.a(eVar, cVar, arrayList, 1);
        }
        try {
            cVar.p();
        } catch (Exception e9) {
            PrintStream printStream = System.err;
            printStream.println(e9.toString() + "\n" + Arrays.toString(e9.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.f499d = new ArrayList();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            d dVar = (d) arrayList.get(i10);
            z4.d dVar2 = new z4.d(1);
            new WeakReference(dVar);
            C1894c.n(dVar.f198I);
            C1894c.n(dVar.f199J);
            C1894c.n(dVar.f200K);
            C1894c.n(dVar.f201L);
            C1894c.n(dVar.f202M);
            this.f499d.add(dVar2);
        }
        if (i6 == 0) {
            n5 = C1894c.n(eVar.f198I);
            n9 = C1894c.n(eVar.f200K);
            cVar.t();
        } else {
            n5 = C1894c.n(eVar.f199J);
            n9 = C1894c.n(eVar.f201L);
            cVar.t();
        }
        return n9 - n5;
    }

    public final void c(int i6, o oVar) {
        Iterator it = this.f496a.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            ArrayList arrayList = oVar.f496a;
            if (!arrayList.contains(dVar)) {
                arrayList.add(dVar);
            }
            int i9 = oVar.f497b;
            if (i6 == 0) {
                dVar.f239n0 = i9;
            } else {
                dVar.f241o0 = i9;
            }
        }
        this.f500e = oVar.f497b;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        int i6 = this.f498c;
        if (i6 == 0) {
            str = "Horizontal";
        } else if (i6 == 1) {
            str = "Vertical";
        } else if (i6 == 2) {
            str = "Both";
        } else {
            str = "Unknown";
        }
        sb.append(str);
        sb.append(" [");
        String l5 = c.l(sb, this.f497b, "] <");
        Iterator it = this.f496a.iterator();
        while (it.hasNext()) {
            StringBuilder c9 = z.e.c(l5, " ");
            c9.append(((d) it.next()).f228h0);
            l5 = c9.toString();
        }
        return kotlin.jvm.internal.j.f(l5, " >");
    }
}
