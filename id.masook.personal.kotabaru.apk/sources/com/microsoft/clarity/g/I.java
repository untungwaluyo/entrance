package com.microsoft.clarity.g;

import H7.r;
import V7.a;
import com.microsoft.clarity.m.d;
import com.microsoft.clarity.models.display.DisplayFrame;
import com.microsoft.clarity.models.observers.FramePicture;
import com.microsoft.clarity.q.c;
import java.io.PipedInputStream;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.t;
import w.C1807a;

public final class I extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ L f14755a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ t f14756b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public I(L l5, t tVar) {
        super(0);
        this.f14755a = l5;
        this.f14756b = tVar;
    }

    public final Object invoke() {
        Throwable th;
        H h5 = (H) this.f14755a.f14761c.take();
        this.f14756b.f20330a = h5;
        PipedInputStream pipedInputStream = h5.f14752b;
        L l5 = this.f14755a;
        try {
            FramePicture framePicture = h5.f14751a;
            d dVar = new d(pipedInputStream);
            DisplayFrame displayFrame = r6;
            DisplayFrame displayFrame2 = new DisplayFrame(framePicture.getTimestamp(), framePicture.isKeyFrame(), framePicture.getViewHierarchy(), framePicture.getScreenMetadata(), framePicture.getScreenWidth(), framePicture.getScreenHeight(), framePicture.getKeyboardHeight(), framePicture.getSystemBackgroundColor(), framePicture.getDensity(), framePicture.isForceStartNewSessionFirstFrame(), framePicture.getForceStartNewSessionCallback(), framePicture.isNewPageFirstFrame(), l5.f14760b.a(dVar));
            MessageDigest messageDigest = c.f15410a;
            DigestInputStream digestInputStream = dVar.f15172c;
            k.f(digestInputStream, "<this>");
            digestInputStream.close();
            MessageDigest messageDigest2 = digestInputStream.getMessageDigest();
            k.e(messageDigest2, "this.messageDigest");
            String a3 = c.a(messageDigest2, (byte[]) null);
            if (framePicture.isKeyFrame() || !k.a(l5.f14762d, a3)) {
                l5.f14759a.a(framePicture, displayFrame);
                L.a(l5, displayFrame);
                L.b(l5, displayFrame);
                l5.f14763e.a(framePicture);
                l5.f14762d = a3;
                h5.f14753c.invoke(displayFrame);
            }
            r rVar = r.f2055a;
            C1807a.d(pipedInputStream, (Throwable) null);
            return rVar;
        } catch (Throwable th2) {
            Throwable th3 = th2;
            C1807a.d(pipedInputStream, th);
            throw th3;
        }
    }
}
