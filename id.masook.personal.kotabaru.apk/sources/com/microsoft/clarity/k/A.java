package com.microsoft.clarity.k;

import H7.r;
import V7.a;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.microsoft.clarity.g.E;
import com.microsoft.clarity.models.DynamicConfig;
import com.microsoft.clarity.models.LogLevel;
import com.microsoft.clarity.models.observers.WebViewStatus;
import d8.s;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import m5.C1412a;

public final class A extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WebView f15051a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ L f15052b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ z f15053c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f15054d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public A(WebView webView, L l5, z zVar, String str) {
        super(0);
        this.f15051a = webView;
        this.f15052b = l5;
        this.f15053c = zVar;
        this.f15054d = str;
    }

    public final void a() {
        Integer B9;
        int i6 = 0;
        if (this.f15051a.getUrl() == null) {
            com.microsoft.clarity.q.l.b("WebView url is null.");
            return;
        }
        DynamicConfig dynamicConfig = this.f15052b.f15072a;
        String url = this.f15051a.getUrl();
        k.c(url);
        if (!dynamicConfig.isAllowedUrl(url)) {
            L.a(this.f15052b, this.f15053c, WebViewStatus.NotAllowed);
            com.microsoft.clarity.q.l.b("WebView url is not allowed.");
            return;
        }
        String str = this.f15054d;
        if (str != null) {
            char[] cArr = {'\"'};
            int length = str.length() - 1;
            int i9 = 0;
            boolean z9 = false;
            while (i9 <= length) {
                char charAt = str.charAt(!z9 ? i9 : length);
                int i10 = 0;
                while (true) {
                    if (i10 >= 1) {
                        i10 = -1;
                        break;
                    } else if (charAt == cArr[i10]) {
                        break;
                    } else {
                        i10++;
                    }
                }
                boolean z10 = i10 >= 0;
                if (!z9) {
                    if (!z10) {
                        z9 = true;
                    } else {
                        i9++;
                    }
                } else if (!z10) {
                    break;
                } else {
                    length--;
                }
            }
            String obj = str.subSequence(i9, length + 1).toString();
            if (obj != null && (B9 = s.B(obj)) != null) {
                int intValue = B9.intValue();
                int[] iArr = new int[5];
                System.arraycopy(E.f14741a, 0, iArr, 0, 5);
                while (i6 < 5) {
                    int i11 = iArr[i6];
                    if (E.a(i11) == intValue) {
                        int a3 = E.a(i11);
                        if (a3 == 0) {
                            com.microsoft.clarity.q.l.b("Injecting Clarity.");
                            L l5 = this.f15052b;
                            String y8 = s.y(l5.f15082l, l5.f15081k, L.a(this.f15051a, l5));
                            L.a(this.f15052b, this.f15053c, WebViewStatus.Loading);
                            WebView webView = this.f15051a;
                            webView.evaluateJavascript(this.f15052b.j, new C1412a(webView, y8));
                            return;
                        } else if (a3 == 2) {
                            com.microsoft.clarity.q.l.b("Sending channel port.");
                            L.a(this.f15052b, this.f15053c);
                            return;
                        } else if (a3 == 3) {
                            com.microsoft.clarity.q.l.b("Clarity is active.");
                            return;
                        } else if (a3 != 4) {
                            LogLevel logLevel = com.microsoft.clarity.q.l.f15423a;
                            StringBuilder sb = new StringBuilder("ClarityJs state ");
                            sb.append(i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? "null" : "Skipped" : "Active" : "WaitingChannel" : "Inactive" : "Undefined");
                            sb.append('.');
                            com.microsoft.clarity.q.l.b(sb.toString());
                            return;
                        } else {
                            L.a(this.f15052b, this.f15053c, WebViewStatus.Skipped);
                            com.microsoft.clarity.q.l.b("Injection skipped as Web script exists");
                            return;
                        }
                    } else {
                        i6++;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke() {
        a();
        return r.f2055a;
    }

    public static final void a(WebView webView, String str, String str2) {
        k.f(webView, "$webView");
        k.f(str, "$startScript");
        webView.evaluateJavascript(str, (ValueCallback) null);
    }
}
