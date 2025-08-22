package R8;

import A1.c;
import java.lang.reflect.Method;
import java.util.Map;

public final class B extends X {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5093d;

    /* renamed from: e  reason: collision with root package name */
    public final Method f5094e;

    /* renamed from: f  reason: collision with root package name */
    public final int f5095f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f5096g;

    public /* synthetic */ B(Method method, int i6, boolean z9, int i9) {
        this.f5093d = i9;
        this.f5094e = method;
        this.f5095f = i6;
        this.f5096g = z9;
    }

    public final void a(M m4, Object obj) {
        switch (this.f5093d) {
            case 0:
                Map map = (Map) obj;
                Method method = this.f5094e;
                int i6 = this.f5095f;
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        String str = (String) entry.getKey();
                        if (str != null) {
                            Object value = entry.getValue();
                            if (value != null) {
                                String obj2 = value.toString();
                                if (obj2 != null) {
                                    m4.a(str, obj2, this.f5096g);
                                } else {
                                    throw X.o(method, i6, "Field map value '" + value + "' converted to null by " + C0165a.class.getName() + " for key '" + str + "'.", new Object[0]);
                                }
                            } else {
                                throw X.o(method, i6, c.k("Field map contained null value for key '", str, "'."), new Object[0]);
                            }
                        } else {
                            throw X.o(method, i6, "Field map contained null key.", new Object[0]);
                        }
                    }
                    return;
                }
                throw X.o(method, i6, "Field map was null.", new Object[0]);
            case 1:
                Map map2 = (Map) obj;
                Method method2 = this.f5094e;
                int i9 = this.f5095f;
                if (map2 != null) {
                    for (Map.Entry entry2 : map2.entrySet()) {
                        String str2 = (String) entry2.getKey();
                        if (str2 != null) {
                            Object value2 = entry2.getValue();
                            if (value2 != null) {
                                m4.b(str2, value2.toString(), this.f5096g);
                            } else {
                                throw X.o(method2, i9, c.k("Header map contained null value for key '", str2, "'."), new Object[0]);
                            }
                        } else {
                            throw X.o(method2, i9, "Header map contained null key.", new Object[0]);
                        }
                    }
                    return;
                }
                throw X.o(method2, i9, "Header map was null.", new Object[0]);
            default:
                Map map3 = (Map) obj;
                Method method3 = this.f5094e;
                int i10 = this.f5095f;
                if (map3 != null) {
                    for (Map.Entry entry3 : map3.entrySet()) {
                        String str3 = (String) entry3.getKey();
                        if (str3 != null) {
                            Object value3 = entry3.getValue();
                            if (value3 != null) {
                                String obj3 = value3.toString();
                                if (obj3 != null) {
                                    m4.d(str3, obj3, this.f5096g);
                                } else {
                                    throw X.o(method3, i10, "Query map value '" + value3 + "' converted to null by " + C0165a.class.getName() + " for key '" + str3 + "'.", new Object[0]);
                                }
                            } else {
                                throw X.o(method3, i10, c.k("Query map contained null value for key '", str3, "'."), new Object[0]);
                            }
                        } else {
                            throw X.o(method3, i10, "Query map contained null key.", new Object[0]);
                        }
                    }
                    return;
                }
                throw X.o(method3, i10, "Query map was null", new Object[0]);
        }
    }
}
