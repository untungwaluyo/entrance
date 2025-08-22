package com.microsoft.clarity.i;

import H7.r;
import com.microsoft.clarity.models.observers.ErrorDisplayFrame;
import com.microsoft.clarity.models.observers.FramePicture;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import com.microsoft.clarity.models.telemetry.ErrorType;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.t;

/* renamed from: com.microsoft.clarity.i.j  reason: case insensitive filesystem */
public final class C0758j extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f14991a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ t f14992b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ t f14993c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0758j(r rVar, t tVar, t tVar2) {
        super(1);
        this.f14991a = rVar;
        this.f14992b = tVar;
        this.f14993c = tVar2;
    }

    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        k.f(exc, "it");
        r.a(this.f14991a, exc, (ErrorType) this.f14992b.f20330a);
        FramePicture framePicture = (FramePicture) this.f14993c.f20330a;
        if (framePicture != null) {
            r rVar = this.f14991a;
            long timestamp = framePicture.getTimestamp();
            ScreenMetadata screenMetadata = framePicture.getScreenMetadata();
            String message = exc.getMessage();
            if (message == null) {
                message = "";
            }
            ErrorDisplayFrame errorDisplayFrame = new ErrorDisplayFrame(timestamp, screenMetadata, message);
            Iterator it = rVar.f15028m.iterator();
            while (it.hasNext()) {
                s sVar = (s) it.next();
                sVar.getClass();
                sVar.f15041a.f15043b.a(errorDisplayFrame);
            }
        }
        if (this.f14992b.f20330a == ErrorType.PictureProcessing) {
            this.f14991a.a(true);
        }
        return r.f2055a;
    }
}
