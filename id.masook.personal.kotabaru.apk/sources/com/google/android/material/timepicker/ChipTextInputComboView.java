package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.google.android.material.chip.Chip;
import com.google.android.material.textfield.TextInputLayout;
import id.masook.personal.kotabaru.R;
import l3.C1397a;

class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* renamed from: a  reason: collision with root package name */
    public final Chip f14258a;

    /* renamed from: b  reason: collision with root package name */
    public final EditText f14259b;

    public ChipTextInputComboView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        LayoutInflater from = LayoutInflater.from(context);
        Chip chip = (Chip) from.inflate(R.layout.material_time_chip, this, false);
        this.f14258a = chip;
        chip.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) from.inflate(R.layout.material_time_input, this, false);
        EditText editText = textInputLayout.getEditText();
        this.f14259b = editText;
        editText.setVisibility(4);
        editText.addTextChangedListener(new a(this));
        if (Build.VERSION.SDK_INT >= 24) {
            editText.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
        }
        addView(chip);
        addView(textInputLayout);
        editText.setId(ViewCompat.f());
        ViewCompat.l0((TextView) findViewById(R.id.material_label), editText.getId());
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
    }

    public static String a(ChipTextInputComboView chipTextInputComboView, CharSequence charSequence) {
        try {
            return String.format(chipTextInputComboView.getResources().getConfiguration().locale, "%02d", new Object[]{Integer.valueOf(Integer.parseInt(String.valueOf(charSequence)))});
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public final boolean isChecked() {
        return this.f14258a.isChecked();
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (Build.VERSION.SDK_INT >= 24) {
            this.f14259b.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
        }
    }

    public final void setChecked(boolean z9) {
        int i6;
        Chip chip = this.f14258a;
        chip.setChecked(z9);
        int i9 = 0;
        if (z9) {
            i6 = 0;
        } else {
            i6 = 4;
        }
        EditText editText = this.f14259b;
        editText.setVisibility(i6);
        if (z9) {
            i9 = 8;
        }
        chip.setVisibility(i9);
        if (chip.isChecked()) {
            editText.requestFocus();
            editText.post(new C1397a(editText, 1));
        }
    }

    public final void setOnClickListener(View.OnClickListener onClickListener) {
        this.f14258a.setOnClickListener(onClickListener);
    }

    public final void setTag(int i6, Object obj) {
        this.f14258a.setTag(i6, obj);
    }

    public final void toggle() {
        this.f14258a.toggle();
    }
}
