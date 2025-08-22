package com.microsoft.clarity.models.display.commands;

import kotlin.jvm.internal.e;

public abstract class ClipCommand extends DisplayCommand {
    public static final Companion Companion = new Companion((e) null);
    private final boolean antiAlias;
    private final int op;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        /* renamed from: extractAntiAliasFromFlags-WZ4Q5Ns  reason: not valid java name */
        public final boolean m3extractAntiAliasFromFlagsWZ4Q5Ns(int i6) {
            return ((i6 >>> 4) & 1) != 0;
        }

        /* renamed from: extractClipOpFromFlags-WZ4Q5Ns  reason: not valid java name */
        public final int m4extractClipOpFromFlagsWZ4Q5Ns(int i6) {
            return i6 & 15;
        }

        private Companion() {
        }
    }

    public ClipCommand(int i6, boolean z9) {
        this.op = i6;
        this.antiAlias = z9;
    }

    public final boolean getAntiAlias() {
        return this.antiAlias;
    }

    public final int getOp() {
        return this.op;
    }
}
