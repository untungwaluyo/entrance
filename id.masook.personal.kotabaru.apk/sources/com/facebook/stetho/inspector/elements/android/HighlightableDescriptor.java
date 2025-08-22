package com.facebook.stetho.inspector.elements.android;

import android.graphics.Rect;
import android.view.View;

public interface HighlightableDescriptor<E> {
    Object getElementToHighlightAtPosition(E e9, int i6, int i9, Rect rect);

    View getViewAndBoundsForHighlighting(E e9, Rect rect);
}
