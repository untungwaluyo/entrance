package com.microsoft.clarity.o;

import I7.t;
import V7.a;
import android.net.Uri;
import com.microsoft.clarity.models.ingest.IngestConfigs;
import com.microsoft.clarity.q.r;
import java.net.HttpURLConnection;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class b extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f15244a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f15245b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(e eVar, String str) {
        super(0);
        this.f15244a = eVar;
        this.f15245b = str;
    }

    public final Object invoke() {
        Object obj;
        String uri = Uri.parse("https://www.clarity.ms/").buildUpon().appendPath("tag").appendPath("mobile").appendPath(this.f15245b).build().toString();
        k.e(uri, "parse(BuildConfig.API_BA…)\n            .toString()");
        HttpURLConnection a3 = com.microsoft.clarity.q.k.a(uri, "GET", (Map) t.f2837a);
        try {
            a3.connect();
            String a7 = com.microsoft.clarity.q.k.a(a3);
            if (a3.getResponseCode() != 200) {
                obj = new r();
            } else {
                this.f15244a.a("Clarity_TagBytes", (double) a7.length());
                obj = new com.microsoft.clarity.q.t(IngestConfigs.Companion.fromJson(a7));
            }
            return obj;
        } finally {
            a3.disconnect();
        }
    }
}
