package b3;

import I2.D;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.U;

public final class H0 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8205a;

    /* renamed from: b  reason: collision with root package name */
    public final Boolean f8206b;

    /* renamed from: c  reason: collision with root package name */
    public final long f8207c;

    /* renamed from: d  reason: collision with root package name */
    public final U f8208d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f8209e = true;

    /* renamed from: f  reason: collision with root package name */
    public final Long f8210f;

    /* renamed from: g  reason: collision with root package name */
    public final String f8211g;

    public H0(Context context, U u9, Long l5) {
        D.g(context);
        Context applicationContext = context.getApplicationContext();
        D.g(applicationContext);
        this.f8205a = applicationContext;
        this.f8210f = l5;
        if (u9 != null) {
            this.f8208d = u9;
            this.f8209e = u9.f13348c;
            this.f8207c = u9.f13347b;
            this.f8211g = u9.f13350e;
            Bundle bundle = u9.f13349d;
            if (bundle != null) {
                this.f8206b = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
