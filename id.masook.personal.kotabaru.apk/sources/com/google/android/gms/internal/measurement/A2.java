package com.google.android.gms.internal.measurement;

import c1.K;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public abstract class A2 {

    /* renamed from: a  reason: collision with root package name */
    public static final char[] f13195a;

    static {
        char[] cArr = new char[80];
        f13195a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void a(StringBuilder sb, int i6, String str, Object obj) {
        if (obj instanceof List) {
            for (Object a3 : (List) obj) {
                a(sb, i6, str, a3);
            }
        } else if (obj instanceof Map) {
            for (Map.Entry a7 : ((Map) obj).entrySet()) {
                a(sb, i6, str, a7);
            }
        } else {
            sb.append(10);
            c(i6, sb);
            if (!str.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(Character.toLowerCase(str.charAt(0)));
                for (int i9 = 1; i9 < str.length(); i9++) {
                    char charAt = str.charAt(i9);
                    if (Character.isUpperCase(charAt)) {
                        sb2.append("_");
                    }
                    sb2.append(Character.toLowerCase(charAt));
                }
                str = sb2.toString();
            }
            sb.append(str);
            if (obj instanceof String) {
                sb.append(": \"");
                Y1 y12 = Y1.f13388c;
                sb.append(K.C(new Y1(((String) obj).getBytes(C0590o2.f13600a))));
                sb.append('\"');
            } else if (obj instanceof Y1) {
                sb.append(": \"");
                sb.append(K.C((Y1) obj));
                sb.append('\"');
            } else if (obj instanceof C0555h2) {
                sb.append(" {");
                b((C0555h2) obj, sb, i6 + 2);
                sb.append("\n");
                c(i6, sb);
                sb.append("}");
            } else if (obj instanceof Map.Entry) {
                int i10 = i6 + 2;
                sb.append(" {");
                Map.Entry entry = (Map.Entry) obj;
                a(sb, i10, "key", entry.getKey());
                a(sb, i10, "value", entry.getValue());
                sb.append("\n");
                c(i6, sb);
                sb.append("}");
            } else {
                sb.append(": ");
                sb.append(obj);
            }
        }
    }

    public static void b(C0555h2 h2Var, StringBuilder sb, int i6) {
        int i9;
        boolean z9;
        Method method;
        Method method2;
        C0555h2 h2Var2 = h2Var;
        StringBuilder sb2 = sb;
        int i10 = i6;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = h2Var.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i11 = 0;
        while (true) {
            i9 = 3;
            if (i11 >= length) {
                break;
            }
            Method method3 = declaredMethods[i11];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        hashMap.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i11++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String substring = ((String) entry.getKey()).substring(i9);
            if (substring.endsWith("List") && !substring.endsWith("OrBuilderList") && !substring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                a(sb2, i10, substring.substring(0, substring.length() - 4), C0555h2.n(method2, h2Var2, new Object[0]));
            } else if (substring.endsWith("Map") && !substring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                a(sb2, i10, substring.substring(0, substring.length() - 3), C0555h2.n(method, h2Var2, new Object[0]));
            } else if (hashSet.contains("set".concat(substring)) && (!substring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(substring.substring(0, substring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) hashMap.get("has".concat(substring));
                if (method4 != null) {
                    Object n5 = C0555h2.n(method4, h2Var2, new Object[0]);
                    if (method5 == null) {
                        if (n5 instanceof Boolean) {
                            if (!((Boolean) n5).booleanValue()) {
                            }
                        } else if (n5 instanceof Integer) {
                            if (((Integer) n5).intValue() == 0) {
                            }
                        } else if (n5 instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) n5).floatValue()) == 0) {
                            }
                        } else if (!(n5 instanceof Double)) {
                            if (n5 instanceof String) {
                                z9 = n5.equals("");
                            } else if (n5 instanceof Y1) {
                                z9 = n5.equals(Y1.f13388c);
                            } else if (n5 instanceof S1) {
                                if (n5 == ((C0555h2) ((C0555h2) ((S1) n5)).o(6))) {
                                }
                            } else if ((n5 instanceof Enum) && ((Enum) n5).ordinal() == 0) {
                            }
                            if (z9) {
                            }
                        } else if (Double.doubleToRawLongBits(((Double) n5).doubleValue()) == 0) {
                        }
                    } else if (!((Boolean) C0555h2.n(method5, h2Var2, new Object[0])).booleanValue()) {
                    }
                    a(sb2, i10, substring, n5);
                }
            }
            i9 = 3;
        }
        M2 m22 = h2Var2.zzc;
        if (m22 != null) {
            for (int i12 = 0; i12 < m22.f13287a; i12++) {
                a(sb2, i10, String.valueOf(m22.f13288b[i12] >>> 3), m22.f13289c[i12]);
            }
        }
    }

    public static void c(int i6, StringBuilder sb) {
        while (i6 > 0) {
            int i9 = 80;
            if (i6 <= 80) {
                i9 = i6;
            }
            sb.append(f13195a, 0, i9);
            i6 -= i9;
        }
    }
}
