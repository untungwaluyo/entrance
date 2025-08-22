package s0;

import android.util.Log;
import androidx.lifecycle.C0316o;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Objects;
import t0.C1739d;

/* renamed from: s0.a  reason: case insensitive filesystem */
public final class C1693a implements C1687C {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f22989a;

    /* renamed from: b  reason: collision with root package name */
    public int f22990b;

    /* renamed from: c  reason: collision with root package name */
    public int f22991c;

    /* renamed from: d  reason: collision with root package name */
    public int f22992d;

    /* renamed from: e  reason: collision with root package name */
    public int f22993e;

    /* renamed from: f  reason: collision with root package name */
    public int f22994f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f22995g;

    /* renamed from: h  reason: collision with root package name */
    public String f22996h;

    /* renamed from: i  reason: collision with root package name */
    public int f22997i;
    public CharSequence j;

    /* renamed from: k  reason: collision with root package name */
    public int f22998k;

    /* renamed from: l  reason: collision with root package name */
    public CharSequence f22999l;

    /* renamed from: m  reason: collision with root package name */
    public ArrayList f23000m;

    /* renamed from: n  reason: collision with root package name */
    public ArrayList f23001n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f23002o;

    /* renamed from: p  reason: collision with root package name */
    public final C1689E f23003p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f23004q;

    /* renamed from: r  reason: collision with root package name */
    public int f23005r;

    public C1693a(C1689E e9) {
        e9.E();
        s sVar = e9.f22926t;
        if (sVar != null) {
            sVar.f23116b.getClassLoader();
        }
        this.f22989a = new ArrayList();
        this.f23002o = false;
        this.f23005r = -1;
        this.f23003p = e9;
    }

    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (Log.isLoggable("FragmentManager", 2)) {
            toString();
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f22995g) {
            return true;
        }
        C1689E e9 = this.f23003p;
        if (e9.f22911d == null) {
            e9.f22911d = new ArrayList();
        }
        e9.f22911d.add(this);
        return true;
    }

    public final void b(L l5) {
        this.f22989a.add(l5);
        l5.f22967d = this.f22990b;
        l5.f22968e = this.f22991c;
        l5.f22969f = this.f22992d;
        l5.f22970g = this.f22993e;
    }

    public final void c(int i6) {
        if (this.f22995g) {
            if (Log.isLoggable("FragmentManager", 2)) {
                toString();
            }
            ArrayList arrayList = this.f22989a;
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                L l5 = (L) arrayList.get(i9);
                C1709q qVar = l5.f22965b;
                if (qVar != null) {
                    qVar.f23105r += i6;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Objects.toString(l5.f22965b);
                        int i10 = l5.f22965b.f23105r;
                    }
                }
            }
        }
    }

    public final int d(boolean z9) {
        if (!this.f23004q) {
            if (Log.isLoggable("FragmentManager", 2)) {
                toString();
                PrintWriter printWriter = new PrintWriter(new N());
                f("  ", printWriter, true);
                printWriter.close();
            }
            this.f23004q = true;
            boolean z10 = this.f22995g;
            C1689E e9 = this.f23003p;
            if (z10) {
                this.f23005r = e9.f22916i.getAndIncrement();
            } else {
                this.f23005r = -1;
            }
            e9.w(this, z9);
            return this.f23005r;
        }
        throw new IllegalStateException("commit already called");
    }

    public final void e(int i6, C1709q qVar, String str, int i9) {
        String str2 = qVar.f23082M;
        if (str2 != null) {
            C1739d.c(qVar, str2);
        }
        Class<?> cls = qVar.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = qVar.f23111y;
            if (str3 == null || str.equals(str3)) {
                qVar.f23111y = str;
            } else {
                throw new IllegalStateException("Can't change tag of fragment " + qVar + ": was " + qVar.f23111y + " now " + str);
            }
        }
        if (i6 != 0) {
            if (i6 != -1) {
                int i10 = qVar.f23110w;
                if (i10 == 0 || i10 == i6) {
                    qVar.f23110w = i6;
                    qVar.x = i6;
                } else {
                    throw new IllegalStateException("Can't change container ID of fragment " + qVar + ": was " + qVar.f23110w + " now " + i6);
                }
            } else {
                throw new IllegalArgumentException("Can't add fragment " + qVar + " with tag " + str + " to container view with no id");
            }
        }
        b(new L(i9, qVar));
        qVar.f23106s = this.f23003p;
    }

    public final void f(String str, PrintWriter printWriter, boolean z9) {
        String str2;
        if (z9) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f22996h);
            printWriter.print(" mIndex=");
            printWriter.print(this.f23005r);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f23004q);
            if (this.f22994f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f22994f));
            }
            if (!(this.f22990b == 0 && this.f22991c == 0)) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f22990b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f22991c));
            }
            if (!(this.f22992d == 0 && this.f22993e == 0)) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f22992d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f22993e));
            }
            if (!(this.f22997i == 0 && this.j == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f22997i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.j);
            }
            if (!(this.f22998k == 0 && this.f22999l == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f22998k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f22999l);
            }
        }
        ArrayList arrayList = this.f22989a;
        if (!arrayList.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                L l5 = (L) arrayList.get(i6);
                switch (l5.f22964a) {
                    case 0:
                        str2 = "NULL";
                        break;
                    case 1:
                        str2 = "ADD";
                        break;
                    case 2:
                        str2 = "REPLACE";
                        break;
                    case 3:
                        str2 = "REMOVE";
                        break;
                    case 4:
                        str2 = "HIDE";
                        break;
                    case 5:
                        str2 = "SHOW";
                        break;
                    case 6:
                        str2 = "DETACH";
                        break;
                    case 7:
                        str2 = "ATTACH";
                        break;
                    case 8:
                        str2 = "SET_PRIMARY_NAV";
                        break;
                    case 9:
                        str2 = "UNSET_PRIMARY_NAV";
                        break;
                    case 10:
                        str2 = "OP_SET_MAX_LIFECYCLE";
                        break;
                    default:
                        str2 = "cmd=" + l5.f22964a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(l5.f22965b);
                if (z9) {
                    if (!(l5.f22967d == 0 && l5.f22968e == 0)) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(l5.f22967d));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(l5.f22968e));
                    }
                    if (l5.f22969f != 0 || l5.f22970g != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(l5.f22969f));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(l5.f22970g));
                    }
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [java.lang.Object, s0.L] */
    public final void g(C1709q qVar, C0316o oVar) {
        C1689E e9 = qVar.f23106s;
        C1689E e10 = this.f23003p;
        if (e9 != e10) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + e10);
        } else if (oVar == C0316o.f7627b && qVar.f23089a > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + oVar + " after the Fragment has been created");
        } else if (oVar != C0316o.f7626a) {
            ? obj = new Object();
            obj.f22964a = 10;
            obj.f22965b = qVar;
            obj.f22966c = false;
            obj.f22971h = qVar.f23083N;
            obj.f22972i = oVar;
            b(obj);
        } else {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + oVar + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f23005r >= 0) {
            sb.append(" #");
            sb.append(this.f23005r);
        }
        if (this.f22996h != null) {
            sb.append(" ");
            sb.append(this.f22996h);
        }
        sb.append("}");
        return sb.toString();
    }
}
