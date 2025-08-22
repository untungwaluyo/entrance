package p0;

import H2.i;
import I4.w;
import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import b3.C;
import java.nio.ByteBuffer;
import n0.C1438h;
import o0.C1479b;

/* renamed from: p0.b  reason: case insensitive filesystem */
public final class C1565b extends InputConnectionWrapper {

    /* renamed from: a  reason: collision with root package name */
    public final EditText f21948a;

    /* renamed from: b  reason: collision with root package name */
    public final C f21949b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1565b(EditText editText, InputConnection inputConnection, EditorInfo editorInfo) {
        super(inputConnection, false);
        int i6;
        C c9 = new C(26);
        this.f21948a = editText;
        this.f21949b = c9;
        if (C1438h.f20740k != null) {
            C1438h a3 = C1438h.a();
            if (a3.b() == 1 && editorInfo != null) {
                if (editorInfo.extras == null) {
                    editorInfo.extras = new Bundle();
                }
                i iVar = a3.f20745e;
                iVar.getClass();
                Bundle bundle = editorInfo.extras;
                C1479b bVar = (C1479b) ((w) iVar.f1922b).f2683b;
                int a7 = bVar.a(4);
                if (a7 != 0) {
                    i6 = ((ByteBuffer) bVar.f3203d).getInt(a7 + bVar.f3200a);
                } else {
                    i6 = 0;
                }
                bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", i6);
                Bundle bundle2 = editorInfo.extras;
                ((C1438h) iVar.f1923c).getClass();
                bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
            }
        }
    }

    public final boolean deleteSurroundingText(int i6, int i9) {
        Editable editableText = this.f21948a.getEditableText();
        this.f21949b.getClass();
        if (C.j(this, editableText, i6, i9, false) || super.deleteSurroundingText(i6, i9)) {
            return true;
        }
        return false;
    }

    public final boolean deleteSurroundingTextInCodePoints(int i6, int i9) {
        Editable editableText = this.f21948a.getEditableText();
        this.f21949b.getClass();
        if (C.j(this, editableText, i6, i9, true) || super.deleteSurroundingTextInCodePoints(i6, i9)) {
            return true;
        }
        return false;
    }
}
