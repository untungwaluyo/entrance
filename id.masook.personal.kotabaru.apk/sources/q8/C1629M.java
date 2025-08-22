package q8;

import I8.k;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import r8.C1683e;

/* renamed from: q8.M  reason: case insensitive filesystem */
public final class C1629M extends Reader {

    /* renamed from: a  reason: collision with root package name */
    public final k f22493a;

    /* renamed from: b  reason: collision with root package name */
    public final Charset f22494b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f22495c;

    /* renamed from: d  reason: collision with root package name */
    public InputStreamReader f22496d;

    public C1629M(k kVar, Charset charset) {
        kotlin.jvm.internal.k.f(kVar, "source");
        kotlin.jvm.internal.k.f(charset, "charset");
        this.f22493a = kVar;
        this.f22494b = charset;
    }

    public final void close() {
        this.f22495c = true;
        InputStreamReader inputStreamReader = this.f22496d;
        if (inputStreamReader != null) {
            inputStreamReader.close();
        } else {
            this.f22493a.close();
        }
    }

    public final int read(char[] cArr, int i6, int i9) {
        kotlin.jvm.internal.k.f(cArr, "cbuf");
        if (!this.f22495c) {
            InputStreamReader inputStreamReader = this.f22496d;
            if (inputStreamReader == null) {
                k kVar = this.f22493a;
                inputStreamReader = new InputStreamReader(kVar.m0(), C1683e.g(kVar, this.f22494b));
                this.f22496d = inputStreamReader;
            }
            return inputStreamReader.read(cArr, i6, i9);
        }
        throw new IOException("Stream closed");
    }
}
