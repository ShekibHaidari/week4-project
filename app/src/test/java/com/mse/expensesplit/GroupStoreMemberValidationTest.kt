package com.mse.expensesplit

import com.mse.expensesplit.data.GroupStore
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Before
import org.junit.Test

class GroupStoreMemberValidationTest {

    @Before
    fun setUp() {
        GroupStore.clear()
    }

    @After
    fun tearDown() {
        GroupStore.clear()
    }

    @Test
    fun addMember_duplicateNameInSameGroup_isRejectedAndNotAdded() {
        val group = GroupStore.createGroup("Trip")
        GroupStore.addMember(group.id, "Sara")

        assertThrows(IllegalArgumentException::class.java) {
            GroupStore.addMember(group.id, "Sara")
        }
        assertEquals(1, GroupStore.groupById(group.id)!!.members.size)
    }

    @Test
    fun addMember_sameNameInDifferentGroups_isAllowed() {
        val trip = GroupStore.createGroup("Trip")
        val office = GroupStore.createGroup("Office")

        GroupStore.addMember(trip.id, "Sara")
        GroupStore.addMember(office.id, "Sara")

        assertEquals(1, GroupStore.groupById(trip.id)!!.members.size)
        assertEquals(1, GroupStore.groupById(office.id)!!.members.size)
    }
}
