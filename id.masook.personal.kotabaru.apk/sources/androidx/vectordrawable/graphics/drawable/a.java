package androidx.vectordrawable.graphics.drawable;

import L.b;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import android.view.animation.AnimationUtils;
import java.util.ArrayList;
import java.util.Iterator;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f7819a = {16842755, 16843041, 16843093, 16843097, 16843551, 16843754, 16843771, 16843778, 16843779};

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f7820b = {16842755, 16843189, 16843190, 16843556, 16843557, 16843558, 16843866, 16843867};

    /* renamed from: c  reason: collision with root package name */
    public static final int[] f7821c = {16842755, 16843780, 16843781, 16843782, 16843783, 16843784, 16843785, 16843786, 16843787, 16843788, 16843789, 16843979, 16843980, 16844062};

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f7822d = {16842755, 16843781, 16844062};

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f7823e = {16843161};

    /* renamed from: f  reason: collision with root package name */
    public static final int[] f7824f = {16842755, 16843213};

    /* renamed from: g  reason: collision with root package name */
    public static final int[] f7825g = {16843073, 16843160, 16843198, 16843199, 16843200, 16843486, 16843487, 16843488};

    /* renamed from: h  reason: collision with root package name */
    public static final int[] f7826h = {16843490};

    /* renamed from: i  reason: collision with root package name */
    public static final int[] f7827i = {16843486, 16843487, 16843488, 16843489};
    public static final int[] j = {16842788, 16843073, 16843488, 16843992};

    /* renamed from: k  reason: collision with root package name */
    public static final int[] f7828k = {16843489, 16843781, 16843892, 16843893};

    public static Animator a(Context context, Resources resources, Resources.Theme theme, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, AnimatorSet animatorSet, int i6) {
        PropertyValuesHolder[] propertyValuesHolderArr;
        AttributeSet attributeSet2;
        String str;
        int i9;
        PropertyValuesHolder propertyValuesHolder;
        int size;
        int i10;
        Keyframe ofObject;
        Keyframe keyframe;
        String str2;
        int i11;
        TypedValue typedValue;
        boolean z9;
        int i12;
        Keyframe keyframe2;
        int i13;
        float f9;
        int i14;
        TypedValue typedValue2;
        int i15;
        int i16;
        Resources resources2 = resources;
        Resources.Theme theme2 = theme;
        XmlResourceParser xmlResourceParser2 = xmlResourceParser;
        AnimatorSet animatorSet2 = animatorSet;
        int depth = xmlResourceParser.getDepth();
        ValueAnimator valueAnimator = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlResourceParser.next();
            boolean z10 = false;
            int i17 = 3;
            if (next == 3 && xmlResourceParser.getDepth() <= depth) {
                break;
            }
            int i18 = 1;
            if (next == 1) {
                break;
            }
            int i19 = 2;
            if (next == 2) {
                String name = xmlResourceParser.getName();
                if (name.equals("objectAnimator")) {
                    ObjectAnimator objectAnimator = new ObjectAnimator();
                    d(context, resources, theme, attributeSet, objectAnimator, xmlResourceParser);
                    valueAnimator = objectAnimator;
                } else if (name.equals("animator")) {
                    valueAnimator = d(context, resources, theme, attributeSet, (ObjectAnimator) null, xmlResourceParser);
                } else if (name.equals("set")) {
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    TypedArray g5 = b.g(resources2, theme2, attributeSet, f7826h);
                    if (!b.d(xmlResourceParser2, "ordering")) {
                        i16 = 0;
                    } else {
                        i16 = g5.getInt(0, 0);
                    }
                    a(context, resources, theme, xmlResourceParser, attributeSet, animatorSet3, i16);
                    g5.recycle();
                    valueAnimator = animatorSet3;
                } else {
                    String str3 = "propertyValuesHolder";
                    if (name.equals(str3)) {
                        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
                        ArrayList arrayList2 = null;
                        while (true) {
                            int eventType = xmlResourceParser.getEventType();
                            if (eventType != i17 && eventType != i18) {
                                if (eventType != i19) {
                                    xmlResourceParser.next();
                                } else {
                                    if (xmlResourceParser.getName().equals(str3)) {
                                        TypedArray g9 = b.g(resources2, theme2, asAttributeSet, f7827i);
                                        String c9 = b.c(g9, xmlResourceParser2, "propertyName", i17);
                                        if (!b.d(xmlResourceParser2, "valueType")) {
                                            i9 = 4;
                                        } else {
                                            i9 = g9.getInt(i19, 4);
                                        }
                                        int i20 = i9;
                                        ArrayList arrayList3 = null;
                                        while (true) {
                                            int next2 = xmlResourceParser.next();
                                            attributeSet2 = asAttributeSet;
                                            if (next2 == i17 || next2 == 1) {
                                                int i21 = i20;
                                                str = str3;
                                                Context context2 = context;
                                            } else {
                                                if (xmlResourceParser.getName().equals("keyframe")) {
                                                    int[] iArr = j;
                                                    i11 = i20;
                                                    str2 = str3;
                                                    if (i11 == 4) {
                                                        TypedArray g10 = b.g(resources2, theme2, Xml.asAttributeSet(xmlResourceParser), iArr);
                                                        if (!b.d(xmlResourceParser2, "value")) {
                                                            typedValue2 = null;
                                                        } else {
                                                            typedValue2 = g10.peekValue(0);
                                                        }
                                                        if (typedValue2 == null || !c(typedValue2.type)) {
                                                            i15 = 0;
                                                        } else {
                                                            i15 = 3;
                                                        }
                                                        g10.recycle();
                                                        i11 = i15;
                                                    }
                                                    TypedArray g11 = b.g(resources2, theme2, Xml.asAttributeSet(xmlResourceParser), iArr);
                                                    float f10 = -1.0f;
                                                    if (b.d(xmlResourceParser2, "fraction")) {
                                                        f10 = g11.getFloat(3, -1.0f);
                                                    }
                                                    if (!b.d(xmlResourceParser2, "value")) {
                                                        typedValue = null;
                                                    } else {
                                                        typedValue = g11.peekValue(0);
                                                    }
                                                    if (typedValue != null) {
                                                        z9 = true;
                                                    } else {
                                                        z9 = false;
                                                    }
                                                    if (i11 != 4) {
                                                        i12 = i11;
                                                    } else if (!z9 || !c(typedValue.type)) {
                                                        i12 = 0;
                                                    } else {
                                                        i12 = 3;
                                                    }
                                                    if (z9) {
                                                        if (i12 == 0) {
                                                            if (!b.d(xmlResourceParser2, "value")) {
                                                                f9 = 0.0f;
                                                            } else {
                                                                f9 = g11.getFloat(0, 0.0f);
                                                            }
                                                            keyframe2 = Keyframe.ofFloat(f10, f9);
                                                        } else if (i12 == 1 || i12 == 3) {
                                                            if (!b.d(xmlResourceParser2, "value")) {
                                                                i14 = 0;
                                                            } else {
                                                                i14 = g11.getInt(0, 0);
                                                            }
                                                            keyframe2 = Keyframe.ofInt(f10, i14);
                                                        } else {
                                                            keyframe2 = null;
                                                        }
                                                    } else if (i12 == 0) {
                                                        keyframe2 = Keyframe.ofFloat(f10);
                                                    } else {
                                                        keyframe2 = Keyframe.ofInt(f10);
                                                    }
                                                    if (!b.d(xmlResourceParser2, "interpolator")) {
                                                        i13 = 0;
                                                    } else {
                                                        i13 = g11.getResourceId(1, 0);
                                                    }
                                                    Context context3 = context;
                                                    if (i13 > 0) {
                                                        keyframe2.setInterpolator(AnimationUtils.loadInterpolator(context3, i13));
                                                    }
                                                    g11.recycle();
                                                    if (keyframe2 != null) {
                                                        if (arrayList3 == null) {
                                                            arrayList3 = new ArrayList();
                                                        }
                                                        arrayList3.add(keyframe2);
                                                    }
                                                    xmlResourceParser.next();
                                                } else {
                                                    i11 = i20;
                                                    str2 = str3;
                                                    Context context4 = context;
                                                }
                                                resources2 = resources;
                                                theme2 = theme;
                                                str3 = str2;
                                                asAttributeSet = attributeSet2;
                                                i20 = i11;
                                                i17 = 3;
                                            }
                                        }
                                        int i212 = i20;
                                        str = str3;
                                        Context context22 = context;
                                        if (arrayList3 == null || (size = arrayList3.size()) <= 0) {
                                            propertyValuesHolder = null;
                                        } else {
                                            Keyframe keyframe3 = (Keyframe) arrayList3.get(0);
                                            Keyframe keyframe4 = (Keyframe) arrayList3.get(size - 1);
                                            float fraction = keyframe4.getFraction();
                                            if (fraction < 1.0f) {
                                                if (fraction < 0.0f) {
                                                    keyframe4.setFraction(1.0f);
                                                } else {
                                                    int size2 = arrayList3.size();
                                                    if (keyframe4.getType() == Float.TYPE) {
                                                        keyframe = Keyframe.ofFloat(1.0f);
                                                    } else if (keyframe4.getType() == Integer.TYPE) {
                                                        keyframe = Keyframe.ofInt(1.0f);
                                                    } else {
                                                        keyframe = Keyframe.ofObject(1.0f);
                                                    }
                                                    arrayList3.add(size2, keyframe);
                                                    size++;
                                                }
                                            }
                                            float fraction2 = keyframe3.getFraction();
                                            if (fraction2 != 0.0f) {
                                                if (fraction2 < 0.0f) {
                                                    keyframe3.setFraction(0.0f);
                                                } else {
                                                    if (keyframe3.getType() == Float.TYPE) {
                                                        ofObject = Keyframe.ofFloat(0.0f);
                                                    } else if (keyframe3.getType() == Integer.TYPE) {
                                                        ofObject = Keyframe.ofInt(0.0f);
                                                    } else {
                                                        ofObject = Keyframe.ofObject(0.0f);
                                                    }
                                                    arrayList3.add(0, ofObject);
                                                    size++;
                                                }
                                            }
                                            Keyframe[] keyframeArr = new Keyframe[size];
                                            arrayList3.toArray(keyframeArr);
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Keyframe keyframe5 = keyframeArr[i22];
                                                if (keyframe5.getFraction() < 0.0f) {
                                                    if (i22 == 0) {
                                                        keyframe5.setFraction(0.0f);
                                                    } else {
                                                        int i23 = size - 1;
                                                        if (i22 == i23) {
                                                            keyframe5.setFraction(1.0f);
                                                        } else {
                                                            int i24 = i22 + 1;
                                                            int i25 = i22;
                                                            while (true) {
                                                                if (i24 >= i23) {
                                                                    break;
                                                                } else if (keyframeArr[i24].getFraction() >= 0.0f) {
                                                                    break;
                                                                } else {
                                                                    i25 = i24;
                                                                    i24++;
                                                                }
                                                            }
                                                            float fraction3 = (keyframeArr[i25 + 1].getFraction() - keyframeArr[i22 - 1].getFraction()) / ((float) ((i25 - i22) + 2));
                                                            int i26 = i22;
                                                            while (i26 <= i25) {
                                                                keyframeArr[i26].setFraction(keyframeArr[i26 - 1].getFraction() + fraction3);
                                                                i26++;
                                                                size = size;
                                                            }
                                                            i10 = size;
                                                            i22++;
                                                            size = i10;
                                                        }
                                                    }
                                                }
                                                i10 = size;
                                                i22++;
                                                size = i10;
                                            }
                                            propertyValuesHolder = PropertyValuesHolder.ofKeyframe(c9, keyframeArr);
                                            if (i212 == 3) {
                                                propertyValuesHolder.setEvaluator(f.f7838a);
                                            }
                                        }
                                        if (propertyValuesHolder == null) {
                                            propertyValuesHolder = b(g9, i9, 0, 1, c9);
                                        }
                                        if (propertyValuesHolder != null) {
                                            if (arrayList2 == null) {
                                                arrayList2 = new ArrayList();
                                            }
                                            arrayList2.add(propertyValuesHolder);
                                        }
                                        g9.recycle();
                                    } else {
                                        attributeSet2 = asAttributeSet;
                                        str = str3;
                                    }
                                    xmlResourceParser.next();
                                    resources2 = resources;
                                    theme2 = theme;
                                    xmlResourceParser2 = xmlResourceParser;
                                    str3 = str;
                                    asAttributeSet = attributeSet2;
                                    i17 = 3;
                                    i18 = 1;
                                    i19 = 2;
                                }
                            }
                        }
                        if (arrayList2 != null) {
                            int size3 = arrayList2.size();
                            propertyValuesHolderArr = new PropertyValuesHolder[size3];
                            for (int i27 = 0; i27 < size3; i27++) {
                                propertyValuesHolderArr[i27] = (PropertyValuesHolder) arrayList2.get(i27);
                            }
                        } else {
                            propertyValuesHolderArr = null;
                        }
                        if (propertyValuesHolderArr != null && (valueAnimator instanceof ValueAnimator)) {
                            valueAnimator.setValues(propertyValuesHolderArr);
                        }
                        z10 = true;
                    } else {
                        throw new RuntimeException("Unknown animator name: " + xmlResourceParser.getName());
                    }
                }
                if (animatorSet2 != null && !z10) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(valueAnimator);
                }
                resources2 = resources;
                theme2 = theme;
                xmlResourceParser2 = xmlResourceParser;
            }
        }
        if (!(animatorSet2 == null || arrayList == null)) {
            Animator[] animatorArr = new Animator[arrayList.size()];
            Iterator it = arrayList.iterator();
            int i28 = 0;
            while (it.hasNext()) {
                animatorArr[i28] = (Animator) it.next();
                i28++;
            }
            if (i6 == 0) {
                animatorSet2.playTogether(animatorArr);
            } else {
                animatorSet2.playSequentially(animatorArr);
            }
        }
        return valueAnimator;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v27, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v31, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.animation.PropertyValuesHolder b(android.content.res.TypedArray r11, int r12, int r13, int r14, java.lang.String r15) {
        /*
            r0 = 2
            android.util.TypedValue r1 = r11.peekValue(r13)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x000b
            r4 = 1
            goto L_0x000c
        L_0x000b:
            r4 = 0
        L_0x000c:
            if (r4 == 0) goto L_0x0011
            int r1 = r1.type
            goto L_0x0012
        L_0x0011:
            r1 = 0
        L_0x0012:
            android.util.TypedValue r5 = r11.peekValue(r14)
            if (r5 == 0) goto L_0x001a
            r6 = 1
            goto L_0x001b
        L_0x001a:
            r6 = 0
        L_0x001b:
            if (r6 == 0) goto L_0x0020
            int r5 = r5.type
            goto L_0x0021
        L_0x0020:
            r5 = 0
        L_0x0021:
            r7 = 4
            r8 = 3
            if (r12 != r7) goto L_0x0038
            if (r4 == 0) goto L_0x002d
            boolean r12 = c(r1)
            if (r12 != 0) goto L_0x0035
        L_0x002d:
            if (r6 == 0) goto L_0x0037
            boolean r12 = c(r5)
            if (r12 == 0) goto L_0x0037
        L_0x0035:
            r12 = 3
            goto L_0x0038
        L_0x0037:
            r12 = 0
        L_0x0038:
            if (r12 != 0) goto L_0x003c
            r7 = 1
            goto L_0x003d
        L_0x003c:
            r7 = 0
        L_0x003d:
            r9 = 0
            if (r12 != r0) goto L_0x00a6
            java.lang.String r12 = r11.getString(r13)
            java.lang.String r11 = r11.getString(r14)
            M.e[] r13 = V3.b.h(r12)
            M.e[] r14 = V3.b.h(r11)
            if (r13 != 0) goto L_0x0054
            if (r14 == 0) goto L_0x0160
        L_0x0054:
            if (r13 == 0) goto L_0x0095
            androidx.vectordrawable.graphics.drawable.e r1 = new androidx.vectordrawable.graphics.drawable.e
            r1.<init>(r3)
            if (r14 == 0) goto L_0x008c
            boolean r4 = V3.b.d(r13, r14)
            if (r4 == 0) goto L_0x0070
            java.lang.Object[] r11 = new java.lang.Object[r0]
            r11[r3] = r13
            r11[r2] = r14
            android.animation.PropertyValuesHolder r11 = android.animation.PropertyValuesHolder.ofObject(r15, r1, r11)
        L_0x006d:
            r9 = r11
            goto L_0x0160
        L_0x0070:
            android.view.InflateException r13 = new android.view.InflateException
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = " Can't morph from "
            r14.<init>(r15)
            r14.append(r12)
            java.lang.String r12 = " to "
            r14.append(r12)
            r14.append(r11)
            java.lang.String r11 = r14.toString()
            r13.<init>(r11)
            throw r13
        L_0x008c:
            java.lang.Object[] r11 = new java.lang.Object[r2]
            r11[r3] = r13
            android.animation.PropertyValuesHolder r11 = android.animation.PropertyValuesHolder.ofObject(r15, r1, r11)
            goto L_0x006d
        L_0x0095:
            if (r14 == 0) goto L_0x0160
            androidx.vectordrawable.graphics.drawable.e r11 = new androidx.vectordrawable.graphics.drawable.e
            r11.<init>(r3)
            java.lang.Object[] r12 = new java.lang.Object[r2]
            r12[r3] = r14
            android.animation.PropertyValuesHolder r9 = android.animation.PropertyValuesHolder.ofObject(r15, r11, r12)
            goto L_0x0160
        L_0x00a6:
            if (r12 != r8) goto L_0x00ab
            androidx.vectordrawable.graphics.drawable.f r12 = androidx.vectordrawable.graphics.drawable.f.f7838a
            goto L_0x00ac
        L_0x00ab:
            r12 = r9
        L_0x00ac:
            r8 = 5
            r10 = 0
            if (r7 == 0) goto L_0x00f4
            if (r4 == 0) goto L_0x00e0
            if (r1 != r8) goto L_0x00b9
            float r13 = r11.getDimension(r13, r10)
            goto L_0x00bd
        L_0x00b9:
            float r13 = r11.getFloat(r13, r10)
        L_0x00bd:
            if (r6 == 0) goto L_0x00d7
            if (r5 != r8) goto L_0x00c6
            float r11 = r11.getDimension(r14, r10)
            goto L_0x00ca
        L_0x00c6:
            float r11 = r11.getFloat(r14, r10)
        L_0x00ca:
            float[] r14 = new float[r0]
            r14[r3] = r13
            r14[r2] = r11
            android.animation.PropertyValuesHolder r11 = android.animation.PropertyValuesHolder.ofFloat(r15, r14)
        L_0x00d4:
            r9 = r11
            goto L_0x0159
        L_0x00d7:
            float[] r11 = new float[r2]
            r11[r3] = r13
            android.animation.PropertyValuesHolder r11 = android.animation.PropertyValuesHolder.ofFloat(r15, r11)
            goto L_0x00d4
        L_0x00e0:
            if (r5 != r8) goto L_0x00e7
            float r11 = r11.getDimension(r14, r10)
            goto L_0x00eb
        L_0x00e7:
            float r11 = r11.getFloat(r14, r10)
        L_0x00eb:
            float[] r13 = new float[r2]
            r13[r3] = r11
            android.animation.PropertyValuesHolder r11 = android.animation.PropertyValuesHolder.ofFloat(r15, r13)
            goto L_0x00d4
        L_0x00f4:
            if (r4 == 0) goto L_0x0138
            if (r1 != r8) goto L_0x00fe
            float r13 = r11.getDimension(r13, r10)
            int r13 = (int) r13
            goto L_0x010d
        L_0x00fe:
            boolean r0 = c(r1)
            if (r0 == 0) goto L_0x0109
            int r13 = r11.getColor(r13, r3)
            goto L_0x010d
        L_0x0109:
            int r13 = r11.getInt(r13, r3)
        L_0x010d:
            if (r6 == 0) goto L_0x012f
            if (r5 != r8) goto L_0x0117
            float r11 = r11.getDimension(r14, r10)
            int r11 = (int) r11
            goto L_0x0126
        L_0x0117:
            boolean r0 = c(r5)
            if (r0 == 0) goto L_0x0122
            int r11 = r11.getColor(r14, r3)
            goto L_0x0126
        L_0x0122:
            int r11 = r11.getInt(r14, r3)
        L_0x0126:
            int[] r11 = new int[]{r13, r11}
            android.animation.PropertyValuesHolder r9 = android.animation.PropertyValuesHolder.ofInt(r15, r11)
            goto L_0x0159
        L_0x012f:
            int[] r11 = new int[]{r13}
            android.animation.PropertyValuesHolder r9 = android.animation.PropertyValuesHolder.ofInt(r15, r11)
            goto L_0x0159
        L_0x0138:
            if (r6 == 0) goto L_0x0159
            if (r5 != r8) goto L_0x0142
            float r11 = r11.getDimension(r14, r10)
            int r11 = (int) r11
            goto L_0x0151
        L_0x0142:
            boolean r13 = c(r5)
            if (r13 == 0) goto L_0x014d
            int r11 = r11.getColor(r14, r3)
            goto L_0x0151
        L_0x014d:
            int r11 = r11.getInt(r14, r3)
        L_0x0151:
            int[] r11 = new int[]{r11}
            android.animation.PropertyValuesHolder r9 = android.animation.PropertyValuesHolder.ofInt(r15, r11)
        L_0x0159:
            if (r9 == 0) goto L_0x0160
            if (r12 == 0) goto L_0x0160
            r9.setEvaluator(r12)
        L_0x0160:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.graphics.drawable.a.b(android.content.res.TypedArray, int, int, int, java.lang.String):android.animation.PropertyValuesHolder");
    }

    public static boolean c(int i6) {
        if (i6 < 28 || i6 > 31) {
            return false;
        }
        return true;
    }

    public static ValueAnimator d(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ObjectAnimator objectAnimator, XmlResourceParser xmlResourceParser) {
        ValueAnimator valueAnimator;
        int i6;
        int i9;
        int i10;
        int i11;
        ValueAnimator valueAnimator2;
        TypedArray typedArray;
        TypedArray typedArray2;
        ValueAnimator valueAnimator3;
        PropertyValuesHolder propertyValuesHolder;
        PropertyValuesHolder propertyValuesHolder2;
        boolean z9;
        int i12;
        boolean z10;
        int i13;
        Resources resources2 = resources;
        Resources.Theme theme2 = theme;
        AttributeSet attributeSet2 = attributeSet;
        XmlResourceParser xmlResourceParser2 = xmlResourceParser;
        int i14 = 0;
        int i15 = 1;
        TypedArray g5 = b.g(resources2, theme2, attributeSet2, f7825g);
        TypedArray g9 = b.g(resources2, theme2, attributeSet2, f7828k);
        if (objectAnimator == null) {
            valueAnimator = new ValueAnimator();
        } else {
            valueAnimator = objectAnimator;
        }
        int i16 = 300;
        if (b.d(xmlResourceParser2, "duration")) {
            i16 = g5.getInt(1, 300);
        }
        long j5 = (long) i16;
        if (!b.d(xmlResourceParser2, "startOffset")) {
            i6 = 0;
        } else {
            i6 = g5.getInt(2, 0);
        }
        long j9 = (long) i6;
        if (!b.d(xmlResourceParser2, "valueType")) {
            i9 = 4;
        } else {
            i9 = g5.getInt(7, 4);
        }
        if (b.d(xmlResourceParser2, "valueFrom") && b.d(xmlResourceParser2, "valueTo")) {
            if (i9 == 4) {
                TypedValue peekValue = g5.peekValue(5);
                if (peekValue != null) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (z9) {
                    i12 = peekValue.type;
                } else {
                    i12 = 0;
                }
                TypedValue peekValue2 = g5.peekValue(6);
                if (peekValue2 != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    i13 = peekValue2.type;
                } else {
                    i13 = 0;
                }
                if ((!z9 || !c(i12)) && (!z10 || !c(i13))) {
                    i9 = 0;
                } else {
                    i9 = 3;
                }
            }
            PropertyValuesHolder b9 = b(g5, i9, 5, 6, "");
            if (b9 != null) {
                valueAnimator.setValues(new PropertyValuesHolder[]{b9});
            }
        }
        valueAnimator.setDuration(j5);
        valueAnimator.setStartDelay(j9);
        if (!b.d(xmlResourceParser2, "repeatCount")) {
            i10 = 0;
        } else {
            i10 = g5.getInt(3, 0);
        }
        valueAnimator.setRepeatCount(i10);
        if (!b.d(xmlResourceParser2, "repeatMode")) {
            i11 = 1;
        } else {
            i11 = g5.getInt(4, 1);
        }
        valueAnimator.setRepeatMode(i11);
        if (g9 != null) {
            ObjectAnimator objectAnimator2 = (ObjectAnimator) valueAnimator;
            String c9 = b.c(g9, xmlResourceParser2, "pathData", 1);
            if (c9 != null) {
                String c10 = b.c(g9, xmlResourceParser2, "propertyXName", 2);
                String c11 = b.c(g9, xmlResourceParser2, "propertyYName", 3);
                if (c10 == null && c11 == null) {
                    throw new InflateException(g9.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
                }
                Path i17 = V3.b.i(c9);
                PathMeasure pathMeasure = new PathMeasure(i17, false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Float.valueOf(0.0f));
                float f9 = 0.0f;
                while (true) {
                    f9 += pathMeasure.getLength();
                    arrayList.add(Float.valueOf(f9));
                    if (!pathMeasure.nextContour()) {
                        break;
                    }
                    valueAnimator = valueAnimator;
                    i15 = 1;
                }
                PathMeasure pathMeasure2 = new PathMeasure(i17, false);
                int min = Math.min(100, ((int) (f9 / 0.5f)) + i15);
                float[] fArr = new float[min];
                float[] fArr2 = new float[min];
                float[] fArr3 = new float[2];
                float f10 = f9 / ((float) (min - 1));
                valueAnimator2 = valueAnimator;
                typedArray = g5;
                int i18 = 0;
                int i19 = 0;
                float f11 = 0.0f;
                while (true) {
                    propertyValuesHolder = null;
                    if (i19 >= min) {
                        break;
                    }
                    int i20 = min;
                    pathMeasure2.getPosTan(f11 - ((Float) arrayList.get(i18)).floatValue(), fArr3, (float[]) null);
                    fArr[i19] = fArr3[0];
                    fArr2[i19] = fArr3[1];
                    f11 += f10;
                    int i21 = i18 + 1;
                    if (i21 < arrayList.size() && f11 > ((Float) arrayList.get(i21)).floatValue()) {
                        pathMeasure2.nextContour();
                        i18 = i21;
                    }
                    i19++;
                    min = i20;
                }
                if (c10 != null) {
                    propertyValuesHolder2 = PropertyValuesHolder.ofFloat(c10, fArr);
                } else {
                    propertyValuesHolder2 = null;
                }
                if (c11 != null) {
                    propertyValuesHolder = PropertyValuesHolder.ofFloat(c11, fArr2);
                }
                if (propertyValuesHolder2 == null) {
                    i14 = 0;
                    objectAnimator2.setValues(new PropertyValuesHolder[]{propertyValuesHolder});
                } else {
                    i14 = 0;
                    if (propertyValuesHolder == null) {
                        objectAnimator2.setValues(new PropertyValuesHolder[]{propertyValuesHolder2});
                    } else {
                        objectAnimator2.setValues(new PropertyValuesHolder[]{propertyValuesHolder2, propertyValuesHolder});
                    }
                }
            } else {
                valueAnimator2 = valueAnimator;
                typedArray = g5;
                objectAnimator2.setPropertyName(b.c(g9, xmlResourceParser2, "propertyName", 0));
            }
        } else {
            valueAnimator2 = valueAnimator;
            typedArray = g5;
        }
        if (!b.d(xmlResourceParser2, "interpolator")) {
            typedArray2 = typedArray;
        } else {
            typedArray2 = typedArray;
            i14 = typedArray2.getResourceId(i14, i14);
        }
        if (i14 > 0) {
            valueAnimator3 = valueAnimator2;
            valueAnimator3.setInterpolator(AnimationUtils.loadInterpolator(context, i14));
        } else {
            valueAnimator3 = valueAnimator2;
        }
        typedArray2.recycle();
        if (g9 != null) {
            g9.recycle();
        }
        return valueAnimator3;
    }
}
