package G;

import A1.c;
import F.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

public final class e extends ViewGroup.MarginLayoutParams {

    /* renamed from: a  reason: collision with root package name */
    public b f1360a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f1361b = false;

    /* renamed from: c  reason: collision with root package name */
    public final int f1362c = 0;

    /* renamed from: d  reason: collision with root package name */
    public int f1363d = 0;

    /* renamed from: e  reason: collision with root package name */
    public final int f1364e = -1;

    /* renamed from: f  reason: collision with root package name */
    public final int f1365f = -1;

    /* renamed from: g  reason: collision with root package name */
    public final int f1366g = 0;

    /* renamed from: h  reason: collision with root package name */
    public int f1367h = 0;

    /* renamed from: i  reason: collision with root package name */
    public int f1368i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public View f1369k;

    /* renamed from: l  reason: collision with root package name */
    public View f1370l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f1371m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f1372n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f1373o;

    /* renamed from: p  reason: collision with root package name */
    public final Rect f1374p = new Rect();

    public e() {
        super(-2, -2);
    }

    public final boolean a(int i6) {
        if (i6 == 0) {
            return this.f1371m;
        }
        if (i6 != 1) {
            return false;
        }
        return this.f1372n;
    }

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b bVar;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f1040b);
        this.f1362c = obtainStyledAttributes.getInteger(0, 0);
        this.f1365f = obtainStyledAttributes.getResourceId(1, -1);
        this.f1363d = obtainStyledAttributes.getInteger(2, 0);
        this.f1364e = obtainStyledAttributes.getInteger(6, -1);
        this.f1366g = obtainStyledAttributes.getInt(5, 0);
        this.f1367h = obtainStyledAttributes.getInt(4, 0);
        boolean hasValue = obtainStyledAttributes.hasValue(3);
        this.f1361b = hasValue;
        if (hasValue) {
            String string = obtainStyledAttributes.getString(3);
            String str = CoordinatorLayout.f7177t;
            if (TextUtils.isEmpty(string)) {
                bVar = null;
            } else {
                if (string.startsWith(".")) {
                    string = context.getPackageName() + string;
                } else if (string.indexOf(46) < 0) {
                    String str2 = CoordinatorLayout.f7177t;
                    if (!TextUtils.isEmpty(str2)) {
                        string = str2 + '.' + string;
                    }
                }
                try {
                    ThreadLocal threadLocal = CoordinatorLayout.f7179v;
                    Map map = (Map) threadLocal.get();
                    if (map == null) {
                        map = new HashMap();
                        threadLocal.set(map);
                    }
                    Constructor<?> constructor = (Constructor) map.get(string);
                    if (constructor == null) {
                        constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f7178u);
                        constructor.setAccessible(true);
                        map.put(string, constructor);
                    }
                    bVar = (b) constructor.newInstance(new Object[]{context, attributeSet});
                } catch (Exception e9) {
                    throw new RuntimeException(c.j("Could not inflate Behavior subclass ", string), e9);
                }
            }
            this.f1360a = bVar;
        }
        obtainStyledAttributes.recycle();
        b bVar2 = this.f1360a;
        if (bVar2 != null) {
            bVar2.g(this);
        }
    }

    public e(e eVar) {
        super(eVar);
    }

    public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
    }

    public e(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
    }
}
