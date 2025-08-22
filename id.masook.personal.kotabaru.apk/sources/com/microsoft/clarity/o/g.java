package com.microsoft.clarity.o;

import I7.t;
import V7.a;
import com.microsoft.clarity.q.j;
import com.microsoft.clarity.q.k;
import com.microsoft.clarity.q.r;
import com.microsoft.clarity.q.s;
import java.net.HttpURLConnection;
import java.util.Map;
import kotlin.jvm.internal.l;

public final class g extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f15255a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f15256b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(String str, String str2) {
        super(0);
        this.f15255a = str;
        this.f15256b = str2;
    }

    public final Object invoke() {
        Object obj;
        HttpURLConnection a3 = k.a(this.f15255a, "POST", (Map) t.f2837a);
        try {
            String str = this.f15256b;
            kotlin.jvm.internal.k.f(a3, "urlConnection");
            kotlin.jvm.internal.k.f(str, "serializedRequestData");
            k.a(a3, false, (V7.l) new j(str));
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
