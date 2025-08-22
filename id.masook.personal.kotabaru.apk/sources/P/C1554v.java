package p;

import K.a;
import N.e;
import N.f;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import c1.K;
import g6.V;
import h.C1014a;
import io.sentry.C1219j1;
import io.sentry.C1261v1;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import n0.C1438h;
import p0.C1565b;
import p0.C1568e;
import p0.h;

/* renamed from: p.v  reason: case insensitive filesystem */
public class C1554v {

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f21904d = {16843067, 16843068};

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f21905a = 2;

    /* renamed from: b  reason: collision with root package name */
    public View f21906b;

    /* renamed from: c  reason: collision with root package name */
    public Object f21907c;

    public /* synthetic */ C1554v() {
    }

    public KeyListener a(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((C1219j1) ((C1261v1) this.f21907c).f19476a).getClass();
        if (keyListener instanceof C1568e) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        return new C1568e(keyListener);
    }

    /* JADX INFO: finally extract failed */
    public void b(AttributeSet attributeSet, int i6) {
        switch (this.f21905a) {
            case 0:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.f21906b;
                V X2 = V.X(absSeekBar.getContext(), attributeSet, f21904d, i6);
                Drawable R4 = X2.R(0);
                if (R4 != null) {
                    if (R4 instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) R4;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i9 = 0; i9 < numberOfFrames; i9++) {
                            Drawable e9 = e(animationDrawable.getFrame(i9), true);
                            e9.setLevel(10000);
                            animationDrawable2.addFrame(e9, animationDrawable.getDuration(i9));
                        }
                        animationDrawable2.setLevel(10000);
                        R4 = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(R4);
                }
                Drawable R9 = X2.R(1);
                if (R9 != null) {
                    absSeekBar.setProgressDrawable(e(R9, false));
                }
                X2.Z();
                return;
            default:
                TypedArray obtainStyledAttributes = ((EditText) this.f21906b).getContext().obtainStyledAttributes(attributeSet, C1014a.f16813i, i6, 0);
                try {
                    boolean z9 = true;
                    if (obtainStyledAttributes.hasValue(14)) {
                        z9 = obtainStyledAttributes.getBoolean(14, true);
                    }
                    obtainStyledAttributes.recycle();
                    d(z9);
                    return;
                } catch (Throwable th) {
                    obtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public C1565b c(InputConnection inputConnection, EditorInfo editorInfo) {
        C1261v1 v1Var = (C1261v1) this.f21907c;
        if (inputConnection == null) {
            v1Var.getClass();
            inputConnection = null;
        } else {
            C1219j1 j1Var = (C1219j1) v1Var.f19476a;
            j1Var.getClass();
            if (!(inputConnection instanceof C1565b)) {
                inputConnection = new C1565b((EditText) j1Var.f19015b, inputConnection, editorInfo);
            }
        }
        return (C1565b) inputConnection;
    }

    public void d(boolean z9) {
        h hVar = (h) ((C1219j1) ((C1261v1) this.f21907c).f19476a).f19016c;
        if (hVar.f21962c != z9) {
            if (hVar.f21961b != null) {
                C1438h a3 = C1438h.a();
                R0 r02 = hVar.f21961b;
                a3.getClass();
                K.d(r02, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a3.f20741a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a3.f20742b.remove(r02);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            hVar.f21962c = z9;
            if (z9) {
                h.a(hVar.f21960a, C1438h.a().b());
            }
        }
    }

    public Drawable e(Drawable drawable, boolean z9) {
        boolean z10;
        if (drawable instanceof e) {
            f fVar = (f) ((e) drawable);
            Drawable drawable2 = fVar.f4158f;
            if (drawable2 != null) {
                fVar.g(e(drawable2, z9));
            }
        } else if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            Drawable[] drawableArr = new Drawable[numberOfLayers];
            for (int i6 = 0; i6 < numberOfLayers; i6++) {
                int id2 = layerDrawable.getId(i6);
                Drawable drawable3 = layerDrawable.getDrawable(i6);
                if (id2 == 16908301 || id2 == 16908303) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                drawableArr[i6] = e(drawable3, z10);
            }
            LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
            for (int i9 = 0; i9 < numberOfLayers; i9++) {
                layerDrawable2.setId(i9, layerDrawable.getId(i9));
                if (Build.VERSION.SDK_INT >= 23) {
                    a.q(layerDrawable, layerDrawable2, i9);
                }
            }
            return layerDrawable2;
        } else if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.f21907c) == null) {
                this.f21907c = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, (RectF) null, (float[]) null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            if (z9) {
                return new ClipDrawable(shapeDrawable, 3, 1);
            }
            return shapeDrawable;
        }
        return drawable;
    }

    public C1554v(AbsSeekBar absSeekBar) {
        this.f21906b = absSeekBar;
    }

    public C1554v(EditText editText) {
        this.f21906b = editText;
        this.f21907c = new C1261v1(editText);
    }
}
