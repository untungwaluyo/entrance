package z4;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.text.SimpleDateFormat;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final SharedPreferences f24697a;

    public h(Context context, String str) {
        this.f24697a = context.getSharedPreferences("FirebaseHeartBeat" + str, 0);
    }

    public final synchronized void a() {
        try {
            long j = this.f24697a.getLong("fire-count", 0);
            String str = "";
            String str2 = null;
            for (Map.Entry next : this.f24697a.getAll().entrySet()) {
                if (next.getValue() instanceof Set) {
                    for (String str3 : (Set) next.getValue()) {
                        if (str2 != null) {
                            if (str2.compareTo(str3) > 0) {
                            }
                        }
                        str = (String) next.getKey();
                        str2 = str3;
                    }
                }
            }
            HashSet hashSet = new HashSet(this.f24697a.getStringSet(str, new HashSet()));
            hashSet.remove(str2);
            this.f24697a.edit().putStringSet(str, hashSet).putLong("fire-count", j - 1).commit();
        } finally {
            while (true) {
            }
        }
    }

    public final synchronized void b() {
        try {
            SharedPreferences.Editor edit = this.f24697a.edit();
            int i6 = 0;
            for (Map.Entry next : this.f24697a.getAll().entrySet()) {
                if (next.getValue() instanceof Set) {
                    String d9 = d(System.currentTimeMillis());
                    String str = (String) next.getKey();
                    if (((Set) next.getValue()).contains(d9)) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(d9);
                        i6++;
                        edit.putStringSet(str, hashSet);
                    } else {
                        edit.remove(str);
                    }
                }
            }
            if (i6 == 0) {
                edit.remove("fire-count");
            } else {
                edit.putLong("fire-count", (long) i6);
            }
            edit.commit();
        } finally {
            while (true) {
            }
        }
    }

    public final synchronized ArrayList c() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (Map.Entry next : this.f24697a.getAll().entrySet()) {
                if (next.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) next.getValue());
                    hashSet.remove(d(System.currentTimeMillis()));
                    if (!hashSet.isEmpty()) {
                        arrayList.add(new C1909a((String) next.getKey(), new ArrayList(hashSet)));
                    }
                }
            }
            l(System.currentTimeMillis());
        } finally {
            while (true) {
            }
        }
        return arrayList;
    }

    public final synchronized String d(long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            return new Date(j).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
    }

    public final synchronized String e(String str) {
        for (Map.Entry next : this.f24697a.getAll().entrySet()) {
            if (next.getValue() instanceof Set) {
                for (String equals : (Set) next.getValue()) {
                    if (str.equals(equals)) {
                        return (String) next.getKey();
                    }
                }
                continue;
            }
        }
        return null;
    }

    public final synchronized boolean f(long j, long j5) {
        return d(j).equals(d(j5));
    }

    public final synchronized void g() {
        String d9 = d(System.currentTimeMillis());
        this.f24697a.edit().putString("last-used-date", d9).commit();
        h(d9);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0040, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void h(java.lang.String r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            java.lang.String r0 = r4.e(r5)     // Catch:{ all -> 0x0030 }
            if (r0 != 0) goto L_0x0009
            monitor-exit(r4)
            return
        L_0x0009:
            java.util.HashSet r1 = new java.util.HashSet     // Catch:{ all -> 0x0030 }
            android.content.SharedPreferences r2 = r4.f24697a     // Catch:{ all -> 0x0030 }
            java.util.HashSet r3 = new java.util.HashSet     // Catch:{ all -> 0x0030 }
            r3.<init>()     // Catch:{ all -> 0x0030 }
            java.util.Set r2 = r2.getStringSet(r0, r3)     // Catch:{ all -> 0x0030 }
            r1.<init>(r2)     // Catch:{ all -> 0x0030 }
            r1.remove(r5)     // Catch:{ all -> 0x0030 }
            boolean r5 = r1.isEmpty()     // Catch:{ all -> 0x0030 }
            if (r5 == 0) goto L_0x0032
            android.content.SharedPreferences r5 = r4.f24697a     // Catch:{ all -> 0x0030 }
            android.content.SharedPreferences$Editor r5 = r5.edit()     // Catch:{ all -> 0x0030 }
            android.content.SharedPreferences$Editor r5 = r5.remove(r0)     // Catch:{ all -> 0x0030 }
            r5.commit()     // Catch:{ all -> 0x0030 }
            goto L_0x003f
        L_0x0030:
            r5 = move-exception
            goto L_0x0041
        L_0x0032:
            android.content.SharedPreferences r5 = r4.f24697a     // Catch:{ all -> 0x0030 }
            android.content.SharedPreferences$Editor r5 = r5.edit()     // Catch:{ all -> 0x0030 }
            android.content.SharedPreferences$Editor r5 = r5.putStringSet(r0, r1)     // Catch:{ all -> 0x0030 }
            r5.commit()     // Catch:{ all -> 0x0030 }
        L_0x003f:
            monitor-exit(r4)
            return
        L_0x0041:
            monitor-exit(r4)     // Catch:{ all -> 0x0030 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.h.h(java.lang.String):void");
    }

    public final synchronized boolean i(long j) {
        return j(j);
    }

    public final synchronized boolean j(long j) {
        if (!this.f24697a.contains("fire-global")) {
            this.f24697a.edit().putLong("fire-global", j).commit();
            return true;
        } else if (f(this.f24697a.getLong("fire-global", -1), j)) {
            return false;
        } else {
            this.f24697a.edit().putLong("fire-global", j).commit();
            return true;
        }
    }

    public final synchronized void k(long j, String str) {
        String d9 = d(j);
        if (this.f24697a.getString("last-used-date", "").equals(d9)) {
            String e9 = e(d9);
            if (e9 != null) {
                if (!e9.equals(str)) {
                    m(str, d9);
                    return;
                }
                return;
            }
            return;
        }
        long j5 = this.f24697a.getLong("fire-count", 0);
        if (j5 + 1 == 30) {
            a();
            j5 = this.f24697a.getLong("fire-count", 0);
        }
        HashSet hashSet = new HashSet(this.f24697a.getStringSet(str, new HashSet()));
        hashSet.add(d9);
        this.f24697a.edit().putStringSet(str, hashSet).putLong("fire-count", j5 + 1).putString("last-used-date", d9).commit();
    }

    public final synchronized void l(long j) {
        this.f24697a.edit().putLong("fire-global", j).commit();
    }

    public final synchronized void m(String str, String str2) {
        h(str2);
        HashSet hashSet = new HashSet(this.f24697a.getStringSet(str, new HashSet()));
        hashSet.add(str2);
        this.f24697a.edit().putStringSet(str, hashSet).commit();
    }
}
