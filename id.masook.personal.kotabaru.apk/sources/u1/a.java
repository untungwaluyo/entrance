package U1;

import F1.b;
import F1.c;
import F1.d;
import H1.j;
import J1.z;
import K1.f;
import K5.h;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import d4.C0846b;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import y1.C1867d;

public final class a implements j {

    /* renamed from: f  reason: collision with root package name */
    public static final C0846b f5522f = new C0846b(13);

    /* renamed from: g  reason: collision with root package name */
    public static final C1867d f5523g = new C1867d(14);

    /* renamed from: a  reason: collision with root package name */
    public final Context f5524a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f5525b;

    /* renamed from: c  reason: collision with root package name */
    public final C1867d f5526c = f5523g;

    /* renamed from: d  reason: collision with root package name */
    public final C0846b f5527d;

    /* renamed from: e  reason: collision with root package name */
    public final h f5528e;

    public a(Context context, ArrayList arrayList, K1.a aVar, f fVar) {
        C0846b bVar = f5522f;
        this.f5524a = context.getApplicationContext();
        this.f5525b = arrayList;
        this.f5527d = bVar;
        this.f5528e = new h((Object) aVar, (Object) fVar, 26);
    }

    public final z a(Object obj, int i6, int i9, H1.h hVar) {
        c cVar;
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        C1867d dVar = this.f5526c;
        synchronized (dVar) {
            try {
                c cVar2 = (c) ((ArrayDeque) dVar.f24375b).poll();
                if (cVar2 == null) {
                    cVar2 = new c();
                }
                cVar = cVar2;
                cVar.f1106b = null;
                Arrays.fill(cVar.f1105a, (byte) 0);
                cVar.f1107c = new b();
                cVar.f1108d = 0;
                ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                cVar.f1106b = asReadOnlyBuffer;
                asReadOnlyBuffer.position(0);
                cVar.f1106b.order(ByteOrder.LITTLE_ENDIAN);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        try {
            return c(byteBuffer, i6, i9, cVar, hVar);
        } finally {
            this.f5526c.F(cVar);
        }
    }

    public final boolean b(Object obj, H1.h hVar) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        if (((Boolean) hVar.c(h.f5564b)).booleanValue() || V3.b.x(this.f5525b, byteBuffer) != ImageHeaderParser$ImageType.GIF) {
            return false;
        }
        return true;
    }

    public final S1.b c(ByteBuffer byteBuffer, int i6, int i9, c cVar, H1.h hVar) {
        Bitmap.Config config;
        int i10;
        int i11 = d2.h.f15662a;
        SystemClock.elapsedRealtimeNanos();
        try {
            b b9 = cVar.b();
            if (b9.f1097c > 0) {
                if (b9.f1096b == 0) {
                    if (hVar.c(h.f5563a) == H1.a.f1870b) {
                        config = Bitmap.Config.RGB_565;
                    } else {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    int min = Math.min(b9.f1101g / i9, b9.f1100f / i6);
                    if (min == 0) {
                        i10 = 0;
                    } else {
                        i10 = Integer.highestOneBit(min);
                    }
                    int max = Math.max(1, i10);
                    Log.isLoggable("BufferGifDecoder", 2);
                    C0846b bVar = this.f5527d;
                    h hVar2 = this.f5528e;
                    bVar.getClass();
                    d dVar = new d(hVar2, b9, byteBuffer, max);
                    dVar.c(config);
                    dVar.f1118k = (dVar.f1118k + 1) % dVar.f1119l.f1097c;
                    Bitmap b10 = dVar.b();
                    if (b10 == null) {
                        if (Log.isLoggable("BufferGifDecoder", 2)) {
                            SystemClock.elapsedRealtimeNanos();
                        }
                        return null;
                    }
                    S1.b bVar2 = new S1.b(new c(new b(new g(com.bumptech.glide.b.a(this.f5524a), dVar, i6, i9, b10), 0)), 1);
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        SystemClock.elapsedRealtimeNanos();
                    }
                    return bVar2;
                }
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                SystemClock.elapsedRealtimeNanos();
            }
        }
    }
}
