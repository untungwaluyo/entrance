package Q1;

import H1.h;
import H1.j;
import J1.z;
import android.graphics.ImageDecoder;
import d2.b;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: Q1.g  reason: case insensitive filesystem */
public final class C0155g implements j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4702a;

    /* renamed from: b  reason: collision with root package name */
    public final C0151c f4703b;

    public C0155g(int i6) {
        this.f4702a = i6;
        switch (i6) {
            case 1:
                this.f4703b = new C0151c();
                return;
            default:
                this.f4703b = new C0151c();
                return;
        }
    }

    public final z a(Object obj, int i6, int i9, h hVar) {
        switch (this.f4702a) {
            case 0:
                return this.f4703b.c(ImageDecoder.createSource((ByteBuffer) obj), i6, i9, hVar);
            default:
                return this.f4703b.c(ImageDecoder.createSource(b.b((InputStream) obj)), i6, i9, hVar);
        }
    }

    public final /* bridge */ /* synthetic */ boolean b(Object obj, h hVar) {
        switch (this.f4702a) {
            case 0:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                return true;
            default:
                InputStream inputStream = (InputStream) obj;
                return true;
        }
    }
}
