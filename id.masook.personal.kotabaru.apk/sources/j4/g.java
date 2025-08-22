package j4;

import com.facebook.stetho.common.Utf8Charset;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import n4.C1444b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class g {

    /* renamed from: b  reason: collision with root package name */
    public static final Charset f19683b = Charset.forName(Utf8Charset.NAME);

    /* renamed from: a  reason: collision with root package name */
    public final C1444b f19684a;

    public g(C1444b bVar) {
        this.f19684a = bVar;
    }

    public static HashMap a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            String str2 = null;
            if (!jSONObject.isNull(next)) {
                str2 = jSONObject.optString(next, (String) null);
            }
            hashMap.put(next, str2);
        }
        return hashMap;
    }

    public static ArrayList b(String str) {
        JSONArray jSONArray = new JSONObject(str).getJSONArray("rolloutsState");
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < jSONArray.length(); i6++) {
            try {
                arrayList.add(m.a(jSONArray.getString(i6)));
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }

    public static String e(List list) {
        HashMap hashMap = new HashMap();
        JSONArray jSONArray = new JSONArray();
        for (int i6 = 0; i6 < list.size(); i6++) {
            try {
                jSONArray.put(new JSONObject(m.f19701a.g(list.get(i6))));
            } catch (JSONException unused) {
            }
        }
        hashMap.put("rolloutsState", jSONArray);
        return new JSONObject(hashMap).toString();
    }

    public static void f(File file) {
        if (file.exists() && file.delete()) {
            file.getAbsolutePath();
        }
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:20:0x003b */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.Map c(java.lang.String r5, boolean r6) {
        /*
            r4 = this;
            n4.b r0 = r4.f19684a
            if (r6 == 0) goto L_0x000b
            java.lang.String r6 = "internal-keys"
            java.io.File r5 = r0.b(r5, r6)
            goto L_0x0011
        L_0x000b:
            java.lang.String r6 = "keys"
            java.io.File r5 = r0.b(r5, r6)
        L_0x0011:
            boolean r6 = r5.exists()
            if (r6 == 0) goto L_0x004a
            long r0 = r5.length()
            r2 = 0
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 != 0) goto L_0x0022
            goto L_0x004a
        L_0x0022:
            r6 = 0
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch:{ Exception -> 0x003b }
            r0.<init>(r5)     // Catch:{ Exception -> 0x003b }
            java.lang.String r6 = h4.g.i(r0)     // Catch:{ Exception -> 0x0037, all -> 0x0034 }
            java.util.HashMap r5 = a(r6)     // Catch:{ Exception -> 0x0037, all -> 0x0034 }
            h4.g.b(r0)
            return r5
        L_0x0034:
            r5 = move-exception
            r6 = r0
            goto L_0x0046
        L_0x0037:
            r6 = r0
            goto L_0x003b
        L_0x0039:
            r5 = move-exception
            goto L_0x0046
        L_0x003b:
            f(r5)     // Catch:{ all -> 0x0039 }
            h4.g.b(r6)
            java.util.Map r5 = java.util.Collections.emptyMap()
            return r5
        L_0x0046:
            h4.g.b(r6)
            throw r5
        L_0x004a:
            boolean r6 = r5.exists()
            if (r6 == 0) goto L_0x0059
            boolean r6 = r5.delete()
            if (r6 == 0) goto L_0x0059
            r5.getAbsolutePath()
        L_0x0059:
            java.util.Map r5 = java.util.Collections.emptyMap()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: j4.g.c(java.lang.String, boolean):java.util.Map");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:18|19|20|21) */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0040, code lost:
        r1 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
        f(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0048, code lost:
        h4.g.b(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004b, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x004c, code lost:
        r9 = th;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:18:0x0045 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String d(java.lang.String r9) {
        /*
            r8 = this;
            n4.b r0 = r8.f19684a
            java.lang.String r1 = "user-data"
            java.io.File r9 = r0.b(r9, r1)
            boolean r0 = r9.exists()
            r1 = 0
            java.lang.String r2 = "FirebaseCrashlytics"
            r3 = 3
            if (r0 == 0) goto L_0x0052
            long r4 = r9.length()
            r6 = 0
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L_0x001d
            goto L_0x0052
        L_0x001d:
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch:{ Exception -> 0x0044, all -> 0x0042 }
            r0.<init>(r9)     // Catch:{ Exception -> 0x0044, all -> 0x0042 }
            java.lang.String r4 = h4.g.i(r0)     // Catch:{ Exception -> 0x0045 }
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ Exception -> 0x0045 }
            r5.<init>(r4)     // Catch:{ Exception -> 0x0045 }
            java.lang.String r4 = "userId"
            boolean r6 = r5.isNull(r4)     // Catch:{ Exception -> 0x0045 }
            if (r6 != 0) goto L_0x0038
            java.lang.String r4 = r5.optString(r4, r1)     // Catch:{ Exception -> 0x0045 }
            goto L_0x0039
        L_0x0038:
            r4 = r1
        L_0x0039:
            android.util.Log.isLoggable(r2, r3)     // Catch:{ Exception -> 0x0045 }
            h4.g.b(r0)
            return r4
        L_0x0040:
            r1 = r0
            goto L_0x004e
        L_0x0042:
            r9 = move-exception
            goto L_0x004e
        L_0x0044:
            r0 = r1
        L_0x0045:
            f(r9)     // Catch:{ all -> 0x004c }
            h4.g.b(r0)
            return r1
        L_0x004c:
            r9 = move-exception
            goto L_0x0040
        L_0x004e:
            h4.g.b(r1)
            throw r9
        L_0x0052:
            android.util.Log.isLoggable(r2, r3)
            f(r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j4.g.d(java.lang.String):java.lang.String");
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x003d */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(java.lang.String r5, java.util.Map r6, boolean r7) {
        /*
            r4 = this;
            n4.b r0 = r4.f19684a
            if (r7 == 0) goto L_0x000b
            java.lang.String r7 = "internal-keys"
            java.io.File r5 = r0.b(r5, r7)
            goto L_0x0011
        L_0x000b:
            java.lang.String r7 = "keys"
            java.io.File r5 = r0.b(r5, r7)
        L_0x0011:
            r7 = 0
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ Exception -> 0x003d }
            r0.<init>(r6)     // Catch:{ Exception -> 0x003d }
            java.lang.String r6 = r0.toString()     // Catch:{ Exception -> 0x003d }
            java.io.BufferedWriter r0 = new java.io.BufferedWriter     // Catch:{ Exception -> 0x003d }
            java.io.OutputStreamWriter r1 = new java.io.OutputStreamWriter     // Catch:{ Exception -> 0x003d }
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x003d }
            r2.<init>(r5)     // Catch:{ Exception -> 0x003d }
            java.nio.charset.Charset r3 = f19683b     // Catch:{ Exception -> 0x003d }
            r1.<init>(r2, r3)     // Catch:{ Exception -> 0x003d }
            r0.<init>(r1)     // Catch:{ Exception -> 0x003d }
            r0.write(r6)     // Catch:{ Exception -> 0x0039, all -> 0x0036 }
            r0.flush()     // Catch:{ Exception -> 0x0039, all -> 0x0036 }
            h4.g.b(r0)
            goto L_0x0043
        L_0x0036:
            r5 = move-exception
            r7 = r0
            goto L_0x0044
        L_0x0039:
            r7 = r0
            goto L_0x003d
        L_0x003b:
            r5 = move-exception
            goto L_0x0044
        L_0x003d:
            f(r5)     // Catch:{ all -> 0x003b }
            h4.g.b(r7)
        L_0x0043:
            return
        L_0x0044:
            h4.g.b(r7)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: j4.g.g(java.lang.String, java.util.Map, boolean):void");
    }
}
