package L;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final ColorStateList f3650a;

    /* renamed from: b  reason: collision with root package name */
    public final Configuration f3651b;

    /* renamed from: c  reason: collision with root package name */
    public final int f3652c;

    public i(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        int i6;
        this.f3650a = colorStateList;
        this.f3651b = configuration;
        if (theme == null) {
            i6 = 0;
        } else {
            i6 = theme.hashCode();
        }
        this.f3652c = i6;
    }
}
