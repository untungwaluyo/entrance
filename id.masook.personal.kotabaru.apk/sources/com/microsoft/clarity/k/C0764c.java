package com.microsoft.clarity.k;

import H7.r;
import V7.a;
import java.io.InputStream;
import java.net.HttpURLConnection;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.t;

/* renamed from: com.microsoft.clarity.k.c  reason: case insensitive filesystem */
public final class C0764c extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f15088a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0764c(t tVar) {
        super(0);
        this.f15088a = tVar;
    }

    public final Object invoke() {
        InputStream inputStream;
        HttpURLConnection httpURLConnection = (HttpURLConnection) this.f15088a.f20330a;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        HttpURLConnection httpURLConnection2 = (HttpURLConnection) this.f15088a.f20330a;
        if (httpURLConnection2 == null || (inputStream = httpURLConnection2.getInputStream()) == null) {
            return null;
        }
        inputStream.close();
        return r.f2055a;
    }
}
