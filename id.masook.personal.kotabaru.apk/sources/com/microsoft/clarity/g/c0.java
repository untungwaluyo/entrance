package com.microsoft.clarity.g;

import V3.b;
import com.microsoft.clarity.models.display.blobs.TextBlobRun;
import java.util.List;
import kotlin.jvm.internal.k;

public final class c0 {

    /* renamed from: a  reason: collision with root package name */
    public final e0 f14820a;

    public c0(e0 e0Var) {
        k.f(e0Var, "typefaceCollection");
        this.f14820a = e0Var;
    }

    public static final void a(c0 c0Var, TextBlobRun textBlobRun, d0 d0Var, int i6, int i9) {
        int i10;
        c0Var.getClass();
        if (i6 > i9) {
            i10 = -1;
        } else {
            i10 = 1;
        }
        if (i10 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i10 != Integer.MIN_VALUE) {
            int u9 = b.u(i6, i9, i10);
            if ((i10 > 0 && i6 <= u9) || (i10 < 0 && u9 <= i6)) {
                while (true) {
                    if (i6 >= 0) {
                        List<Long> glyphs = textBlobRun.getGlyphs();
                        k.c(glyphs);
                        if (i6 < glyphs.size()) {
                            List<Long> glyphs2 = textBlobRun.getGlyphs();
                            k.c(glyphs2);
                            if (!d0Var.f14827g.contains(Long.valueOf(glyphs2.get(i6).longValue()))) {
                                List<Long> glyphs3 = textBlobRun.getGlyphs();
                                k.c(glyphs3);
                                glyphs3.set(i6, Long.valueOf(d0Var.f14829i));
                            } else {
                                return;
                            }
                        }
                    }
                    if (i6 != u9) {
                        i6 += i10;
                    } else {
                        return;
                    }
                }
            }
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }
}
