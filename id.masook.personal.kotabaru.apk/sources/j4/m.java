package j4;

import g6.C1006w;
import org.json.JSONObject;
import w4.d;

public abstract class m {

    /* renamed from: a  reason: collision with root package name */
    public static final C1006w f19701a;

    static {
        d dVar = new d();
        C1291a aVar = C1291a.f19666a;
        dVar.a(m.class, aVar);
        dVar.a(C1292b.class, aVar);
        f19701a = new C1006w((Object) dVar);
    }

    public static C1292b a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new C1292b(string, string2, string3, string4, j);
    }
}
