package com.microsoft.clarity.g;

import V3.b;
import com.microsoft.clarity.models.MaskingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.k;

public final class C {

    /* renamed from: a  reason: collision with root package name */
    public final MaskingMode f14735a;

    /* renamed from: b  reason: collision with root package name */
    public final Set f14736b;

    /* renamed from: c  reason: collision with root package name */
    public final Set f14737c;

    /* renamed from: d  reason: collision with root package name */
    public final List f14738d;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f14739e = new ArrayList();

    public C(boolean z9, MaskingMode maskingMode, Set set, Set set2) {
        k.f(maskingMode, "maskingMode");
        k.f(set, "maskedViewRenderNodeIds");
        k.f(set2, "unmaskedViewRenderNodeIds");
        this.f14735a = maskingMode;
        this.f14736b = set;
        this.f14737c = set2;
        this.f14738d = b.H(Boolean.valueOf(z9));
    }
}
