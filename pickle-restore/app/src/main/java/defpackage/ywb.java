package defpackage;

import com.pickle.client.interpreter.vocabulary.UiVocabularyError;
import com.stytch.sdk.ui.shared.utils.StringResourceStyler;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class ywb {
    public static final Set A;
    public static final Set B;
    public static final Set k = kotlin.collections.ArraysKt.toSet(new String[]{"anchor_name", "asset_name", "bool", "color", "color_or_expression", "color_or_gradient", "data_ref", "destinations", "enum", "expression_bool", "expression_number", "false_only", "format", "glyph_name", "landing", "local_name", "menu_rows", "motion_ref", "node", "number", "number_array", "offset_pair", "params_map", "press", "route_name", "runs", "segments", "shadow_name", "template", "write_path"});
    public static final Set l = kotlin.collections.ArraysKt.toSet(new String[]{"anchor_name", "bool", "color", "color_or_expression", "color_or_gradient", "dimension", "dimension_with_fractional_cap", "edges", "enum", "expression_bool", "font_weight", "glass_name", "number", "number_list", "preset_name", "press_motion", "scale_reference", "shadow_name", "width"});
    public static final Set m = kotlin.collections.ArraysKt.toSet(new String[]{"action_list", "anchor_name", "enum", "expression", "expression_string", "haptic_name", "live_video_command", "local_name", "native_source_name", "number", "onboarding_sound_name", "onboarding_submission_field", "os_settings_target", "os_sheet_kind", "overlay_name", "params_map", "permission_kind", "presentation_kind", "route_name", "system_action_kind", "system_action_params", "template"});
    public static final Set n = kotlin.collections.ArraysKt.toSet(new String[]{"expression_bool", "expression_number", "expression_string", "expression_string_list"});
    public static final Set o;
    public static final Set p;
    public static final Set q;
    public static final Set r;
    public static final Set s;
    public static final Set t;
    public static final Set u;
    public static final Set v;
    public static final Set w;
    public static final Set x;
    public static final Set y;
    public static final Set z;
    public final String a;
    public final LinkedHashMap b;
    public final LinkedHashMap c;
    public final LinkedHashMap d;
    public final LinkedHashMap e;
    public final LinkedHashMap f;
    public final LinkedHashMap g;
    public final LinkedHashSet h;
    public final LinkedHashMap i;
    public final LinkedHashMap j;

    static {
        hn4 hn4Var = vm7.E1;
        ArrayList arrayList = new ArrayList(at2.e(hn4Var, 10));
        x2 x2Var = new x2(hn4Var, 0);
        while (x2Var.hasNext()) {
            arrayList.add(((vm7) x2Var.next()).a);
        }
        o = zs2.t0(arrayList);
        p = kotlin.collections.ArraysKt.toSet(new String[]{"color", "font_size", "font_weight", "link", "on_tap", "strikethrough", "text", StringResourceStyler.VALUE_UNDERLINE, "suffix_asset", "suffix_label"});
        q = kotlin.collections.ArraysKt.toSet(new String[]{"cases", "repeat", "when"});
        r = kotlin.collections.ArraysKt.toSet(new String[]{"clock", "duration"});
        s = kotlin.collections.ArraysKt.toSet(new String[]{"clock", "units"});
        t = pia.h("short");
        u = kotlin.collections.ArraysKt.toSet(new String[]{"anchor", "bare_seconds", "kind", "prefix", StringResourceStyler.KEY_STYLE, "suffix"});
        v = kotlin.collections.ArraysKt.toSet(new String[]{"args", "debounce_ms", "kind", "refetch"});
        w = kotlin.collections.ArraysKt.toSet(new String[]{"args", "debounce_ms", "kind", "when"});
        x = kotlin.collections.ArraysKt.toSet(new String[]{"filter", "id_field", "item_name", "source", "where"});
        y = kotlin.collections.ArraysKt.toSet(new String[]{"!=", "%", "&&", "*", "+", "-", "/", "<", "<=", "==", ">", ">=", "??", "in", "||"});
        z = kotlin.collections.ArraysKt.toSet(new String[]{"dark", "light"});
        A = kotlin.collections.ArraysKt.toSet(new String[]{"color", "radius", "spread", "x", "y"});
        B = kotlin.collections.ArraysKt.toSet(new String[]{"alignment", "color_scheme", "edge", "expression_operator", "font_weight", "glyph", "haptic", "live_video_command", "lookup_field", "motion_transition", "native_source", "onboarding_sound", "onboarding_submission_field", "os_settings", "os_sheet", "permission", "presentation", "press_button_style", "repeat_field", "route_kind", "route_param_type", "screen_data_field", "shadow_layer_field", "stage_object_anchor", "stage_object_appear", "stage_object_facing", "stage_object_follow", "stage_object_on_busy", "stage_object_text_mode", "text_format_ago_style", "text_format_countdown_style", "text_format_elapsed_style", "text_format_field", "text_run_field", "text_run_group_field", "writable_source_path"});
    }

    /* JADX WARN: Code duplicated, block: B:154:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:156:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:157:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:169:0x040e  */
    /* JADX WARN: Code duplicated, block: B:258:0x064e A[LOOP:6: B:235:0x05de->B:258:0x064e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:401:0x0245 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:409:0x0426 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:427:0x065d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:67:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01df  */
    /* JADX WARN: Code duplicated, block: B:89:0x020d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0228  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, ywb] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v4, types: [ywb] */
    /* JADX WARN: Type inference failed for: r2v5, types: [ywb] */
    public ywb(byte[] bArr) throws UiVocabularyError {
        String strValueOf;
        c cVarF;
        Boolean boolD;
        Boolean boolD2;
        c cVarF2;
        Map mapF;
        b bVar;
        Map mapF2;
        b bVar2;
        Map mapF3;
        String strG;
        Iterator it;
        boolean z2;
        Map mapF4;
        Boolean boolD3;
        Map mapF5;
        Map mapF6;
        String strG2;
        String str;
        boolean z3;
        b bVar3;
        String strG3;
        b bVar4;
        boolean zBooleanValue;
        Boolean boolD4;
        Map mapF7;
        Map mapF8;
        String str2;
        String str3;
        boolean z4;
        b bVar5;
        String strG4;
        b bVar6;
        String strG5;
        b bVar7;
        boolean zBooleanValue2;
        b bVar8;
        boolean zBooleanValue3;
        Boolean boolD5;
        Boolean boolD6;
        Map mapF9;
        Map mapF10;
        ywb obj = this;
        c cVarF3 = r5f.f(kotlinx.serialization.json.Json.Default.parseToJsonElement(new String(bArr, rp1.a)));
        if (cVarF3 == null) {
            b("vocabulary document must be an object");
            throw null;
        }
        b bVar9 = (b) cVarF3.get("version");
        if (bVar9 == null) {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
            bArrDigest.getClass();
            strValueOf = d4b.k0(16, kotlin.collections.ArraysKt.joinToString(bArrDigest, "", "", "", -1, "...", new cib(22)));
        } else {
            Double dE = r5f.e(bVar9);
            if (dE == null || !x16.b(Math.rint(dE.doubleValue()), dE)) {
                b("version: expected an integer vocabulary identity");
                throw null;
            }
            strValueOf = String.valueOf((int) dE.doubleValue());
        }
        obj.a = strValueOf;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        b bVar10 = (b) cVarF3.get("atoms");
        wj4 wj4Var = wj4.a;
        Iterator it2 = ((bVar10 == null || (mapF10 = r5f.f(bVar10)) == null) ? wj4Var : mapF10).entrySet().iterator();
        ywb r0 = obj;
        while (true) {
            String str4 = ": enum kind requires values and values are enum-only";
            String str5 = "enum";
            String str6 = "values";
            String str7 = "kind";
            String str8 = ".";
            Iterator it3 = it2;
            wj4 wj4Var2 = wj4Var;
            boolean z5 = true;
            String str9 = ": schema mismatch";
            if (!it2.hasNext()) {
                c cVar = cVarF3;
                String str10 = ".";
                Object obj2 = "enum";
                Object obj3 = "values";
                Object obj4 = "kind";
                ywb r2 = r0;
                r2.b = linkedHashMap;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                c cVar2 = cVar;
                b bVar11 = (b) cVar2.get("actions");
                Iterator it4 = ((bVar11 == null || (mapF8 = r5f.f(bVar11)) == null) ? wj4Var2 : mapF8).entrySet().iterator();
                ywb r3 = r2;
                while (it4.hasNext()) {
                    Map.Entry entry = (Map.Entry) it4.next();
                    String str11 = (String) entry.getKey();
                    c cVarF4 = r5f.f((b) entry.getValue());
                    String str12 = "actions.";
                    if (cVarF4 == null) {
                        b("actions." + str11 + str9);
                        throw null;
                    }
                    Iterator it5 = it4;
                    b bVar12 = (b) cVarF4.get("capability");
                    if (bVar12 == null || (strG2 = r5f.g(bVar12)) == null) {
                        b("actions." + str11 + str9);
                        throw null;
                    }
                    c cVar3 = cVar2;
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    b bVar13 = (b) cVarF4.get("params");
                    Iterator it6 = ((bVar13 == null || (mapF7 = r5f.f(bVar13)) == null) ? wj4Var2 : mapF7).entrySet().iterator();
                    while (it6.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it6.next();
                        Iterator it7 = it6;
                        String str13 = (String) entry2.getKey();
                        b bVar14 = (b) entry2.getValue();
                        String strJ = ig0.j(str12, str11, str10, str13);
                        c cVarF5 = r5f.f(bVar14);
                        if (cVarF5 == null) {
                            b(strJ.concat(str9));
                            throw null;
                        }
                        String str14 = str12;
                        Object obj5 = obj4;
                        b bVar15 = (b) cVarF5.get(obj5);
                        if (bVar15 != null) {
                            obj4 = obj5;
                            String strG6 = r5f.g(bVar15);
                            if (strG6 != null) {
                                LinkedHashMap linkedHashMap4 = linkedHashMap2;
                                if (!m.contains(strG6)) {
                                    b(strJ + ": kind '" + strG6 + "' has no value interpretation");
                                    throw null;
                                }
                                b bVar16 = (b) cVarF5.get(obj3);
                                Set setT0 = bVar16 != null ? zs2.t0(d(strJ, bVar16)) : null;
                                String str15 = strG2;
                                String str16 = str11;
                                Object obj6 = obj2;
                                boolean zEquals = strG6.equals(obj6);
                                if (setT0 != null) {
                                    str = str9;
                                    obj2 = obj6;
                                    z3 = setT0.isEmpty() ^ true ? true : z3;
                                    if (zEquals == z3) {
                                        b(strJ.concat(": enum kind requires values and values are enum-only"));
                                        throw null;
                                    }
                                    bVar3 = (b) cVarF5.get("requires_type");
                                    if (bVar3 != null) {
                                        strG3 = r5f.g(bVar3);
                                    } else {
                                        strG3 = null;
                                    }
                                    if (strG3 == null && !strG6.equals("local_name")) {
                                        b(strJ.concat(": requires_type is local_name-only"));
                                        throw null;
                                    }
                                    bVar4 = (b) cVarF5.get("required");
                                    if (bVar4 != null || (boolD4 = r5f.d(bVar4)) == null) {
                                        zBooleanValue = false;
                                    } else {
                                        zBooleanValue = boolD4.booleanValue();
                                    }
                                    linkedHashMap3.put(str13, new hwb(strG6, zBooleanValue, setT0, strG3));
                                    str12 = str14;
                                    it6 = it7;
                                    linkedHashMap2 = linkedHashMap4;
                                    str11 = str16;
                                    strG2 = str15;
                                    str9 = str;
                                } else {
                                    str = str9;
                                    obj2 = obj6;
                                }
                                z3 = false;
                                if (zEquals == z3) {
                                    b(strJ.concat(": enum kind requires values and values are enum-only"));
                                    throw null;
                                }
                                bVar3 = (b) cVarF5.get("requires_type");
                                if (bVar3 != null) {
                                    strG3 = r5f.g(bVar3);
                                } else {
                                    strG3 = null;
                                }
                                if (strG3 == null) {
                                }
                                bVar4 = (b) cVarF5.get("required");
                                if (bVar4 != null) {
                                    zBooleanValue = false;
                                } else {
                                    zBooleanValue = false;
                                }
                                linkedHashMap3.put(str13, new hwb(strG6, zBooleanValue, setT0, strG3));
                                str12 = str14;
                                it6 = it7;
                                linkedHashMap2 = linkedHashMap4;
                                str11 = str16;
                                strG2 = str15;
                                str9 = str;
                            }
                        }
                        b(strJ.concat(str9));
                        throw null;
                    }
                    LinkedHashMap linkedHashMap5 = linkedHashMap2;
                    linkedHashMap5.put(str11, new iwb(strG2, linkedHashMap3));
                    r3 = this;
                    linkedHashMap2 = linkedHashMap5;
                    cVar2 = cVar3;
                    it4 = it5;
                }
                LinkedHashMap linkedHashMap6 = linkedHashMap2;
                c cVar4 = cVar2;
                String str17 = str9;
                Object obj7 = "params";
                r3.c = linkedHashMap6;
                LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                b bVar17 = (b) cVar4.get("system_actions");
                Iterator it8 = ((bVar17 == null || (mapF6 = r5f.f(bVar17)) == null) ? wj4Var2 : mapF6).entrySet().iterator();
                while (it8.hasNext()) {
                    Map.Entry entry3 = (Map.Entry) it8.next();
                    String str18 = (String) entry3.getKey();
                    c cVarF6 = r5f.f((b) entry3.getValue());
                    if (cVarF6 == null) {
                        b("system_actions." + str18 + str17);
                        throw null;
                    }
                    LinkedHashMap linkedHashMap8 = new LinkedHashMap();
                    b bVar18 = (b) cVarF6.get(obj7);
                    Iterator it9 = ((bVar18 == null || (mapF5 = r5f.f(bVar18)) == null) ? wj4Var2 : mapF5).entrySet().iterator();
                    while (it9.hasNext()) {
                        Map.Entry entry4 = (Map.Entry) it9.next();
                        String str19 = (String) entry4.getKey();
                        b bVar19 = (b) entry4.getValue();
                        Object obj8 = obj7;
                        Iterator it10 = it8;
                        String str20 = str10;
                        String strJ2 = ig0.j("system_actions.", str18, str20, str19);
                        c cVarF7 = r5f.f(bVar19);
                        if (cVarF7 == null) {
                            b(strJ2.concat(str17));
                            throw null;
                        }
                        Iterator it11 = it9;
                        Object obj9 = obj4;
                        b bVar20 = (b) cVarF7.get(obj9);
                        if (bVar20 != null) {
                            str10 = str20;
                            String strG7 = r5f.g(bVar20);
                            if (strG7 != null) {
                                String str21 = str4;
                                if (!n.contains(strG7)) {
                                    b(strJ2 + ": kind '" + strG7 + "' has no value interpretation");
                                    throw null;
                                }
                                b bVar21 = (b) cVarF7.get("required");
                                linkedHashMap8.put(str19, new twb(strG7, (bVar21 == null || (boolD3 = r5f.d(bVar21)) == null) ? false : boolD3.booleanValue()));
                                it8 = it10;
                                obj4 = obj9;
                                obj7 = obj8;
                                it9 = it11;
                                str4 = str21;
                            }
                        }
                        b(strJ2.concat(str17));
                        throw null;
                    }
                    linkedHashMap7.put(str18, linkedHashMap8);
                }
                String str22 = str4;
                Object obj10 = obj4;
                r3.d = linkedHashMap7;
                LinkedHashMap linkedHashMap9 = new LinkedHashMap();
                b bVar22 = (b) cVar4.get(StringResourceStyler.KEY_STYLE);
                Iterator it12 = ((bVar22 == null || (mapF4 = r5f.f(bVar22)) == null) ? wj4Var2 : mapF4).entrySet().iterator();
                while (it12.hasNext()) {
                    Map.Entry entry5 = (Map.Entry) it12.next();
                    String str23 = (String) entry5.getKey();
                    b bVar23 = (b) entry5.getValue();
                    String strI = ig0.i("style.", str23);
                    c cVarF8 = r5f.f(bVar23);
                    if (cVarF8 == null) {
                        b(strI.concat(str17));
                        throw null;
                    }
                    b bVar24 = (b) cVarF8.get(obj10);
                    if (bVar24 == null || (strG = r5f.g(bVar24)) == null) {
                        b(strI.concat(str17));
                        throw null;
                    }
                    if (!l.contains(strG)) {
                        b(strI + ": kind '" + strG + "' has no value interpretation");
                        throw null;
                    }
                    Object obj11 = obj3;
                    b bVar25 = (b) cVarF8.get(obj11);
                    Set setT1 = bVar25 != null ? zs2.t0(d(strI, bVar25)) : null;
                    Object obj12 = obj2;
                    boolean zEquals2 = strG.equals(obj12);
                    if (setT1 != null) {
                        it = it12;
                        z2 = setT1.isEmpty() ^ true ? true : z2;
                        if (zEquals2 == z2) {
                            b(strI.concat(str22));
                            throw null;
                        }
                        linkedHashMap9.put(str23, new swb(strG, setT1));
                        it12 = it;
                        obj3 = obj11;
                        obj2 = obj12;
                    } else {
                        it = it12;
                    }
                    z2 = false;
                    if (zEquals2 == z2) {
                        b(strI.concat(str22));
                        throw null;
                    }
                    linkedHashMap9.put(str23, new swb(strG, setT1));
                    it12 = it;
                    obj3 = obj11;
                    obj2 = obj12;
                }
                r3.e = linkedHashMap9;
                b bVar26 = (b) cVar4.get("sources");
                if (bVar26 == null || (cVarF = r5f.f(bVar26)) == null) {
                    b("sources: schema mismatch");
                    throw null;
                }
                LinkedHashMap linkedHashMap10 = new LinkedHashMap();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                b bVar27 = (b) cVarF.get("heads");
                Iterator it13 = ((bVar27 == null || (mapF3 = r5f.f(bVar27)) == null) ? wj4Var2 : mapF3).entrySet().iterator();
                while (it13.hasNext()) {
                    Map.Entry entry6 = (Map.Entry) it13.next();
                    String str24 = (String) entry6.getKey();
                    c cVarF9 = r5f.f((b) entry6.getValue());
                    if (cVarF9 == null) {
                        b("sources.heads." + str24 + str17);
                        throw null;
                    }
                    Map map = cVarF9.a;
                    linkedHashMap10.put(str24, map.keySet());
                    for (Map.Entry entry7 : map.entrySet()) {
                        String str25 = (String) entry7.getKey();
                        c cVarF10 = r5f.f((b) entry7.getValue());
                        String strG8 = (cVarF10 == null || (bVar2 = (b) cVarF10.get("type")) == null) ? null : r5f.g(bVar2);
                        if (x16.d(strG8, "array") || x16.d(strG8, "object")) {
                            linkedHashSet.add(str24 + str10 + str25);
                            it13 = it13;
                        }
                    }
                }
                String str26 = str10;
                r3.f = linkedHashMap10;
                LinkedHashMap linkedHashMap11 = new LinkedHashMap();
                b bVar28 = (b) cVarF.get("widget");
                Iterator it14 = ((bVar28 == null || (mapF2 = r5f.f(bVar28)) == null) ? wj4Var2 : mapF2).entrySet().iterator();
                while (it14.hasNext()) {
                    Map.Entry entry8 = (Map.Entry) it14.next();
                    String str27 = (String) entry8.getKey();
                    c cVarF11 = r5f.f((b) entry8.getValue());
                    if (cVarF11 == null) {
                        b("sources.widget." + str27 + str17);
                        throw null;
                    }
                    Map map2 = cVarF11.a;
                    linkedHashMap11.put(str27, map2.keySet());
                    for (Map.Entry entry9 : map2.entrySet()) {
                        String str28 = (String) entry9.getKey();
                        c cVarF12 = r5f.f((b) entry9.getValue());
                        String strG9 = (cVarF12 == null || (bVar = (b) cVarF12.get("type")) == null) ? null : r5f.g(bVar);
                        if (x16.d(strG9, "array") || x16.d(strG9, "object")) {
                            linkedHashSet.add("widget." + str27 + str26 + str28);
                            it14 = it14;
                        }
                    }
                }
                r3.g = linkedHashMap11;
                r3.h = linkedHashSet;
                LinkedHashMap linkedHashMap12 = new LinkedHashMap();
                b bVar29 = (b) cVar4.get("enums");
                for (Map.Entry entry10 : ((bVar29 == null || (mapF = r5f.f(bVar29)) == null) ? wj4Var2 : mapF).entrySet()) {
                    String str29 = (String) entry10.getKey();
                    b bVar30 = (b) entry10.getValue();
                    if (r5f.c(bVar30) != null) {
                        linkedHashMap12.put(str29, zs2.t0(d("enums." + str29, bVar30)));
                    }
                }
                for (String str30 : B) {
                    if (linkedHashMap12.get(str30) == null) {
                        b("enums." + str30 + ": missing enum group");
                        throw null;
                    }
                }
                a(linkedHashMap12, "text_run_field", p);
                a(linkedHashMap12, "text_run_group_field", q);
                a(linkedHashMap12, "text_format_countdown_style", r);
                a(linkedHashMap12, "text_format_elapsed_style", s);
                a(linkedHashMap12, "text_format_ago_style", t);
                a(linkedHashMap12, "text_format_field", u);
                a(linkedHashMap12, "screen_data_field", v);
                a(linkedHashMap12, "lookup_field", w);
                a(linkedHashMap12, "repeat_field", x);
                a(linkedHashMap12, "expression_operator", y);
                a(linkedHashMap12, "color_scheme", z);
                a(linkedHashMap12, "shadow_layer_field", A);
                Set set = (Set) linkedHashMap12.get("route_kind");
                for (String str31 : set == null ? zj4.a : set) {
                    vx3.b.getClass();
                    if (wo7.l(str31) == null) {
                        b("enums.route_kind: kind '" + str31 + "' has no value interpretation");
                        throw null;
                    }
                }
                r3.i = linkedHashMap12;
                LinkedHashMap linkedHashMap13 = new LinkedHashMap();
                b bVar31 = (b) cVar4.get("motion_kinds");
                for (Map.Entry entry11 : ((bVar31 == null || (cVarF2 = r5f.f(bVar31)) == null) ? wj4Var2 : cVarF2).entrySet()) {
                    String str32 = (String) entry11.getKey();
                    b bVar32 = (b) entry11.getValue();
                    String strI2 = ig0.i("motion_kinds.", str32);
                    if (!o.contains(str32)) {
                        b(strI2 + ": kind '" + str32 + "' has no value interpretation");
                        throw null;
                    }
                    c cVarF13 = r5f.f(bVar32);
                    if (cVarF13 == null) {
                        b(strI2.concat(str17));
                        throw null;
                    }
                    b bVar33 = (b) cVarF13.get("node_declarable");
                    if (bVar33 == null || (boolD = r5f.d(bVar33)) == null) {
                        b(strI2.concat(str17));
                        throw null;
                    }
                    boolean zBooleanValue4 = boolD.booleanValue();
                    ArrayList arrayListD = d(strI2, (b) cVarF13.get("required_scalars"));
                    b bVar34 = (b) cVarF13.get("phases");
                    linkedHashMap13.put(str32, new qwb(arrayListD, (bVar34 == null || (boolD2 = r5f.d(bVar34)) == null) ? false : boolD2.booleanValue(), zBooleanValue4));
                }
                r3.j = linkedHashMap13;
                return;
            }
            Map.Entry entry12 = (Map.Entry) it3.next();
            String str33 = (String) entry12.getKey();
            c cVar5 = cVarF3;
            c cVarF14 = r5f.f((b) entry12.getValue());
            if (cVarF14 == null) {
                b("atoms." + str33 + ": schema mismatch");
                throw null;
            }
            LinkedHashMap linkedHashMap14 = linkedHashMap;
            b bVar35 = (b) cVarF14.get("children");
            String strG10 = bVar35 != null ? r5f.g(bVar35) : null;
            if (!x16.d(strG10, "none") && !x16.d(strG10, "list")) {
                b("atoms." + str33 + ": schema mismatch");
                throw null;
            }
            String str34 = strG10;
            LinkedHashMap linkedHashMap15 = new LinkedHashMap();
            b bVar36 = (b) cVarF14.get("props");
            Iterator it15 = ((bVar36 == null || (mapF9 = r5f.f(bVar36)) == null) ? wj4Var2 : mapF9).entrySet().iterator();
            while (it15.hasNext()) {
                Map.Entry entry13 = (Map.Entry) it15.next();
                Iterator it16 = it15;
                String str35 = (String) entry13.getKey();
                b bVar37 = (b) entry13.getValue();
                c cVar6 = cVarF14;
                String strJ3 = ig0.j("atoms.", str33, str8, str35);
                String str36 = str8;
                c cVarF15 = r5f.f(bVar37);
                if (cVarF15 == null) {
                    b(strJ3.concat(": schema mismatch"));
                    throw null;
                }
                b bVar38 = (b) cVarF15.get(str7);
                if (bVar38 != null) {
                    String str37 = str7;
                    String strG11 = r5f.g(bVar38);
                    if (strG11 != null) {
                        String str38 = str33;
                        if (!k.contains(strG11)) {
                            b(strJ3 + ": kind '" + strG11 + "' has no value interpretation");
                            throw null;
                        }
                        b bVar39 = (b) cVarF15.get(str6);
                        Set setT2 = bVar39 != null ? zs2.t0(d(strJ3, bVar39)) : null;
                        boolean zEquals3 = strG11.equals(str5);
                        if (setT2 != null) {
                            str2 = str5;
                            str3 = str6;
                            z4 = (setT2.isEmpty() ^ true) == z5 ? true : z4;
                            if (zEquals3 == z4) {
                                b(strJ3.concat(": enum kind requires values and values are enum-only"));
                                throw null;
                            }
                            bVar5 = (b) cVarF15.get("requires_type");
                            if (bVar5 != null) {
                                strG4 = r5f.g(bVar5);
                            } else {
                                strG4 = null;
                            }
                            if (strG4 == null && !strG11.equals("local_name")) {
                                b(strJ3.concat(": requires_type is local_name-only"));
                                throw null;
                            }
                            bVar6 = (b) cVarF15.get("item");
                            if (bVar6 != null) {
                                strG5 = r5f.g(bVar6);
                            } else {
                                strG5 = null;
                            }
                            if (strG5 == null && !strG11.equals("node")) {
                                b(strJ3.concat(": item is node-only"));
                                throw null;
                            }
                            bVar7 = (b) cVarF15.get("required");
                            if (bVar7 != null || (boolD6 = r5f.d(bVar7)) == null) {
                                zBooleanValue2 = false;
                            } else {
                                zBooleanValue2 = boolD6.booleanValue();
                            }
                            bVar8 = (b) cVarF15.get("scaled");
                            if (bVar8 != null || (boolD5 = r5f.d(bVar8)) == null) {
                                zBooleanValue3 = false;
                            } else {
                                zBooleanValue3 = boolD5.booleanValue();
                            }
                            linkedHashMap15.put(str35, new rwb(strG11, zBooleanValue2, setT2, strG4, zBooleanValue3, strG5));
                            str33 = str38;
                            cVarF14 = cVar6;
                            it15 = it16;
                            str8 = str36;
                            str7 = str37;
                            str5 = str2;
                            str6 = str3;
                            z5 = true;
                        } else {
                            str2 = str5;
                            str3 = str6;
                        }
                        z4 = false;
                        if (zEquals3 == z4) {
                            b(strJ3.concat(": enum kind requires values and values are enum-only"));
                            throw null;
                        }
                        bVar5 = (b) cVarF15.get("requires_type");
                        if (bVar5 != null) {
                            strG4 = r5f.g(bVar5);
                        } else {
                            strG4 = null;
                        }
                        if (strG4 == null) {
                        }
                        bVar6 = (b) cVarF15.get("item");
                        if (bVar6 != null) {
                            strG5 = r5f.g(bVar6);
                        } else {
                            strG5 = null;
                        }
                        if (strG5 == null) {
                        }
                        bVar7 = (b) cVarF15.get("required");
                        if (bVar7 != null) {
                            zBooleanValue2 = false;
                        } else {
                            zBooleanValue2 = false;
                        }
                        bVar8 = (b) cVarF15.get("scaled");
                        if (bVar8 != null) {
                            zBooleanValue3 = false;
                        } else {
                            zBooleanValue3 = false;
                        }
                        linkedHashMap15.put(str35, new rwb(strG11, zBooleanValue2, setT2, strG4, zBooleanValue3, strG5));
                        str33 = str38;
                        cVarF14 = cVar6;
                        it15 = it16;
                        str8 = str36;
                        str7 = str37;
                        str5 = str2;
                        str6 = str3;
                        z5 = true;
                    }
                }
                b(strJ3.concat(": schema mismatch"));
                throw null;
            }
            kwb kwbVar = new kwb(linkedHashMap15, x16.d(str34, "list"), zs2.t0(d("atoms." + str33 + ".events", (b) cVarF14.get("events"))));
            linkedHashMap = linkedHashMap14;
            linkedHashMap.put(str33, kwbVar);
            r0 = this;
            it2 = it3;
            wj4Var = wj4Var2;
            cVarF3 = cVar5;
        }
    }

    public static void a(LinkedHashMap linkedHashMap, String str, Set set) throws UiVocabularyError {
        Set<String> set2 = (Set) linkedHashMap.get(str);
        if (set2 == null) {
            set2 = zj4.a;
        }
        for (String str2 : set2) {
            if (!set.contains(str2)) {
                b("enums." + str + ": '" + str2 + "' has no value interpretation");
                throw null;
            }
        }
    }

    public static void b(String str) throws UiVocabularyError {
        throw new UiVocabularyError(str);
    }

    public static ArrayList d(String str, b bVar) throws UiVocabularyError {
        a aVarC;
        if (bVar == null || (aVarC = r5f.c(bVar)) == null) {
            b(str.concat(": expected a string list"));
            throw null;
        }
        ArrayList arrayList = new ArrayList(at2.e(aVarC, 10));
        Iterator it = aVarC.a.iterator();
        while (it.hasNext()) {
            String strG = r5f.g((b) it.next());
            if (strG == null) {
                b(str.concat(": expected a string list"));
                throw null;
            }
            arrayList.add(strG);
        }
        return arrayList;
    }

    public final LinkedHashMap c() {
        LinkedHashMap linkedHashMap = this.b;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(cb7.d(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            LinkedHashMap linkedHashMap3 = ((kwb) entry.getValue()).a;
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
                if (((rwb) entry2.getValue()).a.equals("node")) {
                    linkedHashMap4.put(entry2.getKey(), entry2.getValue());
                }
            }
            linkedHashMap2.put(key, linkedHashMap4.keySet());
        }
        return linkedHashMap2;
    }
}
