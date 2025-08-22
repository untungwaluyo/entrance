package p;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import androidx.vectordrawable.graphics.drawable.p;
import k.C1316e;
import l.C1380a;

public final class C0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f21652a;

    public /* synthetic */ C0(int i6) {
        this.f21652a = i6;
    }

    public final Drawable a(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
        switch (this.f21652a) {
            case 0:
                String classAttribute = attributeSet.getClassAttribute();
                if (classAttribute == null) {
                    return null;
                }
                try {
                    Drawable drawable = (Drawable) C0.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    C1380a.c(drawable, context.getResources(), xmlResourceParser, attributeSet, theme);
                    return drawable;
                } catch (Exception unused) {
                    return null;
                }
            case 1:
                try {
                    return C1316e.e(context, context.getResources(), xmlResourceParser, attributeSet, theme);
                } catch (Exception unused2) {
                    return null;
                }
            case 2:
                try {
                    return AnimatedVectorDrawableCompat.b(context, context.getResources(), xmlResourceParser, attributeSet, theme);
                } catch (Exception unused3) {
                    return null;
                }
            default:
                try {
                    Resources resources = context.getResources();
                    p pVar = new p();
                    pVar.inflate(resources, xmlResourceParser, attributeSet, theme);
                    return pVar;
                } catch (Exception unused4) {
                    return null;
                }
        }
    }
}
