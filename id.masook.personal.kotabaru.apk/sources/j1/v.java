package J1;

import H1.e;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public final class v extends Exception {

    /* renamed from: f  reason: collision with root package name */
    public static final StackTraceElement[] f3092f = new StackTraceElement[0];

    /* renamed from: a  reason: collision with root package name */
    public final List f3093a;

    /* renamed from: b  reason: collision with root package name */
    public e f3094b;

    /* renamed from: c  reason: collision with root package name */
    public int f3095c;

    /* renamed from: d  reason: collision with root package name */
    public Class f3096d;

    /* renamed from: e  reason: collision with root package name */
    public final String f3097e;

    public v(String str) {
        this(str, Collections.emptyList());
    }

    public static void a(Throwable th, ArrayList arrayList) {
        if (th instanceof v) {
            for (Throwable a3 : ((v) th).f3093a) {
                a(a3, arrayList);
            }
            return;
        }
        arrayList.add(th);
    }

    public static void b(List list, u uVar) {
        int size = list.size();
        int i6 = 0;
        while (i6 < size) {
            uVar.append((CharSequence) "Cause (");
            int i9 = i6 + 1;
            uVar.append((CharSequence) String.valueOf(i9));
            uVar.append(" of ");
            uVar.append(String.valueOf(size));
            uVar.append("): ");
            Throwable th = (Throwable) list.get(i6);
            if (th instanceof v) {
                ((v) th).d(uVar);
            } else {
                c(th, uVar);
            }
            i6 = i9;
        }
    }

    public static void c(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append(10);
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    public final void d(Appendable appendable) {
        c(this, appendable);
        try {
            b(this.f3093a, new u(appendable));
        } catch (IOException e9) {
            throw new RuntimeException(e9);
        }
    }

    public final String getMessage() {
        String str;
        String str2;
        String str3;
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.f3097e);
        String str4 = "";
        if (this.f3096d != null) {
            str = ", " + this.f3096d;
        } else {
            str = str4;
        }
        sb.append(str);
        int i6 = this.f3095c;
        if (i6 != 0) {
            if (i6 == 1) {
                str3 = "LOCAL";
            } else if (i6 == 2) {
                str3 = "REMOTE";
            } else if (i6 == 3) {
                str3 = "DATA_DISK_CACHE";
            } else if (i6 == 4) {
                str3 = "RESOURCE_DISK_CACHE";
            } else if (i6 != 5) {
                str3 = "null";
            } else {
                str3 = "MEMORY_CACHE";
            }
            str2 = ", ".concat(str3);
        } else {
            str2 = str4;
        }
        sb.append(str2);
        if (this.f3094b != null) {
            str4 = ", " + this.f3094b;
        }
        sb.append(str4);
        ArrayList arrayList = new ArrayList();
        a(this, arrayList);
        if (arrayList.isEmpty()) {
            return sb.toString();
        }
        if (arrayList.size() == 1) {
            sb.append("\nThere was 1 root cause:");
        } else {
            sb.append("\nThere were ");
            sb.append(arrayList.size());
            sb.append(" root causes:");
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Throwable th = (Throwable) it.next();
            sb.append(10);
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    public final void printStackTrace() {
        d(System.err);
    }

    public v(String str, List list) {
        this.f3097e = str;
        setStackTrace(f3092f);
        this.f3093a = list;
    }

    public final void printStackTrace(PrintStream printStream) {
        d(printStream);
    }

    public final void printStackTrace(PrintWriter printWriter) {
        d(printWriter);
    }

    public final Throwable fillInStackTrace() {
        return this;
    }
}
