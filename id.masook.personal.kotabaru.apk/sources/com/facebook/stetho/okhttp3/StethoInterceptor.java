package com.facebook.stetho.okhttp3;

import E1.c;
import I8.A;
import I8.C0103c;
import I8.I;
import I8.k;
import com.bumptech.glide.d;
import com.facebook.stetho.inspector.network.DefaultResponseHandler;
import com.facebook.stetho.inspector.network.NetworkEventReporter;
import com.facebook.stetho.inspector.network.NetworkEventReporterImpl;
import com.facebook.stetho.inspector.network.RequestBodyHelper;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import q8.C1621E;
import q8.C1625I;
import q8.C1627K;
import q8.C1628L;
import q8.C1632P;
import q8.C1647m;
import q8.C1657w;
import q8.C1658x;
import q8.C1659y;
import u8.p;
import v8.f;

public class StethoInterceptor implements C1658x {
    private final NetworkEventReporter mEventReporter = NetworkEventReporterImpl.get();

    public static class ForwardingResponseBody extends C1632P {
        private final C1632P mBody;
        private final k mInterceptedSource;

        public ForwardingResponseBody(C1632P p5, InputStream inputStream) {
            this.mBody = p5;
            this.mInterceptedSource = d.b(d.E(inputStream));
        }

        public long contentLength() {
            return this.mBody.contentLength();
        }

        public C1659y contentType() {
            return this.mBody.contentType();
        }

        public k source() {
            return this.mInterceptedSource;
        }
    }

    public static class OkHttpInspectorRequest implements NetworkEventReporter.InspectorRequest {
        private final C1621E mRequest;
        private RequestBodyHelper mRequestBodyHelper;
        private final String mRequestId;

        public OkHttpInspectorRequest(String str, C1621E e9, RequestBodyHelper requestBodyHelper) {
            this.mRequestId = str;
            this.mRequest = e9;
            this.mRequestBodyHelper = requestBodyHelper;
        }

        /* JADX INFO: finally extract failed */
        /* JADX WARNING: type inference failed for: r3v0, types: [I8.I, java.lang.Object] */
        public byte[] body() {
            C1625I i6 = this.mRequest.f22453d;
            if (i6 == null) {
                return null;
            }
            OutputStream createBodySink = this.mRequestBodyHelper.createBodySink(firstHeaderValue("Content-Encoding"));
            kotlin.jvm.internal.k.f(createBodySink, "<this>");
            A a3 = d.a(new C0103c(createBodySink, (I) new Object()));
            try {
                i6.d(a3);
                a3.close();
                return this.mRequestBodyHelper.getDisplayBody();
            } catch (Throwable th) {
                a3.close();
                throw th;
            }
        }

        public String firstHeaderValue(String str) {
            return this.mRequest.a(str);
        }

        public String friendlyName() {
            return null;
        }

        public Integer friendlyNameExtra() {
            return null;
        }

        public int headerCount() {
            return this.mRequest.f22452c.size();
        }

        public String headerName(int i6) {
            return this.mRequest.f22452c.b(i6);
        }

        public String headerValue(int i6) {
            return this.mRequest.f22452c.f(i6);
        }

        public String id() {
            return this.mRequestId;
        }

        public String method() {
            return this.mRequest.f22451b;
        }

        public String url() {
            return this.mRequest.f22450a.f22631i;
        }
    }

    public static class OkHttpInspectorResponse implements NetworkEventReporter.InspectorResponse {
        private final C1647m mConnection;
        private final C1621E mRequest;
        private final String mRequestId;
        private final C1628L mResponse;

        public OkHttpInspectorResponse(String str, C1621E e9, C1628L l5, C1647m mVar) {
            this.mRequestId = str;
            this.mRequest = e9;
            this.mResponse = l5;
            this.mConnection = mVar;
        }

        public int connectionId() {
            C1647m mVar = this.mConnection;
            if (mVar == null) {
                return 0;
            }
            return mVar.hashCode();
        }

        public boolean connectionReused() {
            return false;
        }

        public String firstHeaderValue(String str) {
            C1628L l5 = this.mResponse;
            l5.getClass();
            kotlin.jvm.internal.k.f(str, "name");
            return C1628L.c(str, l5);
        }

        public boolean fromDiskCache() {
            if (this.mResponse.f22486i != null) {
                return true;
            }
            return false;
        }

        public int headerCount() {
            return this.mResponse.f22483f.size();
        }

        public String headerName(int i6) {
            return this.mResponse.f22483f.b(i6);
        }

        public String headerValue(int i6) {
            return this.mResponse.f22483f.f(i6);
        }

        public String reasonPhrase() {
            return this.mResponse.f22480c;
        }

        public String requestId() {
            return this.mRequestId;
        }

        public int statusCode() {
            return this.mResponse.f22481d;
        }

        public String url() {
            return this.mRequest.f22450a.f22631i;
        }
    }

    public C1628L intercept(C1657w wVar) {
        RequestBodyHelper requestBodyHelper;
        p pVar;
        InputStream inputStream;
        C1659y yVar;
        String nextRequestId = this.mEventReporter.nextRequestId();
        C1621E e9 = ((f) wVar).f23794e;
        String str = null;
        if (this.mEventReporter.isEnabled()) {
            requestBodyHelper = new RequestBodyHelper(this.mEventReporter, nextRequestId);
            this.mEventReporter.requestWillBeSent(new OkHttpInspectorRequest(nextRequestId, e9, requestBodyHelper));
        } else {
            requestBodyHelper = null;
        }
        try {
            f fVar = (f) wVar;
            C1628L b9 = fVar.b(e9);
            if (!this.mEventReporter.isEnabled()) {
                return b9;
            }
            if (requestBodyHelper != null && requestBodyHelper.hasBody()) {
                requestBodyHelper.reportDataSent();
            }
            c cVar = fVar.f23793d;
            if (cVar != null) {
                pVar = cVar.g();
            } else {
                pVar = null;
            }
            if (pVar != null) {
                this.mEventReporter.responseHeadersReceived(new OkHttpInspectorResponse(nextRequestId, e9, b9, pVar));
                C1632P p5 = b9.f22484g;
                if (p5 != null) {
                    yVar = p5.contentType();
                    inputStream = p5.byteStream();
                } else {
                    yVar = null;
                    inputStream = null;
                }
                NetworkEventReporter networkEventReporter = this.mEventReporter;
                if (yVar != null) {
                    str = yVar.f22634a;
                }
                InputStream interpretResponseStream = networkEventReporter.interpretResponseStream(nextRequestId, str, C1628L.c("Content-Encoding", b9), inputStream, new DefaultResponseHandler(this.mEventReporter, nextRequestId));
                if (interpretResponseStream == null) {
                    return b9;
                }
                C1627K e10 = b9.e();
                e10.f22471g = new ForwardingResponseBody(p5, interpretResponseStream);
                return e10.a();
            }
            throw new IllegalStateException("No connection associated with this request; did you use addInterceptor instead of addNetworkInterceptor?");
        } catch (IOException e11) {
            if (this.mEventReporter.isEnabled()) {
                this.mEventReporter.httpExchangeFailed(nextRequestId, e11.toString());
            }
            throw e11;
        }
    }
}
