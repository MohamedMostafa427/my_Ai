package com.google.gson.internal.sql;

import com.google.gson.l;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f12433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.gson.internal.bind.c.b f12434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.gson.internal.bind.c.b f12435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f12436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f12437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f12438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final List f12439g;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
        f12433a = z10;
        if (!z10) {
            f12434b = null;
            f12435c = null;
            f12436d = null;
            f12437e = null;
            f12438f = null;
            f12439g = Collections.EMPTY_LIST;
            return;
        }
        f12434b = new a(Date.class);
        f12435c = new b(Timestamp.class);
        l lVar = com.google.gson.internal.sql.a.f12427b;
        f12436d = lVar;
        l lVar2 = com.google.gson.internal.sql.b.f12429b;
        f12437e = lVar2;
        l lVar3 = c.f12431b;
        f12438f = lVar3;
        f12439g = Collections.unmodifiableList(Arrays.asList(lVar2, lVar, lVar3));
    }
}
