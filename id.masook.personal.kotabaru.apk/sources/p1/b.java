package P1;

import H1.a;
import H1.g;
import H1.h;
import H1.i;
import Q1.p;
import Q1.r;
import Q1.x;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.util.Log;
import android.util.Size;

public final class b implements ImageDecoder.OnHeaderDecodedListener {

    /* renamed from: a  reason: collision with root package name */
    public final x f4533a = x.a();

    /* renamed from: b  reason: collision with root package name */
    public final int f4534b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4535c;

    /* renamed from: d  reason: collision with root package name */
    public final a f4536d;

    /* renamed from: e  reason: collision with root package name */
    public final p f4537e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f4538f;

    /* renamed from: g  reason: collision with root package name */
    public final i f4539g;

    public b(int i6, int i9, h hVar) {
        boolean z9;
        this.f4534b = i6;
        this.f4535c = i9;
        this.f4536d = (a) hVar.c(r.f4719f);
        this.f4537e = (p) hVar.c(p.f4716g);
        g gVar = r.f4722i;
        if (hVar.c(gVar) == null || !((Boolean) hVar.c(gVar)).booleanValue()) {
            z9 = false;
        } else {
            z9 = true;
        }
        this.f4538f = z9;
        this.f4539g = (i) hVar.c(r.f4720g);
    }

    /* JADX WARNING: type inference failed for: r8v4, types: [P1.a, java.lang.Object] */
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        ColorSpace.Named named;
        if (this.f4533a.c(this.f4534b, this.f4535c, this.f4538f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f4536d == a.f1870b) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new Object());
        Size o5 = imageInfo.getSize();
        int i6 = this.f4534b;
        if (i6 == Integer.MIN_VALUE) {
            i6 = o5.getWidth();
        }
        int i9 = this.f4535c;
        if (i9 == Integer.MIN_VALUE) {
            i9 = o5.getHeight();
        }
        float b9 = this.f4537e.b(o5.getWidth(), o5.getHeight(), i6, i9);
        int round = Math.round(((float) o5.getWidth()) * b9);
        int round2 = Math.round(b9 * ((float) o5.getHeight()));
        if (Log.isLoggable("ImageDecoder", 2)) {
            o5.getWidth();
            o5.getHeight();
        }
        imageDecoder.setTargetSize(round, round2);
        i iVar = this.f4539g;
        if (iVar != null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 28) {
                if (iVar != i.f1881a || imageInfo.getColorSpace() == null || !imageInfo.getColorSpace().isWideGamut()) {
                    named = ColorSpace.Named.SRGB;
                } else {
                    named = ColorSpace.Named.DISPLAY_P3;
                }
                imageDecoder.setTargetColorSpace(ColorSpace.get(named));
            } else if (i10 >= 26) {
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }
}
