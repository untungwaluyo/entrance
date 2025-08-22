package io.sentry;

import com.facebook.stetho.common.Utf8Charset;
import io.sentry.cache.b;
import io.sentry.cache.c;
import io.sentry.protocol.t;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Date;
import k4.u0;

public final class Y0 implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public static final Charset f18184b = Charset.forName(Utf8Charset.NAME);

    /* renamed from: a  reason: collision with root package name */
    public final m2 f18185a;

    public Y0(m2 m2Var) {
        this.f18185a = m2Var;
    }

    public final Date a(File file) {
        BufferedReader bufferedReader;
        m2 m2Var = this.f18185a;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), f18184b));
            String readLine = bufferedReader.readLine();
            m2Var.getLogger().h(S1.DEBUG, "Crash marker file has %s timestamp.", readLine);
            Date h5 = u0.h(readLine);
            bufferedReader.close();
            return h5;
        } catch (IOException e9) {
            m2Var.getLogger().q(S1.ERROR, "Error reading the crash marker file.", e9);
            return null;
        } catch (IllegalArgumentException e10) {
            m2Var.getLogger().m(S1.ERROR, e10, "Error converting the crash timestamp.", new Object[0]);
            return null;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void run() {
        BufferedReader bufferedReader;
        Date date;
        m2 m2Var = this.f18185a;
        String cacheDirPath = m2Var.getCacheDirPath();
        if (cacheDirPath == null) {
            m2Var.getLogger().h(S1.INFO, "Cache dir is not set, not finalizing the previous session.", new Object[0]);
            return;
        } else if (!m2Var.isEnableAutoSessionTracking()) {
            m2Var.getLogger().h(S1.DEBUG, "Session tracking is disabled, bailing from previous session finalizer.", new Object[0]);
            return;
        } else {
            c envelopeDiskCache = m2Var.getEnvelopeDiskCache();
            if (!(envelopeDiskCache instanceof b) || ((b) envelopeDiskCache).g()) {
                Charset charset = b.f18853h;
                File file = new File(cacheDirPath, "previous_session.json");
                C1191c0 serializer = m2Var.getSerializer();
                if (file.exists()) {
                    m2Var.getLogger().h(S1.WARNING, "Current session is not ended, we'd need to end it.", new Object[0]);
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), f18184b));
                        v2 v2Var = (v2) serializer.a(bufferedReader, v2.class);
                        if (v2Var == null) {
                            m2Var.getLogger().h(S1.ERROR, "Stream from path %s resulted in a null envelope.", file.getAbsolutePath());
                        } else {
                            File file2 = new File(m2Var.getCacheDirPath(), ".sentry-native/last_crash");
                            if (file2.exists()) {
                                m2Var.getLogger().h(S1.INFO, "Crash marker file exists, last Session is gonna be Crashed.", new Object[0]);
                                date = a(file2);
                                if (!file2.delete()) {
                                    m2Var.getLogger().h(S1.ERROR, "Failed to delete the crash marker file. %s.", file2.getAbsolutePath());
                                }
                                v2Var.c(u2.Crashed, (String) null, true, (String) null);
                            } else {
                                date = null;
                            }
                            if (v2Var.f19489n == null) {
                                v2Var.b(date);
                            }
                            C1255t1.f19396a.E(new C1219j1((t) null, m2Var.getSdkVersion(), K1.d(serializer, v2Var)), new F());
                        }
                        bufferedReader.close();
                    } catch (Throwable th) {
                        m2Var.getLogger().q(S1.ERROR, "Error processing previous session.", th);
                    }
                    if (!file.delete()) {
                        m2Var.getLogger().h(S1.WARNING, "Failed to delete the previous session file.", new Object[0]);
                        return;
                    }
                    return;
                }
                return;
            }
            m2Var.getLogger().h(S1.WARNING, "Timed out waiting to flush previous session to its own file in session finalizer.", new Object[0]);
            return;
        }
        throw th;
    }
}
