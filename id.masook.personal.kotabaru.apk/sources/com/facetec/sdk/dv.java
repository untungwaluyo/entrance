package com.facetec.sdk;

import android.content.Context;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicYuvToRGB;
import android.renderscript.Type;
import android.util.Size;
import android.view.Surface;
import com.facetec.sdk.bu;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

final class dv {

    /* renamed from: a  reason: collision with root package name */
    private final Allocation f10981a;

    /* renamed from: b  reason: collision with root package name */
    final AtomicBoolean f10982b = new AtomicBoolean(false);

    /* renamed from: c  reason: collision with root package name */
    private final Size f10983c;

    /* renamed from: d  reason: collision with root package name */
    d f10984d;

    /* renamed from: e  reason: collision with root package name */
    private final Allocation f10985e;

    /* renamed from: i  reason: collision with root package name */
    private final ScriptIntrinsicYuvToRGB f10986i;

    @FunctionalInterface
    public interface d {
        void onImageAvailable(byte[] bArr, Size size);
    }

    public dv(Context context, Size size) {
        RenderScript create = RenderScript.create(context);
        Type.Builder builder = new Type.Builder(create, Element.YUV(create));
        builder.setX(size.getWidth());
        builder.setY(size.getHeight());
        builder.setYuvFormat(35);
        Allocation createTyped = Allocation.createTyped(create, builder.create(), 33);
        this.f10981a = createTyped;
        createTyped.setOnBufferAvailableListener(new p1(this));
        this.f10983c = size;
        ScriptIntrinsicYuvToRGB create2 = ScriptIntrinsicYuvToRGB.create(create, Element.createPixel(create, Element.DataType.UNSIGNED_8, Element.DataKind.PIXEL_YUV));
        this.f10986i = create2;
        create2.setInput(createTyped);
        this.f10985e = Allocation.createTyped(create, new Type.Builder(create, Element.RGBA_8888(create)).setX(size.getWidth()).setY(size.getHeight()).create(), 1);
    }

    public final Surface b() {
        return this.f10981a.getSurface();
    }

    /* access modifiers changed from: private */
    public void b(Allocation allocation) {
        this.f10981a.ioReceive();
        d dVar = this.f10984d;
        if (dVar != null) {
            this.f10986i.forEach(this.f10985e);
            int bytesSize = this.f10985e.getBytesSize();
            byte[] bArr = new byte[bytesSize];
            this.f10985e.copyTo(bArr);
            if (this.f10982b.getAndSet(false)) {
                byte[] bArr2 = new byte[bytesSize];
                this.f10985e.copyTo(bArr2);
                bu.e(bu.b.AllocationCopyToDuplicateBufferDetected, !Arrays.equals(bArr, bArr2));
            }
            dVar.onImageAvailable(bArr, this.f10983c);
        }
    }

    public final void a(d dVar) {
        this.f10984d = dVar;
    }
}
