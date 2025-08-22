package K8;

import java.io.Serializable;
import java.util.ArrayList;

public final class e implements Cloneable, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final String f3615a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3616b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3617c;

    /* renamed from: d  reason: collision with root package name */
    public final int f3618d = -1;

    /* renamed from: e  reason: collision with root package name */
    public ArrayList f3619e = new ArrayList();

    public e(String str, String str2, String str3, boolean z9) {
        int i6 = 0;
        if (str.length() == 1) {
            char charAt = str.charAt(0);
            if (!(Character.isJavaIdentifierPart(charAt) || charAt == ' ' || charAt == '?' || charAt == '@')) {
                StringBuffer stringBuffer = new StringBuffer("illegal option value '");
                stringBuffer.append(charAt);
                stringBuffer.append("'");
                throw new IllegalArgumentException(stringBuffer.toString());
            }
        } else {
            char[] charArray = str.toCharArray();
            while (i6 < charArray.length) {
                if (Character.isJavaIdentifierPart(charArray[i6])) {
                    i6++;
                } else {
                    StringBuffer stringBuffer2 = new StringBuffer("opt contains illegal character value '");
                    stringBuffer2.append(charArray[i6]);
                    stringBuffer2.append("'");
                    throw new IllegalArgumentException(stringBuffer2.toString());
                }
            }
        }
        this.f3615a = str;
        this.f3616b = str2;
        if (z9) {
            this.f3618d = 1;
        }
        this.f3617c = str3;
    }

    public final Object clone() {
        try {
            e eVar = (e) super.clone();
            eVar.f3619e = new ArrayList(this.f3619e);
            return eVar;
        } catch (CloneNotSupportedException e9) {
            StringBuffer stringBuffer = new StringBuffer("A CloneNotSupportedException was thrown: ");
            stringBuffer.append(e9.getMessage());
            throw new RuntimeException(stringBuffer.toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        String str = eVar.f3615a;
        String str2 = this.f3615a;
        if (str2 == null ? str != null : !str2.equals(str)) {
            return false;
        }
        String str3 = eVar.f3616b;
        String str4 = this.f3616b;
        if (str4 == null ? str3 == null : str4.equals(str3)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i9 = 0;
        String str = this.f3615a;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        int i10 = i6 * 31;
        String str2 = this.f3616b;
        if (str2 != null) {
            i9 = str2.hashCode();
        }
        return i10 + i9;
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("[ option: ");
        stringBuffer.append(this.f3615a);
        String str = this.f3616b;
        if (str != null) {
            stringBuffer.append(" ");
            stringBuffer.append(str);
        }
        stringBuffer.append(" ");
        int i6 = this.f3618d;
        if (i6 > 1 || i6 == -2) {
            stringBuffer.append("[ARG...]");
        } else if (i6 > 0 || i6 == -2) {
            stringBuffer.append(" [ARG]");
        }
        stringBuffer.append(" :: ");
        stringBuffer.append(this.f3617c);
        stringBuffer.append(" ]");
        return stringBuffer.toString();
    }
}
