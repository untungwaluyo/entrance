package com.facebook.stetho.inspector.elements;

import com.facebook.stetho.common.Accumulator;
import com.facebook.stetho.common.ThreadBound;

public interface NodeDescriptor<E> extends ThreadBound {
    void getAttributes(E e9, AttributeAccumulator attributeAccumulator);

    void getChildren(E e9, Accumulator<Object> accumulator);

    void getComputedStyles(E e9, ComputedStyleAccumulator computedStyleAccumulator);

    String getLocalName(E e9);

    String getNodeName(E e9);

    NodeType getNodeType(E e9);

    String getNodeValue(E e9);

    void getStyleRuleNames(E e9, StyleRuleNameAccumulator styleRuleNameAccumulator);

    void getStyles(E e9, String str, StyleAccumulator styleAccumulator);

    void hook(E e9);

    void setAttributesAsText(E e9, String str);

    void setStyle(E e9, String str, String str2, String str3);

    void unhook(E e9);
}
