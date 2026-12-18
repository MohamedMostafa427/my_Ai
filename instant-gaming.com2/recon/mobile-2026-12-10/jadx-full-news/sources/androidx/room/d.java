package androidx.room;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.auth.blockstore.BlockstoreClient;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a2.d.c f4654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RoomDatabase.d f4655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f4656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RoomDatabase.JournalMode f4658g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f4659h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Executor f4660i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Intent f4661j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f4662k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f4663l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set f4664m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f4665n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final File f4666o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Callable f4667p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final List f4668q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List f4669r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f4670s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final z1.c f4671t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final kotlin.coroutines.d f4672u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f4673v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f4674w;

    public d(Context context, String str, a2.d.c cVar, RoomDatabase.d migrationContainer, List list, boolean z10, RoomDatabase.JournalMode journalMode, Executor queryExecutor, Executor transactionExecutor, Intent intent, boolean z11, boolean z12, Set set, String str2, File file, Callable callable, RoomDatabase.e eVar, List typeConverters, List autoMigrationSpecs, boolean z13, z1.c cVar2, kotlin.coroutines.d dVar) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(migrationContainer, "migrationContainer");
        kotlin.jvm.internal.k.f(journalMode, "journalMode");
        kotlin.jvm.internal.k.f(queryExecutor, "queryExecutor");
        kotlin.jvm.internal.k.f(transactionExecutor, "transactionExecutor");
        kotlin.jvm.internal.k.f(typeConverters, "typeConverters");
        kotlin.jvm.internal.k.f(autoMigrationSpecs, "autoMigrationSpecs");
        this.f4652a = context;
        this.f4653b = str;
        this.f4654c = cVar;
        this.f4655d = migrationContainer;
        this.f4656e = list;
        this.f4657f = z10;
        this.f4658g = journalMode;
        this.f4659h = queryExecutor;
        this.f4660i = transactionExecutor;
        this.f4661j = intent;
        this.f4662k = z11;
        this.f4663l = z12;
        this.f4664m = set;
        this.f4665n = str2;
        this.f4666o = file;
        this.f4667p = callable;
        this.f4668q = typeConverters;
        this.f4669r = autoMigrationSpecs;
        this.f4670s = z13;
        this.f4671t = cVar2;
        this.f4672u = dVar;
        this.f4673v = intent != null;
        this.f4674w = true;
    }

    public static /* synthetic */ d b(d dVar, Context context, String str, a2.d.c cVar, RoomDatabase.d dVar2, List list, boolean z10, RoomDatabase.JournalMode journalMode, Executor executor, Executor executor2, Intent intent, boolean z11, boolean z12, Set set, String str2, File file, Callable callable, RoomDatabase.e eVar, List list2, List list3, boolean z13, z1.c cVar2, kotlin.coroutines.d dVar3, int i10, Object obj) {
        RoomDatabase.e eVar2;
        kotlin.coroutines.d dVar4;
        z1.c cVar3;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        Context context2 = (i10 & 1) != 0 ? dVar.f4652a : context;
        String str3 = (i10 & 2) != 0 ? dVar.f4653b : str;
        a2.d.c cVar4 = (i10 & 4) != 0 ? dVar.f4654c : cVar;
        RoomDatabase.d dVar5 = (i10 & 8) != 0 ? dVar.f4655d : dVar2;
        List list4 = (i10 & 16) != 0 ? dVar.f4656e : list;
        boolean z14 = (i10 & 32) != 0 ? dVar.f4657f : z10;
        RoomDatabase.JournalMode journalMode2 = (i10 & 64) != 0 ? dVar.f4658g : journalMode;
        Executor executor3 = (i10 & 128) != 0 ? dVar.f4659h : executor;
        Executor executor4 = (i10 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? dVar.f4660i : executor2;
        Intent intent2 = (i10 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? dVar.f4661j : intent;
        boolean z15 = (i10 & 1024) != 0 ? dVar.f4662k : z11;
        boolean z16 = (i10 & 2048) != 0 ? dVar.f4663l : z12;
        Set set2 = (i10 & BlockstoreClient.MAX_SIZE) != 0 ? dVar.f4664m : set;
        String str4 = (i10 & UserMetadata.MAX_INTERNAL_KEY_SIZE) != 0 ? dVar.f4665n : str2;
        Context context3 = context2;
        File file2 = (i10 & 16384) != 0 ? dVar.f4666o : file;
        Callable callable2 = (i10 & 32768) != 0 ? dVar.f4667p : callable;
        if ((i10 & 65536) != 0) {
            dVar.getClass();
            eVar2 = null;
        } else {
            eVar2 = eVar;
        }
        Callable callable3 = callable2;
        List list5 = (i10 & 131072) != 0 ? dVar.f4668q : list2;
        List list6 = (i10 & 262144) != 0 ? dVar.f4669r : list3;
        boolean z17 = (i10 & 524288) != 0 ? dVar.f4670s : z13;
        z1.c cVar5 = (i10 & 1048576) != 0 ? dVar.f4671t : cVar2;
        if ((i10 & 2097152) != 0) {
            cVar3 = cVar5;
            dVar4 = dVar.f4672u;
        } else {
            dVar4 = dVar3;
            cVar3 = cVar5;
        }
        return dVar.a(context3, str3, cVar4, dVar5, list4, z14, journalMode2, executor3, executor4, intent2, z15, z16, set2, str4, file2, callable3, eVar2, list5, list6, z17, cVar3, dVar4);
    }

    public final d a(Context context, String str, a2.d.c cVar, RoomDatabase.d migrationContainer, List list, boolean z10, RoomDatabase.JournalMode journalMode, Executor queryExecutor, Executor transactionExecutor, Intent intent, boolean z11, boolean z12, Set set, String str2, File file, Callable callable, RoomDatabase.e eVar, List typeConverters, List autoMigrationSpecs, boolean z13, z1.c cVar2, kotlin.coroutines.d dVar) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(migrationContainer, "migrationContainer");
        kotlin.jvm.internal.k.f(journalMode, "journalMode");
        kotlin.jvm.internal.k.f(queryExecutor, "queryExecutor");
        kotlin.jvm.internal.k.f(transactionExecutor, "transactionExecutor");
        kotlin.jvm.internal.k.f(typeConverters, "typeConverters");
        kotlin.jvm.internal.k.f(autoMigrationSpecs, "autoMigrationSpecs");
        return new d(context, str, cVar, migrationContainer, list, z10, journalMode, queryExecutor, transactionExecutor, intent, z11, z12, set, str2, file, callable, eVar, typeConverters, autoMigrationSpecs, z13, cVar2, dVar);
    }

    public final Set c() {
        return this.f4664m;
    }

    public final boolean d() {
        return this.f4674w;
    }

    public boolean e(int i10, int i11) {
        return androidx.room.util.f.d(this, i10, i11);
    }

    public final void f(boolean z10) {
        this.f4674w = z10;
    }
}
