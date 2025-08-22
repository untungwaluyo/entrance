package io.sentry.android.core;

import android.os.SystemClock;
import android.system.Os;
import android.system.OsConstants;
import com.bumptech.glide.d;
import io.sentry.C1223l;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.U;
import io.sentry.X0;
import io.sentry.Y1;
import java.io.File;
import java.io.IOException;
import java.util.regex.Pattern;
import k4.u0;

/* renamed from: io.sentry.android.core.i  reason: case insensitive filesystem */
public final class C1168i implements U {

    /* renamed from: a  reason: collision with root package name */
    public long f18452a = 0;

    /* renamed from: b  reason: collision with root package name */
    public long f18453b = 0;

    /* renamed from: c  reason: collision with root package name */
    public long f18454c = 1;

    /* renamed from: d  reason: collision with root package name */
    public long f18455d = 1;

    /* renamed from: e  reason: collision with root package name */
    public double f18456e = (1.0E9d / ((double) 1));

    /* renamed from: f  reason: collision with root package name */
    public final File f18457f = new File("/proc/self/stat");

    /* renamed from: g  reason: collision with root package name */
    public final ILogger f18458g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f18459h = false;

    /* renamed from: i  reason: collision with root package name */
    public final Pattern f18460i = Pattern.compile("[\n\t\r ]");

    public C1168i(ILogger iLogger) {
        u0.y(iLogger, "Logger is required.");
        this.f18458g = iLogger;
    }

    public final void a(X0 x02) {
        if (this.f18459h) {
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            long j = elapsedRealtimeNanos - this.f18452a;
            this.f18452a = elapsedRealtimeNanos;
            long c9 = c();
            this.f18453b = c9;
            x02.f18182b = new C1223l(((((double) (c9 - this.f18453b)) / ((double) j)) / ((double) this.f18455d)) * 100.0d, new Y1());
        }
    }

    public final void b() {
        this.f18459h = true;
        this.f18454c = Os.sysconf(OsConstants._SC_CLK_TCK);
        this.f18455d = Os.sysconf(OsConstants._SC_NPROCESSORS_CONF);
        this.f18456e = 1.0E9d / ((double) this.f18454c);
        this.f18453b = c();
    }

    public final long c() {
        String str;
        ILogger iLogger = this.f18458g;
        try {
            str = d.z(this.f18457f);
        } catch (IOException e9) {
            this.f18459h = false;
            iLogger.q(S1.WARNING, "Unable to read /proc/self/stat file. Disabling cpu collection.", e9);
            str = null;
        }
        if (str != null) {
            String[] split = this.f18460i.split(str.trim());
            try {
                long parseLong = Long.parseLong(split[13]);
                long parseLong2 = Long.parseLong(split[14]);
                return (long) (((double) (parseLong + parseLong2 + Long.parseLong(split[15]) + Long.parseLong(split[16]))) * this.f18456e);
            } catch (ArrayIndexOutOfBoundsException | NumberFormatException e10) {
                iLogger.q(S1.ERROR, "Error parsing /proc/self/stat file.", e10);
            }
        }
        return 0;
    }
}
