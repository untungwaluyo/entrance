package com.microsoft.clarity.g;

import A3.u;
import I7.o;
import V3.b;
import V7.a;
import V7.l;
import android.content.Context;
import com.microsoft.clarity.i.C0760l;
import com.microsoft.clarity.m.s;
import com.microsoft.clarity.m.v;
import com.microsoft.clarity.models.MaskingMode;
import com.microsoft.clarity.models.display.DisplayFrame;
import com.microsoft.clarity.models.display.commands.ClipRect;
import com.microsoft.clarity.models.display.commands.DisplayCommand;
import com.microsoft.clarity.models.display.commands.PaintableCommand;
import com.microsoft.clarity.models.display.paints.Paint;
import com.microsoft.clarity.models.viewhierarchy.WebViewData;
import com.microsoft.clarity.q.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.k;

public final class L {

    /* renamed from: a  reason: collision with root package name */
    public final G f14759a;

    /* renamed from: b  reason: collision with root package name */
    public final v f14760b;

    /* renamed from: c  reason: collision with root package name */
    public final LinkedBlockingQueue f14761c = new LinkedBlockingQueue();

    /* renamed from: d  reason: collision with root package name */
    public String f14762d;

    /* renamed from: e  reason: collision with root package name */
    public final f0 f14763e;

    public L(Context context, MaskingMode maskingMode, s sVar, e0 e0Var, C0760l lVar) {
        k.f(context, "context");
        k.f(maskingMode, "maskingMode");
        k.f(sVar, "skiaParserFactory");
        k.f(e0Var, "typefaceCollection");
        k.f(lVar, "errorCallback");
        this.f14759a = new G(maskingMode, e0Var);
        this.f14760b = new v(sVar, new K(lVar));
        a();
        this.f14763e = new f0(context, maskingMode);
    }

    public static final void a(L l5, DisplayFrame displayFrame) {
        l5.getClass();
        List<DisplayCommand> commands = displayFrame.getCommands();
        ArrayList arrayList = new ArrayList();
        for (T next : commands) {
            if (next instanceof ClipRect) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next2 = it.next();
            ClipRect clipRect = (ClipRect) next2;
            k.f(clipRect, "clipRect");
            if (((int) clipRect.getRect().getRight()) == 999997 && ((int) clipRect.getRect().getBottom()) == 999997) {
                arrayList2.add(next2);
            }
        }
        ArrayList arrayList3 = new ArrayList(o.L(arrayList2));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Long.valueOf((long) ((ClipRect) it2.next()).getRect().getLeft()));
        }
        for (WebViewData next3 : displayFrame.getViewHierarchy().getWebViewsData()) {
            if (arrayList3.contains(Long.valueOf(next3.getRenderNodeId()))) {
                next3.setFoundInDisplayList(true);
            }
        }
    }

    public static final void b(L l5, DisplayFrame displayFrame) {
        l5.getClass();
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Paint next : displayFrame.getPaints()) {
            int hashCode = next.hashCode();
            if (!linkedHashMap.containsKey(Integer.valueOf(hashCode))) {
                arrayList.add(next);
                linkedHashMap.put(Integer.valueOf(hashCode), Integer.valueOf(b.s(arrayList)));
            }
        }
        List<DisplayCommand> commands = displayFrame.getCommands();
        ArrayList arrayList2 = new ArrayList();
        for (T next2 : commands) {
            if (next2 instanceof PaintableCommand) {
                arrayList2.add(next2);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            PaintableCommand paintableCommand = (PaintableCommand) it.next();
            Integer paintIndex = paintableCommand.getPaintIndex();
            if (paintIndex != null) {
                Object obj = linkedHashMap.get(Integer.valueOf(displayFrame.getPaints().get(paintIndex.intValue()).hashCode()));
                k.c(obj);
                paintableCommand.setPaintIndex((Integer) obj);
            }
        }
        displayFrame.setPaints(arrayList);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x005f, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0060, code lost:
        w.C1807a.d(r3, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0063, code lost:
        throw r9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.microsoft.clarity.models.observers.FramePicture r8, com.microsoft.clarity.i.C0755g r9) {
        /*
            r7 = this;
            r0 = 0
            r1 = 1
            java.lang.String r2 = "framePicture"
            kotlin.jvm.internal.k.f(r8, r2)
            java.lang.String r2 = "callback"
            kotlin.jvm.internal.k.f(r9, r2)
            android.graphics.Picture r2 = r8.getPicture()
            r2.endRecording()
            java.io.PipedInputStream r2 = new java.io.PipedInputStream
            r3 = 1048576(0x100000, float:1.469368E-39)
            r2.<init>(r3)
            java.io.PipedOutputStream r3 = new java.io.PipedOutputStream
            r3.<init>(r2)
            com.microsoft.clarity.g.H r4 = new com.microsoft.clarity.g.H
            r4.<init>(r8, r2, r9)
            java.util.concurrent.LinkedBlockingQueue r9 = r7.f14761c
            r9.add(r4)
            java.util.HashMap r9 = com.microsoft.clarity.q.p.f15429a     // Catch:{ all -> 0x0040 }
            java.lang.String r9 = "android.graphics.Picture"
            java.lang.String r2 = "writeToStream"
            java.lang.Class[] r5 = new java.lang.Class[r1]     // Catch:{ all -> 0x0040 }
            java.lang.Class<java.io.OutputStream> r6 = java.io.OutputStream.class
            r5[r0] = r6     // Catch:{ all -> 0x0040 }
            com.microsoft.clarity.q.n r6 = new com.microsoft.clarity.q.n     // Catch:{ all -> 0x0040 }
            r6.<init>(r9, r2, r5)     // Catch:{ all -> 0x0040 }
            r9 = 0
            java.lang.Object r2 = r6.invoke()     // Catch:{ Exception -> 0x0042 }
            goto L_0x0043
        L_0x0040:
            r8 = move-exception
            goto L_0x005e
        L_0x0042:
            r2 = r9
        L_0x0043:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0040 }
            if (r2 == 0) goto L_0x0052
            android.graphics.Picture r8 = r8.getPicture()     // Catch:{ all -> 0x0040 }
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch:{ all -> 0x0040 }
            r1[r0] = r3     // Catch:{ all -> 0x0040 }
            r2.invoke(r8, r1)     // Catch:{ all -> 0x0040 }
        L_0x0052:
            r3.flush()     // Catch:{ all -> 0x0040 }
            w.C1807a.d(r3, r9)
            java.util.concurrent.CountDownLatch r8 = r4.f14754d
            r8.await()
            return
        L_0x005e:
            throw r8     // Catch:{ all -> 0x005f }
        L_0x005f:
            r9 = move-exception
            w.C1807a.d(r3, r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.g.L.a(com.microsoft.clarity.models.observers.FramePicture, com.microsoft.clarity.i.g):void");
    }

    public final void a() {
        new Thread(new u((Object) this, 23)).start();
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [kotlin.jvm.internal.t, java.lang.Object] */
    public static final void a(L l5) {
        k.f(l5, "this$0");
        while (true) {
            ? obj = new Object();
            g.a((a) new I(l5, obj), (l) null, (a) new J(obj), 6);
        }
    }
}
