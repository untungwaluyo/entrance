package com.microsoft.clarity.i;

import V7.a;
import V7.l;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.microsoft.clarity.ClarityConfig;
import com.microsoft.clarity.g.C0725b;
import com.microsoft.clarity.g.C0729f;
import com.microsoft.clarity.g.C0736m;
import com.microsoft.clarity.g.C0737n;
import com.microsoft.clarity.g.C0741s;
import com.microsoft.clarity.g.C0742t;
import com.microsoft.clarity.g.C0746x;
import com.microsoft.clarity.g.D;
import com.microsoft.clarity.g.b0;
import com.microsoft.clarity.g.e0;
import com.microsoft.clarity.k.C0763b;
import com.microsoft.clarity.k.C0765d;
import com.microsoft.clarity.k.C0766e;
import com.microsoft.clarity.k.C0767f;
import com.microsoft.clarity.k.L;
import com.microsoft.clarity.k.n;
import com.microsoft.clarity.k.x;
import com.microsoft.clarity.l.b;
import com.microsoft.clarity.m.s;
import com.microsoft.clarity.models.DynamicConfig;
import com.microsoft.clarity.models.LogLevel;
import com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent;
import com.microsoft.clarity.models.ingest.analytics.ClickEvent;
import com.microsoft.clarity.models.ingest.analytics.VisibilityEvent;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import com.microsoft.clarity.models.observers.UserInteraction;
import com.microsoft.clarity.models.telemetry.ErrorType;
import com.microsoft.clarity.models.viewhierarchy.ViewHierarchy;
import com.microsoft.clarity.models.viewhierarchy.ViewNode;
import com.microsoft.clarity.q.g;
import io.sentry.android.core.Z;
import io.sentry.android.replay.capture.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Timer;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.k;

public final class r implements b {

    /* renamed from: A  reason: collision with root package name */
    public final Object f15013A;

    /* renamed from: B  reason: collision with root package name */
    public boolean f15014B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f15015C;

    /* renamed from: D  reason: collision with root package name */
    public l f15016D;

    /* renamed from: a  reason: collision with root package name */
    public final Context f15017a;

    /* renamed from: b  reason: collision with root package name */
    public final ClarityConfig f15018b;

    /* renamed from: c  reason: collision with root package name */
    public final DynamicConfig f15019c;

    /* renamed from: d  reason: collision with root package name */
    public final C0767f f15020d;

    /* renamed from: e  reason: collision with root package name */
    public final x f15021e;

    /* renamed from: f  reason: collision with root package name */
    public final C0766e f15022f;

    /* renamed from: g  reason: collision with root package name */
    public final L f15023g;

    /* renamed from: h  reason: collision with root package name */
    public final C0765d f15024h;

    /* renamed from: i  reason: collision with root package name */
    public final b0 f15025i;
    public final D j;

    /* renamed from: k  reason: collision with root package name */
    public final C0742t f15026k;

    /* renamed from: l  reason: collision with root package name */
    public Integer f15027l;

    /* renamed from: m  reason: collision with root package name */
    public final ArrayList f15028m;

    /* renamed from: n  reason: collision with root package name */
    public final C0741s f15029n;

    /* renamed from: o  reason: collision with root package name */
    public final LinkedBlockingQueue f15030o;

    /* renamed from: p  reason: collision with root package name */
    public final com.microsoft.clarity.g.L f15031p;

    /* renamed from: q  reason: collision with root package name */
    public final C0729f f15032q;

    /* renamed from: r  reason: collision with root package name */
    public ViewHierarchy f15033r;

    /* renamed from: s  reason: collision with root package name */
    public final Handler f15034s;

    /* renamed from: t  reason: collision with root package name */
    public final LinkedHashMap f15035t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f15036u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f15037v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f15038w;
    public boolean x;

    /* renamed from: y  reason: collision with root package name */
    public ScreenMetadata f15039y;

    /* renamed from: z  reason: collision with root package name */
    public String f15040z;

