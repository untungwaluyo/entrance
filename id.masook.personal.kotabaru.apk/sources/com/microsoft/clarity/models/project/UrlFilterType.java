package com.microsoft.clarity.models.project;

import kotlin.jvm.internal.e;

public enum UrlFilterType {
    Unknown(0),
    IsExactly(1),
    StartsWith(2),
    EndsWith(3),
    Contains(4);
    
    public static final Companion Companion = null;
    private final int value;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final UrlFilterType fromInt(int i6) {
            UrlFilterType urlFilterType;
            UrlFilterType[] values = UrlFilterType.values();
            int length = values.length;
            int i9 = 0;
            while (true) {
                if (i9 >= length) {
                    urlFilterType = null;
                    break;
                }
                urlFilterType = values[i9];
                if (urlFilterType.getValue() == i6) {
                    break;
                }
                i9++;
            }
            if (urlFilterType == null) {
                return UrlFilterType.Unknown;
            }
            return urlFilterType;
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion((e) null);
    }

    private UrlFilterType(int i6) {
        this.value = i6;
    }

    public final int getValue() {
        return this.value;
    }
}
