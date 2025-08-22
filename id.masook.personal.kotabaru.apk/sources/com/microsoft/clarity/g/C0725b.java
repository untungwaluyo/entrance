package com.microsoft.clarity.g;

import com.microsoft.clarity.models.viewhierarchy.ViewNode;
import java.util.ArrayList;
import kotlin.jvm.internal.k;

/* renamed from: com.microsoft.clarity.g.b  reason: case insensitive filesystem */
public final class C0725b {

    /* renamed from: a  reason: collision with root package name */
    public final ViewNode f14808a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f14809b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f14810c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final int f14811d;

    public C0725b(ViewNode viewNode, int i6, boolean z9) {
        k.f(viewNode, "node");
        this.f14808a = viewNode;
        this.f14809b = z9;
        this.f14811d = viewNode.getWidth() * viewNode.getHeight();
        a(viewNode.getType(), viewNode.getId(), i6);
    }

    public final void a(String str, int i6, int i9) {
        k.f(str, "type");
        if (i6 != -1) {
            ArrayList arrayList = this.f14810c;
            arrayList.add(0, "/" + str + '#' + i6 + '[' + i9 + ']');
            return;
        }
        ArrayList arrayList2 = this.f14810c;
        arrayList2.add(0, "/" + str + '[' + i9 + ']');
    }
}
