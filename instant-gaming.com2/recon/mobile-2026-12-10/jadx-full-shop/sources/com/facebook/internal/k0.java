package com.facebook.internal;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k0 {
    public static final String a(JSONObject jSONObject, String name) {
        kotlin.jvm.internal.j.f(jSONObject, "<this>");
        kotlin.jvm.internal.j.f(name, "name");
        Object objOpt = jSONObject.opt(name);
        if (objOpt != null) {
            return objOpt.toString();
        }
        return null;
    }
}
