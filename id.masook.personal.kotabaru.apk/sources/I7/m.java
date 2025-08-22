package I7;

import H7.l;
import H7.n;
import H7.o;
import H7.q;
import Q2.e;
import V3.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import k8.u;
import kotlin.jvm.internal.k;
import w.C1807a;

public abstract class m extends e {
    public static List V(Object[] objArr) {
        k.f(objArr, "<this>");
        List asList = Arrays.asList(objArr);
        k.e(asList, "asList(...)");
        return asList;
    }

    public static boolean W(Object[] objArr, Object[] objArr2) {
        if (objArr == objArr2) {
            return true;
        }
        if (objArr.length != objArr2.length) {
            return false;
        }
        int length = objArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            Object[] objArr3 = objArr[i6];
            Object[] objArr4 = objArr2[i6];
            if (objArr3 != objArr4) {
                if (objArr3 == null || objArr4 == null) {
                    return false;
                }
                if (!(objArr3 instanceof Object[]) || !(objArr4 instanceof Object[])) {
                    if (!(objArr3 instanceof byte[]) || !(objArr4 instanceof byte[])) {
                        if (!(objArr3 instanceof short[]) || !(objArr4 instanceof short[])) {
                            if (!(objArr3 instanceof int[]) || !(objArr4 instanceof int[])) {
                                if (!(objArr3 instanceof long[]) || !(objArr4 instanceof long[])) {
                                    if (!(objArr3 instanceof float[]) || !(objArr4 instanceof float[])) {
                                        if (!(objArr3 instanceof double[]) || !(objArr4 instanceof double[])) {
                                            if (!(objArr3 instanceof char[]) || !(objArr4 instanceof char[])) {
                                                if (!(objArr3 instanceof boolean[]) || !(objArr4 instanceof boolean[])) {
                                                    if ((objArr3 instanceof l) && (objArr4 instanceof l)) {
                                                        l lVar = (l) objArr3;
                                                        l lVar2 = (l) objArr4;
                                                        throw null;
                                                    } else if ((objArr3 instanceof q) && (objArr4 instanceof q)) {
                                                        q qVar = (q) objArr3;
                                                        q qVar2 = (q) objArr4;
                                                        throw null;
                                                    } else if ((objArr3 instanceof n) && (objArr4 instanceof n)) {
                                                        n nVar = (n) objArr3;
                                                        n nVar2 = (n) objArr4;
                                                        throw null;
                                                    } else if ((objArr3 instanceof o) && (objArr4 instanceof o)) {
                                                        o oVar = (o) objArr3;
                                                        o oVar2 = (o) objArr4;
                                                        throw null;
                                                    } else if (!objArr3.equals(objArr4)) {
                                                        return false;
                                                    }
                                                } else if (!Arrays.equals((boolean[]) objArr3, (boolean[]) objArr4)) {
                                                    return false;
                                                }
                                            } else if (!Arrays.equals((char[]) objArr3, (char[]) objArr4)) {
                                                return false;
                                            }
                                        } else if (!Arrays.equals((double[]) objArr3, (double[]) objArr4)) {
                                            return false;
                                        }
                                    } else if (!Arrays.equals((float[]) objArr3, (float[]) objArr4)) {
                                        return false;
                                    }
                                } else if (!Arrays.equals((long[]) objArr3, (long[]) objArr4)) {
                                    return false;
                                }
                            } else if (!Arrays.equals((int[]) objArr3, (int[]) objArr4)) {
                                return false;
                            }
                        } else if (!Arrays.equals((short[]) objArr3, (short[]) objArr4)) {
                            return false;
                        }
                    } else if (!Arrays.equals((byte[]) objArr3, (byte[]) objArr4)) {
                        return false;
                    }
                } else if (!W(objArr3, objArr4)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final void X(Object[] objArr, StringBuilder sb, ArrayList arrayList) {
        if (arrayList.contains(objArr)) {
            sb.append("[...]");
            return;
        }
        arrayList.add(objArr);
        sb.append('[');
        int length = objArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (i6 != 0) {
                sb.append(", ");
            }
            Object[] objArr2 = objArr[i6];
            if (objArr2 == null) {
                sb.append("null");
            } else if (objArr2 instanceof Object[]) {
                X(objArr2, sb, arrayList);
            } else if (objArr2 instanceof byte[]) {
                String arrays = Arrays.toString((byte[]) objArr2);
                k.e(arrays, "toString(...)");
                sb.append(arrays);
            } else if (objArr2 instanceof short[]) {
                String arrays2 = Arrays.toString((short[]) objArr2);
                k.e(arrays2, "toString(...)");
                sb.append(arrays2);
            } else if (objArr2 instanceof int[]) {
                String arrays3 = Arrays.toString((int[]) objArr2);
                k.e(arrays3, "toString(...)");
                sb.append(arrays3);
            } else if (objArr2 instanceof long[]) {
                String arrays4 = Arrays.toString((long[]) objArr2);
                k.e(arrays4, "toString(...)");
                sb.append(arrays4);
            } else if (objArr2 instanceof float[]) {
                String arrays5 = Arrays.toString((float[]) objArr2);
                k.e(arrays5, "toString(...)");
                sb.append(arrays5);
            } else if (objArr2 instanceof double[]) {
                String arrays6 = Arrays.toString((double[]) objArr2);
                k.e(arrays6, "toString(...)");
                sb.append(arrays6);
            } else if (objArr2 instanceof char[]) {
                String arrays7 = Arrays.toString((char[]) objArr2);
                k.e(arrays7, "toString(...)");
                sb.append(arrays7);
            } else if (objArr2 instanceof boolean[]) {
                String arrays8 = Arrays.toString((boolean[]) objArr2);
                k.e(arrays8, "toString(...)");
                sb.append(arrays8);
            } else if (objArr2 instanceof l) {
                l lVar = (l) objArr2;
                throw null;
            } else if (objArr2 instanceof q) {
                q qVar = (q) objArr2;
                throw null;
            } else if (objArr2 instanceof n) {
                n nVar = (n) objArr2;
                throw null;
            } else if (!(objArr2 instanceof o)) {
                sb.append(objArr2.toString());
            } else {
                o oVar = (o) objArr2;
                throw null;
            }
        }
        sb.append(']');
        arrayList.remove(b.s(arrayList));
    }

    public static void Y(int i6, int i9, int i10, int[] iArr, int[] iArr2) {
        k.f(iArr, "<this>");
        k.f(iArr2, "destination");
        System.arraycopy(iArr, i9, iArr2, i6, i10 - i9);
    }

    public static void Z(int i6, int i9, int i10, Object[] objArr, Object[] objArr2) {
        k.f(objArr, "<this>");
        k.f(objArr2, "destination");
        System.arraycopy(objArr, i9, objArr2, i6, i10 - i9);
    }

    public static void a0(byte[] bArr, int i6, byte[] bArr2, int i9, int i10) {
        k.f(bArr, "<this>");
        k.f(bArr2, "destination");
        System.arraycopy(bArr, i9, bArr2, i6, i10 - i9);
    }

    public static /* synthetic */ void b0(int i6, int i9, int i10, Object[] objArr, Object[] objArr2) {
        if ((i10 & 4) != 0) {
            i6 = 0;
        }
        if ((i10 & 8) != 0) {
            i9 = objArr.length;
        }
        Z(0, i6, i9, objArr, objArr2);
    }

    public static byte[] c0(byte[] bArr, int i6, int i9) {
        k.f(bArr, "<this>");
        e.e(i9, bArr.length);
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i6, i9);
        k.e(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    public static Object[] d0(Object[] objArr, int i6, int i9) {
        k.f(objArr, "<this>");
        e.e(i9, objArr.length);
        Object[] copyOfRange = Arrays.copyOfRange(objArr, i6, i9);
        k.e(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    public static void e0(Object[] objArr, u uVar, int i6, int i9) {
        k.f(objArr, "<this>");
        Arrays.fill(objArr, i6, i9, uVar);
    }

    public static ArrayList g0(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Object h0(int i6, Object[] objArr) {
        k.f(objArr, "<this>");
        if (i6 < 0 || i6 >= objArr.length) {
            return null;
        }
        return objArr[i6];
    }

    public static String i0(String str, int i6, Object[] objArr) {
        if ((i6 & 1) != 0) {
            str = ", ";
        }
        k.f(str, "separator");
        StringBuilder sb = new StringBuilder();
        sb.append("");
        int i9 = 0;
        for (Object obj : objArr) {
            i9++;
            if (i9 > 1) {
                sb.append(str);
            }
            C1807a.a(sb, obj, (V7.l) null);
        }
        sb.append("");
        return sb.toString();
    }

    public static String j0(byte[] bArr, String str, S6.e eVar, int i6) {
        String str2;
        String str3 = "";
        if ((i6 & 2) != 0) {
            str2 = str3;
        } else {
            str2 = "[";
        }
        if ((i6 & 4) == 0) {
            str3 = "]";
        }
        if ((i6 & 32) != 0) {
            eVar = null;
        }
        k.f(bArr, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        int i9 = 0;
        for (byte b9 : bArr) {
            i9++;
            if (i9 > 1) {
                sb.append(str);
            }
            if (eVar != null) {
                sb.append((CharSequence) eVar.invoke(Byte.valueOf(b9)));
            } else {
                sb.append(String.valueOf(b9));
            }
        }
        sb.append(str3);
        return sb.toString();
    }

    public static List k0(Object[] objArr) {
        int length = objArr.length;
        if (length == 0) {
            return s.f2836a;
        }
        if (length != 1) {
            return new ArrayList(new i(objArr, false));
        }
        return b.F(objArr[0]);
    }

    public static Set l0(Object[] objArr) {
        k.f(objArr, "<this>");
        int length = objArr.length;
        if (length == 0) {
            return u.f2838a;
        }
        if (length != 1) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(w.H(objArr.length));
            for (Object add : objArr) {
                linkedHashSet.add(add);
            }
            return linkedHashSet;
        }
        Set singleton = Collections.singleton(objArr[0]);
        k.e(singleton, "singleton(...)");
        return singleton;
    }
}
