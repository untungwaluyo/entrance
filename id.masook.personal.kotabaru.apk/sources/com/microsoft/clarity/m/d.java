package com.microsoft.clarity.m;

import com.microsoft.clarity.models.display.common.RRect;
import com.microsoft.clarity.models.display.common.Rect;
import com.microsoft.clarity.models.display.images.CubicSampling;
import com.microsoft.clarity.models.display.images.NonCubicSampling;
import com.microsoft.clarity.models.display.images.Sampling;
import com.microsoft.clarity.q.c;
import java.io.InputStream;
import java.io.PipedInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.DigestInputStream;
import java.security.DigestOutputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.k;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final PipedInputStream f15170a;

    /* renamed from: b  reason: collision with root package name */
    public int f15171b;

    /* renamed from: c  reason: collision with root package name */
    public final DigestInputStream f15172c;

    /* renamed from: d  reason: collision with root package name */
    public DigestOutputStream f15173d;

    /* renamed from: e  reason: collision with root package name */
    public final byte[] f15174e = new byte[131072];

    public d(PipedInputStream pipedInputStream) {
        k.f(pipedInputStream, "inputStream");
        this.f15170a = pipedInputStream;
        MessageDigest messageDigest = c.f15410a;
        this.f15172c = new DigestInputStream(pipedInputStream, MessageDigest.getInstance("MD5"));
    }

    public final byte a() {
        int read = this.f15172c.read();
        DigestOutputStream digestOutputStream = this.f15173d;
        if (digestOutputStream != null) {
            digestOutputStream.write(read);
        }
        this.f15171b++;
        return (byte) read;
    }

    public final float b() {
        return ByteBuffer.wrap(new byte[]{a(), a(), a(), a()}, 0, 4).order(ByteOrder.nativeOrder()).getFloat();
    }

    public final String c() {
        StringBuilder sb = new StringBuilder();
        sb.append((char) a());
        sb.append((char) a());
        sb.append((char) a());
        sb.append((char) a());
        String sb2 = sb.toString();
        k.e(sb2, "StringBuilder().apply(builderAction).toString()");
        return new StringBuilder(sb2).reverse().toString();
    }

    public final int d() {
        return ByteBuffer.wrap(new byte[]{a(), a(), a(), a()}, 0, 4).order(ByteOrder.nativeOrder()).getInt();
    }

    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < 9; i6++) {
            arrayList.add(Float.valueOf(b()));
        }
        return arrayList;
    }

    public final ArrayList f() {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < 16; i6++) {
            arrayList.add(Float.valueOf(b()));
        }
        int rint = (int) Math.rint(Math.sqrt((double) arrayList.size()));
        for (int i9 = 0; i9 < rint; i9++) {
            for (int i10 = 0; i10 < i9; i10++) {
                Collections.swap(arrayList, (i10 * rint) + i9, (i9 * rint) + i10);
            }
        }
        return arrayList;
    }

    public final int g() {
        byte a3 = a() & 255;
        if (a3 == 254) {
            return k() + (k() << 8);
        }
        if (a3 != 255) {
            return a3;
        }
        return l();
    }

    public final RRect h() {
        float b9 = b();
        float b10 = b();
        float b11 = b();
        float b12 = b();
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < 4; i6++) {
            ArrayList arrayList2 = new ArrayList();
            for (int i9 = 0; i9 < 2; i9++) {
                arrayList2.add(Float.valueOf(b()));
            }
            arrayList.add(arrayList2);
        }
        return new RRect(b9, b10, b11, b12, arrayList);
    }

    public final Rect i() {
        return new Rect(b(), b(), b(), b());
    }

    public final Sampling j() {
        if (d() != 0) {
            return new CubicSampling(b(), b());
        }
        return new NonCubicSampling(d(), d());
    }

    public final int k() {
        return a() & 255;
    }

    public final int l() {
        return (k() << 24) + (k() << 16) + (k() << 8) + k();
    }

    public final void a(byte[] bArr, int i6, int i9, boolean z9) {
        k.f(bArr, "array");
        InputStream inputStream = z9 ? this.f15170a : this.f15172c;
        while (i6 < i9) {
            int read = inputStream.read(bArr, i6, i9 - i6);
            DigestOutputStream digestOutputStream = this.f15173d;
            if (digestOutputStream != null) {
                digestOutputStream.write(bArr, i6, read);
            }
            i6 += read;
        }
        this.f15171b += i9;
    }

    public final String a(int i6) {
        StringBuilder sb = new StringBuilder();
        for (int i9 = 0; i9 < i6; i9++) {
            sb.append((char) a());
        }
        String sb2 = sb.toString();
        k.e(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    public final void a(int i6, boolean z9) {
        while (i6 > 0) {
            int min = Math.min(i6, this.f15174e.length);
            a(this.f15174e, 0, min, z9);
            i6 -= min;
        }
    }
}
