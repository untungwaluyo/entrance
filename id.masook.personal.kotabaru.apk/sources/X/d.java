package X;

import C0.a;
import K4.c;
import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

public final class d extends InputConnectionWrapper {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f6274a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(InputConnection inputConnection, a aVar) {
        super(inputConnection, false);
        this.f6274a = aVar;
    }

    public final boolean commitContent(InputContentInfo inputContentInfo, int i6, Bundle bundle) {
        c cVar = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            cVar = new c((Object) new f(inputContentInfo), 19);
        }
        if (this.f6274a.j(cVar, i6, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i6, bundle);
    }
}
