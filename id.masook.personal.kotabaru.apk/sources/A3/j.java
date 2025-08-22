package A3;

import A1.c;
import android.content.Context;
import android.view.SubMenu;
import o.k;
import o.m;

public final class j extends k {

    /* renamed from: A  reason: collision with root package name */
    public final int f74A;

    /* renamed from: z  reason: collision with root package name */
    public final Class f75z;

    public j(Context context, Class cls, int i6) {
        super(context);
        this.f75z = cls;
        this.f74A = i6;
    }

    public final m a(int i6, int i9, int i10, CharSequence charSequence) {
        int size = this.f21063f.size() + 1;
        int i11 = this.f74A;
        if (size <= i11) {
            y();
            m a3 = super.a(i6, i9, i10, charSequence);
            a3.g(true);
            x();
            return a3;
        }
        String simpleName = this.f75z.getSimpleName();
        StringBuilder sb = new StringBuilder("Maximum number of items supported by ");
        sb.append(simpleName);
        sb.append(" is ");
        sb.append(i11);
        sb.append(". Limit can be checked with ");
        throw new IllegalArgumentException(c.n(sb, simpleName, "#getMaxItemCount()"));
    }

    public final SubMenu addSubMenu(int i6, int i9, int i10, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.f75z.getSimpleName().concat(" does not support submenus"));
    }
}
