package androidx.room;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public interface Transactor extends o {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum SQLiteTransactionType {
        DEFERRED,
        IMMEDIATE,
        EXCLUSIVE;


        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final /* synthetic */ f8.a f4571i = kotlin.enums.a.a(a());
    }

    Object b(SQLiteTransactionType sQLiteTransactionType, m8.p pVar, e8.c cVar);

    Object c(e8.c cVar);
}
