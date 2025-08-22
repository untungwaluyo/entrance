package com.facetec.sdk;

import com.facetec.sdk.ga;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

public final class gp {
    public static Type b(Type type, Object obj) {
        if (obj == null) {
            return type;
        }
        if (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) {
            return obj.getClass();
        }
        return type;
    }

    public static boolean d(ey eyVar) {
        if ((eyVar instanceof gw) || (eyVar instanceof ga.d)) {
            return false;
        }
        return true;
    }
}
