package com.microsoft.clarity.f;

import com.microsoft.clarity.e.a;
import java.io.EOFException;

public final class d extends e {

    /* renamed from: f  reason: collision with root package name */
    public int f14722f;

    public final void a(com.microsoft.clarity.d.d dVar) {
        a aVar = new a(this.f14726d);
        if ((aVar.a() | aVar.a()) >= 0) {
            aVar.d();
            this.f14722f = aVar.d();
            this.f14727e = true;
            return;
        }
        throw new EOFException();
    }
}
