package a2;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Pair;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public interface d extends Closeable {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0006a f108b = new C0006a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f109a;

        /* JADX INFO: renamed from: a2.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class C0006a {
            public /* synthetic */ C0006a(kotlin.jvm.internal.f fVar) {
                this();
            }

            private C0006a() {
            }
        }

        public a(int i10) {
            this.f109a = i10;
        }

        private final void a(String str) {
            if (kotlin.text.f.A(str, ":memory:", true)) {
                return;
            }
            int length = str.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = k.g(str.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            if (str.subSequence(i10, length + 1).toString().length() == 0) {
                return;
            }
            try {
                SQLiteDatabase.deleteDatabase(new File(str));
            } catch (Exception unused) {
            }
        }

        public void b(a2.c db) {
            k.f(db, "db");
        }

        public void c(a2.c db) {
            k.f(db, "db");
            Objects.toString(db);
            if (!db.isOpen()) {
                String strN0 = db.n0();
                if (strN0 != null) {
                    a(strN0);
                    return;
                }
                return;
            }
            List listT = null;
            try {
                try {
                    listT = db.t();
                } finally {
                    if (listT != null) {
                        Iterator it = listT.iterator();
                        while (it.hasNext()) {
                            Object second = ((Pair) it.next()).second;
                            k.e(second, "second");
                            a((String) second);
                        }
                    } else {
                        String strN1 = db.n0();
                        if (strN1 != null) {
                            a(strN1);
                        }
                    }
                }
            } catch (SQLiteException unused) {
            }
            try {
                db.close();
            } catch (IOException unused2) {
            }
            if (listT != null) {
                return;
            }
        }

        public abstract void d(a2.c cVar);

        public abstract void e(a2.c cVar, int i10, int i11);

        public abstract void f(a2.c cVar);

        public abstract void g(a2.c cVar, int i10, int i11);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final C0007b f110f = new C0007b(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f112b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f113c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f114d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f115e;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Context f116a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f117b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private a f118c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f119d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f120e;

            public a(Context context) {
                k.f(context, "context");
                this.f116a = context;
            }

            public a a(boolean z10) {
                this.f120e = z10;
                return this;
            }

            public b b() {
                String str;
                a aVar = this.f118c;
                if (aVar == null) {
                    throw new IllegalArgumentException("Must set a callback to create the configuration.");
                }
                if (this.f119d && ((str = this.f117b) == null || str.length() == 0)) {
                    throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                }
                return new b(this.f116a, this.f117b, aVar, this.f119d, this.f120e);
            }

            public a c(a callback) {
                k.f(callback, "callback");
                this.f118c = callback;
                return this;
            }

            public a d(String str) {
                this.f117b = str;
                return this;
            }

            public a e(boolean z10) {
                this.f119d = z10;
                return this;
            }
        }

        /* JADX INFO: renamed from: a2.d$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class C0007b {
            public /* synthetic */ C0007b(kotlin.jvm.internal.f fVar) {
                this();
            }

            public final a a(Context context) {
                k.f(context, "context");
                return new a(context);
            }

            private C0007b() {
            }
        }

        public b(Context context, String str, a callback, boolean z10, boolean z11) {
            k.f(context, "context");
            k.f(callback, "callback");
            this.f111a = context;
            this.f112b = str;
            this.f113c = callback;
            this.f114d = z10;
            this.f115e = z11;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface c {
        d a(b bVar);
    }

    a2.c T();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    String getDatabaseName();

    void setWriteAheadLoggingEnabled(boolean z10);
}