    public r(Context context, ClarityConfig clarityConfig, DynamicConfig dynamicConfig, s sVar, C0767f fVar, x xVar, C0766e eVar, L l5, C0765d dVar, b0 b0Var, D d9, e0 e0Var, C0746x xVar2, C0742t tVar) {
        k.f(context, "context");
        k.f(clarityConfig, "config");
        k.f(dynamicConfig, "dynamicConfig");
        k.f(sVar, "skiaParserFactory");
        k.f(fVar, "lifecycleObserver");
        k.f(xVar, "userInteractionObserver");
        k.f(eVar, "crashObserver");
        k.f(dVar, "connectivityChangeObserver");
        k.f(b0Var, "telemetryTracker");
        k.f(d9, "memoryTracker");
        k.f(e0Var, "typefaceCollection");
        k.f(xVar2, "hardwareBitmapCache");
        k.f(tVar, "e2ETestHelper");
        this.f15017a = context;
        this.f15018b = clarityConfig;
        this.f15019c = dynamicConfig;
        this.f15020d = fVar;
        this.f15021e = xVar;
        this.f15022f = eVar;
        this.f15023g = l5;
        this.f15024h = dVar;
        this.f15025i = b0Var;
        this.j = d9;
        this.f15026k = tVar;
        com.microsoft.clarity.q.l.d("Register callback.");
        ((n) fVar).f15115b.add(this);
        C0749a aVar = new C0749a(this);
        com.microsoft.clarity.q.l.d("Register callback.");
        xVar.f15153a.add(aVar);
        if (l5 != null) {
            l5.f15073b.add(new C0750b(this));
        }
        C0751c cVar = new C0751c(this);
        com.microsoft.clarity.q.l.d("Register callback.");
        n nVar = (n) dVar.f15089a;
        nVar.getClass();
        com.microsoft.clarity.q.l.d("Register callback.");
        nVar.f15115b.add(dVar);
        dVar.f15090b.add(cVar);
        C0752d dVar2 = new C0752d(this);
        com.microsoft.clarity.q.l.d("Register callback.");
        eVar.f15098a.add(dVar2);
        this.f15028m = new ArrayList();
        this.f15029n = new C0741s(context, clarityConfig, xVar2, dynamicConfig, new C0759k(this));
        this.f15030o = new LinkedBlockingQueue();
        this.f15031p = new com.microsoft.clarity.g.L(context, dynamicConfig.getMaskingMode(), sVar, e0Var, new C0760l(this));
        this.f15032q = new C0729f(new C0754f(this));
        a();
        this.f15034s = new Handler(Looper.getMainLooper());
        this.f15035t = new LinkedHashMap();
        this.f15013A = new Object();
        this.f15014B = true;
    }

    public final void a(Exception exc, ErrorType errorType) {
        k.f(exc, "exception");
        k.f(errorType, "errorType");
    }

    public final void b() {
        if (!this.f15037v) {
            this.f15021e.f15156d = true;
            L l5 = this.f15023g;
            if (l5 != null) {
                l5.f15085o = true;
                l5.a(l5.f15075d);
            }
            this.f15022f.f15100c = true;
            C0765d dVar = this.f15024h;
            synchronized (dVar.f15097i) {
                dVar.f15091c = true;
            }
            this.f15037v = true;
            com.microsoft.clarity.q.l.e("Capturing events is paused!");
        }
    }

