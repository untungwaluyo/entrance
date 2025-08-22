package I4;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import f3.C0939p;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.Objects;
import java.util.concurrent.Future;
import w.C1807a;

public final class r implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final URL f2669a;

    /* renamed from: b  reason: collision with root package name */
    public volatile Future f2670b;

    /* renamed from: c  reason: collision with root package name */
    public C0939p f2671c;

    public r(URL url) {
        this.f2669a = url;
    }

    public final Bitmap b() {
        boolean isLoggable = Log.isLoggable("FirebaseMessaging", 4);
        URL url = this.f2669a;
        if (isLoggable) {
            Objects.toString(url);
        }
        URLConnection openConnection = url.openConnection();
        if (openConnection.getContentLength() <= 1048576) {
            InputStream inputStream = openConnection.getInputStream();
            try {
                byte[] q5 = C1807a.q(new C0090d(inputStream));
                if (inputStream != null) {
                    inputStream.close();
                }
                if (Log.isLoggable("FirebaseMessaging", 2)) {
                    int length = q5.length;
                    Objects.toString(url);
                }
                if (q5.length <= 1048576) {
                    Bitmap decodeByteArray = BitmapFactory.decodeByteArray(q5, 0, q5.length);
                    if (decodeByteArray != null) {
                        if (Log.isLoggable("FirebaseMessaging", 3)) {
                            Objects.toString(url);
                        }
                        return decodeByteArray;
                    }
                    throw new IOException("Failed to decode image: " + url);
                }
                throw new IOException("Image exceeds max size of 1048576");
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        } else {
            throw new IOException("Content-Length exceeds max size of 1048576");
        }
        throw th;
    }

    public final void close() {
        this.f2670b.cancel(true);
    }
}
