package com.facebook.stetho.dumpapp;

import K8.e;
import K8.f;
import java.util.ArrayList;
import java.util.HashMap;

public class GlobalOptions {
    public final e optionHelp;
    public final e optionListPlugins;
    public final e optionProcess;
    public final f options;

    /* JADX WARNING: type inference failed for: r3v2, types: [K8.f, java.lang.Object] */
    public GlobalOptions() {
        e eVar = new e("h", "help", "Print this help", false);
        this.optionHelp = eVar;
        e eVar2 = new e("l", "list", "List available plugins", false);
        this.optionListPlugins = eVar2;
        e eVar3 = new e("p", "process", "Specify target process", true);
        this.optionProcess = eVar3;
        ? obj = new Object();
        obj.f3620a = new HashMap();
        obj.f3621b = new HashMap();
        obj.f3622c = new ArrayList();
        obj.f3623d = new HashMap();
        this.options = obj;
        obj.a(eVar);
        obj.a(eVar2);
        obj.a(eVar3);
    }
}
