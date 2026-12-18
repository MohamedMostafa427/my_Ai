package androidx.room;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f4721a = new p();

    private p() {
    }

    public static final RoomDatabase.a a(Context context, Class klass, String str) {
        kotlin.jvm.internal.j.f(context, "context");
        kotlin.jvm.internal.j.f(klass, "klass");
        if (str == null || kotlin.text.f.d0(str)) {
            throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        if (kotlin.jvm.internal.j.a(str, ":memory:")) {
            throw new IllegalArgumentException("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        return new RoomDatabase.a(context, klass, str);
    }

    public static final RoomDatabase.a b(Context context, Class klass) {
        kotlin.jvm.internal.j.f(context, "context");
        kotlin.jvm.internal.j.f(klass, "klass");
        return new RoomDatabase.a(context, klass, null);
    }
}
