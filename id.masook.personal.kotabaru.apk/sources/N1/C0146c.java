package N1;

import H1.b;
import H1.h;
import android.os.ParcelFileDescriptor;
import android.util.Base64;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: N1.c  reason: case insensitive filesystem */
public final class C0146c implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4204a;

    public /* synthetic */ C0146c(int i6) {
        this.f4204a = i6;
    }

    public static ByteArrayInputStream a(String str) {
        if (str.startsWith("data:image")) {
            int indexOf = str.indexOf(44);
            if (indexOf == -1) {
                throw new IllegalArgumentException("Missing comma in data URL.");
            } else if (str.substring(0, indexOf).endsWith(";base64")) {
                return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
            } else {
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        } else {
            throw new IllegalArgumentException("Not a valid image data URL.");
        }
    }

    public Class b() {
        switch (this.f4204a) {
            case 0:
                return ByteBuffer.class;
            case 1:
                return InputStream.class;
            case 4:
                return ParcelFileDescriptor.class;
            default:
                return InputStream.class;
        }
    }

    public boolean f(Object obj, File file, h hVar) {
        try {
            d2.b.d((ByteBuffer) obj, file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable("ByteBufferEncoder", 3);
            return false;
        }
    }
}
