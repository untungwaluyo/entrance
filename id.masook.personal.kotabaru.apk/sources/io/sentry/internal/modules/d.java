package io.sentry.internal.modules;

import com.facebook.stetho.common.Utf8Charset;
import io.sentry.C1245q;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.util.a;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.locks.ReentrantLock;

public abstract class d implements a {

    /* renamed from: d  reason: collision with root package name */
    public static final Charset f19006d = Charset.forName(Utf8Charset.NAME);

    /* renamed from: a  reason: collision with root package name */
    public final ILogger f19007a;

    /* renamed from: b  reason: collision with root package name */
    public final a f19008b = new ReentrantLock();

    /* renamed from: c  reason: collision with root package name */
    public volatile Map f19009c = null;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public d(ILogger iLogger) {
        this.f19007a = iLogger;
    }

    public final Map a() {
        if (this.f19009c == null) {
            C1245q a3 = this.f19008b.a();
            try {
                if (this.f19009c == null) {
                    this.f19009c = b();
                }
                a3.close();
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        }
        return this.f19009c;
        throw th;
    }

    public abstract Map b();

    public final TreeMap c(InputStream inputStream) {
        BufferedReader bufferedReader;
        ILogger iLogger = this.f19007a;
        TreeMap treeMap = new TreeMap();
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(inputStream, f19006d));
            for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                int lastIndexOf = readLine.lastIndexOf(58);
                treeMap.put(readLine.substring(0, lastIndexOf), readLine.substring(lastIndexOf + 1));
            }
            iLogger.h(S1.DEBUG, "Extracted %d modules from resources.", Integer.valueOf(treeMap.size()));
            bufferedReader.close();
        } catch (IOException e9) {
            iLogger.q(S1.ERROR, "Error extracting modules.", e9);
        } catch (RuntimeException e10) {
            iLogger.m(S1.ERROR, e10, "%s file is malformed.", "sentry-external-modules.txt");
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        return treeMap;
        throw th;
    }
}
