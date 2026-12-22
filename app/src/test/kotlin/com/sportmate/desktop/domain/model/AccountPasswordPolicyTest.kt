package com.sportmate.desktop.domain.model

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

internal class AccountPasswordPolicyTest {
    @Test
    fun acceptsDifferentMatchingPassword() {
        assertTrue(AccountPasswordPolicy.accepts("OldPassword1", "NewPassword2", "NewPassword2"))
    }

    @Test
    fun rejectsInvalidPasswords() {
        assertFalse(AccountPasswordPolicy.accepts("", "NewPassword2", "NewPassword2"))
        assertFalse(AccountPasswordPolicy.accepts("OldPassword1", "OldPassword1", "OldPassword1"))
        assertFalse(AccountPasswordPolicy.accepts("OldPassword1", "NewPassword2", "Mismatch2"))
        assertFalse(AccountPasswordPolicy.accepts("OldPassword1", "short", "short"))
    }

    @Test
    fun enforcesBcryptByteLimit() {
        val oversized = "é".repeat(37)
        assertFalse(AccountPasswordPolicy.accepts(oversized, "NewPassword2", "NewPassword2"))
        assertFalse(AccountPasswordPolicy.accepts("OldPassword1", oversized, oversized))
    }
}
