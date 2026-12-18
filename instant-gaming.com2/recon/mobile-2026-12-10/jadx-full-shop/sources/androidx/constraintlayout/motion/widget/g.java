package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.Xml;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static HashMap f1897b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap f1898a = new HashMap();

    static {
        HashMap map = new HashMap();
        f1897b = map;
        try {
            map.put("KeyAttribute", e.class.getConstructor(null));
            f1897b.put("KeyPosition", h.class.getConstructor(null));
            f1897b.put("KeyCycle", f.class.getConstructor(null));
            f1897b.put("KeyTimeCycle", j.class.getConstructor(null));
            f1897b.put("KeyTrigger", k.class.getConstructor(null));
        } catch (NoSuchMethodException unused) {
        }
    }

    public g() {
    }

    public void a(m mVar) {
        ArrayList arrayList = (ArrayList) this.f1898a.get(-1);
        if (arrayList != null) {
            mVar.b(arrayList);
        }
    }

    public void b(m mVar) {
        ArrayList arrayList = (ArrayList) this.f1898a.get(Integer.valueOf(mVar.f1977c));
        if (arrayList != null) {
            mVar.b(arrayList);
        }
        ArrayList arrayList2 = (ArrayList) this.f1898a.get(-1);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList2.get(i10);
                i10++;
                d dVar = (d) obj;
                if (dVar.f(((ConstraintLayout.b) mVar.f1976b.getLayoutParams()).f2183c0)) {
                    mVar.a(dVar);
                }
            }
        }
    }

    public void c(d dVar) {
        if (!this.f1898a.containsKey(Integer.valueOf(dVar.f1854b))) {
            this.f1898a.put(Integer.valueOf(dVar.f1854b), new ArrayList());
        }
        ArrayList arrayList = (ArrayList) this.f1898a.get(Integer.valueOf(dVar.f1854b));
        if (arrayList != null) {
            arrayList.add(dVar);
        }
    }

    public ArrayList d(int i10) {
        return (ArrayList) this.f1898a.get(Integer.valueOf(i10));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public g(Context context, XmlPullParser xmlPullParser) {
        HashMap map;
        HashMap map2;
        d jVar;
        try {
            int eventType = xmlPullParser.getEventType();
            d dVar = null;
            while (eventType != 1) {
                if (eventType != 2) {
                    if (eventType == 3 && "KeyFrameSet".equals(xmlPullParser.getName())) {
                        return;
                    }
                } else {
                    String name = xmlPullParser.getName();
                    if (f1897b.containsKey(name)) {
                        switch (name.hashCode()) {
                            case -300573030:
                                if (name.equals("KeyTimeCycle")) {
                                    jVar = new j();
                                    jVar.e(context, Xml.asAttributeSet(xmlPullParser));
                                    c(jVar);
                                    dVar = jVar;
                                } else {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                break;
                            case -298435811:
                                if (name.equals("KeyAttribute")) {
                                    jVar = new e();
                                    jVar.e(context, Xml.asAttributeSet(xmlPullParser));
                                    c(jVar);
                                    dVar = jVar;
                                } else {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                break;
                            case 540053991:
                                if (name.equals("KeyCycle")) {
                                    jVar = new f();
                                    jVar.e(context, Xml.asAttributeSet(xmlPullParser));
                                    c(jVar);
                                    dVar = jVar;
                                } else {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                break;
                            case 1153397896:
                                if (name.equals("KeyPosition")) {
                                    jVar = new h();
                                    jVar.e(context, Xml.asAttributeSet(xmlPullParser));
                                    c(jVar);
                                    dVar = jVar;
                                } else {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                break;
                            case 1308496505:
                                if (name.equals("KeyTrigger")) {
                                    jVar = new k();
                                    jVar.e(context, Xml.asAttributeSet(xmlPullParser));
                                    c(jVar);
                                    dVar = jVar;
                                } else {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                break;
                            default:
                                throw new NullPointerException("Key " + name + " not found");
                        }
                        return;
                    }
                    if (name.equalsIgnoreCase("CustomAttribute")) {
                        if (dVar != null && (map2 = dVar.f1857e) != null) {
                            ConstraintAttribute.i(context, xmlPullParser, map2);
                        }
                    } else if (name.equalsIgnoreCase("CustomMethod") && dVar != null && (map = dVar.f1857e) != null) {
                        ConstraintAttribute.i(context, xmlPullParser, map);
                    }
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }
}
