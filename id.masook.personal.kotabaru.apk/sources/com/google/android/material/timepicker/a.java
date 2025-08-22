package com.google.android.material.timepicker;

import android.text.Editable;
import android.text.TextUtils;
import com.google.android.material.chip.Chip;
import y3.C;

public final class a extends C {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ChipTextInputComboView f14288a;

    public a(ChipTextInputComboView chipTextInputComboView) {
        this.f14288a = chipTextInputComboView;
    }

    public final void afterTextChanged(Editable editable) {
        boolean isEmpty = TextUtils.isEmpty(editable);
        ChipTextInputComboView chipTextInputComboView = this.f14288a;
        if (isEmpty) {
            chipTextInputComboView.f14258a.setText(ChipTextInputComboView.a(chipTextInputComboView, "00"));
            return;
        }
        String a3 = ChipTextInputComboView.a(chipTextInputComboView, editable);
        Chip chip = chipTextInputComboView.f14258a;
        if (TextUtils.isEmpty(a3)) {
            a3 = ChipTextInputComboView.a(chipTextInputComboView, "00");
        }
        chip.setText(a3);
    }
}
