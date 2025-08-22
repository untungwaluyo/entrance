package z4;

import android.util.Base64OutputStream;
import com.facebook.stetho.common.Utf8Charset;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

public final /* synthetic */ class b implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f24674a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f24675b;

    public /* synthetic */ b(c cVar, int i6) {
        this.f24674a = i6;
        this.f24675b = cVar;
    }

    private final Object a() {
        Base64OutputStream base64OutputStream;
        GZIPOutputStream gZIPOutputStream;
        String byteArrayOutputStream;
        c cVar = this.f24675b;
        synchronized (cVar) {
            try {
                h hVar = (h) cVar.f24676a.get();
                ArrayList c9 = hVar.c();
                hVar.b();
                JSONArray jSONArray = new JSONArray();
                for (int i6 = 0; i6 < c9.size(); i6++) {
                    C1909a aVar = (C1909a) c9.get(i6);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", aVar.f24672a);
                    jSONObject.put("dates", new JSONArray(aVar.f24673b));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                base64OutputStream = new Base64OutputStream(byteArrayOutputStream2, 11);
                gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                gZIPOutputStream.write(jSONObject2.toString().getBytes(Utf8Charset.NAME));
                gZIPOutputStream.close();
                base64OutputStream.close();
                byteArrayOutputStream = byteArrayOutputStream2.toString(Utf8Charset.NAME);
            } catch (Throwable th) {
                throw th;
            }
        }
        return byteArrayOutputStream;
        throw th;
        throw th;
    }

    public final Object call() {
        switch (this.f24674a) {
            case 0:
                return a();
            default:
                c cVar = this.f24675b;
                synchronized (cVar) {
                    ((h) cVar.f24676a.get()).k(System.currentTimeMillis(), ((K4.b) cVar.f24678c.get()).a());
                }
                return null;
        }
    }
}
