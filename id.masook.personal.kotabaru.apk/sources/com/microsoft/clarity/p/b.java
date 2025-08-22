package com.microsoft.clarity.p;

import java.io.File;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class b extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f15259a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(boolean z9) {
        super(1);
        this.f15259a = z9;
    }

    public final Object invoke(Object obj) {
        boolean z9;
        File file = (File) obj;
        k.f(file, "it");
        if (this.f15259a || !file.isDirectory()) {
            z9 = true;
        } else {
            z9 = false;
        }
        return Boolean.valueOf(z9);
    }
}
