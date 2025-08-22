package com.microsoft.clarity.g;

import H7.r;
import I7.o;
import V7.a;
import com.microsoft.clarity.models.telemetry.AggregatedMetric;
import com.microsoft.clarity.o.g;
import com.microsoft.clarity.o.h;
import com.microsoft.clarity.q.v;
import d8.s;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import org.json.JSONArray;

public final class X extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b0 f14796a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f14797b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public X(b0 b0Var, ArrayList arrayList) {
        super(0);
        this.f14796a = b0Var;
        this.f14797b = arrayList;
    }

    public final Object invoke() {
        String str;
        b0 b0Var = this.f14796a;
        h hVar = b0Var.f14814c;
        String str2 = b0Var.f14812a;
        ArrayList arrayList = this.f14797b;
        hVar.getClass();
        k.f(str2, "projectId");
        k.f(arrayList, "metrics");
        if (hVar.f15257a == null) {
            str = null;
        } else {
            URL url = new URL(hVar.f15257a);
            str = url.getProtocol() + "://" + url.getHost() + '/' + s.y("report/project/{pid}/metrics", "{pid}", str2);
        }
        if (str != null) {
            ArrayList arrayList2 = new ArrayList(o.L(arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((AggregatedMetric) it.next()).toJsonObject());
            }
            String jSONArray = new JSONArray(arrayList2).toString();
            k.e(jSONArray, "JSONArray(metrics.map { …sonObject() }).toString()");
            boolean z9 = v.a(new g(str, jSONArray)) instanceof com.microsoft.clarity.q.s;
        }
        return r.f2055a;
    }
}
