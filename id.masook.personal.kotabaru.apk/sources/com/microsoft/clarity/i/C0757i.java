package com.microsoft.clarity.i;

import H7.r;
import I7.o;
import V7.a;
import com.microsoft.clarity.g.C0742t;
import com.microsoft.clarity.models.LogLevel;
import com.microsoft.clarity.models.display.DisallowedScreenDisplayFrame;
import com.microsoft.clarity.models.display.IDisplayFrame;
import com.microsoft.clarity.models.ingest.WebViewAnalyticsEvent;
import com.microsoft.clarity.models.ingest.WebViewMutationEvent;
import com.microsoft.clarity.models.observers.ErrorDisplayFrame;
import com.microsoft.clarity.models.observers.FramePicture;
import com.microsoft.clarity.models.observers.NetworkDisconnectedEvent;
import com.microsoft.clarity.models.observers.ObservedEvent;
import com.microsoft.clarity.models.observers.ObservedWebViewEvent;
import com.microsoft.clarity.models.observers.SerializedWebViewEvent;
import com.microsoft.clarity.models.observers.UserInteraction;
import com.microsoft.clarity.models.telemetry.ErrorType;
import com.microsoft.clarity.q.x;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.t;

/* renamed from: com.microsoft.clarity.i.i  reason: case insensitive filesystem */
public final class C0757i extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f14987a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ t f14988b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ t f14989c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0742t f14990d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0757i(r rVar, t tVar, t tVar2, C0742t tVar3) {
        super(0);
        this.f14987a = rVar;
        this.f14988b = tVar;
        this.f14989c = tVar2;
        this.f14990d = tVar3;
    }

    public final Object invoke() {
        ObservedEvent observedEvent = (ObservedEvent) this.f14987a.f15030o.take();
        LogLevel logLevel = com.microsoft.clarity.q.l.f15423a;
        com.microsoft.clarity.q.l.b("Queue size: " + this.f14987a.f15030o.size() + '.');
        boolean z9 = observedEvent instanceof FramePicture;
        r rVar = r.f2055a;
        if (z9) {
            this.f14988b.f20330a = ErrorType.PictureProcessing;
            t tVar = this.f14989c;
            k.e(observedEvent, "event");
            tVar.f20330a = observedEvent;
            r rVar2 = this.f14987a;
            x.a("Clarity_ProcessPicture", rVar2.f15025i, new C0756h(this.f14990d, rVar2, (FramePicture) observedEvent));
        } else if (observedEvent instanceof UserInteraction) {
            this.f14988b.f20330a = ErrorType.UserInteractionProcessing;
            r.a(this.f14987a, ((UserInteraction) observedEvent).getAnalyticsEvent());
        } else if (observedEvent instanceof ObservedWebViewEvent) {
            r rVar3 = this.f14987a;
            k.e(observedEvent, "event");
            ObservedWebViewEvent observedWebViewEvent = (ObservedWebViewEvent) observedEvent;
            rVar3.getClass();
            if (!(observedWebViewEvent instanceof SerializedWebViewEvent) || !((SerializedWebViewEvent) observedWebViewEvent).isAnalyticsEvent()) {
                WebViewMutationEvent webViewMutationEvent = new WebViewMutationEvent(observedWebViewEvent.getTimestamp(), observedWebViewEvent.getData(), observedWebViewEvent.getWebViewHashCode(), observedWebViewEvent.getScreenMetadata(), observedWebViewEvent.getType(), observedWebViewEvent.getPageUrl());
                ArrayList arrayList = rVar3.f15028m;
                ArrayList arrayList2 = new ArrayList(o.L(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    s sVar = (s) it.next();
                    sVar.getClass();
                    sVar.f15041a.f15043b.a(webViewMutationEvent);
                    arrayList2.add(rVar);
                }
            } else {
                WebViewAnalyticsEvent webViewAnalyticsEvent = new WebViewAnalyticsEvent(observedWebViewEvent.getTimestamp(), observedWebViewEvent.getData(), observedWebViewEvent.getWebViewHashCode(), observedWebViewEvent.getScreenMetadata(), observedWebViewEvent.getType());
                ArrayList arrayList3 = rVar3.f15028m;
                ArrayList arrayList4 = new ArrayList(o.L(arrayList3));
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    s sVar2 = (s) it2.next();
                    sVar2.getClass();
                    sVar2.f15041a.f15043b.a(webViewAnalyticsEvent);
                    arrayList4.add(rVar);
                }
            }
        } else if (observedEvent instanceof ErrorDisplayFrame) {
            r rVar4 = this.f14987a;
            k.e(observedEvent, "event");
            ErrorDisplayFrame errorDisplayFrame = (ErrorDisplayFrame) observedEvent;
            Iterator it3 = rVar4.f15028m.iterator();
            while (it3.hasNext()) {
                s sVar3 = (s) it3.next();
                sVar3.getClass();
                k.f(errorDisplayFrame, "errorDisplayFrame");
                sVar3.f15041a.f15043b.a(errorDisplayFrame);
            }
        } else if (observedEvent instanceof DisallowedScreenDisplayFrame) {
            r rVar5 = this.f14987a;
            k.e(observedEvent, "event");
            IDisplayFrame iDisplayFrame = (IDisplayFrame) observedEvent;
            Iterator it4 = rVar5.f15028m.iterator();
            while (it4.hasNext()) {
                s sVar4 = (s) it4.next();
                sVar4.getClass();
                k.f(iDisplayFrame, "frame");
                sVar4.f15041a.f15043b.a(iDisplayFrame);
            }
        } else if (observedEvent instanceof NetworkDisconnectedEvent) {
            Iterator it5 = this.f14987a.f15028m.iterator();
            while (it5.hasNext()) {
                ((s) it5.next()).f15041a.f15043b.d();
            }
        }
        return rVar;
    }
}
