package p;

import android.widget.AbsListView;
import java.lang.reflect.Field;

/* renamed from: p.k0  reason: case insensitive filesystem */
public abstract class C1534k0 {

    /* renamed from: a  reason: collision with root package name */
    public static final Field f21846a;

    static {
        Field field = null;
        try {
            field = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            field.setAccessible(true);
        } catch (NoSuchFieldException e9) {
            e9.printStackTrace();
        }
        f21846a = field;
    }
}
