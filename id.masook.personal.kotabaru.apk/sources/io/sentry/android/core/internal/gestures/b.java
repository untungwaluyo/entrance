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

public final class b implements Window.Callback {
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return false;
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return false;
    }

    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return false;
    }

    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return false;
    }

    public final void onActionModeFinished(ActionMode actionMode) {
    }

    public final void onActionModeStarted(ActionMode actionMode) {
    }

    public final void onAttachedToWindow() {
    }

    public final void onContentChanged() {
    }

    public final boolean onCreatePanelMenu(int i6, Menu menu) {
        return false;
    }

    public final View onCreatePanelView(int i6) {
        return null;
    }

    public final void onDetachedFromWindow() {
    }

    public final boolean onMenuItemSelected(int i6, MenuItem menuItem) {
        return false;
    }

    public final boolean onMenuOpened(int i6, Menu menu) {
        return false;
    }

    public final void onPanelClosed(int i6, Menu menu) {
    }

    public final boolean onPreparePanel(int i6, View view, Menu menu) {
        return false;
    }

    public final boolean onSearchRequested() {
        return false;
    }

    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
    }

    public final void onWindowFocusChanged(boolean z9) {
    }

    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }

    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return false;
    }

    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i6) {
        return null;
    }
}
