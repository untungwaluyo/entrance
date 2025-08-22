package com.microsoft.clarity.q;

import H7.g;
import V7.a;
import java.lang.reflect.Field;
import java.util.HashMap;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class m extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f15424a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f15425b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m(String str, String str2) {
        super(0);
        this.f15424a = str;
        this.f15425b = str2;
    }

    public final Object invoke() {
        g gVar = new g(this.f15424a, this.f15425b);
        HashMap hashMap = p.f15431c;
        if (hashMap.get(gVar) == null) {
            Field declaredField = o.a(this.f15424a).getDeclaredField(this.f15425b);
            k.e(declaredField, "getClass(cls).getDeclaredField(field)");
            hashMap.put(gVar, declaredField);
            Object obj = hashMap.get(gVar);
            k.c(obj);
            ((Field) obj).setAccessible(true);
        }
        Object obj2 = hashMap.get(gVar);
        k.c(obj2);
        return (Field) obj2;
    }
}
