package com.microsoft.clarity.g;

import I7.n;
import I7.o;
import android.content.Context;
import com.microsoft.clarity.c.a;
import com.microsoft.clarity.models.MaskingMode;
import com.microsoft.clarity.models.observers.FramePicture;
import com.microsoft.clarity.q.l;
import com.microsoft.clarity.q.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.k;

public final class f0 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14832a;

    /* renamed from: b  reason: collision with root package name */
    public final MaskingMode f14833b;

    /* renamed from: c  reason: collision with root package name */
    public final LinkedHashMap f14834c = new LinkedHashMap();

    /* renamed from: d  reason: collision with root package name */
    public final Object f14835d = new Object();

    public f0(Context context, MaskingMode maskingMode) {
        k.f(context, "context");
        k.f(maskingMode, "maskingMode");
        this.f14832a = context;
        this.f14833b = maskingMode;
    }

    public final void a(FramePicture framePicture) {
        k.f(framePicture, "framePicture");
        synchronized (this.f14835d) {
            C c9 = new C(framePicture.getViewHierarchy().getRoot().isMasked(), this.f14833b, framePicture.getViewHierarchy().getMaskedViewRenderNodeIds(), framePicture.getViewHierarchy().getUnmaskedViewRenderNodeIds());
            a(framePicture.getViewHierarchy().getRoot(), c9);
            if (c9.f14738d.size() != 1) {
                throw new a("Masking failed due to imbalanced boundaries! Mask stack size: " + c9.f14738d.size());
            } else if (this.f14834c.size() >= 5000) {
                l.e("Clearing view entry name cache");
                this.f14834c.clear();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0097 A[LOOP:0: B:18:0x0091->B:20:0x0097, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00d6 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00d7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.microsoft.clarity.models.viewhierarchy.ViewNode r5, com.microsoft.clarity.g.C r6) {
        /*
            r4 = this;
            int r0 = r5.getId()
            r1 = -1
            if (r0 == r1) goto L_0x0035
            java.util.LinkedHashMap r0 = r4.f14834c
            int r1 = r5.getId()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r2 = r0.get(r1)
            if (r2 != 0) goto L_0x0030
            android.content.Context r2 = r4.f14832a     // Catch:{ Exception -> 0x002b }
            android.content.res.Resources r2 = r2.getResources()     // Catch:{ Exception -> 0x002b }
            int r3 = r5.getId()     // Catch:{ Exception -> 0x002b }
            java.lang.String r2 = r2.getResourceEntryName(r3)     // Catch:{ Exception -> 0x002b }
            java.lang.String r3 = "context.resources.getResourceEntryName(node.id)"
            kotlin.jvm.internal.k.e(r2, r3)     // Catch:{ Exception -> 0x002b }
            goto L_0x002d
        L_0x002b:
            java.lang.String r2 = ""
        L_0x002d:
            r0.put(r1, r2)
        L_0x0030:
            java.lang.String r2 = (java.lang.String) r2
            r5.setIdEntryName(r2)
        L_0x0035:
            long r0 = r5.getRenderNodeId()
            int r1 = (int) r0
            java.util.Set r0 = r6.f14736b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L_0x004e
            java.util.List r0 = r6.f14738d
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r0.add(r2)
            goto L_0x0061
        L_0x004e:
            java.util.Set r0 = r6.f14737c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L_0x006a
            java.util.List r0 = r6.f14738d
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.add(r2)
        L_0x0061:
            java.util.ArrayList r0 = r6.f14739e
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r0.add(r2)
        L_0x006a:
            java.lang.String r0 = r5.getText()
            java.lang.String r0 = a((java.lang.String) r0, (com.microsoft.clarity.g.C) r6)
            r5.setText(r0)
            java.lang.String r0 = r5.getContentDescription()
            java.lang.String r0 = a((java.lang.String) r0, (com.microsoft.clarity.g.C) r6)
            r5.setContentDescription(r0)
            java.util.List r5 = r5.getChildren()
            java.util.ArrayList r0 = new java.util.ArrayList
            int r2 = I7.o.L(r5)
            r0.<init>(r2)
            java.util.Iterator r5 = r5.iterator()
        L_0x0091:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L_0x00a6
            java.lang.Object r2 = r5.next()
            com.microsoft.clarity.models.viewhierarchy.ViewNode r2 = (com.microsoft.clarity.models.viewhierarchy.ViewNode) r2
            r4.a((com.microsoft.clarity.models.viewhierarchy.ViewNode) r2, (com.microsoft.clarity.g.C) r6)
            H7.r r2 = H7.r.f2055a
            r0.add(r2)
            goto L_0x0091
        L_0x00a6:
            java.util.ArrayList r5 = r6.f14739e
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L_0x00ce
            java.util.ArrayList r5 = r6.f14739e
            java.lang.Object r5 = I7.n.c0(r5)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            if (r5 != r1) goto L_0x00ce
            java.util.ArrayList r5 = r6.f14739e
            int r0 = V3.b.s(r5)
            r5.remove(r0)
            java.util.List r5 = r6.f14738d
            int r0 = V3.b.s(r5)
            r5.remove(r0)
        L_0x00ce:
            java.util.List r5 = r6.f14738d
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L_0x00d7
            return
        L_0x00d7:
            com.microsoft.clarity.c.a r5 = new com.microsoft.clarity.c.a
            java.lang.String r6 = "Masking failed due to imbalanced boundaries (empty mask stack)!"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.g.f0.a(com.microsoft.clarity.models.viewhierarchy.ViewNode, com.microsoft.clarity.g.C):void");
    }

    public static String a(String str, C c9) {
        if (d8.l.N(str)) {
            return "";
        }
        if (((Boolean) n.c0(c9.f14738d)).booleanValue()) {
            return "*";
        }
        if (c9.f14735a != MaskingMode.Balanced || c9.f14738d.size() != 1) {
            return str;
        }
        List<String> X2 = d8.l.X(str, new String[]{" "}, 6);
        ArrayList arrayList = new ArrayList(o.L(X2));
        for (String length : X2) {
            arrayList.add(Integer.valueOf(length.length()));
        }
        Iterator it = arrayList.iterator();
        double d9 = 0.0d;
        int i6 = 0;
        while (it.hasNext()) {
            d9 += (double) ((Number) it.next()).intValue();
            i6++;
            if (i6 < 0) {
                throw new ArithmeticException("Count overflow has happened.");
            }
        }
        String b02 = n.b0(X2, " ", (String) null, (String) null, new w((int) (i6 == 0 ? Double.NaN : d9 / ((double) i6))), 30);
        k.f(b02, "text");
        ArrayList arrayList2 = new ArrayList(b02.length());
        for (int i9 = 0; i9 < b02.length(); i9++) {
            char charAt = b02.charAt(i9);
            if (Character.isDigit(charAt)) {
                charAt = '*';
            }
            arrayList2.add(Character.valueOf(charAt));
        }
        return n.b0(arrayList2, "", (String) null, (String) null, (V7.l) null, 62);
    }
}
