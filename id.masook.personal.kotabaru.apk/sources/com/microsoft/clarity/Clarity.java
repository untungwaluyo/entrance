package com.microsoft.clarity;

import V7.a;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.microsoft.clarity.a.A;
import com.microsoft.clarity.a.B;
import com.microsoft.clarity.a.C;
import com.microsoft.clarity.a.C0719f;
import com.microsoft.clarity.a.C0720g;
import com.microsoft.clarity.a.D;
import com.microsoft.clarity.a.E;
import com.microsoft.clarity.a.F;
import com.microsoft.clarity.a.G;
import com.microsoft.clarity.a.k;
import com.microsoft.clarity.a.m;
import com.microsoft.clarity.a.n;
import com.microsoft.clarity.a.o;
import com.microsoft.clarity.a.q;
import com.microsoft.clarity.a.r;
import com.microsoft.clarity.a.s;
import com.microsoft.clarity.a.v;
import com.microsoft.clarity.a.y;
import com.microsoft.clarity.a.z;
import com.microsoft.clarity.i.p;
import com.microsoft.clarity.i.t;
import com.microsoft.clarity.i.u;
import com.microsoft.clarity.models.LogLevel;
import com.microsoft.clarity.models.PageMetadata;
import com.microsoft.clarity.models.SessionMetadata;
import com.microsoft.clarity.q.g;
import com.microsoft.clarity.q.l;

public class Clarity {
    @Deprecated
    public static String getCurrentSessionId() {
        t tVar = G.f14627a;
        if (tVar == null) {
            l.e("Clarity has not started yet.");
            return null;
        }
        String a3 = u.a(tVar.f15043b);
        if (a3 != null) {
            return a3;
        }
        l.e("No Clarity session has started yet.");
        return a3;
    }

    public static String getCurrentSessionUrl() {
        String str;
        String str2;
        String str3;
        SessionMetadata sessionMetadata;
        t tVar = G.f14627a;
        if (tVar == null) {
            l.e("Clarity has not started yet.");
            str = null;
        } else {
            str = u.a(tVar.f15043b);
            if (str == null) {
                l.e("No Clarity session has started yet.");
            }
        }
        if (str == null) {
            return null;
        }
        t tVar2 = G.f14627a;
        if (tVar2 == null) {
            l.e("Clarity has not started yet.");
            str2 = null;
        } else {
            PageMetadata a3 = tVar2.f15043b.a();
            if (a3 == null || (sessionMetadata = a3.getSessionMetadata()) == null) {
                str2 = null;
            } else {
                str2 = sessionMetadata.getUserId();
            }
            if (str2 == null) {
                l.e("No Clarity session has started yet.");
            }
        }
        if (str2 == null) {
            return null;
        }
        ClarityConfig clarityConfig = G.f14629c;
        if (clarityConfig != null) {
            str3 = clarityConfig.getProjectId();
        } else {
            str3 = null;
        }
        if (str3 == null) {
            l.e("Clarity has not started yet.");
        }
        if (str3 == null) {
            return null;
        }
        return Uri.parse("https://clarity.microsoft.com/player/").buildUpon().appendPath(str3).appendPath(str2).appendPath(str).build().toString();
    }

    public static Boolean initialize(Context context, ClarityConfig clarityConfig) {
        if (context == null || clarityConfig == null) {
            l.c("context and config parameters cannot be null.");
            return Boolean.FALSE;
        }
        t tVar = G.f14627a;
        return Boolean.valueOf(g.a((a) new C0719f((Activity) null, context, clarityConfig), (V7.l) C0720g.f14662a, (p) null, 26));
    }

    public static Boolean isPaused() {
        boolean z9;
        synchronized (G.f14640o) {
            z9 = G.f14639n;
        }
        return Boolean.valueOf(z9);
    }

    public static Boolean maskView(View view) {
        if (view == null) {
            l.c("View cannot be null.");
            return Boolean.FALSE;
        }
        t tVar = G.f14627a;
        LogLevel logLevel = l.f15423a;
        l.d("Mask view " + view + '.');
        return Boolean.valueOf(g.a((a) new k(view), (V7.l) com.microsoft.clarity.a.l.f14670a, (p) null, 26));
    }

    public static Boolean pause() {
        t tVar = G.f14627a;
        return Boolean.valueOf(g.a((a) m.f14671a, (V7.l) n.f14672a, (p) null, 26));
    }

