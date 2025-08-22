package com.microsoft.clarity.o;

import I7.t;
import V7.a;
import com.microsoft.clarity.models.telemetry.ErrorReport;
import com.microsoft.clarity.q.j;
import com.microsoft.clarity.q.k;
import com.microsoft.clarity.q.r;
import com.microsoft.clarity.q.s;
import java.net.HttpURLConnection;
import java.util.Map;
import kotlin.jvm.internal.l;

public final class f extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f15253a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ErrorReport f15254b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(h hVar, ErrorReport errorReport) {
        super(0);
        this.f15253a = hVar;
        this.f15254b = errorReport;
    }

    public final Object invoke() {
        Object obj;
        HttpURLConnection a3 = k.a(this.f15253a.f15257a, "POST", (Map) t.f2837a);
        try {
            String json = this.f15254b.toJson();
            kotlin.jvm.internal.k.f(a3, "urlConnection");
            kotlin.jvm.internal.k.f(json, "serializedRequestData");
            k.a(a3, false, (V7.l) new j(json));
            if (k.b(a3)) {
                obj = new s();
            } else {
                obj = new r();
            }
            return obj;
        } finally {
            a3.disconnect();
        }
    }
}
