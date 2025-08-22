package o;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;
import p.C1523f;
import p.C1525g;
import p.C1529i;
import p.C1533k;
import p.C1542o0;

/* renamed from: o.b  reason: case insensitive filesystem */
public final class C1476b extends C1542o0 {
    public final /* synthetic */ int j = 0;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ View f21016k;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1476b(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.f21016k = actionMenuItemView;
    }

    public final C1474A b() {
        C1523f fVar;
        switch (this.j) {
            case 0:
                C1477c cVar = ((ActionMenuItemView) this.f21016k).f6849m;
                if (cVar == null || (fVar = ((C1525g) cVar).f21793a.f21842u) == null) {
                    return null;
                }
                return fVar.a();
            default:
                C1523f fVar2 = ((C1529i) this.f21016k).f21818d.f21841t;
                if (fVar2 == null) {
                    return null;
                }
                return fVar2.a();
        }
    }

    public final boolean c() {
        C1474A b9;
        switch (this.j) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.f21016k;
                j jVar = actionMenuItemView.f6847k;
                if (jVar == null || !jVar.d(actionMenuItemView.f6845h) || (b9 = b()) == null || !b9.a()) {
                    return false;
                }
                return true;
            default:
                ((C1529i) this.f21016k).f21818d.n();
                return true;
        }
    }

    public boolean d() {
        switch (this.j) {
            case 1:
                C1533k kVar = ((C1529i) this.f21016k).f21818d;
                if (kVar.f21843v != null) {
                    return false;
                }
                kVar.c();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1476b(C1529i iVar, C1529i iVar2) {
        super(iVar2);
        this.f21016k = iVar;
    }
}
