package Q4;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import kotlin.jvm.internal.k;
import org.json.JSONObject;

public final class f extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f4784e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ g f4785f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f4786g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ c f4787h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ d f4788i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(g gVar, LinkedHashMap linkedHashMap, c cVar, d dVar, d dVar2) {
        super(2, dVar2);
        this.f4785f = gVar;
        this.f4786g = linkedHashMap;
        this.f4787h = cVar;
        this.f4788i = dVar;
    }

    public final d d(d dVar, Object obj) {
        c cVar = this.f4787h;
        d dVar2 = this.f4788i;
        return new f(this.f4785f, this.f4786g, cVar, dVar2, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f4784e;
        d dVar = this.f4788i;
        r rVar = r.f2055a;
        if (i6 == 0) {
            c.p(obj);
            URLConnection openConnection = g.a(this.f4785f).openConnection();
            k.d(openConnection, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) openConnection;
            httpsURLConnection.setRequestMethod("GET");
            httpsURLConnection.setRequestProperty("Accept", "application/json");
            for (Map.Entry entry : this.f4786g.entrySet()) {
                httpsURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            int responseCode = httpsURLConnection.getResponseCode();
            if (responseCode == 200) {
                InputStream inputStream = httpsURLConnection.getInputStream();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    sb.append(readLine);
                }
                bufferedReader.close();
                inputStream.close();
                JSONObject jSONObject = new JSONObject(sb.toString());
                c cVar = this.f4787h;
                this.f4784e = 1;
                if (cVar.invoke(jSONObject, this) == aVar) {
                    return aVar;
                }
            } else {
                this.f4784e = 2;
                dVar.invoke("Bad response code: " + responseCode, this);
                if (rVar == aVar) {
                    return aVar;
                }
            }
        } else if (i6 == 1 || i6 == 2) {
            try {
                c.p(obj);
            } catch (Exception e9) {
                String message = e9.getMessage();
                if (message == null) {
                    message = e9.toString();
                }
                this.f4784e = 3;
                dVar.invoke(message, this);
                if (rVar == aVar) {
                    return aVar;
                }
            }
        } else if (i6 == 3) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return rVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((f) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
