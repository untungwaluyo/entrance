package K2;

import G2.a;
import G2.c;
import G2.g;
import G2.h;
import H2.o;
import I2.C0075g;
import I2.C0086s;
import V2.l;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import c3.C0446a;
import d3.C0841a;
import kotlin.jvm.internal.j;

public final class b extends O3.b {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f3410b;

    public /* synthetic */ b(int i6) {
        this.f3410b = i6;
    }

    public c c(Context context, Looper looper, C0075g gVar, Object obj, g gVar2, h hVar) {
        switch (this.f3410b) {
            case 2:
                C0446a aVar = (C0446a) obj;
                gVar.getClass();
                Integer num = (Integer) gVar.f2504f;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", (Parcelable) null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", (String) null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", (String) null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", (String) null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new C0841a(context, looper, gVar, bundle, gVar2, hVar);
            case 3:
                throw j.d(obj);
            default:
                return super.c(context, looper, gVar, obj, gVar2, hVar);
        }
    }

    public /* synthetic */ c d(Context context, Looper looper, C0075g gVar, Object obj, o oVar, o oVar2) {
        switch (this.f3410b) {
            case 0:
                return new d(context, looper, gVar, (C0086s) obj, oVar, oVar2);
            case 1:
                a aVar = (a) obj;
                return new l(context, looper, gVar, oVar, oVar2);
            default:
                return super.d(context, looper, gVar, obj, oVar, oVar2);
        }
    }
}
