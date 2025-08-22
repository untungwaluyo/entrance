package r1;

import B1.a;
import B1.j;
import B1.k;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayList;
import java.util.List;
import p1.u;
import s1.C1710a;
import s1.e;
import s1.q;
import u1.C1755e;
import u1.C1756f;
import v1.C1785d;
import x1.b;

public final class d implements e, m, C1710a, C1756f {

    /* renamed from: a  reason: collision with root package name */
    public final j f22674a;

    /* renamed from: b  reason: collision with root package name */
    public final RectF f22675b;

    /* renamed from: c  reason: collision with root package name */
    public final k f22676c;

    /* renamed from: d  reason: collision with root package name */
    public final Matrix f22677d;

    /* renamed from: e  reason: collision with root package name */
    public final Path f22678e;

    /* renamed from: f  reason: collision with root package name */
    public final RectF f22679f;

    /* renamed from: g  reason: collision with root package name */
    public final String f22680g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f22681h;

    /* renamed from: i  reason: collision with root package name */
    public final ArrayList f22682i;
    public final u j;

    /* renamed from: k  reason: collision with root package name */
    public ArrayList f22683k;

    /* renamed from: l  reason: collision with root package name */
    public final q f22684l;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public d(p1.u r8, x1.b r9, w1.C1821m r10, p1.h r11) {
        /*
            r7 = this;
            java.lang.String r3 = r10.f23863a
            java.util.ArrayList r5 = new java.util.ArrayList
            java.util.List r0 = r10.f23864b
            int r1 = r0.size()
            r5.<init>(r1)
            r1 = 0
            r2 = 0
        L_0x000f:
            int r4 = r0.size()
            if (r2 >= r4) goto L_0x0027
            java.lang.Object r4 = r0.get(r2)
            w1.b r4 = (w1.C1810b) r4
            r1.c r4 = r4.a(r8, r11, r9)
            if (r4 == 0) goto L_0x0024
            r5.add(r4)
        L_0x0024:
            int r2 = r2 + 1
            goto L_0x000f
        L_0x0027:
            int r11 = r0.size()
            if (r1 >= r11) goto L_0x003e
            java.lang.Object r11 = r0.get(r1)
            w1.b r11 = (w1.C1810b) r11
            boolean r2 = r11 instanceof v1.C1785d
            if (r2 == 0) goto L_0x003b
            v1.d r11 = (v1.C1785d) r11
        L_0x0039:
            r6 = r11
            goto L_0x0040
        L_0x003b:
            int r1 = r1 + 1
            goto L_0x0027
        L_0x003e:
            r11 = 0
            goto L_0x0039
        L_0x0040:
            boolean r4 = r10.f23865c
            r0 = r7
            r1 = r8
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.d.<init>(p1.u, x1.b, w1.m, p1.h):void");
    }

    public final void a(RectF rectF, Matrix matrix, boolean z9) {
        Matrix matrix2 = this.f22677d;
        matrix2.set(matrix);
        q qVar = this.f22684l;
        if (qVar != null) {
            matrix2.preConcat(qVar.e());
        }
        RectF rectF2 = this.f22679f;
        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
        ArrayList arrayList = this.f22682i;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            c cVar = (c) arrayList.get(size);
            if (cVar instanceof e) {
                ((e) cVar).a(rectF2, matrix2, z9);
                rectF.union(rectF2);
            }
        }
    }

    public final void b() {
        this.j.invalidateSelf();
    }

    public final void c(List list, List list2) {
        int size = list.size();
        ArrayList arrayList = this.f22682i;
        ArrayList arrayList2 = new ArrayList(arrayList.size() + size);
        arrayList2.addAll(list);
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            c cVar = (c) arrayList.get(size2);
            cVar.c(arrayList2, arrayList.subList(0, size2));
            arrayList2.add(cVar);
        }
    }

    public final List d() {
        if (this.f22683k == null) {
            this.f22683k = new ArrayList();
            int i6 = 0;
            while (true) {
                ArrayList arrayList = this.f22682i;
                if (i6 >= arrayList.size()) {
                    break;
                }
                c cVar = (c) arrayList.get(i6);
                if (cVar instanceof m) {
                    this.f22683k.add((m) cVar);
                }
                i6++;
            }
        }
        return this.f22683k;
    }

    public final Path e() {
        Matrix matrix = this.f22677d;
        matrix.reset();
        q qVar = this.f22684l;
        if (qVar != null) {
            matrix.set(qVar.e());
        }
        Path path = this.f22678e;
        path.reset();
        if (this.f22681h) {
            return path;
        }
        ArrayList arrayList = this.f22682i;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            c cVar = (c) arrayList.get(size);
            if (cVar instanceof m) {
                path.addPath(((m) cVar).e(), matrix);
            }
        }
        return path;
    }

    public final void f(ColorFilter colorFilter, c cVar) {
        q qVar = this.f22684l;
        if (qVar != null) {
            qVar.c(colorFilter, cVar);
        }
    }

    public final void g(Canvas canvas, Matrix matrix, int i6, a aVar) {
        boolean z9;
        int i9;
        if (!this.f22681h) {
            Matrix matrix2 = this.f22677d;
            matrix2.set(matrix);
            q qVar = this.f22684l;
            if (qVar != null) {
                matrix2.preConcat(qVar.e());
                e eVar = qVar.j;
                if (eVar == null) {
                    i9 = 100;
                } else {
                    i9 = ((Integer) eVar.e()).intValue();
                }
                i6 = (int) ((((((float) i9) / 100.0f) * ((float) i6)) / 255.0f) * 255.0f);
            }
            u uVar = this.j;
            int i10 = 255;
            if ((!uVar.f22084s || !i() || i6 == 255) && (aVar == null || !uVar.f22085t || !i())) {
                z9 = false;
            } else {
                z9 = true;
            }
            if (!z9) {
                i10 = i6;
            }
            k kVar = this.f22676c;
            if (z9) {
                RectF rectF = this.f22675b;
                rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                a(rectF, matrix, true);
                j jVar = this.f22674a;
                jVar.f359a = i6;
                if (aVar != null) {
                    if (Color.alpha(aVar.f336d) > 0) {
                        jVar.f360b = aVar;
                    } else {
                        jVar.f360b = null;
                    }
                    aVar = null;
                } else {
                    jVar.f360b = null;
                }
                canvas = kVar.e(canvas, rectF, jVar);
            } else if (aVar != null) {
                a aVar2 = new a(aVar);
                aVar2.b(i10);
                aVar = aVar2;
            }
            ArrayList arrayList = this.f22682i;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if (obj instanceof e) {
                    ((e) obj).g(canvas, matrix2, i10, aVar);
                }
            }
            if (z9) {
                kVar.c();
            }
        }
    }

    public final String getName() {
        throw null;
    }

    public final void h(C1755e eVar, int i6, ArrayList arrayList, C1755e eVar2) {
        String str = this.f22680g;
        if (eVar.c(i6, str) || "__container".equals(str)) {
            if (!"__container".equals(str)) {
                C1755e eVar3 = new C1755e(eVar2);
                eVar3.f23442a.add(str);
                if (eVar.a(i6, str)) {
                    C1755e eVar4 = new C1755e(eVar3);
                    eVar4.f23443b = this;
                    arrayList.add(eVar4);
                }
                eVar2 = eVar3;
            }
            if (eVar.d(i6, str)) {
                int b9 = eVar.b(i6, str) + i6;
                int i9 = 0;
                while (true) {
                    ArrayList arrayList2 = this.f22682i;
                    if (i9 < arrayList2.size()) {
                        c cVar = (c) arrayList2.get(i9);
                        if (cVar instanceof C1756f) {
                            ((C1756f) cVar).h(eVar, b9, arrayList, eVar2);
                        }
                        i9++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final boolean i() {
        int i6 = 0;
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f22682i;
            if (i6 >= arrayList.size()) {
                return false;
            }
            if ((arrayList.get(i6) instanceof e) && (i9 = i9 + 1) >= 2) {
                return true;
            }
            i6++;
        }
    }

    public d(u uVar, b bVar, String str, boolean z9, ArrayList arrayList, C1785d dVar) {
        this.f22674a = new j(0, false);
        this.f22675b = new RectF();
        this.f22676c = new k();
        this.f22677d = new Matrix();
        this.f22678e = new Path();
        this.f22679f = new RectF();
        this.f22680g = str;
        this.j = uVar;
        this.f22681h = z9;
        this.f22682i = arrayList;
        if (dVar != null) {
            q qVar = new q(dVar);
            this.f22684l = qVar;
            qVar.a(bVar);
            qVar.b(this);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            c cVar = (c) arrayList.get(size);
            if (cVar instanceof j) {
                arrayList2.add((j) cVar);
            }
        }
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ((j) arrayList2.get(size2)).d(arrayList.listIterator(arrayList.size()));
        }
    }
}
