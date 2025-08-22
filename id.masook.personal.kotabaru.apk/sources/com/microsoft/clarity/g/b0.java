package com.microsoft.clarity.g;

import android.support.v4.media.session.i;
import com.facebook.stetho.server.http.HttpStatus;
import com.microsoft.clarity.b.a;
import com.microsoft.clarity.models.DynamicConfig;
import com.microsoft.clarity.models.LogLevel;
import com.microsoft.clarity.models.PageMetadata;
import com.microsoft.clarity.models.telemetry.AggregatedMetric;
import com.microsoft.clarity.models.telemetry.ErrorDetails;
import com.microsoft.clarity.models.telemetry.ErrorType;
import com.microsoft.clarity.o.h;
import com.microsoft.clarity.q.l;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class b0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f14812a;

    /* renamed from: b  reason: collision with root package name */
    public final V f14813b;

    /* renamed from: c  reason: collision with root package name */
    public final h f14814c;

    /* renamed from: d  reason: collision with root package name */
    public final LinkedHashMap f14815d = new LinkedHashMap();

    /* renamed from: e  reason: collision with root package name */
    public final LinkedHashSet f14816e = new LinkedHashSet();

    /* renamed from: f  reason: collision with root package name */
    public final LinkedHashMap f14817f = new LinkedHashMap();

    /* renamed from: g  reason: collision with root package name */
    public int f14818g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f14819h = true;

    public b0(String str, V v9, h hVar) {
        k.f(str, "projectId");
        k.f(v9, "taskExecutor");
        k.f(hVar, "telemetryService");
        this.f14812a = str;
        this.f14813b = v9;
        this.f14814c = hVar;
    }

    public static boolean b() {
        String str;
        DynamicConfig dynamicConfig = a.f14695k;
        if (dynamicConfig != null) {
            str = dynamicConfig.getReportUrl();
        } else {
            str = null;
        }
        if (str != null) {
            return true;
        }
        return false;
    }

    public final void a(Exception exc, ErrorType errorType, PageMetadata pageMetadata) {
        k.f(exc, "exception");
        k.f(errorType, "errorType");
        LogLevel logLevel = l.f15423a;
        if (l.a(LogLevel.Error)) {
            l.c(exc.getMessage());
            l.c(i.B(exc));
        }
        if (b() && this.f14819h) {
            synchronized (this.f14816e) {
                Integer num = (Integer) this.f14817f.get(errorType);
                int i6 = 0;
                if ((num != null ? num.intValue() : 0) < 5) {
                    String valueOf = String.valueOf(System.currentTimeMillis());
                    String message = exc.getMessage();
                    ErrorDetails errorDetails = new ErrorDetails(errorType, valueOf, message != null ? d8.l.d0(HttpStatus.HTTP_INTERNAL_SERVER_ERROR, message) : null, d8.l.d0(3000, i.B(exc)));
                    int hashCode = errorDetails.hashCode();
                    if (!this.f14816e.contains(Integer.valueOf(hashCode))) {
                        this.f14816e.add(Integer.valueOf(hashCode));
                        LinkedHashMap linkedHashMap = this.f14817f;
                        Integer num2 = (Integer) linkedHashMap.get(errorType);
                        if (num2 != null) {
                            i6 = num2.intValue();
                        }
                        linkedHashMap.put(errorType, Integer.valueOf(i6 + 1));
                        this.f14813b.a(new Z(this, errorDetails, pageMetadata), a0.f14807a, (V7.a) null);
                    }
                }
            }
        }
    }

    public final void a() {
        LinkedHashMap linkedHashMap;
        double d9;
        b0 b0Var = this;
        if (b() && b0Var.f14819h) {
            ArrayList arrayList = new ArrayList();
            LinkedHashMap linkedHashMap2 = b0Var.f14815d;
            synchronized (linkedHashMap2) {
                try {
                    for (W w7 : b0Var.f14815d.values()) {
                        try {
                            String str = w7.f14789a;
                            int i6 = w7.f14790b;
                            double d10 = w7.f14791c;
                            double d11 = w7.f14793e;
                            double d12 = w7.f14792d;
                            if (i6 == 0) {
                                linkedHashMap = linkedHashMap2;
                                d9 = 0.0d;
                            } else {
                                linkedHashMap = linkedHashMap2;
                                try {
                                    d9 = Math.sqrt(w7.f14795g / ((double) i6));
                                } catch (Throwable th) {
                                    th = th;
                                    throw th;
                                }
                            }
                            AggregatedMetric aggregatedMetric = r5;
                            AggregatedMetric aggregatedMetric2 = new AggregatedMetric("3.4.1", str, i6, d10, d11, d12, d9, 0, 128, (e) null);
                            arrayList.add(aggregatedMetric);
                            b0Var = this;
                            linkedHashMap2 = linkedHashMap;
                        } catch (Throwable th2) {
                            th = th2;
                            linkedHashMap = linkedHashMap2;
                            throw th;
                        }
                    }
                    linkedHashMap = linkedHashMap2;
                    try {
                        b0Var.f14815d.clear();
                        if (!arrayList.isEmpty()) {
                            b0Var.f14818g++;
                            b0Var.f14813b.a(new X(b0Var, arrayList), Y.f14798a, (V7.a) null);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    linkedHashMap = linkedHashMap2;
                    throw th;
                }
            }
        }
    }

    public final void a(String str, double d9) {
        k.f(str, "name");
        if (this.f14818g <= 15) {
            if (a.f14695k == null || b()) {
                synchronized (this.f14815d) {
                    try {
                        LinkedHashMap linkedHashMap = this.f14815d;
                        Object obj = linkedHashMap.get(str);
                        if (obj == null) {
                            obj = new W(str);
                            linkedHashMap.put(str, obj);
                        }
                        ((W) obj).a(d9);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }
}
