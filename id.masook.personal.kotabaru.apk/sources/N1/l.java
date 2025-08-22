package N1;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class l implements i {

    /* renamed from: b  reason: collision with root package name */
    public final Map f4226b;

    /* renamed from: c  reason: collision with root package name */
    public volatile Map f4227c;

    public l(Map map) {
        this.f4226b = Collections.unmodifiableMap(map);
    }

    public final HashMap a() {
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.f4226b.entrySet()) {
            List list = (List) entry.getValue();
            StringBuilder sb = new StringBuilder();
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                String str = ((k) list.get(i6)).f4225a;
                if (!TextUtils.isEmpty(str)) {
                    sb.append(str);
                    if (i6 != list.size() - 1) {
                        sb.append(',');
                    }
                }
            }
            String sb2 = sb.toString();
            if (!TextUtils.isEmpty(sb2)) {
                hashMap.put(entry.getKey(), sb2);
            }
        }
        return hashMap;
    }

    public final Map b() {
        if (this.f4227c == null) {
            synchronized (this) {
                try {
                    if (this.f4227c == null) {
                        this.f4227c = Collections.unmodifiableMap(a());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f4227c;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return this.f4226b.equals(((l) obj).f4226b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4226b.hashCode();
    }

    public final String toString() {
        return "LazyHeaders{headers=" + this.f4226b + '}';
    }
}
