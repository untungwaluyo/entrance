package com.microsoft.clarity.models.ingest;

import com.facebook.stetho.server.http.HttpStatus;

public enum EventType {
    Metric(0),
    Dimension(1),
    Upload(2),
    Upgrade(3),
    Baseline(4),
    Discover(5),
    Mutation(6),
    Region(7),
    Document(8),
    Click(9),
    Scroll(10),
    Resize(11),
    MouseMove(12),
    MouseDown(13),
    MouseUp(14),
    MouseWheel(15),
    DoubleClick(16),
    TouchStart(17),
    TouchEnd(18),
    TouchMove(19),
    TouchCancel(20),
    Selection(21),
    Timeline(22),
    Page(23),
    Custom(24),
    Ping(25),
    Unload(26),
    Input(27),
    Visibility(28),
    Navigation(29),
    Connection(30),
    ScriptError(31),
    ImageError(32),
    Log(33),
    Variable(34),
    Limit(35),
    Summary(36),
    Box(37),
    Clipboard(38),
    Submit(39),
    Extract(40),
    Fraud(41),
    Change(42),
    Snapshot(43),
    Animation(44),
    StyleSheetAdoption(45),
    StyleSheetUpdate(46),
    WebViewDiscover(100),
    WebViewMutation(HttpStatus.HTTP_SWITCHING_PROTOCOLS),
    MutationError(102),
    FragmentVisibility(103),
    Keystrokes(104),
    BackGesture(105),
    WebViewStatus(106),
    AppInstallReferrer(107);
    
    private final int customOrdinal;

    private EventType(int i6) {
        this.customOrdinal = i6;
    }

    public final int getCustomOrdinal() {
        return this.customOrdinal;
    }
}
