package com.microsoft.clarity.k;

import I7.n;
import I7.w;
import V7.a;
import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebMessagePort;
import android.webkit.WebView;
import com.microsoft.clarity.i.C0750b;
import com.microsoft.clarity.models.DynamicConfig;
import com.microsoft.clarity.models.LogLevel;
import com.microsoft.clarity.models.MaskingMode;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import com.microsoft.clarity.models.observers.WebViewStatus;
import com.microsoft.clarity.models.observers.WebViewStatusEvent;
import com.microsoft.clarity.q.g;
import com.microsoft.clarity.q.l;
import com.microsoft.clarity.q.q;
import io.sentry.android.replay.capture.f;
import io.sentry.android.replay.video.c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.k;
import m5.C1413b;
import m5.C1414c;
import org.json.JSONArray;

public final class L {

    /* renamed from: a  reason: collision with root package name */
    public final DynamicConfig f15072a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f15073b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f15074c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f15075d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public final LinkedHashMap f15076e = new LinkedHashMap();

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f15077f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    public final LinkedHashSet f15078g = new LinkedHashSet();

    /* renamed from: h  reason: collision with root package name */
    public final LinkedHashSet f15079h = new LinkedHashSet();

    /* renamed from: i  reason: collision with root package name */
    public final LinkedHashSet f15080i = new LinkedHashSet();
    public final String j;

    /* renamed from: k  reason: collision with root package name */
    public final String f15081k;

    /* renamed from: l  reason: collision with root package name */
    public final String f15082l;

    /* renamed from: m  reason: collision with root package name */
    public final String f15083m;

