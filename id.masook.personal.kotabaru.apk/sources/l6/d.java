package l6;

import I4.p;
import U8.a;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import androidx.lifecycle.Q;
import com.facebook.stetho.server.http.HttpHeaders;
import com.facebook.stetho.server.http.HttpStatus;
import f3.C0927d;
import f3.C0939p;
import f8.C0965v;
import f8.C0966w;
import g6.C1006w;
import g6.V;
import id.masook.masookpersonal.ui.auth.LoginActivity;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.jvm.internal.k;
import l4.C1398a;
import o2.m;
import o2.u;
import p2.i;
import s2.C1713a;
import s2.C1715c;
import u4.C1763b;
import v2.C1793h;
import v2.C1795j;
import v7.C1806a;
import w2.c;
import w2.h;
import w4.e;
import x2.b;
import y1.C1868e;

public final /* synthetic */ class d implements C0927d, b, f.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20447a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f20448b;

    public /* synthetic */ d(Object obj, int i6) {
        this.f20447a = i6;
        this.f20448b = obj;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [q4.b, java.lang.Object] */
    public Object E() {
        Cursor rawQuery;
        Object obj = this.f20448b;
        switch (this.f20447a) {
            case 2:
                h hVar = (h) ((c) obj);
                hVar.getClass();
                int i6 = C1713a.f23191e;
                ? obj2 = new Object();
                obj2.f22362b = null;
                obj2.f22363c = new ArrayList();
                obj2.f22364d = null;
                obj2.f22361a = "";
                HashMap hashMap = new HashMap();
                SQLiteDatabase b9 = hVar.b();
                b9.beginTransaction();
                try {
                    C1713a aVar = (C1713a) h.r(b9.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new p(hVar, hashMap, obj2, 9));
                    b9.setTransactionSuccessful();
                    return aVar;
                } finally {
                    b9.endTransaction();
                }
            case 3:
                h hVar2 = (h) ((w2.d) obj);
                long b10 = hVar2.f23899b.b() - hVar2.f23901d.f23888d;
                SQLiteDatabase b11 = hVar2.b();
                b11.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(b10)};
                    rawQuery = b11.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        int i9 = rawQuery.getInt(0);
                        hVar2.n((long) i9, C1715c.MESSAGE_TOO_OLD, rawQuery.getString(1));
                    }
                    rawQuery.close();
                    int delete = b11.delete("events", "timestamp_ms < ?", strArr);
                    b11.setTransactionSuccessful();
                    b11.endTransaction();
                    return Integer.valueOf(delete);
                } catch (Throwable th) {
                    b11.endTransaction();
                    throw th;
                }
            case 4:
                h hVar3 = (h) ((C1793h) obj).f23656i;
                SQLiteDatabase b12 = hVar3.b();
                b12.beginTransaction();
                try {
                    b12.compileStatement("DELETE FROM log_event_dropped").execute();
                    b12.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + hVar3.f23899b.b()).execute();
                    b12.setTransactionSuccessful();
                    return null;
                } finally {
                    b12.endTransaction();
                }
            default:
                C1795j jVar = (C1795j) obj;
                for (i a3 : (Iterable) ((h) jVar.f23665b).d(new C1398a(9))) {
                    jVar.f23666c.a(a3, 1, false);
                }
                return null;
        }
    }

    public n2.b a(V v9) {
        OutputStream outputStream;
        Throwable th;
        GZIPOutputStream gZIPOutputStream;
        Throwable th2;
        Throwable th3;
        InputStream inputStream;
        Throwable th4;
        V v10 = v9;
        n2.c cVar = (n2.c) this.f20448b;
        boolean isLoggable = Log.isLoggable(C1806a.h("CctTransportBackend"), 4);
        URL url = (URL) v10.f16482b;
        if (isLoggable) {
            String.format("Making request to: %s", new Object[]{url});
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(cVar.f20801g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.3.0 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) v10.f16484d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            outputStream = httpURLConnection.getOutputStream();
            gZIPOutputStream = new GZIPOutputStream(outputStream);
            C1006w wVar = cVar.f20795a;
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
            w4.d dVar = (w4.d) wVar.f16763a;
            e eVar = new e(bufferedWriter, dVar.f23916a, dVar.f23917b, dVar.f23918c, dVar.f23919d);
            eVar.h((m) v10.f16483c);
            eVar.j();
            eVar.f23921b.flush();
            gZIPOutputStream.close();
            if (outputStream != null) {
                outputStream.close();
            }
            int responseCode = httpURLConnection.getResponseCode();
            Integer valueOf = Integer.valueOf(responseCode);
            if (Log.isLoggable(C1806a.h("CctTransportBackend"), 4)) {
                String.format("Status Code: %d", new Object[]{valueOf});
            }
            C1806a.d(httpURLConnection.getHeaderField(HttpHeaders.CONTENT_TYPE), "CctTransportBackend", "Content-Type: %s");
            C1806a.d(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
            if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                return new n2.b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0);
            }
            if (responseCode != 200) {
                return new n2.b(responseCode, (URL) null, 0);
            }
            InputStream inputStream2 = httpURLConnection.getInputStream();
            try {
                if ("gzip".equals(httpURLConnection.getHeaderField("Content-Encoding"))) {
                    inputStream = new GZIPInputStream(inputStream2);
                } else {
                    inputStream = inputStream2;
                }
                n2.b bVar = new n2.b(responseCode, (URL) null, u.a(new BufferedReader(new InputStreamReader(inputStream))).f21254a);
                if (inputStream != null) {
                    inputStream.close();
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                return bVar;
            } catch (Throwable th5) {
                th3.addSuppressed(th5);
            }
            throw th3;
            throw th;
            throw th4;
            throw th2;
        } catch (ConnectException | UnknownHostException unused) {
            Log.isLoggable(C1806a.h("CctTransportBackend"), 6);
            return new n2.b(HttpStatus.HTTP_INTERNAL_SERVER_ERROR, (URL) null, 0);
        } catch (IOException | C1763b unused2) {
            Log.isLoggable(C1806a.h("CctTransportBackend"), 6);
            return new n2.b(400, (URL) null, 0);
        } catch (Throwable th6) {
            th.addSuppressed(th6);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:44:0x00cf  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0138  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x019a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(java.lang.Object r15) {
        /*
            r14 = this;
            f.a r15 = (f.C0882a) r15
            int r0 = id.masook.masookpersonal.ui.cuti.formPengajuan.FormPengajuanCutiActivity.f17727T
            java.lang.String r0 = "result"
            kotlin.jvm.internal.k.f(r15, r0)
            r0 = -1
            int r1 = r15.f15914a
            if (r1 != r0) goto L_0x0237
            r0 = 0
            android.content.Intent r15 = r15.f15915b
            if (r15 == 0) goto L_0x0018
            android.net.Uri r15 = r15.getData()
            goto L_0x0019
        L_0x0018:
            r15 = r0
        L_0x0019:
            java.lang.String r1 = "null cannot be cast to non-null type android.net.Uri"
            kotlin.jvm.internal.k.d(r15, r1)
            java.lang.Object r1 = r14.f20448b
            r7 = r1
            id.masook.masookpersonal.ui.cuti.formPengajuan.FormPengajuanCutiActivity r7 = (id.masook.masookpersonal.ui.cuti.formPengajuan.FormPengajuanCutiActivity) r7
            android.content.Context r1 = r7.getApplicationContext()
            java.lang.String r8 = "getApplicationContext(...)"
            kotlin.jvm.internal.k.e(r1, r8)
            java.lang.String r2 = r15.getScheme()
            java.lang.String r3 = "content"
            boolean r2 = kotlin.jvm.internal.k.a(r2, r3)
            if (r2 == 0) goto L_0x004a
            android.webkit.MimeTypeMap r2 = android.webkit.MimeTypeMap.getSingleton()
            android.content.ContentResolver r1 = r1.getContentResolver()
            java.lang.String r1 = r1.getType(r15)
            java.lang.String r1 = r2.getExtensionFromMimeType(r1)
        L_0x0048:
            r9 = r1
            goto L_0x0064
        L_0x004a:
            java.lang.String r1 = r15.getPath()
            if (r1 == 0) goto L_0x0056
            java.io.File r2 = new java.io.File
            r2.<init>(r1)
            goto L_0x0057
        L_0x0056:
            r2 = r0
        L_0x0057:
            android.net.Uri r1 = android.net.Uri.fromFile(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = android.webkit.MimeTypeMap.getFileExtensionFromUrl(r1)
            goto L_0x0048
        L_0x0064:
            android.webkit.MimeTypeMap r1 = android.webkit.MimeTypeMap.getSingleton()
            java.lang.String r1 = r1.getMimeTypeFromExtension(r9)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r7.f17731E = r1
            android.content.Context r1 = r7.getApplicationContext()
            kotlin.jvm.internal.k.e(r1, r8)
            java.lang.String r10 = "_size"
            java.lang.String r11 = "_display_name"
            java.lang.String r12 = ""
            r13 = 0
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch:{ IOException -> 0x0093 }
            r5 = 0
            r6 = 0
            r3 = 0
            r4 = 0
            r2 = r15
            android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6)     // Catch:{ IOException -> 0x0093 }
            if (r1 == 0) goto L_0x0096
            r1.moveToFirst()     // Catch:{ IOException -> 0x0093 }
            goto L_0x0096
        L_0x0093:
            r1 = move-exception
            r3 = 0
            goto L_0x00ca
        L_0x0096:
            if (r1 == 0) goto L_0x00a9
            int r2 = r1.getColumnIndex(r11)     // Catch:{ IOException -> 0x0093 }
            if (r2 < 0) goto L_0x00a3
            int r2 = r1.getColumnIndex(r11)     // Catch:{ IOException -> 0x0093 }
            goto L_0x00a4
        L_0x00a3:
            r2 = 0
        L_0x00a4:
            java.lang.String r2 = r1.getString(r2)     // Catch:{ IOException -> 0x0093 }
            goto L_0x00aa
        L_0x00a9:
            r2 = r0
        L_0x00aa:
            java.lang.String r12 = java.lang.String.valueOf(r2)     // Catch:{ IOException -> 0x0093 }
            if (r1 == 0) goto L_0x00c2
            int r2 = r1.getColumnIndex(r10)     // Catch:{ IOException -> 0x0093 }
            if (r2 < 0) goto L_0x00bb
            int r2 = r1.getColumnIndex(r10)     // Catch:{ IOException -> 0x0093 }
            goto L_0x00bc
        L_0x00bb:
            r2 = 0
        L_0x00bc:
            long r2 = r1.getLong(r2)     // Catch:{ IOException -> 0x0093 }
            int r3 = (int) r2
            goto L_0x00c3
        L_0x00c2:
            r3 = 0
        L_0x00c3:
            if (r1 == 0) goto L_0x00cd
            r1.close()     // Catch:{ IOException -> 0x00c9 }
            goto L_0x00cd
        L_0x00c9:
            r1 = move-exception
        L_0x00ca:
            r1.printStackTrace()
        L_0x00cd:
            if (r9 == 0) goto L_0x0125
            android.content.ContentResolver r1 = r7.getContentResolver()
            java.lang.String r2 = "getContentResolver(...)"
            kotlin.jvm.internal.k.e(r1, r2)
            java.lang.String r2 = android.os.Environment.DIRECTORY_PICTURES
            java.io.File r2 = r7.getExternalFilesDir(r2)
            java.text.SimpleDateFormat r4 = new java.text.SimpleDateFormat
            java.lang.String r5 = "dd-MMM-yyyy"
            java.util.Locale r6 = java.util.Locale.US
            r4.<init>(r5, r6)
            long r5 = java.lang.System.currentTimeMillis()
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            java.lang.String r4 = r4.format(r5)
            java.lang.String r5 = "."
            java.lang.String r5 = r5.concat(r9)
            java.io.File r2 = java.io.File.createTempFile(r4, r5, r2)
            java.lang.String r4 = "createTempFile(...)"
            kotlin.jvm.internal.k.e(r2, r4)
            java.io.InputStream r15 = r1.openInputStream(r15)
            java.lang.String r1 = "null cannot be cast to non-null type java.io.InputStream"
            kotlin.jvm.internal.k.d(r15, r1)
            java.io.FileOutputStream r1 = new java.io.FileOutputStream
            r1.<init>(r2)
            r4 = 1024(0x400, float:1.435E-42)
            byte[] r4 = new byte[r4]
        L_0x0114:
            int r5 = r15.read(r4)
            if (r5 <= 0) goto L_0x011e
            r1.write(r4, r13, r5)
            goto L_0x0114
        L_0x011e:
            r1.close()
            r15.close()
            goto L_0x0126
        L_0x0125:
            r2 = r0
        L_0x0126:
            r7.f17733G = r2
            java.lang.String r15 = r7.f17731E
            java.lang.String r1 = "image"
            boolean r15 = d8.l.D(r15, r1, r13)
            java.lang.String r1 = "lampiran"
            r2 = 8
            java.lang.String r4 = "binding"
            if (r15 == 0) goto L_0x019a
            android.content.Context r15 = r7.getApplicationContext()
            kotlin.jvm.internal.k.e(r15, r8)
            java.io.File r3 = r7.f17733G
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.io.File r5 = r7.f17733G
            java.lang.String r5 = java.lang.String.valueOf(r5)
            W6.a.m(r15, r3, r5)
            g6.j r15 = r7.f17728B
            if (r15 == 0) goto L_0x0196
            java.lang.Object r15 = r15.f16611e
            androidx.constraintlayout.widget.ConstraintLayout r15 = (androidx.constraintlayout.widget.ConstraintLayout) r15
            r15.setVisibility(r2)
            g6.j r15 = r7.f17728B
            if (r15 == 0) goto L_0x0192
            java.lang.Object r15 = r15.f16619n
            android.widget.TextView r15 = (android.widget.TextView) r15
            r15.setText(r12)
            g6.j r15 = r7.f17728B
            if (r15 == 0) goto L_0x018e
            java.lang.Object r15 = r15.f16614h
            android.widget.ImageView r15 = (android.widget.ImageView) r15
            r15.setVisibility(r13)
            java.io.File r15 = r7.f17733G
            if (r15 == 0) goto L_0x0183
            int r2 = q8.C1625I.f22463a
            d8.k r2 = q8.C1659y.f22632e
            java.lang.String r2 = r7.f17731E
            q8.y r2 = a.C0252a.v(r2)
            q8.F r3 = new q8.F
            r3.<init>(r2, r15)
            goto L_0x0184
        L_0x0183:
            r3 = r0
        L_0x0184:
            if (r3 == 0) goto L_0x018a
            q8.z r0 = c1.K.h(r1, r12, r3)
        L_0x018a:
            r7.f17732F = r0
            goto L_0x0237
        L_0x018e:
            kotlin.jvm.internal.k.m(r4)
            throw r0
        L_0x0192:
            kotlin.jvm.internal.k.m(r4)
            throw r0
        L_0x0196:
            kotlin.jvm.internal.k.m(r4)
            throw r0
        L_0x019a:
            r15 = 2000000(0x1e8480, float:2.802597E-39)
            if (r3 > r15) goto L_0x01ea
            g6.j r15 = r7.f17728B
            if (r15 == 0) goto L_0x01e6
            java.lang.Object r15 = r15.f16611e
            androidx.constraintlayout.widget.ConstraintLayout r15 = (androidx.constraintlayout.widget.ConstraintLayout) r15
            r15.setVisibility(r2)
            g6.j r15 = r7.f17728B
            if (r15 == 0) goto L_0x01e2
            java.lang.Object r15 = r15.f16619n
            android.widget.TextView r15 = (android.widget.TextView) r15
            r15.setText(r12)
            g6.j r15 = r7.f17728B
            if (r15 == 0) goto L_0x01de
            java.lang.Object r15 = r15.f16614h
            android.widget.ImageView r15 = (android.widget.ImageView) r15
            r15.setVisibility(r13)
            java.io.File r15 = r7.f17733G
            if (r15 == 0) goto L_0x01d4
            int r2 = q8.C1625I.f22463a
            d8.k r2 = q8.C1659y.f22632e
            java.lang.String r2 = r7.f17731E
            q8.y r2 = a.C0252a.v(r2)
            q8.F r3 = new q8.F
            r3.<init>(r2, r15)
            goto L_0x01d5
        L_0x01d4:
            r3 = r0
        L_0x01d5:
            if (r3 == 0) goto L_0x01db
            q8.z r0 = c1.K.h(r1, r12, r3)
        L_0x01db:
            r7.f17732F = r0
            goto L_0x0237
        L_0x01de:
            kotlin.jvm.internal.k.m(r4)
            throw r0
        L_0x01e2:
            kotlin.jvm.internal.k.m(r4)
            throw r0
        L_0x01e6:
            kotlin.jvm.internal.k.m(r4)
            throw r0
        L_0x01ea:
            r7.f17732F = r0
            g6.j r15 = r7.f17728B
            if (r15 == 0) goto L_0x0233
            r1 = 2131821313(0x7f110301, float:1.9275366E38)
            java.lang.String r1 = r7.getString(r1)
            java.lang.Object r15 = r15.f16619n
            android.widget.TextView r15 = (android.widget.TextView) r15
            r15.setText(r1)
            g6.j r15 = r7.f17728B
            if (r15 == 0) goto L_0x022f
            java.lang.Object r15 = r15.f16614h
            android.widget.ImageView r15 = (android.widget.ImageView) r15
            r15.setVisibility(r2)
            g6.j r15 = r7.f17728B
            if (r15 == 0) goto L_0x022b
            java.lang.Object r15 = r15.f16611e
            androidx.constraintlayout.widget.ConstraintLayout r15 = (androidx.constraintlayout.widget.ConstraintLayout) r15
            r15.setVisibility(r13)
            g6.j r15 = r7.f17728B
            if (r15 == 0) goto L_0x0227
            r0 = 2131820807(0x7f110107, float:1.927434E38)
            java.lang.String r0 = r7.getString(r0)
            java.lang.Object r15 = r15.f16618m
            android.widget.TextView r15 = (android.widget.TextView) r15
            r15.setText(r0)
            goto L_0x0237
        L_0x0227:
            kotlin.jvm.internal.k.m(r4)
            throw r0
        L_0x022b:
            kotlin.jvm.internal.k.m(r4)
            throw r0
        L_0x022f:
            kotlin.jvm.internal.k.m(r4)
            throw r0
        L_0x0233:
            kotlin.jvm.internal.k.m(r4)
            throw r0
        L_0x0237:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l6.d.e(java.lang.Object):void");
    }

    public void u(C0939p pVar) {
        int i6 = LoginActivity.f17661J;
        k.f(pVar, "task");
        if (!pVar.j()) {
            C1868e eVar = a.f5785a;
            pVar.g();
            eVar.getClass();
            C1868e.t(new Object[0]);
            return;
        }
        String str = (String) pVar.h();
        if (str != null) {
            LoginActivity loginActivity = (LoginActivity) this.f20448b;
            M5.c cVar = loginActivity.f17663C;
            if (cVar != null) {
                SharedPreferences.Editor edit = cVar.f4133a.edit();
                edit.putString("fcm_token", str);
                edit.apply();
                i iVar = (i) loginActivity.f17666F.getValue();
                iVar.getClass();
                C0966w.q(Q.g(iVar), (L7.i) null, (C0965v) null, new h(iVar, str, (L7.d) null), 3);
                return;
            }
            k.m("tokenHolder");
            throw null;
        }
    }
}
