package io.sentry.android.core.internal.gestures;

import android.content.res.Resources;
import android.view.View;

public abstract class h {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f18479a = new int[2];

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00ba, code lost:
        if (android.widget.ScrollView.class.isAssignableFrom(r2.getClass()) != false) goto L_0x00bc;
     */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00c7 A[SYNTHETIC, Splitter:B:47:0x00c7] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00d8  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00e3 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static io.sentry.internal.gestures.b a(io.sentry.android.core.SentryAndroidOptions r10, android.view.View r11, float r12, float r13, io.sentry.internal.gestures.a r14) {
        /*
            java.util.List r10 = r10.getGestureTargetLocators()
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            r0.add(r11)
            r11 = 0
            r1 = r11
        L_0x000e:
            int r2 = r0.size()
            if (r2 <= 0) goto L_0x00e7
            java.lang.Object r2 = r0.poll()
            android.view.View r2 = (android.view.View) r2
            if (r2 != 0) goto L_0x001d
            goto L_0x000e
        L_0x001d:
            int[] r3 = f18479a
            r2.getLocationOnScreen(r3)
            r4 = 0
            r5 = r3[r4]
            r6 = 1
            r3 = r3[r6]
            int r7 = r2.getWidth()
            int r8 = r2.getHeight()
            float r9 = (float) r5
            int r9 = (r12 > r9 ? 1 : (r12 == r9 ? 0 : -1))
            if (r9 < 0) goto L_0x000e
            int r5 = r5 + r7
            float r5 = (float) r5
            int r5 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r5 > 0) goto L_0x000e
            float r5 = (float) r3
            int r5 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            if (r5 < 0) goto L_0x000e
            int r3 = r3 + r8
            float r3 = (float) r3
            int r3 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
            if (r3 > 0) goto L_0x000e
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L_0x005e
            r3 = r2
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            r5 = 0
        L_0x004e:
            int r7 = r3.getChildCount()
            if (r5 >= r7) goto L_0x005e
            android.view.View r7 = r3.getChildAt(r5)
            r0.add(r7)
            int r5 = r5 + 1
            goto L_0x004e
        L_0x005e:
            r3 = 0
        L_0x005f:
            int r5 = r10.size()
            if (r3 >= r5) goto L_0x000e
            java.lang.Object r5 = r10.get(r3)
            io.sentry.android.core.internal.gestures.a r5 = (io.sentry.android.core.internal.gestures.a) r5
            r5.getClass()
            io.sentry.internal.gestures.a r7 = io.sentry.internal.gestures.a.CLICKABLE
            if (r14 != r7) goto L_0x008e
            boolean r7 = r2.isClickable()
            if (r7 == 0) goto L_0x008e
            int r7 = r2.getVisibility()
            if (r7 != 0) goto L_0x008e
            java.lang.String r5 = b(r2)     // Catch:{ NotFoundException -> 0x008c }
            java.lang.String r7 = B8.g.h(r2)     // Catch:{ NotFoundException -> 0x008c }
            io.sentry.internal.gestures.b r8 = new io.sentry.internal.gestures.b     // Catch:{ NotFoundException -> 0x008c }
            r8.<init>(r2, r7, r5)     // Catch:{ NotFoundException -> 0x008c }
            goto L_0x00d6
        L_0x008c:
            goto L_0x00d5
        L_0x008e:
            io.sentry.internal.gestures.a r7 = io.sentry.internal.gestures.a.SCROLLABLE
            if (r14 != r7) goto L_0x00d5
            boolean r5 = r5.f18461a
            if (r5 != 0) goto L_0x0098
            r5 = 0
            goto L_0x00a2
        L_0x0098:
            java.lang.Class r5 = r2.getClass()
            java.lang.Class<androidx.core.view.ScrollingView> r7 = androidx.core.view.ScrollingView.class
            boolean r5 = r7.isAssignableFrom(r5)
        L_0x00a2:
            if (r5 != 0) goto L_0x00bc
            java.lang.Class r5 = r2.getClass()
            java.lang.Class<android.widget.AbsListView> r7 = android.widget.AbsListView.class
            boolean r5 = r7.isAssignableFrom(r5)
            if (r5 != 0) goto L_0x00bc
            java.lang.Class r5 = r2.getClass()
            java.lang.Class<android.widget.ScrollView> r7 = android.widget.ScrollView.class
            boolean r5 = r7.isAssignableFrom(r5)
            if (r5 == 0) goto L_0x00c4
        L_0x00bc:
            int r5 = r2.getVisibility()
            if (r5 != 0) goto L_0x00c4
            r5 = 1
            goto L_0x00c5
        L_0x00c4:
            r5 = 0
        L_0x00c5:
            if (r5 == 0) goto L_0x00d5
            java.lang.String r5 = b(r2)     // Catch:{ NotFoundException -> 0x008c }
            java.lang.String r7 = B8.g.h(r2)     // Catch:{ NotFoundException -> 0x008c }
            io.sentry.internal.gestures.b r8 = new io.sentry.internal.gestures.b     // Catch:{ NotFoundException -> 0x008c }
            r8.<init>(r2, r7, r5)     // Catch:{ NotFoundException -> 0x008c }
            goto L_0x00d6
        L_0x00d5:
            r8 = r11
        L_0x00d6:
            if (r8 == 0) goto L_0x00e3
            io.sentry.internal.gestures.a r5 = io.sentry.internal.gestures.a.CLICKABLE
            if (r14 != r5) goto L_0x00de
            r1 = r8
            goto L_0x00e3
        L_0x00de:
            io.sentry.internal.gestures.a r5 = io.sentry.internal.gestures.a.SCROLLABLE
            if (r14 != r5) goto L_0x00e3
            return r8
        L_0x00e3:
            int r3 = r3 + 1
            goto L_0x005f
        L_0x00e7:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.internal.gestures.h.a(io.sentry.android.core.SentryAndroidOptions, android.view.View, float, float, io.sentry.internal.gestures.a):io.sentry.internal.gestures.b");
    }

    public static String b(View view) {
        int id2 = view.getId();
        if (id2 == -1 || ((-16777216 & id2) == 0 && (16777215 & id2) != 0)) {
            throw new Resources.NotFoundException();
        }
        Resources resources = view.getContext().getResources();
        if (resources != null) {
            return resources.getResourceEntryName(id2);
        }
        return "";
    }
}
