package com.microsoft.clarity.k;

import java.util.LinkedHashSet;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class K extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LinkedHashSet f15071a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public K(LinkedHashSet linkedHashSet) {
        super(1);
        this.f15071a = linkedHashSet;
    }

    public final Object invoke(Object obj) {
        z zVar = (z) obj;
        k.f(zVar, "it");
        return Boolean.valueOf(this.f15071a.contains(zVar));
    }
}
