package I4;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

public final class x {

    /* renamed from: d  reason: collision with root package name */
    public static final long f2687d = TimeUnit.DAYS.toMillis(7);

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ int f2688e = 0;

    /* renamed from: a  reason: collision with root package name */
    public final String f2689a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2690b;

    /* renamed from: c  reason: collision with root package name */
    public final long f2691c;

    public x(long j, String str, String str2) {
        this.f2689a = str;
        this.f2690b = str2;
        this.f2691c = j;
    }

    public static x a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new x(0, str, (String) null);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new x(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
        } catch (JSONException e9) {
            e9.toString();
            return null;
        }
    }
}
