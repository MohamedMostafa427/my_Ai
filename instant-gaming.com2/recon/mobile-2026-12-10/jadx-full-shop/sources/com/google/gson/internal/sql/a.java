package com.google.gson.internal.sql;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.k;
import com.google.gson.l;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class a extends k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final l f12441b = new C0152a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DateFormat f12442a;

    /* JADX INFO: renamed from: com.google.gson.internal.sql.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class C0152a implements l {
        C0152a() {
        }

        @Override // com.google.gson.l
        public k d(Gson gson, TypeToken typeToken) {
            C0152a c0152a = null;
            if (typeToken.getRawType() == Date.class) {
                return new a(c0152a);
            }
            return null;
        }
    }

    /* synthetic */ a(C0152a c0152a) {
        this();
    }

    @Override // com.google.gson.k
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Date b(j7.a aVar) throws IOException {
        Date date;
        if (aVar.w0() == JsonToken.NULL) {
            aVar.j0();
            return null;
        }
        String strS0 = aVar.s0();
        synchronized (this) {
            TimeZone timeZone = this.f12442a.getTimeZone();
            try {
                try {
                    date = new Date(this.f12442a.parse(strS0).getTime());
                    this.f12442a.setTimeZone(timeZone);
                } catch (ParseException e10) {
                    throw new JsonSyntaxException("Failed parsing '" + strS0 + "' as SQL Date; at path " + aVar.y(), e10);
                }
            } catch (Throwable th) {
                this.f12442a.setTimeZone(timeZone);
                throw th;
            }
        }
        return date;
    }

    @Override // com.google.gson.k
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(j7.b bVar, Date date) throws IOException {
        String str;
        if (date == null) {
            bVar.J();
            return;
        }
        synchronized (this) {
            str = this.f12442a.format((java.util.Date) date);
        }
        bVar.z0(str);
    }

    private a() {
        this.f12442a = new SimpleDateFormat("MMM d, yyyy");
    }
}
