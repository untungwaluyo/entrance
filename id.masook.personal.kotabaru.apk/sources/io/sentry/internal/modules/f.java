package io.sentry.internal.modules;

import android.content.Context;
import android.support.v4.media.session.i;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.android.core.C;
import io.sentry.android.core.Z;
import io.sentry.util.d;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class f extends d {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f19011e = 1;

    /* renamed from: f  reason: collision with root package name */
    public final Object f19012f;

    public f(List list, ILogger iLogger) {
        super(iLogger);
        this.f19012f = list;
    }

    public final Map b() {
        InputStream resourceAsStream;
        InputStream open;
        ILogger iLogger = this.f19007a;
        Object obj = this.f19012f;
        switch (this.f19011e) {
            case 0:
                TreeMap treeMap = new TreeMap();
                try {
                    resourceAsStream = ((ClassLoader) obj).getResourceAsStream("sentry-external-modules.txt");
                    if (resourceAsStream == null) {
                        iLogger.h(S1.INFO, "%s file was not found.", "sentry-external-modules.txt");
                        if (resourceAsStream == null) {
                            return treeMap;
                        }
                        resourceAsStream.close();
                        return treeMap;
                    }
                    TreeMap c9 = c(resourceAsStream);
                    resourceAsStream.close();
                    return c9;
                } catch (SecurityException e9) {
                    iLogger.q(S1.INFO, "Access to resources denied.", e9);
                    return treeMap;
                } catch (IOException e10) {
                    iLogger.q(S1.INFO, "Access to resources failed.", e10);
                    return treeMap;
                } catch (Throwable th) {
                    th.addSuppressed(th);
                    break;
                }
                break;
            case 1:
                TreeMap treeMap2 = new TreeMap();
                try {
                    open = ((Context) obj).getAssets().open("sentry-external-modules.txt");
                    TreeMap c10 = c(open);
                    if (open != null) {
                        open.close();
                    }
                    return c10;
                } catch (FileNotFoundException unused) {
                    iLogger.h(S1.INFO, "%s file was not found.", "sentry-external-modules.txt");
                    return treeMap2;
                } catch (IOException e11) {
                    iLogger.q(S1.ERROR, "Error extracting modules.", e11);
                    return treeMap2;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    break;
                }
                break;
            default:
                TreeMap treeMap3 = new TreeMap();
                for (a a3 : (List) obj) {
                    Map a7 = a3.a();
                    if (a7 != null) {
                        treeMap3.putAll(a7);
                    }
                }
                return treeMap3;
        }
        throw th;
        throw th;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(ILogger iLogger) {
        super(iLogger);
        ClassLoader classLoader = f.class.getClassLoader();
        this.f19012f = i.h(classLoader);
    }

    public f(Context context, ILogger iLogger) {
        super(iLogger);
        d dVar = C.f18259a;
        Context applicationContext = context.getApplicationContext();
        this.f19012f = applicationContext != null ? applicationContext : context;
        new Thread(new Z(this, 1)).start();
    }
}
