package O1;

import H1.h;
import N1.r;
import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.g;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.e;
import java.io.FileNotFoundException;

public final class c implements e {

    /* renamed from: k  reason: collision with root package name */
    public static final String[] f4463k = {"_data"};

    /* renamed from: a  reason: collision with root package name */
    public final Context f4464a;

    /* renamed from: b  reason: collision with root package name */
    public final r f4465b;

    /* renamed from: c  reason: collision with root package name */
    public final r f4466c;

    /* renamed from: d  reason: collision with root package name */
    public final Uri f4467d;

    /* renamed from: e  reason: collision with root package name */
    public final int f4468e;

    /* renamed from: f  reason: collision with root package name */
    public final int f4469f;

    /* renamed from: g  reason: collision with root package name */
    public final h f4470g;

    /* renamed from: h  reason: collision with root package name */
    public final Class f4471h;

    /* renamed from: i  reason: collision with root package name */
    public volatile boolean f4472i;
    public volatile e j;

    public c(Context context, r rVar, r rVar2, Uri uri, int i6, int i9, h hVar, Class cls) {
        this.f4464a = context.getApplicationContext();
        this.f4465b = rVar;
        this.f4466c = rVar2;
        this.f4467d = uri;
        this.f4468e = i6;
        this.f4469f = i9;
        this.f4470g = hVar;
        this.f4471h = cls;
    }

    public final Class a() {
        return this.f4471h;
    }

    public final void b() {
        e eVar = this.j;
        if (eVar != null) {
            eVar.b();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0074  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.bumptech.glide.load.data.e c() {
        /*
            r14 = this;
            boolean r0 = android.os.Environment.isExternalStorageLegacy()
            r1 = 0
            android.content.Context r2 = r14.f4464a
            H1.h r3 = r14.f4470g
            int r4 = r14.f4469f
            int r5 = r14.f4468e
            if (r0 == 0) goto L_0x0078
            android.net.Uri r0 = r14.f4467d
            java.lang.String r12 = "Failed to media store entry for: "
            java.lang.String r13 = "File path was empty in media store for: "
            android.content.ContentResolver r6 = r2.getContentResolver()     // Catch:{ all -> 0x0071 }
            java.lang.String[] r8 = f4463k     // Catch:{ all -> 0x0071 }
            r10 = 0
            r11 = 0
            r9 = 0
            r7 = r0
            android.database.Cursor r2 = r6.query(r7, r8, r9, r10, r11)     // Catch:{ all -> 0x0071 }
            if (r2 == 0) goto L_0x005f
            boolean r6 = r2.moveToFirst()     // Catch:{ all -> 0x004a }
            if (r6 == 0) goto L_0x005f
            java.lang.String r6 = "_data"
            int r6 = r2.getColumnIndexOrThrow(r6)     // Catch:{ all -> 0x004a }
            java.lang.String r6 = r2.getString(r6)     // Catch:{ all -> 0x004a }
            boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch:{ all -> 0x004a }
            if (r7 != 0) goto L_0x004d
            java.io.File r0 = new java.io.File     // Catch:{ all -> 0x004a }
            r0.<init>(r6)     // Catch:{ all -> 0x004a }
            r2.close()
            N1.r r2 = r14.f4465b
            N1.q r0 = r2.b(r0, r5, r4, r3)
            goto L_0x00a1
        L_0x004a:
            r0 = move-exception
            r1 = r2
            goto L_0x0072
        L_0x004d:
            java.io.FileNotFoundException r1 = new java.io.FileNotFoundException     // Catch:{ all -> 0x004a }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x004a }
            r3.<init>(r13)     // Catch:{ all -> 0x004a }
            r3.append(r0)     // Catch:{ all -> 0x004a }
            java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x004a }
            r1.<init>(r0)     // Catch:{ all -> 0x004a }
            throw r1     // Catch:{ all -> 0x004a }
        L_0x005f:
            java.io.FileNotFoundException r1 = new java.io.FileNotFoundException     // Catch:{ all -> 0x004a }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x004a }
            r3.<init>(r12)     // Catch:{ all -> 0x004a }
            r3.append(r0)     // Catch:{ all -> 0x004a }
            java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x004a }
            r1.<init>(r0)     // Catch:{ all -> 0x004a }
            throw r1     // Catch:{ all -> 0x004a }
        L_0x0071:
            r0 = move-exception
        L_0x0072:
            if (r1 == 0) goto L_0x0077
            r1.close()
        L_0x0077:
            throw r0
        L_0x0078:
            android.net.Uri r0 = r14.f4467d
            boolean r6 = v7.C1806a.i(r0)
            N1.r r7 = r14.f4466c
            if (r6 == 0) goto L_0x0093
            java.util.List r6 = r0.getPathSegments()
            java.lang.String r8 = "picker"
            boolean r6 = r6.contains(r8)
            if (r6 == 0) goto L_0x0093
            N1.q r0 = r7.b(r0, r5, r4, r3)
            goto L_0x00a1
        L_0x0093:
            int r2 = r2.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION")
            if (r2 != 0) goto L_0x009d
            android.net.Uri r0 = android.provider.MediaStore.setRequireOriginal(r0)
        L_0x009d:
            N1.q r0 = r7.b(r0, r5, r4, r3)
        L_0x00a1:
            if (r0 == 0) goto L_0x00a5
            com.bumptech.glide.load.data.e r1 = r0.f4238c
        L_0x00a5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: O1.c.c():com.bumptech.glide.load.data.e");
    }

    public final void cancel() {
        this.f4472i = true;
        e eVar = this.j;
        if (eVar != null) {
            eVar.cancel();
        }
    }

    public final int f() {
        return 1;
    }

    public final void g(g gVar, d dVar) {
        try {
            e c9 = c();
            if (c9 == null) {
                dVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.f4467d));
                return;
            }
            this.j = c9;
            if (this.f4472i) {
                cancel();
            } else {
                c9.g(gVar, dVar);
            }
        } catch (FileNotFoundException e9) {
            dVar.c(e9);
        }
    }
}
