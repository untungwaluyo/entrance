package d3;

import G2.c;
import G2.g;
import G2.h;
import I2.C0075g;
import I2.C0078j;
import S2.a;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* renamed from: d3.a  reason: case insensitive filesystem */
public final class C0841a extends C0078j implements c {

    /* renamed from: A  reason: collision with root package name */
    public final C0075g f15675A;

    /* renamed from: B  reason: collision with root package name */
    public final Bundle f15676B;

    /* renamed from: C  reason: collision with root package name */
    public final Integer f15677C;

    /* renamed from: z  reason: collision with root package name */
    public final boolean f15678z = true;

    public C0841a(Context context, Looper looper, C0075g gVar, Bundle bundle, g gVar2, h hVar) {
        super(context, looper, 44, gVar, gVar2, hVar);
        this.f15675A = gVar;
        this.f15676B = bundle;
        this.f15677C = (Integer) gVar.f2504f;
    }

    public final int f() {
        return 12451000;
    }

    public final boolean m() {
        return this.f15678z;
    }

    public final IInterface o(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        if (queryLocalInterface instanceof C0844d) {
            return (C0844d) queryLocalInterface;
        }
        return new a(iBinder, "com.google.android.gms.signin.internal.ISignInService", 0);
    }

    public final Bundle r() {
        C0075g gVar = this.f15675A;
        boolean equals = this.f2477c.getPackageName().equals((String) gVar.f2501c);
        Bundle bundle = this.f15676B;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) gVar.f2501c);
        }
        return bundle;
    }

    public final String u() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    public final String v() {
        return "com.google.android.gms.signin.service.START";
    }
}