    /* renamed from: n  reason: collision with root package name */
    public final String f15084n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f15085o;

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0085, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0081, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0082, code lost:
        w.C1807a.d(r2, r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public L(android.content.Context r2, com.microsoft.clarity.models.DynamicConfig r3) {
        /*
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.k.f(r2, r0)
            java.lang.String r0 = "dynamicConfig"
            kotlin.jvm.internal.k.f(r3, r0)
            r1.<init>()
            r1.f15072a = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r1.f15073b = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r1.f15074c = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r1.f15075d = r3
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            r1.f15076e = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r1.f15077f = r3
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            r1.f15078g = r3
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            r1.f15079h = r3
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            r1.f15080i = r3
            android.content.res.AssetManager r2 = r2.getAssets()
            java.lang.String r3 = "clarity.js"
            java.io.InputStream r2 = r2.open(r3)
            java.lang.String r3 = "context.assets.open(\"clarity.js\")"
            kotlin.jvm.internal.k.e(r2, r3)
            java.nio.charset.Charset r3 = d8.C0857a.f15772a
            java.io.InputStreamReader r0 = new java.io.InputStreamReader
            r0.<init>(r2, r3)
            java.io.BufferedReader r2 = new java.io.BufferedReader
            r3 = 8192(0x2000, float:1.14794E-41)
            r2.<init>(r0, r3)
            java.lang.String r3 = androidx.datastore.preferences.protobuf.i0.s(r2)     // Catch:{ all -> 0x007f }
            r0 = 0
            w.C1807a.d(r2, r0)
            r1.j = r3
            java.lang.String r2 = "[[START_PARAMS]]"
            r1.f15081k = r2
            java.lang.String r2 = "startClarity([[START_PARAMS]]);"
            r1.f15082l = r2
            java.lang.String r2 = "clearClarity();"
            r1.f15083m = r2
            java.lang.String r2 = "(function() {if(window[\"clarity\"] && window[\"clarity\"][\"v\"] != \"-1\" ) return \"4\";else if(!window[\"clarityhybrid\"]) return \"0\";else return window[\"clarityhybrid\"](\"state\");})();"
            r1.f15084n = r2
            return
        L_0x007f:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0081 }
        L_0x0081:
            r0 = move-exception
            w.C1807a.d(r2, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.k.L.<init>(android.content.Context, com.microsoft.clarity.models.DynamicConfig):void");
    }

    public static final String a(WebView webView, L l5) {
        String str;
        l5.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(webView.getId());
        sb.append(',');
        sb.append(webView.getUniqueDrawingId());
        sb.append(",\"");
        String jSONArray = new JSONArray(l5.f15072a.getWebMaskSelectors()).toString();
        k.e(jSONArray, "JSONArray(set).toString()");
        sb.append(q.a(jSONArray));
        sb.append("\",\"");
        if (l5.f15072a.getMaskingMode() != MaskingMode.Relaxed || l5.f15072a.getWebUnmaskSelectors().contains("body") || l5.c(webView)) {
            str = new JSONArray(l5.f15072a.getWebUnmaskSelectors()).toString();
            k.e(str, "JSONArray(set).toString()");
        } else {
            Set<String> webUnmaskSelectors = l5.f15072a.getWebUnmaskSelectors();
            k.f(webUnmaskSelectors, "<this>");
            LinkedHashSet linkedHashSet = new LinkedHashSet(w.H(webUnmaskSelectors.size() + 1));
            linkedHashSet.addAll(webUnmaskSelectors);
            linkedHashSet.add("body");
            str = new JSONArray(linkedHashSet).toString();
            k.e(str, "JSONArray(set).toString()");
        }
        sb.append(q.a(str));
        sb.append("\",");
        sb.append(!l5.c(webView));
        return sb.toString();
    }

    public static final void b(WebView webView, L l5) {
        k.f(webView, "$webView");
        k.f(l5, "this$0");
        webView.evaluateJavascript(l5.f15083m, (ValueCallback) null);
    }

    public final boolean c(WebView webView) {
        LinkedHashSet<WeakReference> linkedHashSet = this.f15078g;
        if (!(linkedHashSet instanceof Collection) || !linkedHashSet.isEmpty()) {
            for (WeakReference weakReference : linkedHashSet) {
                if (k.a(weakReference.get(), webView)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final z b(WebView webView) {
        Object obj;
        Iterator it = this.f15075d.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (k.a(((z) obj).f15159a.get(), webView)) {
                break;
            }
        }
        return (z) obj;
    }

    public final void b(z zVar) {
        WebView webView = (WebView) zVar.f15159a.get();
        if (webView != null) {
            LogLevel logLevel = l.f15423a;
            l.b("Restarting Clarity JS for webview #" + webView.getUniqueDrawingId() + '.');
            if (zVar.f15161c != WebViewStatus.Skipped) {
                a(webView);
            }
            a(zVar);
            n.i0(this.f15077f, new F(webView));
        }
    }

    public static final void a(L l5, z zVar) {
        l5.getClass();
        WebView webView = (WebView) zVar.f15159a.get();
        if (webView != null) {
            int hashCode = webView.hashCode();
            WebMessagePort i6 = c.i(l5.f15076e.get(Integer.valueOf(zVar.hashCode())));
            if (i6 != null) {
                i6.close();
            }
            WebMessagePort[] z9 = webView.createWebMessageChannel();
            k.e(z9, "webView.createWebMessageChannel()");
            WebMessagePort webMessagePort = z9[0];
            WebMessagePort webMessagePort2 = z9[1];
            webMessagePort.setWebMessageCallback(new I(l5, zVar, hashCode));
            c.l();
            webView.postWebMessage(c.h(new WebMessagePort[]{webMessagePort2}), Uri.parse("*"));
            l5.f15076e.put(Integer.valueOf(webView.hashCode()), webMessagePort);
        }
    }

    public static final void a(L l5, z zVar, WebViewStatus webViewStatus) {
        l5.getClass();
        WebView webView = (WebView) zVar.f15159a.get();
        if (webView != null && zVar.f15161c != webViewStatus) {
            Iterator it = l5.f15073b.iterator();
            while (it.hasNext()) {
                C0750b bVar = (C0750b) it.next();
                long currentTimeMillis = System.currentTimeMillis();
                ScreenMetadata screenMetadata = zVar.f15160b;
                String url = webView.getUrl();
                if (url == null) {
                    url = "";
                }
                WebViewStatusEvent webViewStatusEvent = new WebViewStatusEvent(webView, currentTimeMillis, screenMetadata, url, webViewStatus);
                bVar.getClass();
                bVar.f14978a.f15030o.add(webViewStatusEvent);
            }
            zVar.f15161c = webViewStatus;
        }
    }

    public final void a(ArrayList arrayList) {
        WebView webView;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            z zVar = (z) it.next();
            if (!(zVar.f15161c == WebViewStatus.Skipped || (webView = (WebView) zVar.f15159a.get()) == null)) {
                a(webView);
            }
            linkedHashSet.add(zVar);
            LogLevel logLevel = l.f15423a;
            StringBuilder sb = new StringBuilder("WebView ");
            WebView webView2 = (WebView) zVar.f15159a.get();
            sb.append(webView2 != null ? Long.valueOf(webView2.getUniqueDrawingId()) : null);
            sb.append(" in screen ");
            sb.append(zVar.f15160b);
            sb.append(" will be cleared");
            l.b(sb.toString());
        }
        this.f15075d.removeIf(new C1414c(new K(linkedHashSet)));
    }

    public static final boolean a(V7.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    public static final void a(WebView webView, L l5, z zVar, String str) {
        k.f(webView, "$webView");
        k.f(l5, "this$0");
        k.f(zVar, "$trackedWebViewData");
        g.a((a) new A(webView, l5, zVar, str), (V7.l) new B(l5, zVar), (a) new D(webView, l5), 2);
    }

    public final void a(WebView webView) {
        webView.post(new f(webView, this, 14));
        WebMessagePort i6 = c.i(this.f15076e.remove(Integer.valueOf(webView.hashCode())));
        if (i6 != null) {
            i6.close();
        }
    }

    public final void a(z zVar) {
        WebView webView = (WebView) zVar.f15159a.get();
        if (webView != null) {
            ArrayList arrayList = this.f15074c;
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (k.a(((WeakReference) it.next()).get(), webView)) {
                        return;
                    }
                }
            }
            this.f15074c.add(zVar.f15159a);
            webView.evaluateJavascript(this.f15084n, new C1413b(webView, this, zVar));
        }
    }
}
