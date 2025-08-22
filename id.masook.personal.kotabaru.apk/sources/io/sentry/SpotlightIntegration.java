package io.sentry;

import com.facebook.stetho.server.http.HttpHeaders;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.gms.internal.measurement.C0540e2;
import java.io.Closeable;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;

public final class SpotlightIntegration implements C1227m0, C1193c2, Closeable {

    /* renamed from: a  reason: collision with root package name */
    public m2 f18151a;

    /* renamed from: b  reason: collision with root package name */
    public ILogger f18152b = J0.f18096a;

    /* renamed from: c  reason: collision with root package name */
    public C1157a0 f18153c = G0.f18060d;

    public static void a(HttpURLConnection httpURLConnection) {
        try {
            httpURLConnection.getInputStream().close();
        } catch (IOException unused) {
        } catch (Throwable th) {
            httpURLConnection.disconnect();
            throw th;
        }
        httpURLConnection.disconnect();
    }

    public static HttpURLConnection b(String str) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) URI.create(str).toURL().openConnection();
        httpURLConnection.setReadTimeout(CloseCodes.NORMAL_CLOSURE);
        httpURLConnection.setConnectTimeout(CloseCodes.NORMAL_CLOSURE);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/x-sentry-envelope");
        httpURLConnection.setRequestProperty("Accept", "application/json");
        httpURLConnection.setRequestProperty("Connection", "close");
        httpURLConnection.connect();
        return httpURLConnection;
    }

    public final void close() {
        this.f18153c.i(0);
        m2 m2Var = this.f18151a;
        if (m2Var != null && m2Var.getBeforeEnvelopeCallback() == this) {
            this.f18151a.setBeforeEnvelopeCallback((C1193c2) null);
        }
    }

    public final void o(m2 m2Var) {
        this.f18151a = m2Var;
        this.f18152b = m2Var.getLogger();
        if (m2Var.getBeforeEnvelopeCallback() != null || !m2Var.isEnableSpotlight()) {
            this.f18152b.h(S1.DEBUG, "SpotlightIntegration is not enabled. BeforeEnvelopeCallback is already set or spotlight is not enabled.", new Object[0]);
            return;
        }
        this.f18153c = new C1219j1(4);
        m2Var.setBeforeEnvelopeCallback(this);
        this.f18152b.h(S1.DEBUG, "SpotlightIntegration enabled.", new Object[0]);
        C0540e2.d("Spotlight");
    }
}
