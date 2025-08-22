package com.microsoft.clarity.g;

import com.microsoft.clarity.i.C0755g;
import com.microsoft.clarity.models.observers.FramePicture;
import java.io.PipedInputStream;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.k;

public final class H {

    /* renamed from: a  reason: collision with root package name */
    public final FramePicture f14751a;

    /* renamed from: b  reason: collision with root package name */
    public final PipedInputStream f14752b;

    /* renamed from: c  reason: collision with root package name */
    public final C0755g f14753c;

    /* renamed from: d  reason: collision with root package name */
    public final CountDownLatch f14754d;

    public H(FramePicture framePicture, PipedInputStream pipedInputStream, C0755g gVar) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        k.f(framePicture, "framePicture");
        k.f(pipedInputStream, "stream");
        k.f(gVar, "callback");
        this.f14751a = framePicture;
        this.f14752b = pipedInputStream;
        this.f14753c = gVar;
        this.f14754d = countDownLatch;
    }
}
