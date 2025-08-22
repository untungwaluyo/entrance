package U1;

import H1.h;
import H1.j;
import J1.z;
import K1.f;
import V3.b;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

public final class i implements j {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f5565a;

    /* renamed from: b  reason: collision with root package name */
    public final a f5566b;

    /* renamed from: c  reason: collision with root package name */
    public final f f5567c;

    public i(ArrayList arrayList, a aVar, f fVar) {
        this.f5565a = arrayList;
        this.f5566b = aVar;
        this.f5567c = fVar;
    }

    public final z a(Object obj, int i6, int i9, h hVar) {
        byte[] bArr;
        InputStream inputStream = (InputStream) obj;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr2 = new byte[16384];
            while (true) {
                int read = inputStream.read(bArr2);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr2, 0, read);
            }
            byteArrayOutputStream.flush();
            bArr = byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            Log.isLoggable("StreamGifDecoder", 5);
            bArr = null;
        }
        if (bArr == null) {
            return null;
        }
        return this.f5566b.a(ByteBuffer.wrap(bArr), i6, i9, hVar);
    }

    public final boolean b(Object obj, h hVar) {
        InputStream inputStream = (InputStream) obj;
        if (((Boolean) hVar.c(h.f5564b)).booleanValue() || b.w(this.f5565a, inputStream, this.f5567c) != ImageHeaderParser$ImageType.GIF) {
            return false;
        }
        return true;
    }
}
