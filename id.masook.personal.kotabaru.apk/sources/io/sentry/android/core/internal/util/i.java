package io.sentry.android.core.internal.util;

import android.content.Context;
import com.facebook.stetho.common.Utf8Charset;
import io.sentry.ILogger;
import io.sentry.android.core.D;
import java.nio.charset.Charset;
import k4.u0;

public final class i {

    /* renamed from: g  reason: collision with root package name */
    public static final Charset f18521g = Charset.forName(Utf8Charset.NAME);

    /* renamed from: a  reason: collision with root package name */
    public final Context f18522a;

    /* renamed from: b  reason: collision with root package name */
    public final D f18523b;

    /* renamed from: c  reason: collision with root package name */
    public final ILogger f18524c;

    /* renamed from: d  reason: collision with root package name */
    public final String[] f18525d = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su", "/su/bin", "/system/xbin/daemonsu"};

    /* renamed from: e  reason: collision with root package name */
    public final String[] f18526e = {"com.devadvance.rootcloak", "com.devadvance.rootcloakplus", "com.koushikdutta.superuser", "com.thirdparty.superuser", "eu.chainfire.supersu", "com.noshufou.android.su"};

    /* renamed from: f  reason: collision with root package name */
    public final Runtime f18527f;

    public i(Context context, ILogger iLogger, D d9) {
        Runtime runtime = Runtime.getRuntime();
        this.f18522a = context;
        u0.y(d9, "The BuildInfoProvider is required.");
        this.f18523b = d9;
        u0.y(iLogger, "The Logger is required.");
        this.f18524c = iLogger;
        u0.y(runtime, "The Runtime is required.");
        this.f18527f = runtime;
    }
}
