package u1;

import A1.c;
import java.util.ArrayList;

/* renamed from: u1.d  reason: case insensitive filesystem */
public final class C1754d {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f23436a;

    /* renamed from: b  reason: collision with root package name */
    public final char f23437b;

    /* renamed from: c  reason: collision with root package name */
    public final double f23438c;

    /* renamed from: d  reason: collision with root package name */
    public final String f23439d;

    /* renamed from: e  reason: collision with root package name */
    public final String f23440e;

    public C1754d(ArrayList arrayList, char c9, double d9, String str, String str2) {
        this.f23436a = arrayList;
        this.f23437b = c9;
        this.f23438c = d9;
        this.f23439d = str;
        this.f23440e = str2;
    }

    public static int a(char c9, String str, String str2) {
        return str2.hashCode() + c.d(str, c9 * 31, 31);
    }

    public final int hashCode() {
        return a(this.f23437b, this.f23440e, this.f23439d);
    }
}
