package E2;

import a.C0252a;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import f3.C0924a;
import f3.C0932i;
import f3.C0939p;
import java.io.IOException;

public final /* synthetic */ class d implements C0924a, C0932i {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ d f948b = new d(0);

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ d f949c = new d(1);

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ d f950d = new d(2);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f951a;

    public /* synthetic */ d(int i6) {
        this.f951a = i6;
    }

    public C0939p o(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i6 = b.f938h;
        if (bundle == null || !bundle.containsKey("google.messenger")) {
            return C0252a.q(bundle);
        }
        return C0252a.q((Object) null);
    }

    public Object p(C0939p pVar) {
        switch (this.f951a) {
            case 0:
                if (pVar.j()) {
                    return (Bundle) pVar.h();
                }
                if (Log.isLoggable("Rpc", 3)) {
                    "Error making request: ".concat(String.valueOf(pVar.g()));
                }
                throw new IOException("SERVICE_NOT_AVAILABLE", pVar.g());
            default:
                Intent intent = (Intent) ((Bundle) pVar.h()).getParcelable("notification_data");
                if (intent != null) {
                    return new a(intent);
                }
                return null;
        }
    }
}
