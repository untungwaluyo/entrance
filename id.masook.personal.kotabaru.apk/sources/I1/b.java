package I1;

import N1.C0146c;
import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.g;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.e;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public final class b implements e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2427a;

    /* renamed from: b  reason: collision with root package name */
    public final Comparable f2428b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f2429c;

    /* renamed from: d  reason: collision with root package name */
    public Object f2430d;

    public /* synthetic */ b(int i6, Comparable comparable, Object obj) {
        this.f2427a = i6;
        this.f2428b = comparable;
        this.f2429c = obj;
    }

    public static b c(Context context, Uri uri, c cVar) {
        return new b(0, uri, new d(com.bumptech.glide.b.a(context).f9219c.b().f(), cVar, com.bumptech.glide.b.a(context).f9220d, context.getContentResolver()));
    }

    public final Class a() {
        switch (this.f2427a) {
            case 0:
                return InputStream.class;
            case 1:
                ((C0146c) this.f2429c).getClass();
                return InputStream.class;
            default:
                return ((C0146c) this.f2429c).b();
        }
    }

    public final void b() {
        switch (this.f2427a) {
            case 0:
                InputStream inputStream = (InputStream) this.f2430d;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                        return;
                    } catch (IOException unused) {
                        return;
                    }
                } else {
                    return;
                }
            case 1:
                try {
                    ((ByteArrayInputStream) this.f2430d).close();
                    return;
                } catch (IOException unused2) {
                    return;
                }
            default:
                Object obj = this.f2430d;
                if (obj != null) {
                    try {
                        switch (((C0146c) this.f2429c).f4204a) {
                            case 4:
                                ((ParcelFileDescriptor) obj).close();
                                return;
                            default:
                                ((InputStream) obj).close();
                                return;
                        }
                    } catch (IOException unused3) {
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    public final void cancel() {
        int i6 = this.f2427a;
    }

    public final int f() {
        switch (this.f2427a) {
            case 0:
                return 1;
            case 1:
                return 1;
            default:
                return 1;
        }
    }

    public final void g(g gVar, d dVar) {
        Object obj;
        switch (this.f2427a) {
            case 0:
                try {
                    InputStream i6 = i();
                    this.f2430d = i6;
                    dVar.d(i6);
                    return;
                } catch (FileNotFoundException e9) {
                    Log.isLoggable("MediaStoreThumbFetcher", 3);
                    dVar.c(e9);
                    return;
                }
            case 1:
                try {
                    ByteArrayInputStream a3 = C0146c.a((String) this.f2428b);
                    this.f2430d = a3;
                    dVar.d(a3);
                    return;
                } catch (IllegalArgumentException e10) {
                    dVar.c(e10);
                    return;
                }
            default:
                try {
                    File file = (File) this.f2428b;
                    switch (((C0146c) this.f2429c).f4204a) {
                        case 4:
                            obj = ParcelFileDescriptor.open(file, 268435456);
                            break;
                        default:
                            obj = new FileInputStream(file);
                            break;
                    }
                    this.f2430d = obj;
                    dVar.d(obj);
                    return;
                } catch (FileNotFoundException e11) {
                    Log.isLoggable("FileLoader", 3);
                    dVar.c(e11);
                    return;
                }
        }
    }

    /* JADX WARNING: type inference failed for: r4v0, types: [java.io.InputStream] */
    /* JADX WARNING: type inference failed for: r4v1, types: [android.database.Cursor] */
    /* JADX WARNING: type inference failed for: r4v4 */
    /* JADX WARNING: Can't wrap try/catch for region: R(3:17|18|(1:20)) */
    /* JADX WARNING: Can't wrap try/catch for region: R(4:44|45|(1:47)|(2:49|50)) */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0024, code lost:
        r4 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0027, code lost:
        if (r5 != null) goto L_0x0029;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0029, code lost:
        r5.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002c, code lost:
        r6 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0036, code lost:
        if (android.util.Log.isLoggable("ThumbStreamOpener", 3) != false) goto L_0x0038;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0038, code lost:
        java.util.Objects.toString(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x003b, code lost:
        if (r5 != null) goto L_0x0029;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00a0, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00a6, code lost:
        if (android.util.Log.isLoggable("ThumbStreamOpener", 3) != false) goto L_0x00a8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00a8, code lost:
        java.util.Objects.toString(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00b3, code lost:
        if (r4 != 0) goto L_0x00b5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:?, code lost:
        r4.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00b8, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00c5, code lost:
        r4.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0023, code lost:
        r0 = th;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0032 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:44:0x00a2 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x008c A[SYNTHETIC, Splitter:B:37:0x008c] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.io.InputStream i() {
        /*
            r12 = this;
            java.lang.String r0 = "ThumbStreamOpener"
            java.lang.Comparable r1 = r12.f2428b
            android.net.Uri r1 = (android.net.Uri) r1
            java.lang.Object r2 = r12.f2429c
            I1.d r2 = (I1.d) r2
            r3 = 3
            r4 = 0
            I1.c r5 = r2.f2431a     // Catch:{ SecurityException -> 0x0031, all -> 0x002e }
            android.database.Cursor r5 = r5.a(r1)     // Catch:{ SecurityException -> 0x0031, all -> 0x002e }
            if (r5 == 0) goto L_0x0027
            boolean r6 = r5.moveToFirst()     // Catch:{ SecurityException -> 0x0032 }
            if (r6 == 0) goto L_0x0027
            r6 = 0
            java.lang.String r6 = r5.getString(r6)     // Catch:{ SecurityException -> 0x0032 }
            r5.close()
            goto L_0x003e
        L_0x0023:
            r0 = move-exception
            r4 = r5
            goto L_0x00c3
        L_0x0027:
            if (r5 == 0) goto L_0x002c
        L_0x0029:
            r5.close()
        L_0x002c:
            r6 = r4
            goto L_0x003e
        L_0x002e:
            r0 = move-exception
            goto L_0x00c3
        L_0x0031:
            r5 = r4
        L_0x0032:
            boolean r6 = android.util.Log.isLoggable(r0, r3)     // Catch:{ all -> 0x0023 }
            if (r6 == 0) goto L_0x003b
            java.util.Objects.toString(r1)     // Catch:{ all -> 0x0023 }
        L_0x003b:
            if (r5 == 0) goto L_0x002c
            goto L_0x0029
        L_0x003e:
            boolean r5 = android.text.TextUtils.isEmpty(r6)
            android.content.ContentResolver r7 = r2.f2433c
            if (r5 == 0) goto L_0x0048
        L_0x0046:
            r5 = r4
            goto L_0x0089
        L_0x0048:
            java.io.File r5 = new java.io.File
            r5.<init>(r6)
            boolean r6 = r5.exists()
            if (r6 == 0) goto L_0x0046
            long r8 = r5.length()
            r10 = 0
            int r6 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r6 >= 0) goto L_0x0046
            android.net.Uri r5 = android.net.Uri.fromFile(r5)
            java.io.InputStream r5 = r7.openInputStream(r5)     // Catch:{ NullPointerException -> 0x0066 }
            goto L_0x0089
        L_0x0066:
            r0 = move-exception
            java.io.FileNotFoundException r2 = new java.io.FileNotFoundException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "NPE opening uri: "
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r1 = " -> "
            r3.append(r1)
            r3.append(r5)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1)
            java.lang.Throwable r0 = r2.initCause(r0)
            java.io.FileNotFoundException r0 = (java.io.FileNotFoundException) r0
            throw r0
        L_0x0089:
            r6 = -1
            if (r5 == 0) goto L_0x00b9
            java.io.InputStream r4 = r7.openInputStream(r1)     // Catch:{ IOException | NullPointerException -> 0x00a2 }
            java.util.ArrayList r7 = r2.f2434d     // Catch:{ IOException | NullPointerException -> 0x00a2 }
            K1.f r2 = r2.f2432b     // Catch:{ IOException | NullPointerException -> 0x00a2 }
            int r0 = V3.b.t(r7, r4, r2)     // Catch:{ IOException | NullPointerException -> 0x00a2 }
            if (r4 == 0) goto L_0x00ba
            r4.close()     // Catch:{ IOException -> 0x009e }
            goto L_0x00ba
        L_0x009e:
            goto L_0x00ba
        L_0x00a0:
            r0 = move-exception
            goto L_0x00b3
        L_0x00a2:
            boolean r0 = android.util.Log.isLoggable(r0, r3)     // Catch:{ all -> 0x00a0 }
            if (r0 == 0) goto L_0x00ab
            java.util.Objects.toString(r1)     // Catch:{ all -> 0x00a0 }
        L_0x00ab:
            if (r4 == 0) goto L_0x00b9
            r4.close()     // Catch:{ IOException -> 0x00b1 }
            goto L_0x00b9
        L_0x00b1:
            goto L_0x00b9
        L_0x00b3:
            if (r4 == 0) goto L_0x00b8
            r4.close()     // Catch:{ IOException -> 0x00b8 }
        L_0x00b8:
            throw r0
        L_0x00b9:
            r0 = -1
        L_0x00ba:
            if (r0 == r6) goto L_0x00c2
            com.bumptech.glide.load.data.i r1 = new com.bumptech.glide.load.data.i
            r1.<init>(r5, r0)
            r5 = r1
        L_0x00c2:
            return r5
        L_0x00c3:
            if (r4 == 0) goto L_0x00c8
            r4.close()
        L_0x00c8:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.b.i():java.io.InputStream");
    }

    private final void d() {
    }

    private final void e() {
    }

    private final void h() {
    }
}
