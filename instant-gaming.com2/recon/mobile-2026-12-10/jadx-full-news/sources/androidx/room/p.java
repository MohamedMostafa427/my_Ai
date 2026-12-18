package androidx.room;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f4726a = new p();

    private p() {
    }

    public static final RoomDatabase.a a(Context context, Class klass, String str) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(klass, "klass");
        if (str == null || kotlin.text.f.d0(str)) {
            throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        if (kotlin.jvm.internal.k.a(str, ":memory:")) {
            throw new IllegalArgumentException("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        return new RoomDatabase.a(context, klass, str);
    }

    public static final RoomDatabase.a b(Context context, Class klass) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(klass, "klass");
        return new RoomDatabase.a(context, klass, null);
    }
}
