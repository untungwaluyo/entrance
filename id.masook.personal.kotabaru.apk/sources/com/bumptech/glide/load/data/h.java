package com.bumptech.glide.load.data;

import K1.f;
import Q1.y;
import R1.a;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import java.util.HashMap;

public final class h implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final a f9283c = new a(1);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9284a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f9285b;

    public h() {
        this.f9284a = 0;
        this.f9285b = new HashMap();
    }

    public Object a() {
        switch (this.f9284a) {
            case 1:
                return ((ParcelFileDescriptorRewinder$InternalRewinder) this.f9285b).rewind();
            case 2:
                return this.f9285b;
            default:
                y yVar = (y) this.f9285b;
                yVar.reset();
                return yVar;
        }
    }

    public void b() {
        switch (this.f9284a) {
            case 1:
            case 2:
                return;
            default:
                ((y) this.f9285b).b();
                return;
        }
    }

    public ParcelFileDescriptor e() {
        return ((ParcelFileDescriptorRewinder$InternalRewinder) this.f9285b).rewind();
    }

    public h(InputStream inputStream, f fVar) {
        this.f9284a = 3;
        y yVar = new y(inputStream, fVar);
        this.f9285b = yVar;
        yVar.mark(5242880);
    }

    public h(ParcelFileDescriptor parcelFileDescriptor) {
        this.f9284a = 1;
        this.f9285b = new ParcelFileDescriptorRewinder$InternalRewinder(parcelFileDescriptor);
    }

    public h(Object obj) {
        this.f9284a = 2;
        this.f9285b = obj;
    }

    private final void c() {
    }

    private final void d() {
    }
}
