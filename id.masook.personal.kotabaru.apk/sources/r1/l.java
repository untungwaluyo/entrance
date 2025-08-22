package r1;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import s1.q;
import w1.C1815g;
import z.e;

public final class l implements m, j {

    /* renamed from: a  reason: collision with root package name */
    public final Path f22733a = new Path();

    /* renamed from: b  reason: collision with root package name */
    public final Path f22734b = new Path();

    /* renamed from: c  reason: collision with root package name */
    public final Path f22735c = new Path();

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f22736d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public final C1815g f22737e;

    public l(C1815g gVar) {
        gVar.getClass();
        this.f22737e = gVar;
    }

    public final void b(Path.Op op) {
        Matrix matrix;
        Matrix matrix2;
        Path path = this.f22734b;
        path.reset();
        Path path2 = this.f22733a;
        path2.reset();
        ArrayList arrayList = this.f22736d;
        for (int size = arrayList.size() - 1; size >= 1; size--) {
            m mVar = (m) arrayList.get(size);
            if (mVar instanceof d) {
                d dVar = (d) mVar;
                ArrayList arrayList2 = (ArrayList) dVar.d();
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    Path e9 = ((m) arrayList2.get(size2)).e();
                    q qVar = dVar.f22684l;
                    if (qVar != null) {
                        matrix2 = qVar.e();
                    } else {
                        matrix2 = dVar.f22677d;
                        matrix2.reset();
                    }
                    e9.transform(matrix2);
                    path.addPath(e9);
                }
            } else {
                path.addPath(mVar.e());
            }
        }
        int i6 = 0;
        m mVar2 = (m) arrayList.get(0);
        if (mVar2 instanceof d) {
            d dVar2 = (d) mVar2;
            List d9 = dVar2.d();
            while (true) {
                ArrayList arrayList3 = (ArrayList) d9;
                if (i6 >= arrayList3.size()) {
                    break;
                }
                Path e10 = ((m) arrayList3.get(i6)).e();
                q qVar2 = dVar2.f22684l;
                if (qVar2 != null) {
                    matrix = qVar2.e();
                } else {
                    matrix = dVar2.f22677d;
                    matrix.reset();
                }
                e10.transform(matrix);
                path2.addPath(e10);
                i6++;
            }
        } else {
            path2.set(mVar2.e());
        }
        this.f22735c.op(path2, path, op);
    }

    public final void c(List list, List list2) {
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f22736d;
            if (i6 < arrayList.size()) {
                ((m) arrayList.get(i6)).c(list, list2);
                i6++;
            } else {
                return;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP:0: B:0:0x0000->B:3:0x000a, LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(java.util.ListIterator r3) {
        /*
            r2 = this;
        L_0x0000:
            boolean r0 = r3.hasPrevious()
            if (r0 == 0) goto L_0x000d
            java.lang.Object r0 = r3.previous()
            if (r0 == r2) goto L_0x000d
            goto L_0x0000
        L_0x000d:
            boolean r0 = r3.hasPrevious()
            if (r0 == 0) goto L_0x0028
            java.lang.Object r0 = r3.previous()
            r1.c r0 = (r1.c) r0
            boolean r1 = r0 instanceof r1.m
            if (r1 == 0) goto L_0x000d
            java.util.ArrayList r1 = r2.f22736d
            r1.m r0 = (r1.m) r0
            r1.add(r0)
            r3.remove()
            goto L_0x000d
        L_0x0028:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.l.d(java.util.ListIterator):void");
    }

    public final Path e() {
        Path path = this.f22735c;
        path.reset();
        C1815g gVar = this.f22737e;
        if (gVar.f23836b) {
            return path;
        }
        int d9 = e.d(gVar.f23835a);
        if (d9 == 0) {
            int i6 = 0;
            while (true) {
                ArrayList arrayList = this.f22736d;
                if (i6 >= arrayList.size()) {
                    break;
                }
                path.addPath(((m) arrayList.get(i6)).e());
                i6++;
            }
        } else if (d9 == 1) {
            b(Path.Op.UNION);
        } else if (d9 == 2) {
            b(Path.Op.REVERSE_DIFFERENCE);
        } else if (d9 == 3) {
            b(Path.Op.INTERSECT);
        } else if (d9 == 4) {
            b(Path.Op.XOR);
        }
        return path;
    }
}
