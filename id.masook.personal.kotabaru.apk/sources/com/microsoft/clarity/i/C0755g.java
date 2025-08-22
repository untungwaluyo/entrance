package com.microsoft.clarity.i;

import H7.r;
import com.microsoft.clarity.g.C0742t;
import com.microsoft.clarity.models.display.DisplayFrame;
import com.microsoft.clarity.models.display.IDisplayFrame;
import com.microsoft.clarity.models.observers.FramePicture;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* renamed from: com.microsoft.clarity.i.g  reason: case insensitive filesystem */
public final class C0755g extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FramePicture f14982a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ r f14983b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0755g(C0742t tVar, r rVar, FramePicture framePicture) {
        super(1);
        this.f14982a = framePicture;
        this.f14983b = rVar;
    }

    public final Object invoke(Object obj) {
        DisplayFrame displayFrame = (DisplayFrame) obj;
        if (displayFrame != null) {
            k.e(this.f14982a, "event");
            Iterator it = this.f14983b.f15028m.iterator();
            while (it.hasNext()) {
                s sVar = (s) it.next();
                sVar.getClass();
                sVar.f15041a.f15043b.a((IDisplayFrame) displayFrame);
            }
            this.f14983b.f15033r = this.f14982a.getViewHierarchy();
        }
        return r.f2055a;
    }
}
