package i;

import android.content.Context;
import android.content.ContextWrapper;
import android.support.v4.media.session.h;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: i.B  reason: case insensitive filesystem */
public final class C1065B implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final View f17217a;

    /* renamed from: b  reason: collision with root package name */
    public final String f17218b;

    /* renamed from: c  reason: collision with root package name */
    public Method f17219c;

    /* renamed from: d  reason: collision with root package name */
    public Context f17220d;

    public C1065B(View view, String str) {
        this.f17217a = view;
        this.f17218b = str;
    }

    public final void onClick(View view) {
        String str;
        Method method;
        if (this.f17219c == null) {
            View view2 = this.f17217a;
            Context context = view2.getContext();
            while (true) {
                String str2 = this.f17218b;
                if (context != null) {
                    try {
                        if (!context.isRestricted() && (method = context.getClass().getMethod(str2, new Class[]{View.class})) != null) {
                            this.f17219c = method;
                            this.f17220d = context;
                            break;
                        }
                    } catch (NoSuchMethodException unused) {
                    }
                    if (context instanceof ContextWrapper) {
                        context = ((ContextWrapper) context).getBaseContext();
                    } else {
                        context = null;
                    }
                } else {
                    int id2 = view2.getId();
                    if (id2 == -1) {
                        str = "";
                    } else {
                        str = " with id '" + view2.getContext().getResources().getResourceEntryName(id2) + "'";
                    }
                    StringBuilder s3 = h.s("Could not find method ", str2, "(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                    s3.append(view2.getClass());
                    s3.append(str);
                    throw new IllegalStateException(s3.toString());
                }
            }
        }
        try {
            this.f17219c.invoke(this.f17220d, new Object[]{view});
        } catch (IllegalAccessException e9) {
            throw new IllegalStateException("Could not execute non-public method for android:onClick", e9);
        } catch (InvocationTargetException e10) {
            throw new IllegalStateException("Could not execute method for android:onClick", e10);
        }
    }
}
