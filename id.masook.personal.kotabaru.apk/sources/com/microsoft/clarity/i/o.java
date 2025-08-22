package com.microsoft.clarity.i;

import H7.r;
import com.microsoft.clarity.models.observers.ErrorDisplayFrame;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import com.microsoft.clarity.models.telemetry.ErrorType;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.t;

public final class o extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f15004a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ t f15005b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o(r rVar, t tVar) {
        super(1);
        this.f15004a = rVar;
        this.f15005b = tVar;
    }

    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        k.f(exc, "it");
        r.a(this.f15004a, exc, ErrorType.FramePictureCapture);
        LinkedBlockingQueue linkedBlockingQueue = this.f15004a.f15030o;
        long currentTimeMillis = System.currentTimeMillis();
        ScreenMetadata screenMetadata = (ScreenMetadata) this.f15005b.f20330a;
        String message = exc.getMessage();
        if (message == null) {
            message = "";
        }
        linkedBlockingQueue.add(new ErrorDisplayFrame(currentTimeMillis, screenMetadata, message));
        return r.f2055a;
    }
}