    public static Boolean resume() {
        t tVar = G.f14627a;
        return Boolean.valueOf(g.a((a) o.f14673a, (V7.l) com.microsoft.clarity.a.p.f14674a, (p) null, 26));
    }

    public static boolean sendCustomEvent(String str) {
        if (str == null) {
            l.c("Custom event value cannot be null.");
            return false;
        }
        t tVar = G.f14627a;
        if (d8.l.N(str)) {
            l.c("Custom event value cannot be blank.");
            return false;
        } else if (str.length() < 254) {
            return g.a((a) new q(str), (V7.l) r.f14676a, (p) null, 26);
        } else {
            l.c("Custom event value length should be less than 254 characters.");
            return false;
        }
    }

    public static Boolean setCurrentScreenName(String str) {
        t tVar = G.f14627a;
        boolean z9 = false;
        if (str != null && d8.l.N(str)) {
            l.c("Current screen name cannot be blank.");
        } else if (str == null || str.length() < 255) {
            z9 = g.a((a) new A(str), (V7.l) B.f14622a, (p) null, 26);
        } else {
            l.c("Current screen name length should be less than 255 characters.");
        }
        return Boolean.valueOf(z9);
    }

    public static Boolean setCustomSessionId(String str) {
        if (str == null) {
            l.c("Custom session id cannot be null.");
            return Boolean.FALSE;
        }
        t tVar = G.f14627a;
        LogLevel logLevel = l.f15423a;
        l.d("Setting custom session id to " + str + '.');
        boolean z9 = false;
        if (d8.l.N(str)) {
            l.c("Custom session id cannot be blank.");
        } else if (str.length() > 255) {
            l.c("Custom session id length cannot exceed 255 characters.");
        } else {
            z9 = g.a((a) new s(str), (V7.l) com.microsoft.clarity.a.t.f14678a, (p) null, 26);
        }
        return Boolean.valueOf(z9);
    }

    public static boolean setCustomTag(String str, String str2) {
        if (str == null || str2 == null) {
            l.c("Custom tag key and value cannot be null.");
            return false;
        }
        t tVar = G.f14627a;
        if (d8.l.N(str) || d8.l.N(str2)) {
            l.c("Custom tag key and value cannot be blank.");
            return false;
        } else if (str.length() < 255 && str2.length() < 255) {
            return g.a((a) new com.microsoft.clarity.a.u(str, str2), (V7.l) v.f14681a, (p) null, 26);
        } else {
            l.c("Custom tag key and value length should be less than 255 characters.");
            return false;
        }
    }

    public static Boolean setCustomUserId(String str) {
        if (str != null) {
            return Boolean.valueOf(G.a(str));
        }
        l.c("Custom user id cannot be null.");
        return Boolean.FALSE;
    }

    public static Boolean setOnSessionStartedCallback(SessionStartedCallback sessionStartedCallback) {
        if (sessionStartedCallback == null) {
            l.c("Callback function cannot be null.");
            return Boolean.FALSE;
        }
        t tVar = G.f14627a;
        return Boolean.valueOf(g.a((a) new y(sessionStartedCallback), (V7.l) z.f14685a, (p) null, 26));
    }

    public static Boolean startNewSession(SessionStartedCallback sessionStartedCallback) {
        t tVar = G.f14627a;
        return Boolean.valueOf(g.a((a) new C(sessionStartedCallback), (V7.l) D.f14624a, (p) null, 26));
    }

    public static Boolean unmaskView(View view) {
        if (view == null) {
            l.c("View cannot be null.");
            return Boolean.FALSE;
        }
        t tVar = G.f14627a;
        LogLevel logLevel = l.f15423a;
        l.d("Unmask view " + view + '.');
        return Boolean.valueOf(g.a((a) new E(view), (V7.l) F.f14626a, (p) null, 26));
    }

    public static Boolean initialize(Activity activity, ClarityConfig clarityConfig) {
        if (activity == null || clarityConfig == null) {
            l.c("activity and config parameters cannot be null.");
            return Boolean.FALSE;
        }
        t tVar = G.f14627a;
        Context applicationContext = activity.getApplicationContext();
        kotlin.jvm.internal.k.f(applicationContext, "context");
        return Boolean.valueOf(g.a((a) new C0719f(activity, applicationContext, clarityConfig), (V7.l) C0720g.f14662a, (p) null, 26));
    }
}
