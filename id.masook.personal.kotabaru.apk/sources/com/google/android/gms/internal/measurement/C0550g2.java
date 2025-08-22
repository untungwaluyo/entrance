package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.g2  reason: case insensitive filesystem */
public abstract class C0550g2 implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public final C0555h2 f13542a;

    /* renamed from: b  reason: collision with root package name */
    public C0555h2 f13543b;

    public C0550g2(C0555h2 h2Var) {
        this.f13542a = h2Var;
        if (!h2Var.e()) {
            this.f13543b = (C0555h2) h2Var.o(4);
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    public static void a(int i6, List list) {
        int size = list.size() - i6;
        StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 26);
        sb.append("Element at index ");
        sb.append(size);
        sb.append(" is null.");
        String sb2 = sb.toString();
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 >= i6) {
                list.remove(size2);
            } else {
                throw new NullPointerException(sb2);
            }
        }
    }

    public final void b() {
        if (!this.f13543b.e()) {
            C0555h2 h2Var = (C0555h2) this.f13542a.o(4);
            F2.f13236c.b(h2Var.getClass()).e(h2Var, this.f13543b);
            this.f13543b = h2Var;
        }
    }

    /* renamed from: c */
    public final C0550g2 clone() {
        C0550g2 g2Var = (C0550g2) this.f13542a.o(5);
        g2Var.f13543b = d();
        return g2Var;
    }

    public final C0555h2 d() {
        if (!this.f13543b.e()) {
            return this.f13543b;
        }
        this.f13543b.g();
        return this.f13543b;
    }

    public final C0555h2 e() {
        C0555h2 d9 = d();
        d9.getClass();
        boolean z9 = true;
        byte byteValue = ((Byte) d9.o(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z9 = false;
            } else {
                z9 = F2.f13236c.b(d9.getClass()).i(d9);
                d9.o(2);
            }
        }
        if (z9) {
            return d9;
        }
        throw new RuntimeException("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final void f(C0555h2 h2Var) {
        C0555h2 h2Var2 = this.f13542a;
        if (!h2Var2.equals(h2Var)) {
            if (!this.f13543b.e()) {
                C0555h2 h2Var3 = (C0555h2) h2Var2.o(4);
                F2.f13236c.b(h2Var3.getClass()).e(h2Var3, this.f13543b);
                this.f13543b = h2Var3;
            }
            C0555h2 h2Var4 = this.f13543b;
            F2.f13236c.b(h2Var4.getClass()).e(h2Var4, h2Var);
        }
    }

    /* JADX WARNING: type inference failed for: r7v0, types: [java.lang.Object, com.google.android.gms.internal.measurement.V1] */
    public final void g(byte[] bArr, int i6, C0520a2 a2Var) {
        if (!this.f13543b.e()) {
            C0555h2 h2Var = (C0555h2) this.f13542a.o(4);
            F2.f13236c.b(h2Var.getClass()).e(h2Var, this.f13543b);
            this.f13543b = h2Var;
        }
        try {
            I2 b9 = F2.f13236c.b(this.f13543b.getClass());
            C0555h2 h2Var2 = this.f13543b;
            ? obj = new Object();
            a2Var.getClass();
            b9.f(h2Var2, bArr, 0, i6, obj);
        } catch (C0600q2 e9) {
            throw e9;
        } catch (IndexOutOfBoundsException unused) {
            throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        } catch (IOException e10) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e10);
        }
    }
}
