package com.google.gson.internal.sql;

import com.google.gson.l;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f12447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.gson.internal.bind.c.b f12448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.gson.internal.bind.c.b f12449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f12450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f12451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f12452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final List f12453g;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends com.google.gson.internal.bind.c.b {
        a(Class cls) {
            super(cls);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.gson.internal.bind.c.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Date d(java.util.Date date) {
            return new Date(date.getTime());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends com.google.gson.internal.bind.c.b {
        b(Class cls) {
            super(cls);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.gson.internal.bind.c.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Timestamp d(java.util.Date date) {
            return new Timestamp(date.getTime());
        }
    }

    static {
        boolean z10;
        try {
            Class.forName("java.sql.Date");
            z10 = true;
        } catch (ClassNotFoundException unused) {
            z10 = false;
        }
        f12447a = z10;
        if (!z10) {
            f12448b = null;
            f12449c = null;
            f12450d = null;
            f12451e = null;
            f12452f = null;
            f12453g = Collections.EMPTY_LIST;
            return;
        }
        f12448b = new a(Date.class);
        f12449c = new b(Timestamp.class);
        l lVar = com.google.gson.internal.sql.a.f12441b;
        f12450d = lVar;
        l lVar2 = com.google.gson.internal.sql.b.f12443b;
        f12451e = lVar2;
        l lVar3 = c.f12445b;
        f12452f = lVar3;
        f12453g = Collections.unmodifiableList(Arrays.asList(lVar2, lVar, lVar3));
    }
}
