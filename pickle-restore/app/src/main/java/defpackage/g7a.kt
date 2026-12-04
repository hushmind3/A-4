package defpackage

enum class g7a(@JvmField val a: String) {
    PROOF_SHAPE("proof_shape"),
    STATEMENT_SHAPE("statement_shape"),
    SOURCE_HASH("source_hash"),
    VERSION_MISMATCH("version_mismatch"),
    UNKNOWN_LOG("unknown_log"),
    ENTRY_SHAPE("entry_shape"),
    RELEASE_SIGNATURE("release_signature"),
    LOG_SIGNATURE("log_signature"),
    INCLUSION_PROOF("inclusion_proof"),
    CHECKPOINT("checkpoint")
}
