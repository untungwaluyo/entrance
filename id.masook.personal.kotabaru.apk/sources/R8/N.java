package R8;

import D8.a;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import q8.C1654t;
import q8.C1659y;

public final class N {
    public static final Pattern x = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

    /* renamed from: y  reason: collision with root package name */
    public static final Pattern f5131y = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

    /* renamed from: a  reason: collision with root package name */
    public final a f5132a;

    /* renamed from: b  reason: collision with root package name */
    public final Method f5133b;

    /* renamed from: c  reason: collision with root package name */
    public final Annotation[] f5134c;

    /* renamed from: d  reason: collision with root package name */
    public final Annotation[][] f5135d;

    /* renamed from: e  reason: collision with root package name */
    public final Type[] f5136e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f5137f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f5138g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f5139h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f5140i;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f5141k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f5142l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f5143m;

    /* renamed from: n  reason: collision with root package name */
    public String f5144n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f5145o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f5146p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f5147q;

    /* renamed from: r  reason: collision with root package name */
    public String f5148r;

    /* renamed from: s  reason: collision with root package name */
    public C1654t f5149s;

    /* renamed from: t  reason: collision with root package name */
    public C1659y f5150t;

    /* renamed from: u  reason: collision with root package name */
    public LinkedHashSet f5151u;

    /* renamed from: v  reason: collision with root package name */
    public X[] f5152v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f5153w;

    public N(a aVar, Method method) {
        this.f5132a = aVar;
        this.f5133b = method;
        this.f5134c = method.getAnnotations();
        this.f5136e = method.getGenericParameterTypes();
        this.f5135d = method.getParameterAnnotations();
    }

    public static Class a(Class cls) {
        if (Boolean.TYPE == cls) {
            return Boolean.class;
        }
        if (Byte.TYPE == cls) {
            return Byte.class;
        }
        if (Character.TYPE == cls) {
            return Character.class;
        }
        if (Double.TYPE == cls) {
            return Double.class;
        }
        if (Float.TYPE == cls) {
            return Float.class;
        }
        if (Integer.TYPE == cls) {
            return Integer.class;
        }
        if (Long.TYPE == cls) {
            return Long.class;
        }
        if (Short.TYPE == cls) {
            return Short.class;
        }
        return cls;
    }

    public final void b(String str, String str2, boolean z9) {
        String str3 = this.f5144n;
        Method method = this.f5133b;
        if (str3 == null) {
            this.f5144n = str;
            this.f5145o = z9;
            if (!str2.isEmpty()) {
                int indexOf = str2.indexOf(63);
                Pattern pattern = x;
                if (indexOf != -1 && indexOf < str2.length() - 1) {
                    String substring = str2.substring(indexOf + 1);
                    if (pattern.matcher(substring).find()) {
                        throw X.n(method, (Exception) null, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", substring);
                    }
                }
                this.f5148r = str2;
                Matcher matcher = pattern.matcher(str2);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                while (matcher.find()) {
                    linkedHashSet.add(matcher.group(1));
                }
                this.f5151u = linkedHashSet;
                return;
            }
            return;
        }
        throw X.n(method, (Exception) null, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
    }

    public final void c(int i6, Type type) {
        if (X.j(type)) {
            throw X.o(this.f5133b, i6, "Parameter type must not include a type variable or wildcard: %s", type);
        }
    }
}
