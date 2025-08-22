package i1;

import android.os.Build;
import c1.x;
import h1.C1033h;
import j1.C1275a;
import j1.C1280f;
import kotlin.jvm.internal.k;
import l1.q;

/* renamed from: i1.d  reason: case insensitive filesystem */
public final class C1110d extends C1109c {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f17419b;

    /* renamed from: c  reason: collision with root package name */
    public final int f17420c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1110d(C1280f fVar, int i6) {
        super(fVar);
        this.f17419b = i6;
        switch (i6) {
            case 2:
                k.f(fVar, "tracker");
                super(fVar);
                this.f17420c = 7;
                return;
            case 3:
                k.f(fVar, "tracker");
                super(fVar);
                this.f17420c = 7;
                return;
            case 4:
                k.f(fVar, "tracker");
                super(fVar);
                this.f17420c = 9;
                return;
            default:
                k.f(fVar, "tracker");
                this.f17420c = 6;
                return;
        }
    }

    public final boolean b(q qVar) {
        switch (this.f17419b) {
            case 0:
                k.f(qVar, "workSpec");
                return qVar.j.f9020c;
            case 1:
                k.f(qVar, "workSpec");
                return qVar.j.f9022e;
            case 2:
                k.f(qVar, "workSpec");
                if (qVar.j.f9018a == x.f9058b) {
                    return true;
                }
                return false;
            case 3:
                k.f(qVar, "workSpec");
                x xVar = qVar.j.f9018a;
                if (xVar == x.f9059c || (Build.VERSION.SDK_INT >= 30 && xVar == x.f9062f)) {
                    return true;
                }
                return false;
            default:
                k.f(qVar, "workSpec");
                return qVar.j.f9023f;
        }
    }

    public final int d() {
        switch (this.f17419b) {
            case 0:
                return this.f17420c;
            case 1:
                return this.f17420c;
            case 2:
                return this.f17420c;
            case 3:
                return this.f17420c;
            default:
                return this.f17420c;
        }
    }

    public final boolean e(Object obj) {
        switch (this.f17419b) {
            case 0:
                return !((Boolean) obj).booleanValue();
            case 1:
                return !((Boolean) obj).booleanValue();
            case 2:
                C1033h hVar = (C1033h) obj;
                k.f(hVar, "value");
                int i6 = Build.VERSION.SDK_INT;
                boolean z9 = hVar.f16883a;
                if (i6 >= 26) {
                    if (!z9 || !hVar.f16884b) {
                        return true;
                    }
                } else if (!z9) {
                    return true;
                }
                return false;
            case 3:
                C1033h hVar2 = (C1033h) obj;
                k.f(hVar2, "value");
                if (!hVar2.f16883a || hVar2.f16885c) {
                    return true;
                }
                return false;
            default:
                return !((Boolean) obj).booleanValue();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1110d(C1275a aVar) {
        super(aVar);
        this.f17419b = 1;
        k.f(aVar, "tracker");
        this.f17420c = 5;
    }
}
