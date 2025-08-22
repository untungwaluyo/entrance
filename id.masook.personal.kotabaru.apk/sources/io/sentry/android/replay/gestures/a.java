package io.sentry.android.replay.gestures;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.capture.n;
import io.sentry.android.replay.o;
import io.sentry.android.replay.p;
import io.sentry.m2;
import java.util.List;
import kotlin.jvm.internal.k;

public final class a implements Window.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final Window.Callback f18734a;

    /* renamed from: b  reason: collision with root package name */
    public final m2 f18735b;

    /* renamed from: c  reason: collision with root package name */
    public final ReplayIntegration f18736c;

    public a(m2 m2Var, ReplayIntegration replayIntegration, Window.Callback callback) {
        this.f18734a = callback;
        this.f18735b = m2Var;
        this.f18736c = replayIntegration;
    }

    public final boolean a(MotionEvent motionEvent) {
        Window.Callback callback = this.f18734a;
        if (callback == null) {
            return false;
        }
        return callback.dispatchTouchEvent(motionEvent);
    }

    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        Window.Callback callback = this.f18734a;
        if (callback == null) {
            return false;
        }
        return callback.dispatchGenericMotionEvent(motionEvent);
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Window.Callback callback = this.f18734a;
        if (callback == null) {
            return false;
        }
        return callback.dispatchKeyEvent(keyEvent);
    }

    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        Window.Callback callback = this.f18734a;
        if (callback == null) {
            return false;
        }
        return callback.dispatchKeyShortcutEvent(keyEvent);
    }

    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        Window.Callback callback = this.f18734a;
        if (callback == null) {
            return false;
        }
        return callback.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        n nVar;
        if (motionEvent != null) {
            MotionEvent obtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
            k.e(obtainNoHistory, "obtainNoHistory(event)");
            try {
                ReplayIntegration replayIntegration = this.f18736c;
                if (replayIntegration.j.get()) {
                    o oVar = replayIntegration.f18653p;
                    if ((oVar.f18761a == p.STARTED || oVar.f18761a == p.RESUMED) && (nVar = replayIntegration.f18649l) != null) {
                        nVar.a(obtainNoHistory);
                    }
                }
            } catch (Throwable th) {
                obtainNoHistory.recycle();
                throw th;
            }
            obtainNoHistory.recycle();
        }
        return a(motionEvent);
    }

    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        Window.Callback callback = this.f18734a;
        if (callback == null) {
            return false;
        }
        return callback.dispatchTrackballEvent(motionEvent);
    }

    public final void onActionModeFinished(ActionMode actionMode) {
        Window.Callback callback = this.f18734a;
        if (callback != null) {
            callback.onActionModeFinished(actionMode);
        }
    }

    public final void onActionModeStarted(ActionMode actionMode) {
        Window.Callback callback = this.f18734a;
        if (callback != null) {
            callback.onActionModeStarted(actionMode);
        }
    }

    public final void onAttachedToWindow() {
        Window.Callback callback = this.f18734a;
        if (callback != null) {
            callback.onAttachedToWindow();
        }
    }

    public final void onContentChanged() {
        Window.Callback callback = this.f18734a;
        if (callback != null) {
            callback.onContentChanged();
        }
    }

    public final boolean onCreatePanelMenu(int i6, Menu menu) {
        Window.Callback callback = this.f18734a;
        if (callback == null) {
            return false;
        }
        return callback.onCreatePanelMenu(i6, menu);
    }

    public final View onCreatePanelView(int i6) {
        Window.Callback callback = this.f18734a;
        if (callback == null) {
            return null;
        }
        return callback.onCreatePanelView(i6);
    }

    public final void onDetachedFromWindow() {
        Window.Callback callback = this.f18734a;
        if (callback != null) {
            callback.onDetachedFromWindow();
        }
    }

    public final boolean onMenuItemSelected(int i6, MenuItem menuItem) {
        Window.Callback callback = this.f18734a;
        if (callback == null) {
            return false;
        }
        return callback.onMenuItemSelected(i6, menuItem);
    }

    public final boolean onMenuOpened(int i6, Menu menu) {
        Window.Callback callback = this.f18734a;
        if (callback == null) {
            return false;
        }
        return callback.onMenuOpened(i6, menu);
    }

    public final void onPanelClosed(int i6, Menu menu) {
        Window.Callback callback = this.f18734a;
        if (callback != null) {
            callback.onPanelClosed(i6, menu);
        }
    }

    public final void onPointerCaptureChanged(boolean z9) {
        Window.Callback callback = this.f18734a;
        if (callback != null) {
            callback.onPointerCaptureChanged(z9);
        }
    }

    public final boolean onPreparePanel(int i6, View view, Menu menu) {
        Window.Callback callback = this.f18734a;
        if (callback == null) {
            return false;
        }
        return callback.onPreparePanel(i6, view, menu);
    }

    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i6) {
        Window.Callback callback = this.f18734a;
        if (callback != null) {
            callback.onProvideKeyboardShortcuts(list, menu, i6);
        }
    }

    public final boolean onSearchRequested() {
        Window.Callback callback = this.f18734a;
        if (callback == null) {
            return false;
        }
        return callback.onSearchRequested();
    }

    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        Window.Callback callback = this.f18734a;
        if (callback != null) {
            callback.onWindowAttributesChanged(layoutParams);
        }
    }

    public final void onWindowFocusChanged(boolean z9) {
        Window.Callback callback = this.f18734a;
        if (callback != null) {
            callback.onWindowFocusChanged(z9);
        }
    }

    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        Window.Callback callback2 = this.f18734a;
        if (callback2 == null) {
            return null;
        }
        return callback2.onWindowStartingActionMode(callback);
    }

    public final boolean onSearchRequested(SearchEvent searchEvent) {
        Window.Callback callback = this.f18734a;
        if (callback == null) {
            return false;
        }
        return callback.onSearchRequested(searchEvent);
    }

    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i6) {
        Window.Callback callback2 = this.f18734a;
        if (callback2 == null) {
            return null;
        }
        return callback2.onWindowStartingActionMode(callback, i6);
    }
}
