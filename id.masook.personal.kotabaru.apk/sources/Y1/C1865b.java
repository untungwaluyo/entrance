package y1;

import java.net.HttpURLConnection;
import java.net.URL;

/* renamed from: y1.b  reason: case insensitive filesystem */
public final class C1865b {
    public static C1864a a(String str) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return new C1864a(httpURLConnection);
    }
}
