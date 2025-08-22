package com.microsoft.clarity.k;

import I7.m;
import com.microsoft.clarity.i.C0752d;
import com.microsoft.clarity.i.r;
import com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent;
import com.microsoft.clarity.models.ingest.analytics.ScriptErrorEvent;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.k;

/* renamed from: com.microsoft.clarity.k.e  reason: case insensitive filesystem */
public final class C0766e implements Thread.UncaughtExceptionHandler {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f15098a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f15099b = Thread.getDefaultUncaughtExceptionHandler();

    /* renamed from: c  reason: collision with root package name */
    public boolean f15100c;

    /* renamed from: d  reason: collision with root package name */
    public ScreenMetadata f15101d;

    public C0766e() {
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public final void uncaughtException(Thread thread, Throwable th) {
        String sb;
        k.f(thread, "t");
        k.f(th, "e");
        ScreenMetadata screenMetadata = this.f15101d;
        if (!this.f15100c && screenMetadata != null) {
            Throwable th2 = th;
            while (th2.getCause() != null) {
                th2 = th2.getCause();
                k.c(th2);
            }
            long currentTimeMillis = System.currentTimeMillis();
            String str = "[Native] " + th2.getMessage();
            StackTraceElement[] stackTrace = th2.getStackTrace();
            if (stackTrace == null) {
                sb = "null";
            } else {
                int length = stackTrace.length;
                if (length > 429496729) {
                    length = 429496729;
                }
                StringBuilder sb2 = new StringBuilder((length * 5) + 2);
                m.X(stackTrace, sb2, new ArrayList());
                sb = sb2.toString();
            }
            ScriptErrorEvent scriptErrorEvent = new ScriptErrorEvent(currentTimeMillis, str, sb, screenMetadata);
            Iterator it = this.f15098a.iterator();
            while (it.hasNext()) {
                C0752d dVar = (C0752d) it.next();
                dVar.getClass();
                r.a(dVar.f14980a, (AnalyticsEvent) scriptErrorEvent);
            }
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f15099b;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
