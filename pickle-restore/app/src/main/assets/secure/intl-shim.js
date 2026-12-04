(function () {
  "use strict";
  if (typeof globalThis.Intl !== "undefined") return;
  globalThis.Intl = {
    DateTimeFormat: function (locale, options) {
      const dateStyle = options && options.dateStyle ? String(options.dateStyle) : "";
      const timeStyle = options && options.timeStyle ? String(options.timeStyle) : "";
      return {
        format: function (date) {
          const ms = date instanceof Date ? date.getTime() : Number(date);
          return __secure_format_datetime(Number.isFinite(ms) ? ms : 0, dateStyle, timeStyle);
        },
      };
    },
  };
})();