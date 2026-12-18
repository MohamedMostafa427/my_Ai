package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.q;
import com.google.gson.internal.u;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends com.google.gson.k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.gson.l f12274c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f12275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f12276b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements com.google.gson.l {
        a() {
        }

        @Override // com.google.gson.l
        public com.google.gson.k d(Gson gson, TypeToken typeToken) {
            a aVar = null;
            if (typeToken.getRawType() != Date.class) {
                return null;
            }
            int i10 = 2;
            return new c(b.f12277b, i10, i10, aVar);
        }

        public String toString() {
            return "DefaultDateTypeAdapter#DEFAULT_STYLE_FACTORY";
        }
    }

    /* synthetic */ c(b bVar, int i10, int i11, a aVar) {
        this(bVar, i10, i11);
    }

    private Date e(j7.a aVar) throws IOException {
        String strS0 = aVar.s0();
        synchronized (this.f12276b) {
            try {
                for (DateFormat dateFormat : this.f12276b) {
                    TimeZone timeZone = dateFormat.getTimeZone();
                    try {
                        try {
                            Date date = dateFormat.parse(strS0);
                            dateFormat.setTimeZone(timeZone);
                            return date;
                        } catch (Throwable th) {
                            dateFormat.setTimeZone(timeZone);
                            throw th;
                        }
                    } catch (ParseException unused) {
                        dateFormat.setTimeZone(timeZone);
                    }
                }
                try {
                    return h7.a.c(strS0, new ParsePosition(0));
                } catch (ParseException e10) {
                    throw new JsonSyntaxException("Failed parsing '" + strS0 + "' as Date; at path " + aVar.y(), e10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.gson.k
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Date b(j7.a aVar) throws IOException {
        if (aVar.w0() == JsonToken.NULL) {
            aVar.j0();
            return null;
        }
        return this.f12275a.d(e(aVar));
    }

    @Override // com.google.gson.k
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(j7.b bVar, Date date) throws IOException {
        String str;
        if (date == null) {
            bVar.J();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.f12276b.get(0);
        synchronized (this.f12276b) {
            str = dateFormat.format(date);
        }
        bVar.z0(str);
    }

    public String toString() {
        DateFormat dateFormat = (DateFormat) this.f12276b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    /* synthetic */ c(b bVar, String str, a aVar) {
        this(bVar, str);
    }

    private c(b bVar, String str) {
        ArrayList arrayList = new ArrayList();
        this.f12276b = arrayList;
        Objects.requireNonNull(bVar);
        this.f12275a = bVar;
        Locale locale = Locale.US;
        arrayList.add(new SimpleDateFormat(str, locale));
        if (Locale.getDefault().equals(locale)) {
            return;
        }
        arrayList.add(new SimpleDateFormat(str));
    }

    private c(b bVar, int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        this.f12276b = arrayList;
        Objects.requireNonNull(bVar);
        this.f12275a = bVar;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i10, i11, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i10, i11));
        }
        if (q.c()) {
            arrayList.add(u.c(i10, i11));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static abstract class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f12277b = new a(Date.class);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f12278a;

        protected b(Class cls) {
            this.f12278a = cls;
        }

        private com.google.gson.l c(c cVar) {
            return p.g(this.f12278a, cVar);
        }

        public final com.google.gson.l a(int i10, int i11) {
            return c(new c(this, i10, i11, null));
        }

        public final com.google.gson.l b(String str) {
            return c(new c(this, str, (a) null));
        }

        protected abstract Date d(Date date);

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class a extends b {
            a(Class cls) {
                super(cls);
            }

            @Override // com.google.gson.internal.bind.c.b
            protected Date d(Date date) {
                return date;
            }
        }
    }
}
