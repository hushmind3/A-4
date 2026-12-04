(function () {
  "use strict";
  class SecureError extends Error {
    constructor(code, message) {
      super(message || String(code));
      this.name = "SecureError";
      this.code = String(code);
    }
  }
  function unwrap(json) {
    const result = JSON.parse(json);
    if (result.ok) return result.value;
    throw new SecureError(result.code || "bridge_error", result.message || "");
  }
  function sync(name, args) {
    return unwrap(__secure_sync(name, JSON.stringify(args || {})));
  }
  const pending = new Map();
  let sequence = 0;
  function async(name, args) {
    return new Promise(function (resolve, reject) {
      sequence += 1;
      pending.set(sequence, { resolve: resolve, reject: reject });
      __secure_async(name, sequence, JSON.stringify(args || {}));
    });
  }
  globalThis.__secure_settle = function (id, json) {
    const entry = pending.get(id);
    if (!entry) return;
    pending.delete(id);
    try {
      entry.resolve(unwrap(json));
    } catch (error) {
      entry.reject(error);
    }
  };
  function failure(error) {
    return JSON.stringify({
      code: error && error.code ? String(error.code) : "program_error",
      message: String((error && error.message) || error),
    });
  }
  globalThis.__secure_run = function (runId, name, argsJson) {
    let promise;
    try {
      const program = globalThis.secureProgram;
      const procedure = program && program.procedures && program.procedures[name];
      if (typeof procedure !== "function") {
        __secure_done(runId, false, JSON.stringify({ code: "unknown_procedure", message: String(name) }));
        return;
      }
      promise = Promise.resolve(procedure.call(program.procedures, JSON.parse(argsJson)));
    } catch (error) {
      promise = Promise.reject(error);
    }
    promise.then(
      function (value) {
        let json;
        try {
          json = JSON.stringify(value === undefined || value === null ? {} : value);
        } catch (error) {
          __secure_done(runId, false, failure(error));
          return;
        }
        __secure_done(runId, true, json);
      },
      function (error) {
        __secure_done(runId, false, failure(error));
      }
    );
  };
  globalThis.__secure_event = function (runId, name, payloadJson) {
    let promise;
    try {
      const program = globalThis.secureProgram;
      if (program && typeof program.onEvent === "function") {
        promise = Promise.resolve(program.onEvent(name, JSON.parse(payloadJson)));
      } else {
        promise = Promise.resolve();
      }
    } catch (error) {
      promise = Promise.reject(error);
    }
    promise.then(
      function () {
        __secure_done(runId, true, "{}");
      },
      function (error) {
        sync("log", { message: "onEvent " + name + " failed: " + String((error && error.message) || error) });
        __secure_done(runId, false, failure(error));
      }
    );
  };
  const native = {
    error: function (code, message) { return new SecureError(code, message); },
    randomBytes: function (n) { return sync("randomBytes", { n: n }); },
    nowMs: function () { return sync("nowMs"); },
    sha256: function (data) { return sync("sha256", { data: data }); },
    sha384: function (data) { return sync("sha384", { data: data }); },
    sha512: function (data) { return sync("sha512", { data: data }); },
    hmac: function (hash, key, data) { return sync("hmac", { hash: hash, key: key, data: data }); },
    hkdf: function (hash, ikm, salt, info, length) {
      return sync("hkdf", { hash: hash, ikm: ikm, salt: salt, info: info, length: length });
    },
    x25519PublicKey: function (privateKey) { return sync("x25519PublicKey", { privateKey: privateKey }); },
    x25519: function (privateKey, publicKey) {
      return sync("x25519", { privateKey: privateKey, publicKey: publicKey });
    },
    ed25519PublicKey: function (seed) { return sync("ed25519PublicKey", { seed: seed }); },
    ed25519Sign: function (seed, message) { return sync("ed25519Sign", { seed: seed, message: message }); },
    ed25519Verify: function (publicKey, message, signature) {
      return sync("ed25519Verify", { publicKey: publicKey, message: message, signature: signature });
    },
    ecdsaVerify: function (args) { return sync("ecdsaVerify", args); },
    rsaVerify: function (args) { return sync("rsaVerify", args); },
    aeadSeal: function (args) { return sync("aeadSeal", args); },
    aeadOpen: function (args) { return sync("aeadOpen", args); },
    hpkeSeal: function (args) { return sync("hpkeSeal", args); },
    hpkeOpen: function (args) { return sync("hpkeOpen", args); },
    x509Verify: function (args) { return sync("x509Verify", args); },
    x509PublicKey: function (certificate) { return sync("x509PublicKey", { certificate: certificate }); },
    secureEnclaveAvailable: function () { return sync("secureEnclaveAvailable"); },
    secureEnclaveP256Create: function (args) { return sync("secureEnclaveP256Create", args); },
    secureEnclaveP256PublicKey: function (key) { return sync("secureEnclaveP256PublicKey", { key: key }); },
    secureEnclaveP256Sign: function (key, message) {
      return sync("secureEnclaveP256Sign", { key: key, message: message });
    },
    keychainGet: function (args) { return sync("keychainGet", args); },
    keychainSet: function (args) { return sync("keychainSet", args); },
    keychainDelete: function (args) { return sync("keychainDelete", args); },
    storeGet: function (key) { return sync("storeGet", { key: key }); },
    storeSet: function (key, value) { return sync("storeSet", { key: key, value: value }); },
    publish: function (fields) { return sync("publish", { fields: fields }); },
    deviceInfo: function () { return sync("deviceInfo"); },
    log: function (message) { return sync("log", { message: String(message) }); },
    http: function (args) { return async("http", args); },
    webAuth: function (args) { return async("webAuth", args); },
    deviceOwnerAuth: function (reason) { return async("deviceOwnerAuth", { reason: reason }); },
    sleep: function (ms) { return async("sleep", { ms: ms }); },
  };
  globalThis.native = Object.freeze(native);
  globalThis.SecureError = SecureError;
  globalThis.console = {
    log: function () {
      native.log(Array.prototype.map.call(arguments, String).join(" "));
    },
  };
})();