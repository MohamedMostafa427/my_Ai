package com.google.gson.internal.sql;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.k;
import com.google.gson.l;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class b extends k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final l f12429b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DateFormat f12430a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements l {
        a() {
        }

        @Override // com.google.gson.l
        public k d(Gson gson, TypeToken typeToken) {
            a aVar = null;
            if (typeToken.getRawType() == Time.class) {
                return new b(aVar);
            }
            return null;
        }
    }

    /* synthetic */ b(a aVar) {
        this();
    }

    @Override // com.google.gson.k
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Time b(j7.a aVar) throws IOException {
        Time time;
        if (aVar.w0() == JsonToken.NULL) {
            aVar.j0();
            return null;
        }
        String strS0 = aVar.s0();
        synchronized (this) {
            TimeZone timeZone = this.f12430a.getTimeZone();
            try {
                try {
                    time = new Time(this.f12430a.parse(strS0).getTime());
                    this.f12430a.setTimeZone(timeZone);
                } catch (ParseException e10) {
                    throw new JsonSyntaxException("Failed parsing '" + strS0 + "' as SQL Time; at path " + aVar.y(), e10);
                }
            } catch (Throwable th) {
                this.f12430a.setTimeZone(timeZone);
                throw th;
            }
        }
        return time;
    }

    @Override // com.google.gson.k
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(j7.b bVar, Time time) throws IOException {
        String str;
        if (time == null) {
            bVar.J();
            return;
        }
        synchronized (this) {
            str = this.f12430a.format((Date) time);
        }
        bVar.z0(str);
    }

    private b() {
        this.f12430a = new SimpleDateFormat("hh:mm:ss a");
    }
}
