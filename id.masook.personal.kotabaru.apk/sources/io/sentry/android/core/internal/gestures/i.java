package io.sentry.android.core.internal.gestures;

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

public abstract class i implements Window.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final Window.Callback f18480a;

    public i(Window.Callback callback) {
        this.f18480a = callback;
    }

    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f18480a.dispatchGenericMotionEvent(motionEvent);
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.f18480a.dispatchKeyEvent(keyEvent);
    }

    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return this.f18480a.dispatchKeyShortcutEvent(keyEvent);
    }

    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f18480a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f18480a.dispatchTouchEvent(motionEvent);
    }

    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f18480a.dispatchTrackballEvent(motionEvent);
    }

    public final void onActionModeFinished(ActionMode actionMode) {
        this.f18480a.onActionModeFinished(actionMode);
    }

    public final void onActionModeStarted(ActionMode actionMode) {
        this.f18480a.onActionModeStarted(actionMode);
    }

    public final void onAttachedToWindow() {
        this.f18480a.onAttachedToWindow();
    }

    public void onContentChanged() {
        this.f18480a.onContentChanged();
    }

    public final boolean onCreatePanelMenu(int i6, Menu menu) {
        return this.f18480a.onCreatePanelMenu(i6, menu);
    }

    public final View onCreatePanelView(int i6) {
        return this.f18480a.onCreatePanelView(i6);
    }

    public final void onDetachedFromWindow() {
        this.f18480a.onDetachedFromWindow();
    }

    public final boolean onMenuItemSelected(int i6, MenuItem menuItem) {
        return this.f18480a.onMenuItemSelected(i6, menuItem);
    }

    public final boolean onMenuOpened(int i6, Menu menu) {
        return this.f18480a.onMenuOpened(i6, menu);
    }

    public final void onPanelClosed(int i6, Menu menu) {
        this.f18480a.onPanelClosed(i6, menu);
    }

    public final boolean onPreparePanel(int i6, View view, Menu menu) {
        return this.f18480a.onPreparePanel(i6, view, menu);
    }

    public final boolean onSearchRequested() {
        return this.f18480a.onSearchRequested();
    }

    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f18480a.onWindowAttributesChanged(layoutParams);
    }

    public final void onWindowFocusChanged(boolean z9) {
        this.f18480a.onWindowFocusChanged(z9);
    }

    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return this.f18480a.onWindowStartingActionMode(callback);
    }

    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return this.f18480a.onSearchRequested(searchEvent);
    }

    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i6) {
        return this.f18480a.onWindowStartingActionMode(callback, i6);
    }
}
