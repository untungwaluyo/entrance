package K3;

import V.C0192b;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.textfield.TextInputLayout;

public final class z extends C0192b {

    /* renamed from: a  reason: collision with root package name */
    public final TextInputLayout f3537a;

    public z(TextInputLayout textInputLayout) {
        this.f3537a = textInputLayout;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        Editable editable;
        boolean z9;
        String str;
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        TextInputLayout textInputLayout = this.f3537a;
        EditText editText = textInputLayout.getEditText();
        if (editText != null) {
            editable = editText.getText();
        } else {
            editable = null;
        }
        CharSequence hint = textInputLayout.getHint();
        CharSequence error = textInputLayout.getError();
        CharSequence placeholderText = textInputLayout.getPlaceholderText();
        int counterMaxLength = textInputLayout.getCounterMaxLength();
        CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
        boolean isEmpty = TextUtils.isEmpty(editable);
        boolean isEmpty2 = TextUtils.isEmpty(hint);
        boolean z10 = textInputLayout.f14205J0;
        boolean isEmpty3 = TextUtils.isEmpty(error);
        if (!isEmpty3 || !TextUtils.isEmpty(counterOverflowDescription)) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (!isEmpty2) {
            str = hint.toString();
        } else {
            str = "";
        }
        x xVar = textInputLayout.f14226b;
        AppCompatTextView appCompatTextView = xVar.f3526b;
        if (appCompatTextView.getVisibility() == 0) {
            accessibilityNodeInfoCompat.n0(appCompatTextView);
            accessibilityNodeInfoCompat.C0(appCompatTextView);
        } else {
            accessibilityNodeInfoCompat.C0(xVar.f3528d);
        }
        if (!isEmpty) {
            accessibilityNodeInfoCompat.B0(editable);
        } else if (!TextUtils.isEmpty(str)) {
            accessibilityNodeInfoCompat.B0(str);
            if (!z10 && placeholderText != null) {
                accessibilityNodeInfoCompat.B0(str + ", " + placeholderText);
            }
        } else if (placeholderText != null) {
            accessibilityNodeInfoCompat.B0(placeholderText);
        }
        if (!TextUtils.isEmpty(str)) {
            if (Build.VERSION.SDK_INT >= 26) {
                accessibilityNodeInfoCompat.m0(str);
            } else {
                if (!isEmpty) {
                    str = editable + ", " + str;
                }
                accessibilityNodeInfoCompat.B0(str);
            }
            accessibilityNodeInfoCompat.x0(isEmpty);
        }
        if (editable == null || editable.length() != counterMaxLength) {
            counterMaxLength = -1;
        }
        accessibilityNodeInfoCompat.o0(counterMaxLength);
        if (z9) {
            if (isEmpty3) {
                error = counterOverflowDescription;
            }
            accessibilityNodeInfoCompat.i0(error);
        }
        AppCompatTextView appCompatTextView2 = textInputLayout.j.f3510y;
        if (appCompatTextView2 != null) {
            accessibilityNodeInfoCompat.n0(appCompatTextView2);
        }
        textInputLayout.f14227c.b().n(accessibilityNodeInfoCompat);
    }

    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        this.f3537a.f14227c.b().o(accessibilityEvent);
    }
}
