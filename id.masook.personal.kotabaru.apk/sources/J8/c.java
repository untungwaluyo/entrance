package J8;

import I7.n;
import I8.C0109i;
import I8.l;
import I8.y;
import V3.b;
import io.sentry.hints.i;
import java.util.ArrayList;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;

public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    public static final l f3225a = i.u("/");

    /* renamed from: b  reason: collision with root package name */
    public static final l f3226b = i.u("\\");

    /* renamed from: c  reason: collision with root package name */
    public static final l f3227c = i.u("/\\");

    /* renamed from: d  reason: collision with root package name */
    public static final l f3228d = i.u(".");

    /* renamed from: e  reason: collision with root package name */
    public static final l f3229e = i.u("..");

    static {
        l lVar = l.f2894d;
    }

    public static final int a(y yVar) {
        if (yVar.f2925a.d() == 0) {
            return -1;
        }
        l lVar = yVar.f2925a;
        if (lVar.i(0) != 47) {
            if (lVar.i(0) == 92) {
                if (lVar.d() > 2 && lVar.i(1) == 92) {
                    l lVar2 = f3226b;
                    k.f(lVar2, "other");
                    int f9 = lVar.f(lVar2.f2895a, 2);
                    if (f9 == -1) {
                        return lVar.d();
                    }
                    return f9;
                }
            } else if (lVar.d() <= 2 || lVar.i(1) != 58 || lVar.i(2) != 92) {
                return -1;
            } else {
                char i6 = (char) lVar.i(0);
                if (('a' > i6 || i6 >= '{') && ('A' > i6 || i6 >= '[')) {
                    return -1;
                }
                return 3;
            }
        }
        return 1;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [I8.i, java.lang.Object] */
    public static final y b(y yVar, y yVar2, boolean z9) {
        k.f(yVar, "<this>");
        k.f(yVar2, "child");
        if (a(yVar2) != -1 || yVar2.h() != null) {
            return yVar2;
        }
        l c9 = c(yVar);
        if (c9 == null && (c9 = c(yVar2)) == null) {
            c9 = f(y.f2924b);
        }
        ? obj = new Object();
        obj.F0(yVar.f2925a);
        if (obj.f2893b > 0) {
            obj.F0(c9);
        }
        obj.F0(yVar2.f2925a);
        return d(obj, z9);
    }

    public static final l c(y yVar) {
        l lVar = yVar.f2925a;
        l lVar2 = f3225a;
        if (l.g(lVar, lVar2) != -1) {
            return lVar2;
        }
        l lVar3 = f3226b;
        if (l.g(yVar.f2925a, lVar3) != -1) {
            return lVar3;
        }
        return null;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [I8.i, java.lang.Object] */
    public static final y d(C0109i iVar, boolean z9) {
        l lVar;
        boolean z10;
        boolean z11;
        l lVar2;
        l lVar3;
        l lVar4;
        char t2;
        C0109i iVar2 = iVar;
        ? obj = new Object();
        l lVar5 = null;
        int i6 = 0;
        while (true) {
            l lVar6 = f3225a;
            k.f(lVar6, "bytes");
            if (!iVar2.p0(0, lVar6, lVar6.f2895a.length)) {
                lVar = f3226b;
                k.f(lVar, "bytes");
                if (!iVar2.p0(0, lVar, lVar.f2895a.length)) {
                    break;
                }
            }
            byte r02 = iVar.r0();
            if (lVar5 == null) {
                lVar5 = e(r02);
            }
            i6++;
        }
        if (i6 < 2 || !k.a(lVar5, lVar)) {
            z10 = false;
        } else {
            z10 = true;
        }
        l lVar7 = f3227c;
        if (z10) {
            k.c(lVar5);
            obj.F0(lVar5);
            obj.F0(lVar5);
        } else if (i6 > 0) {
            k.c(lVar5);
            obj.F0(lVar5);
        } else {
            long w7 = iVar2.w(lVar7);
            if (lVar5 == null) {
                if (w7 == -1) {
                    lVar5 = f(y.f2924b);
                } else {
                    lVar5 = e(iVar2.t(w7));
                }
            }
            if (!k.a(lVar5, lVar)) {
                lVar4 = lVar5;
            } else {
                lVar4 = lVar5;
                if (iVar2.f2893b >= 2 && iVar2.t(1) == 58 && (('a' <= (t2 = (char) iVar2.t(0)) && t2 < '{') || ('A' <= t2 && t2 < '['))) {
                    if (w7 == 2) {
                        obj.U(iVar2, 3);
                    } else {
                        obj.U(iVar2, 2);
                    }
                }
            }
            lVar5 = lVar4;
        }
        if (obj.f2893b > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            boolean p5 = iVar.p();
            lVar2 = f3228d;
            if (p5) {
                break;
            }
            long w9 = iVar2.w(lVar7);
            if (w9 == -1) {
                lVar3 = iVar2.t0(iVar2.f2893b);
            } else {
                lVar3 = iVar2.t0(w9);
                iVar.r0();
            }
            l lVar8 = f3229e;
            if (k.a(lVar3, lVar8)) {
                if (!z11 || !arrayList.isEmpty()) {
                    if (!z9 || (!z11 && (arrayList.isEmpty() || k.a(n.c0(arrayList), lVar8)))) {
                        arrayList.add(lVar3);
                    } else if ((!z10 || arrayList.size() != 1) && !arrayList.isEmpty()) {
                        arrayList.remove(b.s(arrayList));
                    }
                }
            } else if (!k.a(lVar3, lVar2) && !k.a(lVar3, l.f2894d)) {
                arrayList.add(lVar3);
            }
        }
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            if (i9 > 0) {
                obj.F0(lVar5);
            }
            obj.F0((l) arrayList.get(i9));
        }
        if (obj.f2893b == 0) {
            obj.F0(lVar2);
        }
        return new y(obj.t0(obj.f2893b));
    }

    public static final l e(byte b9) {
        if (b9 == 47) {
            return f3225a;
        }
        if (b9 == 92) {
            return f3226b;
        }
        throw new IllegalArgumentException(j.e(b9, "not a directory separator: "));
    }

    public static final l f(String str) {
        if (k.a(str, "/")) {
            return f3225a;
        }
        if (k.a(str, "\\")) {
            return f3226b;
        }
        throw new IllegalArgumentException(A1.c.j("not a directory separator: ", str));
    }
}
