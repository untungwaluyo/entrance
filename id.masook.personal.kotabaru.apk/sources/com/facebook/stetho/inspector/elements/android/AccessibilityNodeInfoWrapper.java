package com.facebook.stetho.inspector.elements.android;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.stetho.common.android.AccessibilityUtil;

public final class AccessibilityNodeInfoWrapper {
    public static AccessibilityNodeInfoCompat createNodeInfoFromView(View view) {
        AccessibilityNodeInfoCompat P9 = AccessibilityNodeInfoCompat.P();
        ViewCompat.Q(view, P9);
        return P9;
    }

    public static String getActions(View view) {
        String str;
        AccessibilityNodeInfoCompat createNodeInfoFromView = createNodeInfoFromView(view);
        try {
            StringBuilder sb = new StringBuilder();
            for (AccessibilityNodeInfoCompat.AccessibilityActionCompat next : createNodeInfoFromView.g()) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                int b9 = next.b();
                if (b9 == 1) {
                    sb.append("focus");
                } else if (b9 != 2) {
                    switch (b9) {
                        case 4:
                            sb.append("select");
                            break;
                        case 8:
                            sb.append("clear-selection");
                            break;
                        case 16:
                            sb.append("click");
                            break;
                        case 32:
                            sb.append("long-click");
                            break;
                        case 64:
                            sb.append("accessibility-focus");
                            break;
                        case 128:
                            sb.append("clear-accessibility-focus");
                            break;
                        case 256:
                            sb.append("next-at-movement-granularity");
                            break;
                        case 512:
                            sb.append("previous-at-movement-granularity");
                            break;
                        case 1024:
                            sb.append("next-html-element");
                            break;
                        case 2048:
                            sb.append("previous-html-element");
                            break;
                        case 4096:
                            sb.append("scroll-forward");
                            break;
                        case 8192:
                            sb.append("scroll-backward");
                            break;
                        case 16384:
                            sb.append("copy");
                            break;
                        case 32768:
                            sb.append("paste");
                            break;
                        case 65536:
                            sb.append("cut");
                            break;
                        case 131072:
                            sb.append("set-selection");
                            break;
                        default:
                            CharSequence c9 = next.c();
                            if (c9 == null) {
                                sb.append("unknown");
                                break;
                            } else {
                                sb.append(c9);
                                break;
                            }
                    }
                } else {
                    sb.append("clear-focus");
                }
            }
            if (sb.length() > 0) {
                str = sb.toString();
            } else {
                str = null;
            }
            createNodeInfoFromView.T();
            return str;
        } catch (Throwable th) {
            createNodeInfoFromView.T();
            throw th;
        }
    }

    public static CharSequence getDescription(View view) {
        CharSequence charSequence;
        AccessibilityNodeInfoCompat createNodeInfoFromView = createNodeInfoFromView(view);
        try {
            CharSequence p5 = createNodeInfoFromView.p();
            CharSequence v9 = createNodeInfoFromView.v();
            boolean isEmpty = TextUtils.isEmpty(v9);
            boolean z9 = view instanceof EditText;
            if (!TextUtils.isEmpty(p5) && (!z9 || isEmpty)) {
                createNodeInfoFromView.T();
                return p5;
            } else if (!isEmpty) {
                createNodeInfoFromView.T();
                return v9;
            } else {
                String str = null;
                if (view instanceof ViewGroup) {
                    StringBuilder sb = new StringBuilder();
                    ViewGroup viewGroup = (ViewGroup) view;
                    int childCount = viewGroup.getChildCount();
                    for (int i6 = 0; i6 < childCount; i6++) {
                        View childAt = viewGroup.getChildAt(i6);
                        AccessibilityNodeInfoCompat P9 = AccessibilityNodeInfoCompat.P();
                        ViewCompat.Q(childAt, P9);
                        if (!AccessibilityUtil.isSpeakingNode(P9, childAt) || AccessibilityUtil.isAccessibilityFocusable(P9, childAt)) {
                            charSequence = null;
                        } else {
                            charSequence = getDescription(childAt);
                        }
                        if (!TextUtils.isEmpty(charSequence)) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(charSequence);
                        }
                        P9.T();
                    }
                    if (sb.length() > 0) {
                        str = sb.toString();
                    }
                    createNodeInfoFromView.T();
                    return str;
                }
                createNodeInfoFromView.T();
                return null;
            }
        } catch (Throwable th) {
            createNodeInfoFromView.T();
            throw th;
        }
    }

    public static String getFocusableReasons(View view) {
        AccessibilityNodeInfoCompat createNodeInfoFromView = createNodeInfoFromView(view);
        try {
            boolean hasText = AccessibilityUtil.hasText(createNodeInfoFromView);
            boolean A9 = createNodeInfoFromView.A();
            boolean hasNonActionableSpeakingDescendants = AccessibilityUtil.hasNonActionableSpeakingDescendants(createNodeInfoFromView, view);
            if (AccessibilityUtil.isActionableForAccessibility(createNodeInfoFromView)) {
                if (createNodeInfoFromView.m() <= 0) {
                    return "View is actionable and has no children.";
                }
                if (hasText) {
                    createNodeInfoFromView.T();
                    return "View is actionable and has a description.";
                } else if (A9) {
                    createNodeInfoFromView.T();
                    return "View is actionable and checkable.";
                } else if (hasNonActionableSpeakingDescendants) {
                    createNodeInfoFromView.T();
                    return "View is actionable and has non-actionable descendants with descriptions.";
                }
            }
            if (AccessibilityUtil.isTopLevelScrollItem(createNodeInfoFromView, view)) {
                if (hasText) {
                    createNodeInfoFromView.T();
                    return "View is a direct child of a scrollable container and has a description.";
                } else if (A9) {
                    createNodeInfoFromView.T();
                    return "View is a direct child of a scrollable container and is checkable.";
                } else if (hasNonActionableSpeakingDescendants) {
                    createNodeInfoFromView.T();
                    return "View is a direct child of a scrollable container and has non-actionable descendants with descriptions.";
                }
            }
            if (hasText) {
                createNodeInfoFromView.T();
                return "View has a description and is not actionable, but has no actionable ancestor.";
            }
            createNodeInfoFromView.T();
            return null;
        } finally {
            createNodeInfoFromView.T();
        }
    }

    public static boolean getIgnored(View view) {
        int q5 = ViewCompat.q(view);
        if (q5 == 2 || q5 == 4) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            if (ViewCompat.q((View) parent) == 4) {
                return true;
            }
        }
        AccessibilityNodeInfoCompat createNodeInfoFromView = createNodeInfoFromView(view);
        try {
            if (!createNodeInfoFromView.O()) {
                return true;
            }
            if (AccessibilityUtil.isAccessibilityFocusable(createNodeInfoFromView, view)) {
                if (createNodeInfoFromView.m() <= 0) {
                    createNodeInfoFromView.T();
                    return false;
                } else if (AccessibilityUtil.isSpeakingNode(createNodeInfoFromView, view)) {
                    createNodeInfoFromView.T();
                    return false;
                } else {
                    createNodeInfoFromView.T();
                    return true;
                }
            } else if (AccessibilityUtil.hasFocusableAncestor(createNodeInfoFromView, view) || !AccessibilityUtil.hasText(createNodeInfoFromView)) {
                createNodeInfoFromView.T();
                return true;
            } else {
                createNodeInfoFromView.T();
                return false;
            }
        } finally {
            createNodeInfoFromView.T();
        }
    }

    public static String getIgnoredReasons(View view) {
        int q5 = ViewCompat.q(view);
        if (q5 == 2) {
            return "View has importantForAccessibility set to 'NO'.";
        }
        if (q5 == 4) {
            return "View has importantForAccessibility set to 'NO_HIDE_DESCENDANTS'.";
        }
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            if (ViewCompat.q((View) parent) == 4) {
                return "An ancestor View has importantForAccessibility set to 'NO_HIDE_DESCENDANTS'.";
            }
        }
        AccessibilityNodeInfoCompat createNodeInfoFromView = createNodeInfoFromView(view);
        try {
            if (!createNodeInfoFromView.O()) {
                return "View is not visible.";
            }
            if (AccessibilityUtil.isAccessibilityFocusable(createNodeInfoFromView, view)) {
                createNodeInfoFromView.T();
                return "View is actionable, but has no description.";
            } else if (AccessibilityUtil.hasText(createNodeInfoFromView)) {
                createNodeInfoFromView.T();
                return "View is not actionable, and an ancestor View has co-opted its description.";
            } else {
                createNodeInfoFromView.T();
                return "View is not actionable and has no description.";
            }
        } finally {
            createNodeInfoFromView.T();
        }
    }

    public static boolean getIsAccessibilityFocused(View view) {
        AccessibilityNodeInfoCompat createNodeInfoFromView = createNodeInfoFromView(view);
        boolean z9 = createNodeInfoFromView.z();
        createNodeInfoFromView.T();
        return z9;
    }
}
