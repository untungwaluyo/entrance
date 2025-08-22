package i;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatTextView;
import java.lang.reflect.Constructor;
import p.C1541o;
import p.C1556w;
import u.i;

/* renamed from: i.C  reason: case insensitive filesystem */
public class C1066C {

    /* renamed from: b  reason: collision with root package name */
    public static final Class[] f17221b = {Context.class, AttributeSet.class};

    /* renamed from: c  reason: collision with root package name */
    public static final int[] f17222c = {16843375};

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f17223d = {16844160};

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f17224e = {16844156};

    /* renamed from: f  reason: collision with root package name */
    public static final int[] f17225f = {16844148};

    /* renamed from: g  reason: collision with root package name */
    public static final String[] f17226g = {"android.widget.", "android.view.", "android.webkit."};

    /* renamed from: h  reason: collision with root package name */
    public static final i f17227h = new i(0);

    /* renamed from: a  reason: collision with root package name */
    public final Object[] f17228a = new Object[2];

    public C1541o a(Context context, AttributeSet attributeSet) {
        return new C1541o(context, attributeSet);
    }

    public AppCompatButton b(Context context, AttributeSet attributeSet) {
        return new AppCompatButton(context, attributeSet);
    }

    public AppCompatCheckBox c(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckBox(context, attributeSet);
    }

    public C1556w d(Context context, AttributeSet attributeSet) {
        return new C1556w(context, attributeSet);
    }

    public AppCompatTextView e(Context context, AttributeSet attributeSet) {
        return new AppCompatTextView(context, attributeSet);
    }

    public final View f(Context context, String str, String str2) {
        String str3;
        i iVar = f17227h;
        Constructor<? extends U> constructor = (Constructor) iVar.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    str3 = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f17221b);
            iVar.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.f17228a);
    }
}
