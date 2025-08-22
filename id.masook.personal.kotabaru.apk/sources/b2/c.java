package B2;

import android.net.Uri;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;

public final class c extends Thread {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HashMap f404a;

    public c(HashMap hashMap) {
        this.f404a = hashMap;
    }

    public final void run() {
        HttpURLConnection httpURLConnection;
        Uri.Builder buildUpon = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps").buildUpon();
        HashMap hashMap = this.f404a;
        for (String str : hashMap.keySet()) {
            buildUpon.appendQueryParameter(str, (String) hashMap.get(str));
        }
        String uri = buildUpon.build().toString();
        try {
            httpURLConnection = (HttpURLConnection) new URL(uri).openConnection();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode < 200 || responseCode >= 300) {
                new StringBuilder(String.valueOf(uri).length() + 65);
            }
            httpURLConnection.disconnect();
        } catch (IndexOutOfBoundsException e9) {
            new StringBuilder(String.valueOf(e9.getMessage()).length() + String.valueOf(uri).length() + 32);
        } catch (IOException e10) {
            e = e10;
            new StringBuilder(String.valueOf(e.getMessage()).length() + String.valueOf(uri).length() + 27);
        } catch (RuntimeException e11) {
            e = e11;
            new StringBuilder(String.valueOf(e.getMessage()).length() + String.valueOf(uri).length() + 27);
        } catch (Throwable th) {
            throw th;
        }
    }
}
