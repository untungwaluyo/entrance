package com.microsoft.clarity.g;

import H7.g;
import I7.n;
import I7.x;
import I7.y;
import com.microsoft.clarity.i.C0754f;
import com.microsoft.clarity.models.ingest.analytics.ClickEvent;
import com.microsoft.clarity.models.viewhierarchy.ViewNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.k;

/* renamed from: com.microsoft.clarity.g.f  reason: case insensitive filesystem */
public final class C0729f {

    /* renamed from: a  reason: collision with root package name */
    public final C0754f f14831a;

    public C0729f(C0754f fVar) {
        k.f(fVar, "errorCallback");
        this.f14831a = fVar;
    }

    public static C0725b a(ViewNode viewNode, ClickEvent clickEvent, int i6) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        List<ViewNode> children = viewNode.getChildren();
        k.f(children, "<this>");
        Iterator it = new y(children).iterator();
        while (true) {
            ListIterator listIterator = ((x) it).f2841a;
            if (!listIterator.hasPrevious()) {
                break;
            }
            ViewNode viewNode2 = (ViewNode) listIterator.previous();
            g gVar = new g(viewNode2.getType(), Integer.valueOf(viewNode2.getId()));
            int i9 = linkedHashMap.get(gVar);
            if (i9 == null) {
                i9 = 0;
                linkedHashMap.put(gVar, 0);
            }
            int intValue = ((Number) i9).intValue();
            if (!viewNode2.isRoot() && clickEvent.getAbsX() >= ((float) viewNode2.getX())) {
                if (clickEvent.getAbsX() <= ((float) (viewNode2.getWidth() + viewNode2.getX())) && clickEvent.getAbsY() >= ((float) viewNode2.getY())) {
                    if (clickEvent.getAbsY() <= ((float) (viewNode2.getHeight() + viewNode2.getY()))) {
                        C0725b a3 = a(viewNode2, clickEvent, intValue);
                        a3.a(viewNode.getType(), viewNode.getId(), i6);
                        arrayList.add(a3);
                    }
                }
            }
            Object obj = linkedHashMap.get(gVar);
            k.c(obj);
            linkedHashMap.put(gVar, Integer.valueOf(((Number) obj).intValue() + 1));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((C0725b) next).f14809b) {
                arrayList2.add(next);
            }
        }
        C0725b bVar = (C0725b) n.e0(arrayList2, new C0726c());
        if (bVar != null) {
            return bVar;
        }
        if (viewNode.getClickable() || arrayList.isEmpty()) {
            return new C0725b(viewNode, i6, viewNode.getClickable());
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            if (!((C0725b) next2).f14809b) {
                arrayList3.add(next2);
            }
        }
        Object e0 = n.e0(arrayList3, new C0727d());
        k.c(e0);
        return (C0725b) e0;
    }

    public static String a(ViewNode viewNode) {
        String text = viewNode.getText();
        for (ViewNode a3 : viewNode.getChildren()) {
            String a7 = a(a3);
            if (new C0728e().compare(text, a7) < 0) {
                text = a7;
            }
        }
        return text;
    }
}
