package io.sentry.cache.tape;

import io.sentry.C1198e;
import io.sentry.S1;
import io.sentry.cache.e;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.util.Iterator;

public final class d implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public final h f18865a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f18866b;

    public d(e eVar, h hVar) {
        this.f18866b = eVar;
        this.f18865a = hVar;
    }

    public final boolean hasNext() {
        return this.f18865a.hasNext();
    }

    public final Object next() {
        BufferedReader bufferedReader;
        byte[] bArr = (byte[]) this.f18865a.next();
        e eVar = (e) this.f18866b.f18869c.f19476a;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr), e.f18862c));
            C1198e eVar2 = (C1198e) eVar.f18863a.getSerializer().a(bufferedReader, C1198e.class);
            bufferedReader.close();
            return eVar2;
        } catch (Throwable th) {
            eVar.f18863a.getLogger().m(S1.ERROR, th, "Error reading entity from scope cache", new Object[0]);
            return null;
        }
        throw th;
    }

    public final void remove() {
        this.f18865a.remove();
    }
}
