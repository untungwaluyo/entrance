package com.microsoft.clarity.o;

import android.content.Context;
import com.microsoft.clarity.b.a;
import com.microsoft.clarity.models.DynamicConfig;
import kotlin.jvm.internal.k;

public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final String f15257a;

    public h(Context context) {
        String str;
        k.f(context, "context");
        DynamicConfig a3 = a.a(context);
        if (a3 != null) {
            str = a3.getReportUrl();
        } else {
            str = null;
        }
        this.f15257a = str;
    }
}
