package com.microsoft.clarity.k;

import android.os.Handler;
import android.os.Looper;
import android.view.Window;
import com.microsoft.clarity.i.C0749a;
import com.microsoft.clarity.models.LogLevel;
import com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import com.microsoft.clarity.models.observers.UserInteraction;
import com.microsoft.clarity.models.viewhierarchy.EditTextInfo;
import com.microsoft.clarity.q.l;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.k;

public final class x {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f15153a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public final Handler f15154b = new Handler(Looper.getMainLooper());

    /* renamed from: c  reason: collision with root package name */
    public ScreenMetadata f15155c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f15156d;

    /* renamed from: e  reason: collision with root package name */
    public EditTextInfo f15157e;

    /* renamed from: f  reason: collision with root package name */
    public final t f15158f = new t(this);

    public final void a(ScreenMetadata screenMetadata, Window window) {
        k.f(screenMetadata, "screenMetadata");
        k.f(window, "window");
        int hashCode = window.hashCode();
        Integer num = (Integer) this.f15158f.f15140c.get(Integer.valueOf(hashCode));
        int i6 = 0;
        if ((num != null ? num.intValue() : 0) <= 5 && !(window.getCallback() instanceof s)) {
            LogLevel logLevel = l.f15423a;
            l.b("Watch touches for " + screenMetadata + ' ' + window + '.');
            s sVar = (s) this.f15158f.f15139b.get(Integer.valueOf(hashCode));
            if (sVar != null) {
                l.b("Had to deactivate the previously set callback.");
                sVar.f15134d = false;
            }
            s sVar2 = new s(this, screenMetadata, window);
            window.setCallback(sVar2);
            t tVar = this.f15158f;
            tVar.getClass();
            tVar.f15139b.put(Integer.valueOf(hashCode), sVar2);
            tVar.f15141d.put(Integer.valueOf(hashCode), new WeakReference(window));
            LinkedHashMap linkedHashMap = tVar.f15142e.f15158f.f15140c;
            Integer valueOf = Integer.valueOf(hashCode);
            Integer num2 = (Integer) tVar.f15142e.f15158f.f15140c.get(Integer.valueOf(hashCode));
            if (num2 != null) {
                i6 = num2.intValue();
            }
            linkedHashMap.put(valueOf, Integer.valueOf(i6 + 1));
        }
    }

    public final void a(Window window) {
        k.f(window, "window");
        LogLevel logLevel = l.f15423a;
        l.b("Clear window callback for " + window + '.');
        int hashCode = window.hashCode();
        Runnable runnable = (Runnable) this.f15158f.f15138a.get(Integer.valueOf(hashCode));
        if (runnable != null) {
            this.f15154b.removeCallbacks(runnable);
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof s) {
            window.setCallback(((s) callback).f15132b);
        }
        s sVar = (s) this.f15158f.f15139b.get(Integer.valueOf(hashCode));
        if (sVar != null) {
            sVar.f15134d = false;
        }
        t tVar = this.f15158f;
        tVar.f15139b.remove(Integer.valueOf(hashCode));
        tVar.f15140c.remove(Integer.valueOf(hashCode));
        tVar.f15138a.remove(Integer.valueOf(hashCode));
        tVar.f15141d.remove(Integer.valueOf(hashCode));
    }

    public final void a(AnalyticsEvent analyticsEvent) {
        if (!k.a(analyticsEvent.getScreenMetadata(), this.f15155c)) {
            l.b("Dropping analytics event from an old screen.");
        } else if (!this.f15156d) {
            Iterator it = this.f15153a.iterator();
            while (it.hasNext()) {
                C0749a aVar = (C0749a) it.next();
                aVar.getClass();
                aVar.f14977a.f15030o.add(new UserInteraction(analyticsEvent));
            }
        }
    }
}
