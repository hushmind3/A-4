package defpackage

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
@SerialName("com.pickle.client.protocol.account.AccountSubmission.Kind")
enum class z8(@JvmField val a: String, @JvmField val b: String, @JvmField val c: String) {
    @SerialName("display_name") DISPLAY_NAME("display_name", "display_name", "api/profile"),
    @SerialName("birthday") BIRTHDAY("birthday", "birthday", "api/profile"),
    @SerialName("pronouns") PRONOUNS("pronouns", "pronouns", "api/profile"),
    @SerialName("bio") BIO("bio", "bio", "api/profile"),
    @SerialName("character_name") CHARACTER_NAME("character_name", "name", "api/character");
    companion object {
        @JvmField val e = DISPLAY_NAME
        @JvmField val f = BIRTHDAY
        @JvmField val g = CHARACTER_NAME
        @JvmField val X = values()
    }
}
