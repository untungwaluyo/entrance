package com.facebook.stetho.inspector.elements;

import com.facebook.stetho.common.Accumulator;
import com.facebook.stetho.common.Util;

public abstract class AbstractChainedDescriptor<E> extends Descriptor<E> implements ChainedDescriptor<E> {
    private Descriptor<? super E> mSuper;

    public final void getAttributes(E e9, AttributeAccumulator attributeAccumulator) {
        this.mSuper.getAttributes(e9, attributeAccumulator);
        onGetAttributes(e9, attributeAccumulator);
    }

    public final void getChildren(E e9, Accumulator<Object> accumulator) {
        this.mSuper.getChildren(e9, accumulator);
        onGetChildren(e9, accumulator);
    }

    public void getComputedStyles(E e9, ComputedStyleAccumulator computedStyleAccumulator) {
        this.mSuper.getComputedStyles(e9, computedStyleAccumulator);
        onGetComputedStyles(e9, computedStyleAccumulator);
    }

    public final String getLocalName(E e9) {
        return onGetLocalName(e9);
    }

    public final String getNodeName(E e9) {
        return onGetNodeName(e9);
    }

    public final NodeType getNodeType(E e9) {
        return onGetNodeType(e9);
    }

    public final String getNodeValue(E e9) {
        return onGetNodeValue(e9);
    }

    public final void getStyleRuleNames(E e9, StyleRuleNameAccumulator styleRuleNameAccumulator) {
        this.mSuper.getStyleRuleNames(e9, styleRuleNameAccumulator);
        onGetStyleRuleNames(e9, styleRuleNameAccumulator);
    }

    public final void getStyles(E e9, String str, StyleAccumulator styleAccumulator) {
        this.mSuper.getStyles(e9, str, styleAccumulator);
        onGetStyles(e9, str, styleAccumulator);
    }

    public final Descriptor<? super E> getSuper() {
        return this.mSuper;
    }

    public final void hook(E e9) {
        verifyThreadAccess();
        this.mSuper.hook(e9);
        onHook(e9);
    }

    public void onGetAttributes(E e9, AttributeAccumulator attributeAccumulator) {
    }

    public void onGetChildren(E e9, Accumulator<Object> accumulator) {
    }

    public void onGetComputedStyles(E e9, ComputedStyleAccumulator computedStyleAccumulator) {
    }

    public String onGetLocalName(E e9) {
        return this.mSuper.getLocalName(e9);
    }

    public String onGetNodeName(E e9) {
        return this.mSuper.getNodeName(e9);
    }

    public NodeType onGetNodeType(E e9) {
        return this.mSuper.getNodeType(e9);
    }

    public String onGetNodeValue(E e9) {
        return this.mSuper.getNodeValue(e9);
    }

    public void onGetStyleRuleNames(E e9, StyleRuleNameAccumulator styleRuleNameAccumulator) {
    }

    public void onGetStyles(E e9, String str, StyleAccumulator styleAccumulator) {
    }

    public void onHook(E e9) {
    }

    public void onSetAttributesAsText(E e9, String str) {
        this.mSuper.setAttributesAsText(e9, str);
    }

    public void onSetStyle(E e9, String str, String str2, String str3) {
    }

    public void onUnhook(E e9) {
    }

    public final void setAttributesAsText(E e9, String str) {
        onSetAttributesAsText(e9, str);
    }

    public final void setStyle(E e9, String str, String str2, String str3) {
        this.mSuper.setStyle(e9, str, str2, str3);
        onSetStyle(e9, str, str2, str3);
    }

    public void setSuper(Descriptor<? super E> descriptor) {
        Util.throwIfNull(descriptor);
        Descriptor<? super E> descriptor2 = this.mSuper;
        if (descriptor == descriptor2) {
            return;
        }
        if (descriptor2 == null) {
            this.mSuper = descriptor;
            return;
        }
        throw new IllegalStateException();
    }

    public final void unhook(E e9) {
        verifyThreadAccess();
        onUnhook(e9);
        this.mSuper.unhook(e9);
    }
}
