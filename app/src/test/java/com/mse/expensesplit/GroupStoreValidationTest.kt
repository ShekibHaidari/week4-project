package com.mse.expensesplit

import com.mse.expensesplit.data.GroupStore
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Before
import org.junit.Test

class GroupStoreValidationTest {

    @Before
    fun setUp() {
        GroupStore.clear()
    }

    @After
    fun tearDown() {
        GroupStore.clear()
    }

    @Test
    fun createGroup_emptyOrWhitespaceName_isRejectedAndNotStored() {
        listOf("", "   ", "\t\n").forEach { name ->
            assertThrows(IllegalArgumentException::class.java) {
                GroupStore.createGroup(name)
            }
            assertEquals(
                "Rejected group '$name' must not be stored",
                0,
                GroupStore.allGroups().size
            )
        }
    }
}
