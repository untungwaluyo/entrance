package d;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.reflect.Field;

public final class q extends n {

    /* renamed from: a  reason: collision with root package name */
    public final Field f15506a;

    /* renamed from: b  reason: collision with root package name */
    public final Field f15507b;

    /* renamed from: c  reason: collision with root package name */
    public final Field f15508c;

    public q(Field field, Field field2, Field field3) {
        this.f15506a = field;
        this.f15507b = field2;
        this.f15508c = field3;
    }

    public final boolean a(InputMethodManager inputMethodManager) {
        try {
            this.f15508c.set(inputMethodManager, (Object) null);
            return true;
        } catch (IllegalAccessException unused) {
            return false;
        }
    }

    public final Object b(InputMethodManager inputMethodManager) {
        try {
            return this.f15506a.get(inputMethodManager);
        } catch (IllegalAccessException unused) {
            return null;
        }
    }

    public final View c(InputMethodManager inputMethodManager) {
        try {
            return (View) this.f15507b.get(inputMethodManager);
        } catch (ClassCastException | IllegalAccessException unused) {
            return null;
        }
    }
}
