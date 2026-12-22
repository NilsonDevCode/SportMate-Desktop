package com.sportmate.desktop.domain.model

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class MunicipalPasswordPolicyTest {
    @Test fun acceptsMatchingPassword() = assertTrue(MunicipalPasswordPolicy.accepts("Example123!", "Example123!"))
    @Test fun rejectsMismatch() = assertFalse(MunicipalPasswordPolicy.accepts("Example123!", "Example456!"))
    @Test fun rejectsOversizeUtf8() = assertFalse(MunicipalPasswordPolicy.accepts("é".repeat(40), "é".repeat(40)))
    @Test fun rejectsShortPassword() = assertFalse(MunicipalPasswordPolicy.accepts("abc", "abc"))
}
