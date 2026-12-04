package defpackage;

import kotlin.jvm.functions.Function1;
import java.util.List;
import java.util.ArrayList;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;

// 
// Decompiled by Procyon v0.6.0
// 

public final class o15 implements m15
{
    public final vk a;
    public final vk b;
    public final a25 c;
    public final i15 d;
    public final n15 e;
    public kq7 f;
    public final tq7 g;
    public a25 h;
    
    public o15(final vk a, final vk b) {
        this.a = a;
        this.b = b;
        this.c = new a25(2, null, 14);
        this.d = new i15(this, b);
        this.e = new n15(this);
        this.g = new tq7(1);
    }
    
    public final void b(final boolean b) {
        this.d(8, b, true);
    }
    
    public final boolean c(final boolean b) {
        if (this.h() != null) {
            final a25 h = this.h();
            this.k(null);
            if (h != null) {
                final w15 a = w15.a;
                final w15 c = w15.c;
                h.b1(a, c);
                if (!h.a.B1) {
                    gu5.b("visitAncestors called on an unattached node");
                }
                fl7 e = h.a.e;
                yg6 yg6 = m1f.i(h);
                while (yg6 != null) {
                    if ((((fl7)yg6.T1.g).d & 0x400) != 0x0) {
                        for (fl7 e2 = e; e2 != null; e2 = e2.e) {
                            if ((e2.c & 0x400) != 0x0) {
                                fl7 e3 = e2;
                                qr7 qr7 = null;
                                while (e3 != null) {
                                    qr7 qr8;
                                    if (e3 instanceof a25) {
                                        ((a25)e3).b1(w15.b, c);
                                        qr8 = qr7;
                                    }
                                    else {
                                        qr8 = qr7;
                                        if ((e3.c & 0x400) != 0x0) {
                                            qr8 = qr7;
                                            if (e3 instanceof oy3) {
                                                fl7 fl7 = ((oy3)e3).D1;
                                                int n = 0;
                                                while (fl7 != null) {
                                                    oy3 oy3 = (oy3)e3;
                                                    qr7 qr9 = qr7;
                                                    int n2 = n;
                                                    if ((fl7.c & 0x400) != 0x0) {
                                                        n2 = n + 1;
                                                        if (n2 == 1) {
                                                            oy3 = (oy3)fl7;
                                                            qr9 = qr7;
                                                        }
                                                        else {
                                                            qr7 qr10;
                                                            if ((qr10 = qr7) == null) {
                                                                qr10 = new qr7(new fl7[16]);
                                                            }
                                                            oy3 oy4;
                                                            if ((oy4 = (oy3)e3) != null) {
                                                                qr10.b(e3);
                                                                oy4 = null;
                                                            }
                                                            qr10.b(fl7);
                                                            qr9 = qr10;
                                                            oy3 = oy4;
                                                        }
                                                    }
                                                    fl7 = fl7.f;
                                                    e3 = oy3;
                                                    qr7 = qr9;
                                                    n = n2;
                                                }
                                                qr8 = qr7;
                                                if (n == 1) {
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                    e3 = m1f.e(qr8);
                                    qr7 = qr8;
                                }
                            }
                        }
                    }
                    yg6 = yg6.w();
                    if (yg6 != null) {
                        final i9 t1 = yg6.T1;
                        if (t1 != null) {
                            e = (wdb)t1.f;
                            continue;
                        }
                    }
                    e = null;
                }
            }
        }
        return true;
    }
    
    public final boolean d(int ordinal, final boolean b, final boolean b2) {
        final boolean b3 = true;
        boolean b4;
        if (!b) {
            ordinal = ui1.i(this.c, ordinal).ordinal();
            if (ordinal != 0) {
                if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                    d21.g();
                    return false;
                }
                b4 = false;
            }
            else {
                this.c(b);
                b4 = b3;
            }
        }
        else {
            this.c(b);
            b4 = b3;
        }
        if (b4 && b2) {
            this.e();
        }
        return b4;
    }
    
    public final void e() {
        final vk a = this.a;
        if (!((View)a).isFocused() && !((View)a).hasFocus()) {
            if (((View)a).hasFocus()) {
                final View focus = ((View)a).findFocus();
                if (focus != null) {
                    focus.clearFocus();
                }
                a.clearFocus();
            }
            return;
        }
        a.clearFocus();
    }
    
    public final boolean f(final KeyEvent keyEvent, final kotlin.jvm.functions.Function0<Object> b75) {
        final a25 c = this.c;
        Trace.beginSection("FocusOwnerImpl:dispatchKeyEvent");
        try {
            if (this.d.e) {
                System.out.println((Object)"FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
                return false;
            }
            if (!this.l(keyEvent)) {
                return false;
            }
            final a25 f = vi1.f(c);
            fl7 fl11 = null;
            Label_0945: {
                if (f != null) {
                    if (!f.a.B1) {
                        gu5.b("visitLocalDescendants called on an unattached node");
                    }
                    final fl7 a = f.a;
                    fl7 fl9;
                    if ((a.d & 0x2400) != 0x0) {
                        fl7 fl7 = a.f;
                        fl7 fl8 = null;
                        while (true) {
                            fl9 = fl8;
                            if (fl7 == null) {
                                break;
                            }
                            final int c2 = fl7.c;
                            fl7 fl10 = fl8;
                            if ((c2 & 0x2400) != 0x0) {
                                if ((c2 & 0x400) != 0x0) {
                                    fl9 = fl8;
                                    break;
                                }
                                fl10 = fl7;
                            }
                            fl7 = fl7.f;
                            fl8 = fl10;
                        }
                    }
                    else {
                        fl9 = null;
                    }
                    if ((fl11 = fl9) != null) {
                        break Label_0945;
                    }
                }
                Label_0562: {
                    if (f != null) {
                        if (!f.a.B1) {
                            gu5.b("visitAncestors called on an unattached node");
                        }
                        fl7 a2 = f.a;
                        yg6 yg6 = m1f.i(f);
                    Label_0537:
                        while (true) {
                            while (yg6 != null) {
                                Label_0491: {
                                    if ((((fl7)yg6.T1.g).d & 0x2000) != 0x0) {
                                        for (fl7 e = a2; e != null; e = e.e) {
                                            if ((e.c & 0x2000) != 0x0) {
                                                qr7 qr7 = null;
                                                Object e2 = e;
                                                while (e2 != null) {
                                                    if (e2 instanceof nb6) {
                                                        break Label_0537;
                                                    }
                                                    qr7 qr8 = qr7;
                                                    if ((((fl7)e2).c & 0x2000) != 0x0) {
                                                        qr8 = qr7;
                                                        if (e2 instanceof oy3) {
                                                            fl7 fl12 = ((oy3)e2).D1;
                                                            int n = 0;
                                                            while (fl12 != null) {
                                                                oy3 oy3 = (oy3)e2;
                                                                qr7 qr9 = qr7;
                                                                int n2 = n;
                                                                if ((fl12.c & 0x2000) != 0x0) {
                                                                    n2 = n + 1;
                                                                    if (n2 == 1) {
                                                                        oy3 = (oy3)fl12;
                                                                        qr9 = qr7;
                                                                    }
                                                                    else {
                                                                        qr7 qr10;
                                                                        if ((qr10 = qr7) == null) {
                                                                            qr10 = new qr7(new fl7[16]);
                                                                        }
                                                                        oy3 oy4;
                                                                        if ((oy4 = (oy3)e2) != null) {
                                                                            qr10.b(e2);
                                                                            oy4 = null;
                                                                        }
                                                                        qr10.b(fl12);
                                                                        qr9 = qr10;
                                                                        oy3 = oy4;
                                                                    }
                                                                }
                                                                fl12 = fl12.f;
                                                                e2 = oy3;
                                                                qr7 = qr9;
                                                                n = n2;
                                                            }
                                                            qr8 = qr7;
                                                            if (n == 1) {
                                                                continue;
                                                            }
                                                        }
                                                    }
                                                    e2 = m1f.e(qr8);
                                                    qr7 = qr8;
                                                }
                                            }
                                        }
                                        break Label_0491;
                                        Object e2 = null;
                                        final nb6 nb6 = (nb6)e2;
                                        if (nb6 != null) {
                                            fl11 = ((fl7)nb6).a;
                                            break Label_0945;
                                        }
                                        break Label_0562;
                                    }
                                }
                                yg6 = yg6.w();
                                if (yg6 != null) {
                                    final i9 t1 = yg6.T1;
                                    if (t1 != null) {
                                        a2 = (wdb)t1.f;
                                        continue;
                                    }
                                }
                                a2 = null;
                            }
                            Object e2 = null;
                            continue Label_0537;
                        }
                    }
                }
                if (!c.a.B1) {
                    gu5.b("visitAncestors called on an unattached node");
                }
                fl7 e3 = c.a.e;
                yg6 yg7 = m1f.i(c);
            Label_0917:
                while (true) {
                    while (yg7 != null) {
                        Label_0871: {
                            if ((((fl7)yg7.T1.g).d & 0x2000) != 0x0) {
                                for (fl7 e4 = e3; e4 != null; e4 = e4.e) {
                                    if ((e4.c & 0x2000) != 0x0) {
                                        Object e5 = e4;
                                        qr7 qr11 = null;
                                        while (e5 != null) {
                                            if (e5 instanceof nb6) {
                                                break Label_0917;
                                            }
                                            qr7 qr12 = qr11;
                                            if ((((fl7)e5).c & 0x2000) != 0x0) {
                                                qr12 = qr11;
                                                if (e5 instanceof oy3) {
                                                    fl7 fl13 = ((oy3)e5).D1;
                                                    int n3 = 0;
                                                    while (fl13 != null) {
                                                        oy3 oy5 = (oy3)e5;
                                                        qr7 qr13 = qr11;
                                                        int n4 = n3;
                                                        if ((fl13.c & 0x2000) != 0x0) {
                                                            n4 = n3 + 1;
                                                            if (n4 == 1) {
                                                                oy5 = (oy3)fl13;
                                                                qr13 = qr11;
                                                            }
                                                            else {
                                                                qr7 qr14;
                                                                if ((qr14 = qr11) == null) {
                                                                    qr14 = new qr7(new fl7[16]);
                                                                }
                                                                oy3 oy6;
                                                                if ((oy6 = (oy3)e5) != null) {
                                                                    qr14.b(e5);
                                                                    oy6 = null;
                                                                }
                                                                qr14.b(fl13);
                                                                qr13 = qr14;
                                                                oy5 = oy6;
                                                            }
                                                        }
                                                        fl13 = fl13.f;
                                                        e5 = oy5;
                                                        qr11 = qr13;
                                                        n3 = n4;
                                                    }
                                                    qr12 = qr11;
                                                    if (n3 == 1) {
                                                        continue;
                                                    }
                                                }
                                            }
                                            e5 = m1f.e(qr12);
                                            qr11 = qr12;
                                        }
                                    }
                                }
                                break Label_0871;
                                Object e5 = null;
                                final nb6 nb7 = (nb6)e5;
                                if (nb7 != null) {
                                    fl11 = ((fl7)nb7).a;
                                    break Label_0945;
                                }
                                fl11 = null;
                                break Label_0945;
                            }
                        }
                        yg7 = yg7.w();
                        if (yg7 != null) {
                            final i9 t2 = yg7.T1;
                            if (t2 != null) {
                                e3 = (wdb)t2.f;
                                continue;
                            }
                        }
                        e3 = null;
                    }
                    Object e5 = null;
                    continue Label_0917;
                }
            }
            if (fl11 != null) {
                if (!fl11.a.B1) {
                    gu5.b("visitAncestors called on an unattached node");
                }
                fl7 e6 = fl11.a.e;
                yg6 yg8 = m1f.i(fl11);
                List<oy3> list = null;
                while (yg8 != null) {
                    List<oy3> list2 = list;
                    if ((((fl7)yg8.T1.g).d & 0x2000) != 0x0) {
                        fl7 e7 = e6;
                        while (true) {
                            list2 = list;
                            if (e7 == null) {
                                break;
                            }
                            List<oy3> list3 = list;
                            if ((e7.c & 0x2000) != 0x0) {
                                fl7 e8 = e7;
                                qr7 qr15 = null;
                                while (true) {
                                    list3 = list;
                                    if (e8 == null) {
                                        break;
                                    }
                                    boolean b76;
                                    List<oy3> list5;
                                    if (e8 instanceof nb6) {
                                        List<oy3> list4;
                                        if ((list4 = list) == null) {
                                            list4 = new ArrayList<oy3>();
                                        }
                                        list4.add((oy3)e8);
                                        b76 = false;
                                        list5 = list4;
                                    }
                                    else {
                                        b76 = true;
                                        list5 = list;
                                    }
                                    qr7 qr16 = qr15;
                                    if (b76) {
                                        qr16 = qr15;
                                        if ((e8.c & 0x2000) != 0x0) {
                                            qr16 = qr15;
                                            if (e8 instanceof oy3) {
                                                fl7 fl14 = ((oy3)e8).D1;
                                                int n5 = 0;
                                                while (fl14 != null) {
                                                    oy3 oy7 = (oy3)e8;
                                                    qr7 qr17 = qr15;
                                                    int n6 = n5;
                                                    if ((fl14.c & 0x2000) != 0x0) {
                                                        n6 = n5 + 1;
                                                        if (n6 == 1) {
                                                            oy7 = (oy3)fl14;
                                                            qr17 = qr15;
                                                        }
                                                        else {
                                                            qr7 qr18;
                                                            if ((qr18 = qr15) == null) {
                                                                qr18 = new qr7(new fl7[16]);
                                                            }
                                                            oy3 oy8;
                                                            if ((oy8 = (oy3)e8) != null) {
                                                                qr18.b(e8);
                                                                oy8 = null;
                                                            }
                                                            qr18.b(fl14);
                                                            qr17 = qr18;
                                                            oy7 = oy8;
                                                        }
                                                    }
                                                    fl14 = fl14.f;
                                                    e8 = oy7;
                                                    qr15 = qr17;
                                                    n5 = n6;
                                                }
                                                qr16 = qr15;
                                                if (n5 == 1) {
                                                    list = list5;
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                    e8 = m1f.e(qr16);
                                    list = list5;
                                    qr15 = qr16;
                                }
                            }
                            e7 = e7.e;
                            list = list3;
                        }
                    }
                    yg8 = yg8.w();
                    if (yg8 != null) {
                        final i9 t3 = yg8.T1;
                        if (t3 != null) {
                            e6 = (wdb)t3.f;
                            list = list2;
                            continue;
                        }
                    }
                    e6 = null;
                    list = list2;
                }
                if (list != null) {
                    int n7 = list.size() - 1;
                    if (n7 >= 0) {
                        while (true) {
                            final int n8 = n7 - 1;
                            if (((nb6)list.get(n7)).l(keyEvent)) {
                                return true;
                            }
                            if (n8 < 0) {
                                break;
                            }
                            n7 = n8;
                        }
                    }
                }
                fl7 fl15 = fl11.a;
                qr7 qr19 = null;
                while (fl15 != null) {
                    qr7 qr20;
                    if (fl15 instanceof nb6) {
                        final boolean l = ((nb6)fl15).l(keyEvent);
                        qr20 = qr19;
                        if (l) {
                            return true;
                        }
                    }
                    else {
                        qr20 = qr19;
                        if ((fl15.c & 0x2000) != 0x0) {
                            qr20 = qr19;
                            if (fl15 instanceof oy3) {
                                fl7 fl16 = ((oy3)fl15).D1;
                                int n9 = 0;
                                while (fl16 != null) {
                                    qr7 qr21 = qr19;
                                    int n10 = n9;
                                    fl7 fl17 = fl15;
                                    if ((fl16.c & 0x2000) != 0x0) {
                                        n10 = n9 + 1;
                                        if (n10 == 1) {
                                            fl17 = fl16;
                                            qr21 = qr19;
                                        }
                                        else {
                                            if ((qr21 = qr19) == null) {
                                                qr21 = new qr7(new fl7[16]);
                                            }
                                            if ((fl17 = fl15) != null) {
                                                qr21.b(fl15);
                                                fl17 = null;
                                            }
                                            qr21.b(fl16);
                                        }
                                    }
                                    fl16 = fl16.f;
                                    qr19 = qr21;
                                    n9 = n10;
                                    fl15 = fl17;
                                }
                                qr20 = qr19;
                                if (n9 == 1) {
                                    continue;
                                }
                            }
                        }
                    }
                    fl15 = m1f.e(qr20);
                    qr19 = qr20;
                }
                if (b75.invoke()) {
                    return true;
                }
                fl7 fl18 = fl11.a;
                qr7 qr22 = null;
                while (fl18 != null) {
                    qr7 qr23;
                    if (fl18 instanceof nb6) {
                        final boolean g = ((nb6)fl18).G(keyEvent);
                        qr23 = qr22;
                        if (g) {
                            return true;
                        }
                    }
                    else {
                        qr23 = qr22;
                        if ((fl18.c & 0x2000) != 0x0) {
                            qr23 = qr22;
                            if (fl18 instanceof oy3) {
                                fl7 fl19 = ((oy3)fl18).D1;
                                int n11 = 0;
                                while (fl19 != null) {
                                    int n12 = n11;
                                    oy3 oy9 = (oy3)fl18;
                                    qr7 qr24 = qr22;
                                    if ((fl19.c & 0x2000) != 0x0) {
                                        n12 = n11 + 1;
                                        if (n12 == 1) {
                                            oy9 = (oy3)fl19;
                                            qr24 = qr22;
                                        }
                                        else {
                                            qr7 qr25;
                                            if ((qr25 = qr22) == null) {
                                                qr25 = new qr7(new fl7[16]);
                                            }
                                            oy3 oy10;
                                            if ((oy10 = (oy3)fl18) != null) {
                                                qr25.b(fl18);
                                                oy10 = null;
                                            }
                                            qr25.b(fl19);
                                            qr24 = qr25;
                                            oy9 = oy10;
                                        }
                                    }
                                    fl19 = fl19.f;
                                    n11 = n12;
                                    fl18 = oy9;
                                    qr22 = qr24;
                                }
                                qr23 = qr22;
                                if (n11 == 1) {
                                    continue;
                                }
                            }
                        }
                    }
                    fl18 = m1f.e(qr23);
                    qr22 = qr23;
                }
                if (list != null) {
                    for (int size = list.size(), i = 0; i < size; ++i) {
                        if (((nb6)list.get(i)).G(keyEvent)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        finally {
            Trace.endSection();
        }
    }
    
    public final Boolean g(int i, final q69 q69, final Function1 function1) {
        final a25 c = this.c;
        final a25 f = vi1.f(c);
        final int n = 4;
        final vk b = this.b;
        final boolean b2 = false;
        boolean b3 = false;
        a25 a25;
        if (f != null) {
            final ig6 layoutDirection = b.getLayoutDirection();
            final q15 c2 = f.c1();
            s15 h = c2.h;
            final s15 j = c2.i;
            s15 s15;
            if (i == 1) {
                s15 = c2.b;
            }
            else if (i == 2) {
                s15 = c2.c;
            }
            else if (i == 5) {
                s15 = c2.d;
            }
            else if (i == 6) {
                s15 = c2.e;
            }
            else if (i == 3) {
                final int ordinal = layoutDirection.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        d21.g();
                        return null;
                    }
                    h = j;
                }
                s15 s16;
                if ((s16 = h) == s15.b) {
                    s16 = null;
                }
                if ((s15 = s16) == null) {
                    s15 = c2.f;
                }
            }
            else if (i == 4) {
                final int ordinal2 = layoutDirection.ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 != 1) {
                        d21.g();
                        return null;
                    }
                }
                else {
                    h = j;
                }
                s15 s17 = h;
                if (h == s15.b) {
                    s17 = null;
                }
                if ((s15 = s17) == null) {
                    s15 = c2.g;
                }
            }
            else {
                if (i != 7) {
                    if (i != 8) {
                        in3.j("invalid FocusDirection");
                        return null;
                    }
                }
                final mh1 mh1 = new mh1(i);
                final o15 o15 = (o15)((vk)m1f.j(f)).getFocusOwner();
                final a25 h2 = o15.h();
                if (i == 7) {
                    c2.j.invoke(mh1);
                }
                else {
                    c2.k.invoke(mh1);
                }
                if (mh1.b) {
                    s15 = s15.c;
                }
                else if (h2 != o15.h()) {
                    s15 = s15.d;
                }
                else {
                    s15 = s15.b;
                }
            }
            final s15 c3 = s15.c;
            if (x16.d(s15, c3)) {
                return null;
            }
            if (x16.d(s15, s15.d)) {
                final a25 f2 = vi1.f(c);
                if (f2 != null) {
                    return (Boolean)function1.invoke(f2);
                }
                return null;
            }
            else {
                final s15 b4 = s15.b;
                a25 = f;
                if (!x16.d(s15, b4)) {
                    if (s15 == b4) {
                        in3.j("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                        return null;
                    }
                    if (s15 != c3) {
                        final qr7 a26 = s15.a;
                        final int c4 = a26.c;
                        if (c4 == 0) {
                            System.out.println((Object)"FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
                        }
                        else {
                            final Object[] a27 = a26.a;
                            i = 0;
                            b3 = false;
                            while (i < c4) {
                                final u15 u15 = (u15)a27[i];
                                if (!((fl7)u15).a.B1) {
                                    gu5.b("visitChildren called on an unattached node");
                                }
                                final qr7 qr7 = new qr7(new fl7[16]);
                                final fl7 a28 = ((fl7)u15).a;
                                final fl7 f3 = a28.f;
                                if (f3 == null) {
                                    m1f.b(qr7, a28);
                                }
                                else {
                                    qr7.b(f3);
                                }
                                boolean b5 = false;
                            Label_0897:
                                while (true) {
                                    final int c5 = qr7.c;
                                    b5 = b3;
                                    if (c5 == 0) {
                                        break;
                                    }
                                    fl7 fl8;
                                    final fl7 fl7 = fl8 = (fl7)qr7.l(c5 - 1);
                                    if ((fl7.d & 0x400) == 0x0) {
                                        m1f.b(qr7, fl7);
                                    }
                                    else {
                                        while (fl8 != null) {
                                            if ((fl8.c & 0x400) != 0x0) {
                                                qr7 qr8 = null;
                                                while (fl8 != null) {
                                                    qr7 qr9;
                                                    if (fl8 instanceof a25) {
                                                        qr9 = qr8;
                                                        if (function1.invoke(fl8)) {
                                                            b5 = true;
                                                            break Label_0897;
                                                        }
                                                    }
                                                    else {
                                                        qr9 = qr8;
                                                        if ((fl8.c & 0x400) != 0x0) {
                                                            qr9 = qr8;
                                                            if (fl8 instanceof oy3) {
                                                                fl7 fl9 = ((oy3)fl8).D1;
                                                                int n2 = 0;
                                                                while (fl9 != null) {
                                                                    oy3 oy3 = (oy3)fl8;
                                                                    qr7 qr10 = qr8;
                                                                    int n3 = n2;
                                                                    if ((fl9.c & 0x400) != 0x0) {
                                                                        n3 = n2 + 1;
                                                                        if (n3 == 1) {
                                                                            oy3 = (oy3)fl9;
                                                                            qr10 = qr8;
                                                                        }
                                                                        else {
                                                                            qr7 qr11;
                                                                            if ((qr11 = qr8) == null) {
                                                                                qr11 = new qr7(new fl7[16]);
                                                                            }
                                                                            oy3 oy4;
                                                                            if ((oy4 = (oy3)fl8) != null) {
                                                                                qr11.b(fl8);
                                                                                oy4 = null;
                                                                            }
                                                                            qr11.b(fl9);
                                                                            qr10 = qr11;
                                                                            oy3 = oy4;
                                                                        }
                                                                    }
                                                                    fl9 = fl9.f;
                                                                    fl8 = oy3;
                                                                    qr8 = qr10;
                                                                    n2 = n3;
                                                                }
                                                                qr9 = qr8;
                                                                if (n2 == 1) {
                                                                    continue;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    fl8 = m1f.e(qr9);
                                                    qr8 = qr9;
                                                }
                                                break;
                                            }
                                            fl8 = fl8.f;
                                        }
                                    }
                                }
                                ++i;
                                b3 = b5;
                            }
                        }
                        return b3;
                    }
                    in3.j("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                    return null;
                }
            }
        }
        else {
            a25 = null;
        }
        final ig6 layoutDirection2 = b.getLayoutDirection();
        final cr cr = new cr(7, a25, this, function1);
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i == 7) {
                                    final int ordinal3 = layoutDirection2.ordinal();
                                    i = n;
                                    if (ordinal3 != 0) {
                                        if (ordinal3 != 1) {
                                            d21.g();
                                            return null;
                                        }
                                        i = 3;
                                    }
                                    final a25 f4 = vi1.f(c);
                                    if (f4 != null) {
                                        return qpe.l(i, cr, f4, q69);
                                    }
                                    return null;
                                }
                                else {
                                    if (i == 8) {
                                        final a25 f5 = vi1.f(c);
                                        a25 a29 = null;
                                        Label_1453: {
                                            if (f5 != null) {
                                                if (!f5.a.B1) {
                                                    gu5.b("visitAncestors called on an unattached node");
                                                }
                                                fl7 e = f5.a.e;
                                                yg6 yg6 = m1f.i(f5);
                                                while (yg6 != null) {
                                                    if ((((fl7)yg6.T1.g).d & 0x400) != 0x0) {
                                                        for (fl7 e2 = e; e2 != null; e2 = e2.e) {
                                                            if ((e2.c & 0x400) != 0x0) {
                                                                fl7 e3 = e2;
                                                                qr7 qr12 = null;
                                                                while (e3 != null) {
                                                                    qr7 qr13 = null;
                                                                    Label_1391: {
                                                                        if (e3 instanceof a25) {
                                                                            a29 = (a25)e3;
                                                                            if (a29.c1().a) {
                                                                                break Label_1453;
                                                                            }
                                                                        }
                                                                        else if ((e3.c & 0x400) != 0x0 && e3 instanceof oy3) {
                                                                            fl7 fl10 = ((oy3)e3).D1;
                                                                            int n4 = 0;
                                                                            while (fl10 != null) {
                                                                                oy3 oy5 = (oy3)e3;
                                                                                i = n4;
                                                                                Label_1366: {
                                                                                    if ((fl10.c & 0x400) != 0x0) {
                                                                                        i = n4 + 1;
                                                                                        if (i != 1) {
                                                                                            if (qr12 == null) {
                                                                                                qr12 = new qr7(new fl7[16]);
                                                                                            }
                                                                                            oy3 oy6;
                                                                                            if ((oy6 = (oy3)e3) != null) {
                                                                                                qr12.b(e3);
                                                                                                oy6 = null;
                                                                                            }
                                                                                            qr12.b(fl10);
                                                                                            e3 = oy6;
                                                                                            break Label_1366;
                                                                                        }
                                                                                        oy5 = (oy3)fl10;
                                                                                    }
                                                                                    e3 = oy5;
                                                                                }
                                                                                fl10 = fl10.f;
                                                                                n4 = i;
                                                                            }
                                                                            qr13 = qr12;
                                                                            if (n4 == 1) {
                                                                                continue;
                                                                            }
                                                                            break Label_1391;
                                                                        }
                                                                        qr13 = qr12;
                                                                    }
                                                                    e3 = m1f.e(qr13);
                                                                    qr12 = qr13;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    yg6 = yg6.w();
                                                    if (yg6 != null) {
                                                        final i9 t1 = yg6.T1;
                                                        if (t1 != null) {
                                                            e = (wdb)t1.f;
                                                            continue;
                                                        }
                                                    }
                                                    e = null;
                                                }
                                            }
                                            a29 = null;
                                        }
                                        boolean booleanValue = b2;
                                        if (a29 != null) {
                                            booleanValue = b2;
                                            if (a29 != c) {
                                                booleanValue = (boolean)cr.invoke(a29);
                                            }
                                        }
                                        return booleanValue;
                                    }
                                    d21.k(a15.a(i), "Focus search invoked with invalid FocusDirection ");
                                    return null;
                                }
                            }
                        }
                    }
                }
                return qpe.l(i, cr, c, q69);
            }
        }
        boolean b6;
        if (i == 1) {
            b6 = c1f.f(c, cr);
        }
        else {
            if (i != 2) {
                in3.j("This function should only be used for 1-D focus search");
                return null;
            }
            b6 = c1f.e(c, cr);
        }
        return b6;
    }
    
    public final a25 h() {
        final a25 h = this.h;
        if (h != null && h.B1) {
            return h;
        }
        return null;
    }
    
    public final boolean i(final int n, final boolean b) {
        final a25 h = this.h();
        final vk a = this.a;
        if (h == null || !h.C1 || !a.u(n)) {
            final Object o = new Object();
            ((z79)o).a = Boolean.FALSE;
            final a25 h2 = this.h();
            final Boolean g = this.g(n, a.getEmbeddedViewFocusRect(), new qj5(o, n, 4));
            if (!x16.d(g, Boolean.TRUE) || h2 == this.h()) {
                if (g != null) {
                    if (((z79)o).a != null) {
                        if (g && (boolean)((z79)o).a) {
                            return true;
                        }
                        if (n != 1) {
                            if (n != 2) {
                                return false;
                            }
                        }
                        if (b && this.d(n, false, false)) {
                            final Boolean g2 = this.g(n, null, new sk(n, 3));
                            if (g2 != null && g2) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }
    
    public final boolean j(final int n) {
        boolean booleanValue = false;
        if (!this.d(n, false, false)) {
            return false;
        }
        final Boolean g = this.g(n, null, new sk(n, 2));
        if (g != null) {
            booleanValue = g;
        }
        if (!booleanValue) {
            this.e();
        }
        return booleanValue;
    }
    
    public final void k(final a25 h) {
        final a25 h2 = this.h;
        this.h = h;
        final tq7 g = this.g;
        final Object[] a = g.a;
        for (int b = g.b, i = 0; i < b; ++i) {
            ((j15)a[i]).a(h2, h);
        }
    }
    
    public final boolean l(final KeyEvent keyEvent) {
        final long c = fee.c(keyEvent);
        final int d = fee.d(keyEvent);
        final int n = -862048943;
        final long n2 = 0L;
        int n3 = 0;
        final int n4 = 0;
        final boolean b = true;
        if (d == 2) {
            kq7 f;
            if ((f = this.f) == null) {
                f = new kq7(3);
                this.f = f;
            }
            final int n5 = Long.hashCode(c) * -862048943;
            final int n6 = n5 ^ n5 << 16;
            final int n7 = n6 >>> 7;
            final int c2 = f.c;
            int n8 = n7 & c2;
            int n9 = 0;
            int n16 = 0;
            int n17 = 0;
        Label_1228:
            while (true) {
                final long[] a = f.a;
                final int n10 = n8 >> 3;
                final int n11 = (n8 & 0x7) << 3;
                final long n12 = a[n10] >>> n11 | (a[n10 + 1] << 64 - n11 & -n11 >> 63);
                final long n13 = n6 & 0x7F;
                final long n14 = n12 ^ n13 * 72340172838076673L;
                for (long i = n14 - 72340172838076673L & ~n14 & 0x8080808080808080L; i != n2; i &= i - 1L) {
                    final int n15 = n8 + (Long.numberOfTrailingZeros(i) >> 3) & c2;
                    if (f.b[n15] == c) {
                        n16 = 1;
                        n17 = n15;
                        break Label_1228;
                    }
                }
                if ((n12 & ~n12 << 6 & 0x8080808080808080L) != n2) {
                    n17 = f.b(n7);
                    if (f.e != 0 || (f.a[n17 >> 3] >> ((n17 & 0x7) << 3) & 0xFFL) == 0xFEL) {
                        n16 = 1;
                    }
                    else {
                        final int c3 = f.c;
                        if (c3 > 8 && Long.compareUnsigned(f.d * 32L, c3 * 25L) <= 0) {
                            final long[] a2 = f.a;
                            final int c4 = f.c;
                            final long[] b2 = f.b;
                            int j = 0;
                            final int n18 = c4;
                            while (j < c4 + 7 >> 3) {
                                final long n19 = a2[j] & 0x8080808080808080L;
                                a2[j] = (~n19 + (n19 >>> 7) & 0xFEFEFEFEFEFEFEFEL);
                                ++j;
                            }
                            final int d2 = g40.D(a2);
                            final int n20 = d2 - 1;
                            final long n21 = a2[n20];
                            final long n22 = 72057594037927935L;
                            a2[n20] = ((n21 & 0xFFFFFFFFFFFFFFL) | 0xFF00000000000000L);
                            a2[d2] = a2[0];
                            final int n23 = n18;
                            int k = 0;
                            final int n24 = b ? 1 : 0;
                            while (k != n23) {
                                final int n25 = k >> 3;
                                final long n26 = a2[n25];
                                final int n27 = (k & 0x7) << 3;
                                final long n28 = n26 >> n27 & 0xFFL;
                                if (n28 != 128L && n28 == 254L) {
                                    final int n29 = Long.hashCode(b2[k]) * n;
                                    final int n30 = n29 ^ n29 << 16;
                                    final int n31 = n30 >>> 7;
                                    final int b3 = f.b(n31);
                                    final int n32 = n31 & n23;
                                    if ((b3 - n32 & n23) / 8 == (k - n32 & n23) / 8) {
                                        a2[n25] = ((~(255L << n27) & a2[n25]) | (long)(n30 & 0x7F) << n27);
                                        a2[a2.length - 1] = ((a2[0] & n22) | Long.MIN_VALUE);
                                        ++k;
                                    }
                                    else {
                                        final int n33 = b3 >> 3;
                                        final long n34 = a2[n33];
                                        final int n35 = (b3 & 0x7) << 3;
                                        if ((n34 >> n35 & 0xFFL) == 0x80L) {
                                            a2[n33] = ((n34 & ~(255L << n35)) | (long)(n30 & 0x7F) << n35);
                                            a2[n25] = ((a2[n25] & ~(255L << n27)) | 128L << n27);
                                            b2[b3] = b2[k];
                                            b2[k] = n2;
                                        }
                                        else {
                                            a2[n33] = ((n34 & ~(255L << n35)) | (long)(n30 & 0x7F) << n35);
                                            final long n36 = b2[b3];
                                            b2[b3] = b2[k];
                                            b2[k] = n36;
                                            --k;
                                        }
                                        a2[a2.length - 1] = ((a2[0] & n22) | Long.MIN_VALUE);
                                        ++k;
                                    }
                                }
                                else {
                                    ++k;
                                }
                            }
                            n16 = n24;
                            f.e = kt9.a(f.c) - f.d;
                        }
                        else {
                            final int n37 = 1;
                            final int b4 = kt9.b(f.c);
                            final long[] a3 = f.a;
                            final long[] b5 = f.b;
                            final int c5 = f.c;
                            f.c(b4);
                            final long[] a4 = f.a;
                            final long[] b6 = f.b;
                            final int c6 = f.c;
                            int n38 = 0;
                            while (true) {
                                n16 = n37;
                                if (n38 >= c5) {
                                    break;
                                }
                                if ((a3[n38 >> 3] >> ((n38 & 0x7) << 3) & 0xFFL) < 128L) {
                                    final long value = b5[n38];
                                    final int n39 = Long.hashCode(value) * n;
                                    final int n40 = n39 ^ n39 << 16;
                                    final int b7 = f.b(n40 >>> 7);
                                    final long n41 = n40 & 0x7F;
                                    final int n42 = b7 >> 3;
                                    final int n43 = (b7 & 0x7) << 3;
                                    a4[(b7 - 7 & c6) + (c6 & 0x7) >> 3] = (a4[n42] = ((a4[n42] & ~(255L << n43)) | n41 << n43));
                                    b6[b7] = value;
                                }
                                ++n38;
                            }
                        }
                        n17 = f.b(n7);
                    }
                    ++f.d;
                    final int e = f.e;
                    final long[] a5 = f.a;
                    final int n44 = n17 >> 3;
                    final long n45 = a5[n44];
                    final int n46 = (n17 & 0x7) << 3;
                    int n47 = n4;
                    if ((n45 >> n46 & 0xFFL) == 0x80L) {
                        n47 = n16;
                    }
                    f.e = e - n47;
                    final int c7 = f.c;
                    a5[(n17 - 7 & c7) + (c7 & 0x7) >> 3] = (a5[n44] = ((n45 & ~(255L << n46)) | n13 << n46));
                    break;
                }
                n9 += 8;
                n8 = (n8 + n9 & c2);
            }
            f.b[n17] = c;
            return n16 != 0;
        }
        if (d == 1) {
            final kq7 f2 = this.f;
            if (f2 == null || !f2.a(c)) {
                return false;
            }
            final kq7 f3 = this.f;
            if (f3 != null) {
                final int n48 = Long.hashCode(c) * -862048943;
                final int n49 = n48 ^ n48 << 16;
                final int c8 = f3.c;
                int n50 = n49 >>> 7;
                int n57 = 0;
            Label_1480:
                while (true) {
                    final int n51 = n50 & c8;
                    final long[] a6 = f3.a;
                    final int n52 = n51 >> 3;
                    final int n53 = (n51 & 0x7) << 3;
                    final long n54 = (a6[n52 + 1] << 64 - n53 & -n53 >> 63) | a6[n52] >>> n53;
                    final long n55 = (n49 & 0x7F) * 72340172838076673L ^ n54;
                    for (long l = ~n55 & n55 - 72340172838076673L & 0x8080808080808080L; l != 0L; l &= l - 1L) {
                        final int n56 = (Long.numberOfTrailingZeros(l) >> 3) + n51 & c8;
                        if (f3.b[n56] == c) {
                            n57 = n56;
                            break Label_1480;
                        }
                    }
                    if ((n54 & ~n54 << 6 & 0x8080808080808080L) != 0x0L) {
                        n57 = -1;
                        break;
                    }
                    n3 += 8;
                    n50 = n51 + n3;
                }
                if (n57 >= 0) {
                    --f3.d;
                    final long[] a7 = f3.a;
                    final int c9 = f3.c;
                    final int n58 = n57 >> 3;
                    final int n59 = (n57 & 0x7) << 3;
                    a7[(n57 - 7 & c9) + (c9 & 0x7) >> 3] = (a7[n58] = ((a7[n58] & ~(255L << n59)) | 254L << n59));
                    return true;
                }
            }
        }
        return true;
    }
}
