package B8;

import I7.w;
import android.util.Log;
import d8.l;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.k;
import q8.C1619C;
import t8.C1745c;
import x8.h;

public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    public static final CopyOnWriteArraySet f433a = new CopyOnWriteArraySet();

    /* renamed from: b  reason: collision with root package name */
    public static final Map f434b;

    static {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Class<C1619C> cls = C1619C.class;
        Package packageR = cls.getPackage();
        if (packageR != null) {
            str = packageR.getName();
        } else {
            str = null;
        }
        if (str != null) {
            linkedHashMap.put(str, "OkHttp");
        }
        linkedHashMap.put(cls.getName(), "okhttp.OkHttpClient");
        linkedHashMap.put(h.class.getName(), "okhttp.Http2");
        linkedHashMap.put(C1745c.class.getName(), "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        f434b = w.M(linkedHashMap);
    }

    public static void a(String str, int i6, String str2, Throwable th) {
        int min;
        String str3 = (String) f434b.get(str);
        if (str3 == null) {
            str3 = l.d0(23, str);
        }
        if (Log.isLoggable(str3, i6)) {
            if (th != null) {
                str2 = str2 + 10 + Log.getStackTraceString(th);
            }
            int length = str2.length();
            int i9 = 0;
            while (i9 < length) {
                int K9 = l.K(str2, 10, i9, 4);
                if (K9 == -1) {
                    K9 = length;
                }
                while (true) {
                    min = Math.min(K9, i9 + 4000);
                    String substring = str2.substring(i9, min);
                    k.e(substring, "substring(...)");
                    Log.println(i6, str3, substring);
                    if (min >= K9) {
                        break;
                    }
                    i9 = min;
                }
                i9 = min + 1;
            }
        }
    }
}
