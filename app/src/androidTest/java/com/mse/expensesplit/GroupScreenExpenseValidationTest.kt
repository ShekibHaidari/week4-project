package com.mse.expensesplit

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.mse.expensesplit.data.GroupStore
import com.mse.expensesplit.ui.screens.GroupScreen
import com.mse.expensesplit.ui.theme.ExpenseSplitTheme
import org.junit.After
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class GroupScreenExpenseValidationTest {

    @get:Rule
    val rule = createComposeRule()

    @Before
    fun setUp() {
        GroupStore.clear()
    }

    @After
    fun tearDown() {
        GroupStore.clear()
    }

    @Test
    fun incompleteExpense_showsFieldErrorsAndIsNotSaved() {
        val group = GroupStore.createGroup("Trip")
        GroupStore.addMember(group.id, "Sara")
        GroupStore.addMember(group.id, "Ali")
        GroupStore.addMember(group.id, "Nima")

        rule.setContent {
            ExpenseSplitTheme {
                GroupScreen(group.id)
            }
        }

        rule.onNodeWithTag("saveExpense").performScrollTo().performClick()
        rule.waitForIdle()

        rule.onNodeWithTag("titleError").performScrollTo().assertIsDisplayed()
            .assertTextEquals("Enter a title.")
        rule.onNodeWithTag("amountError").performScrollTo().assertIsDisplayed()
            .assertTextEquals("Enter an amount.")
        rule.onNodeWithTag("payerError").performScrollTo().assertIsDisplayed()
            .assertTextEquals("Choose who paid.")
        rule.onNodeWithTag("participantsError").performScrollTo().assertIsDisplayed()
            .assertTextEquals("Choose at least one participant.")
        rule.onNodeWithTag("receiptEmpty").performScrollTo().assertIsDisplayed()

        assertTrue(GroupStore.groupById(group.id)!!.expenses.isEmpty())
    }
}
