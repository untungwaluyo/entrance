package p;

import android.content.Context;
import android.os.Build;
import android.widget.PopupWindow;
import i.C1096w;
import java.lang.reflect.Method;
import o.k;
import o.m;

public final class A0 extends C1555v0 implements C1557w0 {

    /* renamed from: E  reason: collision with root package name */
    public static final Method f21649E;

    /* renamed from: D  reason: collision with root package name */
    public C1096w f21650D;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f21649E = PopupWindow.class.getDeclaredMethod("setTouchModal", new Class[]{Boolean.TYPE});
            }
        } catch (NoSuchMethodException unused) {
        }
    }

    public final void d(k kVar, m mVar) {
        C1096w wVar = this.f21650D;
        if (wVar != null) {
            wVar.d(kVar, mVar);
        }
    }

    public final void o(k kVar, m mVar) {
        C1096w wVar = this.f21650D;
        if (wVar != null) {
            wVar.o(kVar, mVar);
        }
    }

    public final C1536l0 q(Context context, boolean z9) {
        C1563z0 z0Var = new C1563z0(context, z9);
        z0Var.setHoverListener(this);
        return z0Var;
    }
}
