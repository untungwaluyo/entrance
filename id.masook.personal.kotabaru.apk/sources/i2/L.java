package I2;

import android.net.Uri;
import java.util.Arrays;

public final class L {

    /* renamed from: d  reason: collision with root package name */
    public static final Uri f2452d = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* renamed from: a  reason: collision with root package name */
    public final String f2453a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2454b = "com.google.android.gms";

    /* renamed from: c  reason: collision with root package name */
    public final boolean f2455c;

    public L(String str, boolean z9) {
        D.d(str);
        this.f2453a = str;
        D.d("com.google.android.gms");
        this.f2455c = z9;
    }

    /* JADX WARNING: type inference failed for: r5v6, types: [android.os.Parcelable] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x006d A[PHI: r0 
      PHI: (r0v4 android.content.Intent) = (r0v0 android.content.Intent), (r0v6 android.content.Intent), (r0v6 android.content.Intent) binds: [B:26:0x0048, B:28:0x0053, B:30:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.content.Intent a(android.content.Context r5) {
        /*
            r4 = this;
            r0 = 0
            java.lang.String r1 = r4.f2453a
            if (r1 == 0) goto L_0x0082
            boolean r2 = r4.f2455c
            if (r2 == 0) goto L_0x0074
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r3 = "serviceActionBundleKey"
            r2.putString(r3, r1)
            android.content.ContentResolver r5 = r5.getContentResolver()     // Catch:{ RemoteException -> 0x0034, IllegalArgumentException -> 0x0032 }
            android.net.Uri r3 = f2452d     // Catch:{ RemoteException -> 0x0034, IllegalArgumentException -> 0x0032 }
            android.content.ContentProviderClient r5 = r5.acquireUnstableContentProviderClient(r3)     // Catch:{ RemoteException -> 0x0034, IllegalArgumentException -> 0x0032 }
            if (r5 == 0) goto L_0x0036
            java.lang.String r3 = "serviceIntentCall"
            android.os.Bundle r2 = r5.call(r3, r0, r2)     // Catch:{ all -> 0x002d }
            r5.release()     // Catch:{ RemoteException -> 0x002b, IllegalArgumentException -> 0x0029 }
            goto L_0x0048
        L_0x0029:
            r5 = move-exception
            goto L_0x003f
        L_0x002b:
            r5 = move-exception
            goto L_0x003f
        L_0x002d:
            r2 = move-exception
            r5.release()     // Catch:{ RemoteException -> 0x0034, IllegalArgumentException -> 0x0032 }
            throw r2     // Catch:{ RemoteException -> 0x0034, IllegalArgumentException -> 0x0032 }
        L_0x0032:
            r5 = move-exception
            goto L_0x003e
        L_0x0034:
            r5 = move-exception
            goto L_0x003e
        L_0x0036:
            android.os.RemoteException r5 = new android.os.RemoteException     // Catch:{ RemoteException -> 0x0034, IllegalArgumentException -> 0x0032 }
            java.lang.String r2 = "Failed to acquire ContentProviderClient"
            r5.<init>(r2)     // Catch:{ RemoteException -> 0x0034, IllegalArgumentException -> 0x0032 }
            throw r5     // Catch:{ RemoteException -> 0x0034, IllegalArgumentException -> 0x0032 }
        L_0x003e:
            r2 = r0
        L_0x003f:
            java.lang.String r3 = "Dynamic intent resolution failed: "
            java.lang.String r5 = r5.toString()
            r3.concat(r5)
        L_0x0048:
            if (r2 == 0) goto L_0x006d
            java.lang.String r5 = "serviceResponseIntentKey"
            android.os.Parcelable r5 = r2.getParcelable(r5)
            r0 = r5
            android.content.Intent r0 = (android.content.Intent) r0
            if (r0 != 0) goto L_0x006d
            java.lang.String r5 = "serviceMissingResolutionIntentKey"
            android.os.Parcelable r5 = r2.getParcelable(r5)
            android.app.PendingIntent r5 = (android.app.PendingIntent) r5
            if (r5 != 0) goto L_0x0060
            goto L_0x006d
        L_0x0060:
            I2.E r0 = new I2.E
            F2.b r1 = new F2.b
            r2 = 25
            r1.<init>(r2, r5)
            r0.<init>(r1)
            throw r0
        L_0x006d:
            if (r0 != 0) goto L_0x0074
            java.lang.String r5 = "Dynamic lookup for intent failed for action: "
            r5.concat(r1)
        L_0x0074:
            if (r0 != 0) goto L_0x008b
            android.content.Intent r5 = new android.content.Intent
            r5.<init>(r1)
            java.lang.String r0 = r4.f2454b
            android.content.Intent r5 = r5.setPackage(r0)
            return r5
        L_0x0082:
            android.content.Intent r5 = new android.content.Intent
            r5.<init>()
            android.content.Intent r0 = r5.setComponent(r0)
        L_0x008b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.L.a(android.content.Context):android.content.Intent");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l5 = (L) obj;
        if (!D.j(this.f2453a, l5.f2453a) || !D.j(this.f2454b, l5.f2454b) || !D.j((Object) null, (Object) null) || this.f2455c != l5.f2455c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Boolean valueOf = Boolean.valueOf(this.f2455c);
        return Arrays.hashCode(new Object[]{this.f2453a, this.f2454b, null, 4225, valueOf});
    }

    public final String toString() {
        String str = this.f2453a;
        if (str != null) {
            return str;
        }
        D.g((Object) null);
        throw null;
    }
}
