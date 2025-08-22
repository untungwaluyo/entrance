package B5;

import V7.l;
import android.content.DialogInterface;
import kotlin.jvm.internal.k;

public final /* synthetic */ class a implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f412a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ l f413b;

    public /* synthetic */ a(l lVar, int i6) {
        this.f412a = i6;
        this.f413b = lVar;
    }

    public final void onClick(DialogInterface dialogInterface, int i6) {
        switch (this.f412a) {
            case 0:
                l lVar = this.f413b;
                k.f(lVar, "$onClicked");
                k.c(dialogInterface);
                lVar.invoke(dialogInterface);
                return;
            case 1:
                l lVar2 = this.f413b;
                k.f(lVar2, "$onClicked");
                k.c(dialogInterface);
                lVar2.invoke(dialogInterface);
                return;
            default:
                l lVar3 = this.f413b;
                k.f(lVar3, "$onClicked");
                k.c(dialogInterface);
                lVar3.invoke(dialogInterface);
                return;
        }
    }
}
