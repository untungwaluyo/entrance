package I4;

import C4.g;
import E0.d;
import M2.b;
import android.content.Context;
import android.content.Intent;
import f3.C0924a;
import f3.C0939p;

/* renamed from: I4.j  reason: case insensitive filesystem */
public final /* synthetic */ class C0096j implements C0924a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f2649a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f2650b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f2651c;

    public /* synthetic */ C0096j(Context context, Intent intent, boolean z9) {
        this.f2649a = context;
        this.f2650b = intent;
        this.f2651c = z9;
    }

    public final Object p(C0939p pVar) {
        if (!b.b() || ((Integer) pVar.h()).intValue() != 402) {
            return pVar;
        }
        return k.a(this.f2649a, this.f2650b, this.f2651c).e(new d(0), new g(1));
    }
}
