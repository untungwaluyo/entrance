package K2;

import H2.o;
import I2.C0075g;
import I2.C0078j;
import I2.C0086s;
import S2.a;
import S2.c;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

public final class d extends C0078j {

    /* renamed from: z  reason: collision with root package name */
    public final C0086s f3412z;

    public d(Context context, Looper looper, C0075g gVar, C0086s sVar, o oVar, o oVar2) {
        super(context, looper, 270, gVar, oVar, oVar2);
        this.f3412z = sVar;
    }

    public final int f() {
        return 203400000;
    }

    public final IInterface o(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof a) {
            return (a) queryLocalInterface;
        }
        return new a(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", 0);
    }

    public final F2.d[] q() {
        return c.f5274b;
    }

    public final Bundle r() {
        C0086s sVar = this.f3412z;
        sVar.getClass();
        Bundle bundle = new Bundle();
        String str = sVar.f2551b;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final String u() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    public final String v() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    public final boolean w() {
        return true;
    }
}
