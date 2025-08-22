package d8;

import V7.p;
import c8.f;
import java.util.Iterator;
import kotlin.jvm.internal.k;

public final class c implements f {

    /* renamed from: a  reason: collision with root package name */
    public final CharSequence f15783a;

    /* renamed from: b  reason: collision with root package name */
    public final int f15784b;

    /* renamed from: c  reason: collision with root package name */
    public final p f15785c;

    public c(CharSequence charSequence, int i6, p pVar) {
        k.f(charSequence, "input");
        this.f15783a = charSequence;
        this.f15784b = i6;
        this.f15785c = pVar;
    }

    public final Iterator iterator() {
        return new C0858b(this);
    }
}
