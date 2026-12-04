package defpackage;

import com.dokar.quickjs.QuickJs;
import com.pickle.client.secure.SecureBridgeError;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class x7a {
    public static final Set j = kotlin.collections.ArraysKt.toSet(new String[]{"webAuth", "deviceOwnerAuth"});
    public static final String k = "(function () {\n  \"use strict\";\n  if (typeof globalThis.Intl !== \"undefined\") return;\n  globalThis.Intl = {\n    DateTimeFormat: function (locale, options) {\n      const dateStyle = options && options.dateStyle ? String(options.dateStyle) : \"\";\n      const timeStyle = options && options.timeStyle ? String(options.timeStyle) : \"\";\n      return {\n        format: function (date) {\n          const ms = date instanceof Date ? date.getTime() : Number(date);\n          return __secure_format_datetime(Number.isFinite(ms) ? ms : 0, dateStyle, timeStyle);\n        },\n      };\n    },\n  };\n})();";
    public static final String l = "(function () {\n  \"use strict\";\n  class SecureError extends Error {\n    constructor(code, message) {\n      super(message || String(code));\n      this.name = \"SecureError\";\n      this.code = String(code);\n    }\n  }\n  function unwrap(json) {\n    const result = JSON.parse(json);\n    if (result.ok) return result.value;\n    throw new SecureError(result.code || \"bridge_error\", result.message || \"\");\n  }\n  function sync(name, args) {\n    return unwrap(__secure_sync(name, JSON.stringify(args || {})));\n  }\n  const pending = new Map();\n  let sequence = 0;\n  function async(name, args) {\n    return new Promise(function (resolve, reject) {\n      sequence += 1;\n      pending.set(sequence, { resolve: resolve, reject: reject });\n      __secure_async(name, sequence, JSON.stringify(args || {}));\n    });\n  }\n  globalThis.__secure_settle = function (id, json) {\n    const entry = pending.get(id);\n    if (!entry) return;\n    pending.delete(id);\n    try {\n      entry.resolve(unwrap(json));\n    } catch (error) {\n      entry.reject(error);\n    }\n  };\n  function failure(error) {\n    return JSON.stringify({\n      code: error && error.code ? String(error.code) : \"program_error\",\n      message: String((error && error.message) || error),\n    });\n  }\n  globalThis.__secure_run = function (runId, name, argsJson) {\n    let promise;\n    try {\n      const program = globalThis.secureProgram;\n      const procedure = program && program.procedures && program.procedures[name];\n      if (typeof procedure !== \"function\") {\n        __secure_done(runId, false, JSON.stringify({ code: \"unknown_procedure\", message: String(name) }));\n        return;\n      }\n      promise = Promise.resolve(procedure.call(program.procedures, JSON.parse(argsJson)));\n    } catch (error) {\n      promise = Promise.reject(error);\n    }\n    promise.then(\n      function (value) {\n        let json;\n        try {\n          json = JSON.stringify(value === undefined || value === null ? {} : value);\n        } catch (error) {\n          __secure_done(runId, false, failure(error));\n          return;\n        }\n        __secure_done(runId, true, json);\n      },\n      function (error) {\n        __secure_done(runId, false, failure(error));\n      }\n    );\n  };\n  globalThis.__secure_event = function (runId, name, payloadJson) {\n    let promise;\n    try {\n      const program = globalThis.secureProgram;\n      if (program && typeof program.onEvent === \"function\") {\n        promise = Promise.resolve(program.onEvent(name, JSON.parse(payloadJson)));\n      } else {\n        promise = Promise.resolve();\n      }\n    } catch (error) {\n      promise = Promise.reject(error);\n    }\n    promise.then(\n      function () {\n        __secure_done(runId, true, \"{}\");\n      },\n      function (error) {\n        sync(\"log\", { message: \"onEvent \" + name + \" failed: \" + String((error && error.message) || error) });\n        __secure_done(runId, false, failure(error));\n      }\n    );\n  };\n  const native = {\n    error: function (code, message) { return new SecureError(code, message); },\n    randomBytes: function (n) { return sync(\"randomBytes\", { n: n }); },\n    nowMs: function () { return sync(\"nowMs\"); },\n    sha256: function (data) { return sync(\"sha256\", { data: data }); },\n    sha384: function (data) { return sync(\"sha384\", { data: data }); },\n    sha512: function (data) { return sync(\"sha512\", { data: data }); },\n    hmac: function (hash, key, data) { return sync(\"hmac\", { hash: hash, key: key, data: data }); },\n    hkdf: function (hash, ikm, salt, info, length) {\n      return sync(\"hkdf\", { hash: hash, ikm: ikm, salt: salt, info: info, length: length });\n    },\n    x25519PublicKey: function (privateKey) { return sync(\"x25519PublicKey\", { privateKey: privateKey }); },\n    x25519: function (privateKey, publicKey) {\n      return sync(\"x25519\", { privateKey: privateKey, publicKey: publicKey });\n    },\n    ed25519PublicKey: function (seed) { return sync(\"ed25519PublicKey\", { seed: seed }); },\n    ed25519Sign: function (seed, message) { return sync(\"ed25519Sign\", { seed: seed, message: message }); },\n    ed25519Verify: function (publicKey, message, signature) {\n      return sync(\"ed25519Verify\", { publicKey: publicKey, message: message, signature: signature });\n    },\n    ecdsaVerify: function (args) { return sync(\"ecdsaVerify\", args); },\n    rsaVerify: function (args) { return sync(\"rsaVerify\", args); },\n    aeadSeal: function (args) { return sync(\"aeadSeal\", args); },\n    aeadOpen: function (args) { return sync(\"aeadOpen\", args); },\n    hpkeSeal: function (args) { return sync(\"hpkeSeal\", args); },\n    hpkeOpen: function (args) { return sync(\"hpkeOpen\", args); },\n    x509Verify: function (args) { return sync(\"x509Verify\", args); },\n    x509PublicKey: function (certificate) { return sync(\"x509PublicKey\", { certificate: certificate }); },\n    secureEnclaveAvailable: function () { return sync(\"secureEnclaveAvailable\"); },\n    secureEnclaveP256Create: function (args) { return sync(\"secureEnclaveP256Create\", args); },\n    secureEnclaveP256PublicKey: function (key) { return sync(\"secureEnclaveP256PublicKey\", { key: key }); },\n    secureEnclaveP256Sign: function (key, message) {\n      return sync(\"secureEnclaveP256Sign\", { key: key, message: message });\n    },\n    keychainGet: function (args) { return sync(\"keychainGet\", args); },\n    keychainSet: function (args) { return sync(\"keychainSet\", args); },\n    keychainDelete: function (args) { return sync(\"keychainDelete\", args); },\n    storeGet: function (key) { return sync(\"storeGet\", { key: key }); },\n    storeSet: function (key, value) { return sync(\"storeSet\", { key: key, value: value }); },\n    publish: function (fields) { return sync(\"publish\", { fields: fields }); },\n    deviceInfo: function () { return sync(\"deviceInfo\"); },\n    log: function (message) { return sync(\"log\", { message: String(message) }); },\n    http: function (args) { return async(\"http\", args); },\n    webAuth: function (args) { return async(\"webAuth\", args); },\n    deviceOwnerAuth: function (reason) { return async(\"deviceOwnerAuth\", { reason: reason }); },\n    sleep: function (ms) { return async(\"sleep\", { ms: ms }); },\n  };\n  globalThis.native = Object.freeze(native);\n  globalThis.SecureError = SecureError;\n  globalThis.console = {\n    log: function () {\n      native.log(Array.prototype.map.call(arguments, String).join(\" \"));\n    },\n  };\n})();";
    public final q6a a;
    public final ExecutorService b;
    public final kotlinx.coroutines.ExecutorCoroutineDispatcher c;
    public final kotlinx.coroutines.CoroutineScope d;
    public final kotlinx.coroutines.CoroutineScope e;
    public final Object f;
    public final o7a g;
    public QuickJs h;
    public volatile boolean i;

    public x7a(q6a q6aVar) {
        this.a = q6aVar;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new r82(1));
        this.b = executorServiceNewSingleThreadExecutor;
        executorServiceNewSingleThreadExecutor.getClass();
        kotlinx.coroutines.ExecutorCoroutineDispatcher ap4Var = kotlinx.coroutines.ExecutorsKt.from(executorServiceNewSingleThreadExecutor);
        this.c = ap4Var;
        this.d = zye.a(nye.C(uhe.b(), ap4Var));
        this.e = zye.a(nye.C(uhe.b(), j54.a));
        this.f = new Object();
        o7a o7aVar = new o7a();
        o7aVar.d = new HashMap();
        this.g = o7aVar;
    }

    public static String d(c cVar) {
        return kotlinx.serialization.json.Json.Default.encodeToString(b.Companion.serializer(), cVar);
    }

    public static String h(Object obj) {
        String message;
        Throwable thA = CoroutineResultAbi.exceptionOrNull(obj);
        if (thA == null) {
            return d(new c(bb7.j(new vb8("ok", f86.a(Boolean.TRUE)), new vb8("value", (b) obj))));
        }
        SecureBridgeError secureBridgeError = thA instanceof SecureBridgeError ? (SecureBridgeError) thA : null;
        vb8 vb8Var = new vb8("ok", f86.a(Boolean.FALSE));
        vb8 vb8Var2 = new vb8("code", f86.c(secureBridgeError != null ? secureBridgeError.a : "program_error"));
        if (secureBridgeError != null) {
            message = secureBridgeError.b;
        } else {
            message = thA.getMessage();
            if (message == null) {
                message = "";
            }
        }
        return d(new c(bb7.j(vb8Var, vb8Var2, new vb8("message", f86.c(message)))));
    }

    public final void a() {
        if (this.i) {
            return;
        }
        this.i = true;
        qce.f(this.d, null, null, new b7a(this, null, 1), 3);
    }

    public final void b(int i, m7a m7aVar) {
        Function1 function1;
        synchronized (this.f) {
            function1 = (Function1) ((HashMap) this.g.d).remove(Integer.valueOf(i));
        }
        if (function1 != null) {
            function1.invoke(m7aVar);
        }
    }

    public final void c(QuickJs quickJs) {
        q6a q6aVar = this.a;
        quickJs.defineBinding("__secure_sync", new p7a(quickJs, this, q6aVar));
        quickJs.defineBinding("__secure_async", new q7a(quickJs, this, q6aVar));
        quickJs.defineBinding("__secure_format_datetime", new r7a(quickJs));
        quickJs.defineBinding("__secure_done", new p7a(quickJs, this));
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:50:0x0103  */
    /* JADX WARN: Code duplicated, block: B:51:0x0104  */
    /* JADX WARN: Code duplicated, block: B:54:0x0123  */
    /* JADX WARN: Code duplicated, block: B:55:0x0124  */
    /* JADX WARN: Code duplicated, block: B:58:0x013a A[Catch: Exception -> 0x013e, TryCatch #1 {Exception -> 0x013e, blocks: (B:56:0x0125, B:58:0x013a, B:61:0x0140, B:52:0x0105, B:48:0x00e7, B:44:0x00c6), top: B:80:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0140 A[Catch: Exception -> 0x013e, TRY_LEAVE, TryCatch #1 {Exception -> 0x013e, blocks: (B:56:0x0125, B:58:0x013a, B:61:0x0140, B:52:0x0105, B:48:0x00e7, B:44:0x00c6), top: B:80:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0154  */
    /* JADX WARN: Code duplicated, block: B:67:0x016a A[Catch: Exception -> 0x017b, TryCatch #3 {Exception -> 0x017b, blocks: (B:16:0x003b, B:65:0x0156, B:67:0x016a, B:70:0x0170, B:71:0x0174), top: B:83:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:68:0x016d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0170 A[Catch: Exception -> 0x017b, TryCatch #3 {Exception -> 0x017b, blocks: (B:16:0x003b, B:65:0x0156, B:67:0x016a, B:70:0x0170, B:71:0x0174), top: B:83:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object e(String str, mc3 mc3Var) {
        u7a u7aVar;
        QuickJs quickJs;
        String str2;
        QuickJs quickJs2;
        QuickJs quickJs3;
        QuickJs quickJs4;
        QuickJs quickJs5;
        QuickJs quickJs6;
        QuickJs quickJs7;
        Object objD;
        Number number;
        if (mc3Var instanceof u7a) {
            u7aVar = (u7a) mc3Var;
            int i = u7aVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                u7aVar.g = i - Integer.MIN_VALUE;
            } else {
                u7aVar = new u7a(this, mc3Var);
            }
        } else {
            u7aVar = new u7a(this, mc3Var);
        }
        Object objEvaluateInternal = u7aVar.e;
        Object obj = af3.a;
        int i2 = u7aVar.g;
        int i3 = 4;
        int i4 = 3;
        int i5 = 2;
        int i6 = 1;
        if (i2 == 0) {
            ac5.d(objEvaluateInternal);
            if (!this.i) {
                try {
                    r19 r19Var = QuickJs.Companion;
                    kotlinx.coroutines.ExecutorCoroutineDispatcher ap4Var = this.c;
                    r19Var.getClass();
                    QuickJs quickJs8 = new QuickJs(ap4Var, null);
                    try {
                        c(quickJs8);
                        String str3 = k;
                        str2 = str;
                        u7aVar.a = str2;
                        u7aVar.b = quickJs8;
                        u7aVar.c = quickJs8;
                        u7aVar.d = null;
                        u7aVar.g = 1;
                        Object objEvaluateInternal2 = quickJs8.evaluateInternal(str3, "main.js", false, u7aVar);
                        if (objEvaluateInternal2 != obj) {
                            quickJs2 = quickJs8;
                            objEvaluateInternal = objEvaluateInternal2;
                            quickJs3 = quickJs2;
                            e4b.d(objEvaluateInternal, j89.b(), new s7a(quickJs2, i6));
                            String str4 = l;
                            u7aVar.a = str2;
                            u7aVar.b = quickJs3;
                            u7aVar.c = quickJs3;
                            u7aVar.d = null;
                            u7aVar.g = 2;
                            objEvaluateInternal = quickJs3.evaluateInternal(str4, "main.js", false, u7aVar);
                            if (objEvaluateInternal == obj) {
                                quickJs4 = quickJs3;
                                e4b.d(objEvaluateInternal, j89.b(), new s7a(quickJs4, i5));
                                u7aVar.a = null;
                                u7aVar.b = quickJs3;
                                u7aVar.c = quickJs3;
                                u7aVar.d = null;
                                u7aVar.g = 3;
                                objEvaluateInternal = quickJs3.evaluateInternal(str2, "main.js", false, u7aVar);
                                if (objEvaluateInternal != obj) {
                                    quickJs5 = quickJs3;
                                    e4b.d(objEvaluateInternal, j89.b(), new s7a(quickJs5, i4));
                                    u7aVar.a = null;
                                    u7aVar.b = quickJs3;
                                    u7aVar.c = quickJs3;
                                    u7aVar.d = null;
                                    u7aVar.g = 4;
                                    objEvaluateInternal = quickJs3.evaluateInternal("typeof secureProgram === 'object' && secureProgram !== null && typeof secureProgram.procedures === 'object' && secureProgram.procedures !== null", "main.js", false, u7aVar);
                                    if (objEvaluateInternal == obj) {
                                        quickJs6 = quickJs3;
                                        if (!x16.d(e4b.d(objEvaluateInternal, j89.b(), new s7a(quickJs6, i3)), Boolean.TRUE)) {
                                            quickJs3.close();
                                            return null;
                                        }
                                        u7aVar.a = null;
                                        u7aVar.b = quickJs3;
                                        u7aVar.c = null;
                                        u7aVar.d = quickJs3;
                                        u7aVar.g = 5;
                                        objEvaluateInternal = quickJs3.evaluateInternal("Number.isInteger(secureProgram.version) && secureProgram.version >= 0 && secureProgram.version <= 2147483647 ? secureProgram.version : 0", "main.js", false, u7aVar);
                                        if (objEvaluateInternal != obj) {
                                            quickJs = quickJs3;
                                            quickJs7 = quickJs;
                                            objD = e4b.d(objEvaluateInternal, j89.b(), new s7a(quickJs7, 5));
                                            this.h = quickJs;
                                            if (objD instanceof Number) {
                                                number = (Number) objD;
                                            } else {
                                                number = null;
                                            }
                                            return new Integer(number != null ? number.intValue() : 0);
                                        }
                                    }
                                }
                            }
                        }
                        return obj;
                    } catch (Exception unused) {
                        quickJs = quickJs8;
                    }
                } catch (Exception unused2) {
                }
            }
            return null;
        }
        if (i2 == 1) {
            QuickJs quickJs9 = u7aVar.c;
            QuickJs quickJs10 = u7aVar.b;
            String str5 = u7aVar.a;
            try {
                ac5.d(objEvaluateInternal);
                quickJs2 = quickJs9;
                quickJs3 = quickJs10;
                str2 = str5;
                try {
                    e4b.d(objEvaluateInternal, j89.b(), new s7a(quickJs2, i6));
                    String str6 = l;
                    u7aVar.a = str2;
                    u7aVar.b = quickJs3;
                    u7aVar.c = quickJs3;
                    u7aVar.d = null;
                    u7aVar.g = 2;
                    objEvaluateInternal = quickJs3.evaluateInternal(str6, "main.js", false, u7aVar);
                    if (objEvaluateInternal == obj) {
                        quickJs4 = quickJs3;
                        e4b.d(objEvaluateInternal, j89.b(), new s7a(quickJs4, i5));
                        u7aVar.a = null;
                        u7aVar.b = quickJs3;
                        u7aVar.c = quickJs3;
                        u7aVar.d = null;
                        u7aVar.g = 3;
                        objEvaluateInternal = quickJs3.evaluateInternal(str2, "main.js", false, u7aVar);
                        if (objEvaluateInternal != obj) {
                            quickJs5 = quickJs3;
                            e4b.d(objEvaluateInternal, j89.b(), new s7a(quickJs5, i4));
                            u7aVar.a = null;
                            u7aVar.b = quickJs3;
                            u7aVar.c = quickJs3;
                            u7aVar.d = null;
                            u7aVar.g = 4;
                            objEvaluateInternal = quickJs3.evaluateInternal("typeof secureProgram === 'object' && secureProgram !== null && typeof secureProgram.procedures === 'object' && secureProgram.procedures !== null", "main.js", false, u7aVar);
                            if (objEvaluateInternal == obj) {
                                quickJs6 = quickJs3;
                                if (!x16.d(e4b.d(objEvaluateInternal, j89.b(), new s7a(quickJs6, i3)), Boolean.TRUE)) {
                                    quickJs3.close();
                                    return null;
                                }
                                u7aVar.a = null;
                                u7aVar.b = quickJs3;
                                u7aVar.c = null;
                                u7aVar.d = quickJs3;
                                u7aVar.g = 5;
                                objEvaluateInternal = quickJs3.evaluateInternal("Number.isInteger(secureProgram.version) && secureProgram.version >= 0 && secureProgram.version <= 2147483647 ? secureProgram.version : 0", "main.js", false, u7aVar);
                                if (objEvaluateInternal != obj) {
                                    quickJs = quickJs3;
                                    quickJs7 = quickJs;
                                    objD = e4b.d(objEvaluateInternal, j89.b(), new s7a(quickJs7, 5));
                                    this.h = quickJs;
                                    if (objD instanceof Number) {
                                        number = (Number) objD;
                                    } else {
                                        number = null;
                                    }
                                    return new Integer(number != null ? number.intValue() : 0);
                                }
                            }
                        }
                    }
                    return obj;
                } catch (Exception unused3) {
                    quickJs = quickJs3;
                }
            } catch (Exception unused4) {
                quickJs = quickJs10;
            }
        } else if (i2 == 2) {
            QuickJs quickJs11 = u7aVar.c;
            QuickJs quickJs12 = u7aVar.b;
            str2 = u7aVar.a;
            try {
                ac5.d(objEvaluateInternal);
                quickJs4 = quickJs11;
                quickJs3 = quickJs12;
                e4b.d(objEvaluateInternal, j89.b(), new s7a(quickJs4, i5));
                u7aVar.a = null;
                u7aVar.b = quickJs3;
                u7aVar.c = quickJs3;
                u7aVar.d = null;
                u7aVar.g = 3;
                objEvaluateInternal = quickJs3.evaluateInternal(str2, "main.js", false, u7aVar);
                if (objEvaluateInternal != obj) {
                    quickJs5 = quickJs3;
                    e4b.d(objEvaluateInternal, j89.b(), new s7a(quickJs5, i4));
                    u7aVar.a = null;
                    u7aVar.b = quickJs3;
                    u7aVar.c = quickJs3;
                    u7aVar.d = null;
                    u7aVar.g = 4;
                    objEvaluateInternal = quickJs3.evaluateInternal("typeof secureProgram === 'object' && secureProgram !== null && typeof secureProgram.procedures === 'object' && secureProgram.procedures !== null", "main.js", false, u7aVar);
                    if (objEvaluateInternal == obj) {
                        quickJs6 = quickJs3;
                        if (!x16.d(e4b.d(objEvaluateInternal, j89.b(), new s7a(quickJs6, i3)), Boolean.TRUE)) {
                            quickJs3.close();
                            return null;
                        }
                        u7aVar.a = null;
                        u7aVar.b = quickJs3;
                        u7aVar.c = null;
                        u7aVar.d = quickJs3;
                        u7aVar.g = 5;
                        objEvaluateInternal = quickJs3.evaluateInternal("Number.isInteger(secureProgram.version) && secureProgram.version >= 0 && secureProgram.version <= 2147483647 ? secureProgram.version : 0", "main.js", false, u7aVar);
                        if (objEvaluateInternal != obj) {
                            quickJs = quickJs3;
                            quickJs7 = quickJs;
                            objD = e4b.d(objEvaluateInternal, j89.b(), new s7a(quickJs7, 5));
                            this.h = quickJs;
                            if (objD instanceof Number) {
                                number = (Number) objD;
                            } else {
                                number = null;
                            }
                            return new Integer(number != null ? number.intValue() : 0);
                        }
                    }
                }
                return obj;
            } catch (Exception unused5) {
                quickJs = quickJs12;
            }
        } else if (i2 == 3) {
            QuickJs quickJs13 = u7aVar.c;
            QuickJs quickJs14 = u7aVar.b;
            try {
                ac5.d(objEvaluateInternal);
                quickJs5 = quickJs13;
                quickJs3 = quickJs14;
                e4b.d(objEvaluateInternal, j89.b(), new s7a(quickJs5, i4));
                u7aVar.a = null;
                u7aVar.b = quickJs3;
                u7aVar.c = quickJs3;
                u7aVar.d = null;
                u7aVar.g = 4;
                objEvaluateInternal = quickJs3.evaluateInternal("typeof secureProgram === 'object' && secureProgram !== null && typeof secureProgram.procedures === 'object' && secureProgram.procedures !== null", "main.js", false, u7aVar);
                if (objEvaluateInternal == obj) {
                    quickJs6 = quickJs3;
                    if (!x16.d(e4b.d(objEvaluateInternal, j89.b(), new s7a(quickJs6, i3)), Boolean.TRUE)) {
                        quickJs3.close();
                        return null;
                    }
                    u7aVar.a = null;
                    u7aVar.b = quickJs3;
                    u7aVar.c = null;
                    u7aVar.d = quickJs3;
                    u7aVar.g = 5;
                    objEvaluateInternal = quickJs3.evaluateInternal("Number.isInteger(secureProgram.version) && secureProgram.version >= 0 && secureProgram.version <= 2147483647 ? secureProgram.version : 0", "main.js", false, u7aVar);
                    if (objEvaluateInternal != obj) {
                        quickJs = quickJs3;
                        quickJs7 = quickJs;
                        objD = e4b.d(objEvaluateInternal, j89.b(), new s7a(quickJs7, 5));
                        this.h = quickJs;
                        if (objD instanceof Number) {
                            number = (Number) objD;
                        } else {
                            number = null;
                        }
                        return new Integer(number != null ? number.intValue() : 0);
                    }
                }
                return obj;
            } catch (Exception unused6) {
                quickJs = quickJs14;
            }
        } else if (i2 == 4) {
            QuickJs quickJs15 = u7aVar.c;
            QuickJs quickJs16 = u7aVar.b;
            try {
                ac5.d(objEvaluateInternal);
                quickJs6 = quickJs15;
                quickJs3 = quickJs16;
                if (!x16.d(e4b.d(objEvaluateInternal, j89.b(), new s7a(quickJs6, i3)), Boolean.TRUE)) {
                    quickJs3.close();
                    return null;
                }
                u7aVar.a = null;
                u7aVar.b = quickJs3;
                u7aVar.c = null;
                u7aVar.d = quickJs3;
                u7aVar.g = 5;
                objEvaluateInternal = quickJs3.evaluateInternal("Number.isInteger(secureProgram.version) && secureProgram.version >= 0 && secureProgram.version <= 2147483647 ? secureProgram.version : 0", "main.js", false, u7aVar);
                if (objEvaluateInternal != obj) {
                    quickJs = quickJs3;
                    quickJs7 = quickJs;
                    objD = e4b.d(objEvaluateInternal, j89.b(), new s7a(quickJs7, 5));
                    this.h = quickJs;
                    if (objD instanceof Number) {
                        number = (Number) objD;
                    } else {
                        number = null;
                    }
                    return new Integer(number != null ? number.intValue() : 0);
                }
                return obj;
            } catch (Exception unused7) {
                quickJs = quickJs16;
            }
        } else {
            if (i2 != 5) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            quickJs7 = u7aVar.d;
            quickJs = u7aVar.b;
            try {
                ac5.d(objEvaluateInternal);
                objD = e4b.d(objEvaluateInternal, j89.b(), new s7a(quickJs7, 5));
                this.h = quickJs;
                if (objD instanceof Number) {
                    number = (Number) objD;
                } else {
                    number = null;
                }
                return new Integer(number != null ? number.intValue() : 0);
            } catch (Exception unused8) {
            }
        }
        quickJs.close();
        return null;
    }

    public final void f(String str, Map map, o1a o1aVar) {
        str.getClass();
        map.getClass();
        if (!this.i) {
            qce.f(this.d, null, null, new kg(this, o1aVar, str, d(new c(map)), null), 3);
        } else if (o1aVar != null) {
            o1aVar.invoke();
        }
    }

    public final int g(Function1 function1) {
        Integer numValueOf;
        Long lValueOf;
        long jNanoTime = System.nanoTime();
        synchronized (this.f) {
            try {
                o7a o7aVar = this.g;
                int i = o7aVar.a + 1;
                o7aVar.a = i;
                if (function1 != null) {
                    ((HashMap) o7aVar.d).put(Integer.valueOf(i), function1);
                }
                numValueOf = Integer.valueOf(this.g.a);
                o7a o7aVar2 = this.g;
                long j2 = o7aVar2.b;
                Long l2 = (Long) o7aVar2.e;
                lValueOf = Long.valueOf(j2 + (l2 != null ? jNanoTime - l2.longValue() : 0L));
            } catch (Throwable th) {
                throw th;
            }
        }
        int iIntValue = numValueOf.intValue();
        long jLongValue = lValueOf.longValue();
        if (function1 != null) {
            qce.f(this.e, null, null, new v7a(120.0d, this, iIntValue, jNanoTime, jLongValue, null), 3);
        }
        return iIntValue;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object i(String str, String str2, s9 s9Var, mc3 mc3Var) {
        w7a w7aVar;
        Exception e;
        int i;
        QuickJs quickJs;
        if (mc3Var instanceof w7a) {
            w7aVar = (w7a) mc3Var;
            int i2 = w7aVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                w7aVar.e = i2 - Integer.MIN_VALUE;
            } else {
                w7aVar = new w7a(this, mc3Var);
            }
        } else {
            w7aVar = new w7a(this, mc3Var);
        }
        Object obj = w7aVar.c;
        int i3 = w7aVar.e;
        kotlin.Unit kxbVar = kotlin.Unit.INSTANCE;
        if (i3 == 0) {
            ac5.d(obj);
            QuickJs quickJs2 = this.h;
            if (quickJs2 == null) {
                s9Var.invoke(new k7a("program_unavailable", ""));
                return kxbVar;
            }
            int iG = g(s9Var);
            try {
                kotlinx.serialization.json.Json j76Var = kotlinx.serialization.json.Json.Default;
                w3b w3bVar = w3b.a;
                String strD = j76Var.encodeToString(w3bVar, str);
                try {
                    String str3 = "__secure_run(" + iG + ", " + strD + ", " + j76Var.encodeToString(w3bVar, str2) + ")";
                    w7aVar.a = quickJs2;
                    w7aVar.b = iG;
                    w7aVar.e = 1;
                    Object objEvaluateInternal = quickJs2.evaluateInternal(str3, "main.js", false, w7aVar);
                    af3 af3Var = af3.a;
                    if (objEvaluateInternal == af3Var) {
                        return af3Var;
                    }
                    quickJs = quickJs2;
                    obj = objEvaluateInternal;
                    i = iG;
                } catch (Exception e2) {
                    e = e2;
                    i = iG;
                    String message = e.getMessage();
                    b(i, new k7a("program_error", message != null ? message : ""));
                    return kxbVar;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } else {
            if (i3 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = w7aVar.b;
            quickJs = w7aVar.a;
            try {
                ac5.d(obj);
            } catch (Exception e4) {
                e = e4;
                String message2 = e.getMessage();
                b(i, new k7a("program_error", message2 != null ? message2 : ""));
                return kxbVar;
            }
        }
        e4b.d(obj, j89.b(), new s7a(quickJs, 7));
        return kxbVar;
    }
}
