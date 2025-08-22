package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.V;
import java.util.ArrayList;

public final class X0 extends V implements Y0 {
    public X0() {
        super(MutationPayload$ViewNodeDelta.DEFAULT_INSTANCE);
    }

    public final void a(double d9) {
        copyOnWrite();
        ((MutationPayload$ViewNodeDelta) this.instance).setRenderNodeId(d9);
    }

    public final void b(int i6) {
        copyOnWrite();
        ((MutationPayload$ViewNodeDelta) this.instance).setHeight(i6);
    }

    public final void c(int i6) {
        copyOnWrite();
        ((MutationPayload$ViewNodeDelta) this.instance).setId(i6);
    }

    public final void d(int i6) {
        copyOnWrite();
        ((MutationPayload$ViewNodeDelta) this.instance).setViewHeight(i6);
    }

    public final void e(int i6) {
        copyOnWrite();
        ((MutationPayload$ViewNodeDelta) this.instance).setViewWidth(i6);
    }

    public final void f(int i6) {
        copyOnWrite();
        ((MutationPayload$ViewNodeDelta) this.instance).setViewX(i6);
    }

    public final void g(int i6) {
        copyOnWrite();
        ((MutationPayload$ViewNodeDelta) this.instance).setViewY(i6);
    }

    public final void h(int i6) {
        copyOnWrite();
        ((MutationPayload$ViewNodeDelta) this.instance).setWidth(i6);
    }

    public final void i(int i6) {
        copyOnWrite();
        ((MutationPayload$ViewNodeDelta) this.instance).setX(i6);
    }

    public final void j(int i6) {
        copyOnWrite();
        ((MutationPayload$ViewNodeDelta) this.instance).setY(i6);
    }

    public final void a(boolean z9) {
        copyOnWrite();
        ((MutationPayload$ViewNodeDelta) this.instance).setClickable(z9);
    }

    public final void b(boolean z9) {
        copyOnWrite();
        ((MutationPayload$ViewNodeDelta) this.instance).setIgnoreClicks(z9);
    }

    public final void c(String str) {
        copyOnWrite();
        ((MutationPayload$ViewNodeDelta) this.instance).setType(str);
    }

    public final void d(boolean z9) {
        copyOnWrite();
        ((MutationPayload$ViewNodeDelta) this.instance).setIsWebView(z9);
    }

    public final void e(boolean z9) {
        copyOnWrite();
        ((MutationPayload$ViewNodeDelta) this.instance).setVisible(z9);
    }

    public final void a(int i6) {
        copyOnWrite();
        ((MutationPayload$ViewNodeDelta) this.instance).setBackgroundColor(i6);
    }

    public final void b(String str) {
        copyOnWrite();
        ((MutationPayload$ViewNodeDelta) this.instance).setText(str);
    }

    public final void c(boolean z9) {
        copyOnWrite();
        ((MutationPayload$ViewNodeDelta) this.instance).setIsMasked(z9);
    }

    public final void a(ArrayList arrayList) {
        copyOnWrite();
        ((MutationPayload$ViewNodeDelta) this.instance).addAllChildren(arrayList);
    }

    public final void a(String str) {
        copyOnWrite();
        ((MutationPayload$ViewNodeDelta) this.instance).setIdEntryName(str);
    }

    public final void a() {
        copyOnWrite();
        ((MutationPayload$ViewNodeDelta) this.instance).setIsBackgroundColorSet(true);
    }
}
