// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.latin.utils

/** Helpers for the "lowercase i" option: "I" -> "i", "I'm" -> "i'm", "I'll" -> "i'll" etc. */
object LowercaseI {
    /** [word] with a leading pronoun "I" lowercased, or [word] itself if it isn't "I" / "I'…". */
    fun lowercase(word: String): String {
        if (word.isEmpty() || word[0] != 'I') return word
        if (word.length > 1 && word[1] != '\'' && word[1] != '’') return word
        return "i" + word.substring(1)
    }

    /** Whether [word] is the pronoun in either case: "i", "I", "i'm", "I'll", ... */
    fun isPronoun(word: String): Boolean {
        if (word.isEmpty() || (word[0] != 'i' && word[0] != 'I')) return false
        return word.length == 1 || word[1] == '\'' || word[1] == '’'
    }
}
