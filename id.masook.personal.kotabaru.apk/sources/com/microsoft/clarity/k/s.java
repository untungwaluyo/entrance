package com.microsoft.clarity.k;

import V7.a;
import V7.l;
import android.os.Build;
import android.view.ActionMode;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import com.microsoft.clarity.i.p;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import com.microsoft.clarity.q.g;
import kotlin.jvm.internal.k;

public final class s implements Window.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final ScreenMetadata f15131a;

    /* renamed from: b  reason: collision with root package name */
    public final Window.Callback f15132b;

    /* renamed from: c  reason: collision with root package name */
    public final GestureDetector f15133c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f15134d = true;

    /* renamed from: e  reason: collision with root package name */
    public int f15135e;

    /* renamed from: f  reason: collision with root package name */
    public Integer f15136f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ x f15137g;

    public s(x xVar, ScreenMetadata screenMetadata, Window window) {
        k.f(screenMetadata, "screenMetadata");
        k.f(window, "window");
        this.f15137g = xVar;
        this.f15131a = screenMetadata;
        Window.Callback callback = window.getCallback();
        k.e(callback, "window.callback");
        this.f15132b = callback;
        this.f15133c = new GestureDetector(window.getContext(), new o(xVar, screenMetadata, window.getDecorView().getRootView().getUniqueDrawingId()));
    }

    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f15132b.dispatchGenericMotionEvent(motionEvent);
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        g.a((a) new p(keyEvent, this.f15137g, this), (l) null, (p) null, 30);
        return this.f15132b.dispatchKeyEvent(keyEvent);
    }

    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return this.f15132b.dispatchKeyShortcutEvent(keyEvent);
    }

    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f15132b.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        k.f(motionEvent, "event");
        if (this.f15134d) {
            g.a((a) new q(motionEvent, this, this.f15137g), (l) new r(this.f15137g), (p) null, 26);
        }
        return this.f15132b.dispatchTouchEvent(motionEvent);
    }

    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f15132b.dispatchTrackballEvent(motionEvent);
    }

    public final void onActionModeFinished(ActionMode actionMode) {
        this.f15132b.onActionModeFinished(actionMode);
    }

    public final void onActionModeStarted(ActionMode actionMode) {
        this.f15132b.onActionModeStarted(actionMode);
    }

    public final void onAttachedToWindow() {
        this.f15132b.onAttachedToWindow();
    }

    public final void onContentChanged() {
        this.f15132b.onContentChanged();
    }

    public final boolean onCreatePanelMenu(int i6, Menu menu) {
        k.f(menu, "menu");
        return this.f15132b.onCreatePanelMenu(i6, menu);
    }

    public final View onCreatePanelView(int i6) {
        return this.f15132b.onCreatePanelView(i6);
    }

    public final void onDetachedFromWindow() {
        this.f15132b.onDetachedFromWindow();
    }

    public final boolean onMenuItemSelected(int i6, MenuItem menuItem) {
        k.f(menuItem, "item");
        return this.f15132b.onMenuItemSelected(i6, menuItem);
    }

    public final boolean onMenuOpened(int i6, Menu menu) {
        k.f(menu, "menu");
        return this.f15132b.onMenuOpened(i6, menu);
    }

    public final void onPanelClosed(int i6, Menu menu) {
        k.f(menu, "menu");
        this.f15132b.onPanelClosed(i6, menu);
    }

    public final boolean onPreparePanel(int i6, View view, Menu menu) {
        k.f(menu, "menu");
        return this.f15132b.onPreparePanel(i6, view, menu);
    }

    public final boolean onSearchRequested() {
        return this.f15132b.onSearchRequested();
    }

    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f15132b.onWindowAttributesChanged(layoutParams);
    }

    public final void onWindowFocusChanged(boolean z9) {
        this.f15132b.onWindowFocusChanged(z9);
    }

    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return this.f15132b.onWindowStartingActionMode(callback);
    }

    public final boolean onSearchRequested(SearchEvent searchEvent) {
        if (Build.VERSION.SDK_INT >= 23) {
            return this.f15132b.onSearchRequested(searchEvent);
        }
        return false;
    }

    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i6) {
        if (Build.VERSION.SDK_INT >= 23) {
            return this.f15132b.onWindowStartingActionMode(callback, i6);
        }
        return null;
    }
}
