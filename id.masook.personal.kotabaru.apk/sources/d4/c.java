package D4;

import android.content.SharedPreferences;

public final class c {

    /* renamed from: c  reason: collision with root package name */
    public static final String[] f638c = {"*", "FCM", "GCM", ""};

    /* renamed from: a  reason: collision with root package name */
    public final SharedPreferences f639a;

    /* renamed from: b  reason: collision with root package name */
    public final String f640b;

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0045, code lost:
        if (r1.isEmpty() != false) goto L_0x003c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public c(V3.g r4) {
        /*
            r3 = this;
            r3.<init>()
            r4.a()
            java.lang.String r0 = "com.google.android.gms.appid"
            r1 = 0
            android.content.Context r2 = r4.f5977a
            android.content.SharedPreferences r0 = r2.getSharedPreferences(r0, r1)
            r3.f639a = r0
            r4.a()
            V3.i r0 = r4.f5979c
            java.lang.String r1 = r0.f5995e
            if (r1 == 0) goto L_0x001b
            goto L_0x0048
        L_0x001b:
            r4.a()
            java.lang.String r4 = "1:"
            java.lang.String r1 = r0.f5992b
            boolean r4 = r1.startsWith(r4)
            if (r4 != 0) goto L_0x0031
            java.lang.String r4 = "2:"
            boolean r4 = r1.startsWith(r4)
            if (r4 != 0) goto L_0x0031
            goto L_0x0048
        L_0x0031:
            java.lang.String r4 = ":"
            java.lang.String[] r4 = r1.split(r4)
            int r0 = r4.length
            r1 = 4
            r2 = 0
            if (r0 == r1) goto L_0x003e
        L_0x003c:
            r1 = r2
            goto L_0x0048
        L_0x003e:
            r0 = 1
            r1 = r4[r0]
            boolean r4 = r1.isEmpty()
            if (r4 == 0) goto L_0x0048
            goto L_0x003c
        L_0x0048:
            r3.f640b = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: D4.c.<init>(V3.g):void");
    }

    public final String a() {
        String string;
        synchronized (this.f639a) {
            string = this.f639a.getString("|S|id", (String) null);
        }
        return string;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:17|18|19|20|21|22|23) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0055 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String b() {
        /*
            r6 = this;
            android.content.SharedPreferences r0 = r6.f639a
            monitor-enter(r0)
            android.content.SharedPreferences r1 = r6.f639a     // Catch:{ all -> 0x0010 }
            java.lang.String r2 = "|S||P|"
            r3 = 0
            java.lang.String r1 = r1.getString(r2, r3)     // Catch:{ all -> 0x0010 }
            if (r1 != 0) goto L_0x0012
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
            return r3
        L_0x0010:
            r1 = move-exception
            goto L_0x0057
        L_0x0012:
            r2 = 8
            byte[] r1 = android.util.Base64.decode(r1, r2)     // Catch:{ IllegalArgumentException -> 0x002c, InvalidKeySpecException -> 0x002a, NoSuchAlgorithmException -> 0x0028 }
            java.lang.String r4 = "RSA"
            java.security.KeyFactory r4 = java.security.KeyFactory.getInstance(r4)     // Catch:{ IllegalArgumentException -> 0x002c, InvalidKeySpecException -> 0x002a, NoSuchAlgorithmException -> 0x0028 }
            java.security.spec.X509EncodedKeySpec r5 = new java.security.spec.X509EncodedKeySpec     // Catch:{ IllegalArgumentException -> 0x002c, InvalidKeySpecException -> 0x002a, NoSuchAlgorithmException -> 0x0028 }
            r5.<init>(r1)     // Catch:{ IllegalArgumentException -> 0x002c, InvalidKeySpecException -> 0x002a, NoSuchAlgorithmException -> 0x0028 }
            java.security.PublicKey r1 = r4.generatePublic(r5)     // Catch:{ IllegalArgumentException -> 0x002c, InvalidKeySpecException -> 0x002a, NoSuchAlgorithmException -> 0x0028 }
            goto L_0x0031
        L_0x0028:
            r1 = move-exception
            goto L_0x002d
        L_0x002a:
            r1 = move-exception
            goto L_0x002d
        L_0x002c:
            r1 = move-exception
        L_0x002d:
            r1.toString()     // Catch:{ all -> 0x0010 }
            r1 = r3
        L_0x0031:
            if (r1 != 0) goto L_0x0035
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
            return r3
        L_0x0035:
            byte[] r1 = r1.getEncoded()     // Catch:{ all -> 0x0010 }
            java.lang.String r4 = "SHA1"
            java.security.MessageDigest r4 = java.security.MessageDigest.getInstance(r4)     // Catch:{ NoSuchAlgorithmException -> 0x0055 }
            byte[] r1 = r4.digest(r1)     // Catch:{ NoSuchAlgorithmException -> 0x0055 }
            r4 = 0
            byte r5 = r1[r4]     // Catch:{ NoSuchAlgorithmException -> 0x0055 }
            r5 = r5 & 15
            int r5 = r5 + 112
            r5 = r5 & 255(0xff, float:3.57E-43)
            byte r5 = (byte) r5     // Catch:{ NoSuchAlgorithmException -> 0x0055 }
            r1[r4] = r5     // Catch:{ NoSuchAlgorithmException -> 0x0055 }
            r5 = 11
            java.lang.String r3 = android.util.Base64.encodeToString(r1, r4, r2, r5)     // Catch:{ NoSuchAlgorithmException -> 0x0055 }
        L_0x0055:
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
            return r3
        L_0x0057:
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: D4.c.b():java.lang.String");
    }
}
