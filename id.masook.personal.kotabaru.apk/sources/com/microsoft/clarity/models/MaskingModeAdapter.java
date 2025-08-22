package com.microsoft.clarity.models;

import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class MaskingModeAdapter {
    public static final Companion Companion = new Companion((e) null);

    public static final class Companion {

        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
            static {
                /*
                    com.microsoft.clarity.models.MaskingMode[] r0 = com.microsoft.clarity.models.MaskingMode.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.microsoft.clarity.models.MaskingMode r1 = com.microsoft.clarity.models.MaskingMode.Strict     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.microsoft.clarity.models.MaskingMode r1 = com.microsoft.clarity.models.MaskingMode.Balanced     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    com.microsoft.clarity.models.MaskingMode r1 = com.microsoft.clarity.models.MaskingMode.Relaxed     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    $EnumSwitchMapping$0 = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.models.MaskingModeAdapter.Companion.WhenMappings.<clinit>():void");
            }
        }

        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final MaskingMode fromJson(int i6) {
            if (i6 == BackEndMaskingMode.Balanced.ordinal()) {
                return MaskingMode.Balanced;
            }
            if (i6 == BackEndMaskingMode.Strict.ordinal()) {
                return MaskingMode.Strict;
            }
            if (i6 == BackEndMaskingMode.Relaxed.ordinal()) {
                return MaskingMode.Relaxed;
            }
            return MaskingMode.Strict;
        }

        public final int toJson(MaskingMode maskingMode) {
            k.f(maskingMode, "maskingMode");
            int i6 = WhenMappings.$EnumSwitchMapping$0[maskingMode.ordinal()];
            if (i6 == 1) {
                return BackEndMaskingMode.Strict.ordinal();
            }
            if (i6 == 2) {
                return BackEndMaskingMode.Balanced.ordinal();
            }
            if (i6 == 3) {
                return BackEndMaskingMode.Relaxed.ordinal();
            }
            throw new RuntimeException();
        }

        private Companion() {
        }
    }
}