    public final void c() {
        if (!this.f15036u && !this.f15038w && !this.x && this.f15037v) {
            this.f15021e.f15156d = false;
            L l5 = this.f15023g;
            if (l5 != null) {
                l5.f15085o = false;
            }
            this.f15022f.f15100c = false;
            C0765d dVar = this.f15024h;
            synchronized (dVar.f15097i) {
                try {
                    if (!dVar.f15095g) {
                        dVar.f15093e = new Timer();
                        C0763b bVar = new C0763b(dVar);
                        dVar.f15096h = bVar;
                        dVar.f15093e.schedule(bVar, 0, 10000);
                        dVar.f15094f = null;
                        dVar.f15095g = true;
                    }
                    dVar.f15091c = false;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f15037v = false;
            com.microsoft.clarity.q.l.d("Capturing events is resumed!");
        }
    }

    public final void onActivityDestroyed(Activity activity) {
        k.f(activity, "activity");
        C0741s sVar = this.f15029n;
        I7.n.h0(sVar.f14895g, C0736m.f14876a);
        I7.n.h0(sVar.f14896h, C0737n.f14886a);
    }

    public final void onActivityPaused(Activity activity) {
        k.f(activity, "activity");
        LogLevel logLevel = com.microsoft.clarity.q.l.f15423a;
        com.microsoft.clarity.q.l.b("Unregister frame capture task for " + activity + '.');
        int hashCode = activity.hashCode();
        if (this.f15035t.containsKey(Integer.valueOf(hashCode))) {
            Handler handler = this.f15034s;
            Object obj = this.f15035t.get(Integer.valueOf(hashCode));
            k.c(obj);
            handler.removeCallbacks((Runnable) obj);
            this.f15035t.remove(Integer.valueOf(hashCode));
        }
        ScreenMetadata screenMetadata = this.f15039y;
        if (screenMetadata != null) {
            this.f15030o.add(new UserInteraction(new VisibilityEvent(System.currentTimeMillis(), ScreenMetadata.Companion.create(activity, screenMetadata.getName()), "hidden")));
        }
    }

    public final void onActivityResumed(Activity activity) {
        k.f(activity, "activity");
        this.f15027l = Integer.valueOf(activity.hashCode());
        LogLevel logLevel = com.microsoft.clarity.q.l.f15423a;
        com.microsoft.clarity.q.l.b("Register frame capture task for " + activity + '.');
        int hashCode = activity.hashCode();
        LinkedHashMap linkedHashMap = this.f15035t;
        Integer valueOf = Integer.valueOf(hashCode);
        q qVar = new q(this, hashCode, activity);
        qVar.run();
        linkedHashMap.put(valueOf, qVar);
        this.f15034s.post(new f(this, activity, 11));
    }

    public static final void a(r rVar, AnalyticsEvent analyticsEvent) {
        rVar.getClass();
        if (analyticsEvent instanceof ClickEvent) {
            C0729f fVar = rVar.f15032q;
            ClickEvent clickEvent = (ClickEvent) analyticsEvent;
            ViewHierarchy viewHierarchy = rVar.f15033r;
            fVar.getClass();
            k.f(clickEvent, "event");
            if (viewHierarchy == null) {
                try {
                    com.microsoft.clarity.q.l.e("Null view hierarchy for click correlation (" + clickEvent + ").");
                } catch (Exception e9) {
                    fVar.f14831a.invoke(e9, ErrorType.ViewHierarchyClickCorrelation);
                }
            } else {
                ViewNode root = viewHierarchy.getRoot();
                if (root.getRenderNodeId() != clickEvent.getRootViewUniqueDrawingId()) {
                    root = null;
                }
                if (root == null) {
                    List<ViewNode> children = viewHierarchy.getRoot().getChildren();
                    ListIterator<ViewNode> listIterator = children.listIterator(children.size());
                    while (listIterator.hasPrevious()) {
                        ViewNode previous = listIterator.previous();
                        ViewNode viewNode = previous;
                        if (viewNode.isRoot() && viewNode.getRenderNodeId() == clickEvent.getRootViewUniqueDrawingId()) {
                            root = previous;
                        }
                    }
                    throw new NoSuchElementException("List contains no element matching the predicate.");
                }
                C0725b a3 = C0729f.a(root, clickEvent, 0);
                if (!k.a(root, viewHierarchy.getRoot())) {
                    a3.a(viewHierarchy.getRoot().getType(), viewHierarchy.getRoot().getId(), 0);
                }
                if (a3.f14808a.getIgnoreClicks()) {
                    LogLevel logLevel = com.microsoft.clarity.q.l.f15423a;
                    com.microsoft.clarity.q.l.b("Click event has been ignored (" + clickEvent + ").");
                    return;
                }
                clickEvent.setViewId(a3.f14808a.getId());
                clickEvent.setNodeSelector(I7.n.b0(a3.f14810c, "", (String) null, (String) null, (l) null, 62));
                String text = a3.f14808a.getText();
                if (text.length() == 0) {
                    text = C0729f.a(a3.f14808a);
                }
                if (text.length() == 0) {
                    text = a3.f14808a.getContentDescription();
                }
                clickEvent.setText(text);
                clickEvent.setReaction(!a3.f14809b);
                float f9 = (float) 32767;
                clickEvent.setRelativeX((int) Math.max((float) Math.floor((double) (((clickEvent.getAbsX() - ((float) a3.f14808a.getX())) / ((float) a3.f14808a.getWidth())) * f9)), 0.0f));
                clickEvent.setRelativeY((int) Math.max((float) Math.floor((double) (((clickEvent.getAbsY() - ((float) a3.f14808a.getY())) / ((float) a3.f14808a.getHeight())) * f9)), 0.0f));
                LogLevel logLevel2 = com.microsoft.clarity.q.l.f15423a;
                com.microsoft.clarity.q.l.b("Click event has been correlated (" + clickEvent + ").");
            }
        }
        Iterator it = rVar.f15028m.iterator();
        while (it.hasNext()) {
            s sVar = (s) it.next();
            sVar.getClass();
            k.f(analyticsEvent, "event");
            sVar.f15041a.f15043b.a(analyticsEvent);
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [kotlin.jvm.internal.t, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v0, types: [kotlin.jvm.internal.t, java.lang.Object] */
    public static final void b(r rVar) {
        k.f(rVar, "this$0");
        while (true) {
            C0742t tVar = rVar.f15026k;
            ? obj = new Object();
            ? obj2 = new Object();
            obj2.f20330a = ErrorType.EventProcessing;
            g.a((a) new C0757i(rVar, obj2, obj, tVar), (l) new C0758j(rVar, obj2, obj), (a) null, 10);
        }
    }

    public final void a(boolean z9) {
        synchronized (this.f15013A) {
            this.f15014B = z9;
        }
    }

    public static final boolean a(r rVar) {
        boolean z9;
        synchronized (rVar.f15013A) {
            z9 = rVar.f15014B;
        }
        return z9;
    }

    public final void a(l lVar) {
        this.f15034s.post(new f(this, lVar, 12));
    }

    public static final void a(r rVar, l lVar) {
        k.f(rVar, "this$0");
        rVar.f15015C = true;
        rVar.f15016D = lVar;
    }

    public static final void a(r rVar, Exception exc, ErrorType errorType) {
        Iterator it = rVar.f15028m.iterator();
        while (it.hasNext()) {
            ((s) it.next()).a(exc, errorType);
        }
    }

    public final void a() {
        new Thread(new Z(this, 10)).start();
    }

    public static final void a(r rVar, Activity activity) {
        k.f(rVar, "this$0");
        k.f(activity, "$activity");
        rVar.f15030o.add(new UserInteraction(new VisibilityEvent(System.currentTimeMillis(), ScreenMetadata.Companion.create(activity, rVar.f15040z), "visible")));
    }
}
