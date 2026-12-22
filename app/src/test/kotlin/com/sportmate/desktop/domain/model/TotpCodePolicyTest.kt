package com.sportmate.desktop.domain.model

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class TotpCodePolicyTest {
    @Test fun acceptsLeadingZero() = assertTrue(TotpCodePolicy.accepts("012345"))
    @Test fun rejectsShortCode() = assertFalse(TotpCodePolicy.accepts("12345"))
    @Test fun rejectsNonAsciiDigits() = assertFalse(TotpCodePolicy.accepts("１２３４５６"))
    @Test fun rejectsLetters() = assertFalse(TotpCodePolicy.accepts("12345a"))
}
