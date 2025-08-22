package com.microsoft.clarity.q;

import H7.g;
import V7.a;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class n extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f15426a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f15427b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Class[] f15428c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n(String str, String str2, Class[] clsArr) {
        super(0);
        this.f15426a = str;
        this.f15427b = str2;
        this.f15428c = clsArr;
    }

    public final Object invoke() {
        g gVar = new g(this.f15426a, this.f15427b);
        HashMap hashMap = p.f15430b;
        if (hashMap.get(gVar) == null) {
            Class a3 = o.a(this.f15426a);
            String str = this.f15427b;
            Class[] clsArr = this.f15428c;
            Method declaredMethod = a3.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            k.e(declaredMethod, "getClass(cls).getDeclare…(method, *parameterTypes)");
            hashMap.put(gVar, declaredMethod);
            Object obj = hashMap.get(gVar);
            k.c(obj);
            ((Method) obj).setAccessible(true);
        }
        Object obj2 = hashMap.get(gVar);
        k.c(obj2);
        return (Method) obj2;
    }
}
