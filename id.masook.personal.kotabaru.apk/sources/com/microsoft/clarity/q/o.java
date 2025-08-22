package com.microsoft.clarity.q;

import java.util.HashMap;
import kotlin.jvm.internal.k;

public abstract class o {
    public static Class a(String str) {
        k.f(str, "name");
        HashMap hashMap = p.f15429a;
        if (hashMap.get(str) == null) {
            hashMap.put(str, Class.forName(str));
        }
        Object obj = hashMap.get(str);
        k.c(obj);
        return (Class) obj;
    }
}
