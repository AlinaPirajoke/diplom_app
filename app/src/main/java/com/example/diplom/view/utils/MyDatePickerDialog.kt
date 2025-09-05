package com.example.diplom.view.utils

import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.diplom.R
import java.time.LocalDateTime
import java.time.temporal.TemporalField
import java.util.Date

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun myDatePickerDialogColors() = DatePickerDefaults.colors(
    containerColor = MaterialTheme.colorScheme.background,
    dayContentColor = MaterialTheme.colorScheme.onBackground,
    disabledYearContentColor = MaterialTheme.colorScheme.onBackground,
    weekdayContentColor = MaterialTheme.colorScheme.onBackground,
    dayInSelectionRangeContentColor = MaterialTheme.colorScheme.onBackground,
    dateTextFieldColors = myTextFieldInverseColors(),
    todayContentColor = MaterialTheme.colorScheme.onBackground,
    selectedDayContentColor = MaterialTheme.colorScheme.background
)

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun myDatePickerColors() = myDatePickerDialogColors()

@OptIn(ExperimentalMaterial3Api::class)
class SelectableDatesForAnnouncements(): SelectableDates {
    val currentMoment: Long = System.currentTimeMillis()

    override fun isSelectableDate(utcTimeMillis: Long) = currentMoment >= utcTimeMillis
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyDatePickerDialog(
    onPick: (Long?) -> Unit,
    onDismiss: () -> Unit
) {
    val datePickerState = rememberDatePickerState(selectableDates = SelectableDatesForAnnouncements())

    DatePickerDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = {
                onPick(datePickerState.selectedDateMillis)
                onDismiss()
            }) {
                Text(stringResource(id = R.string.button_ok))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(id = R.string.button_cancel))
            }
        },
        colors = myDatePickerDialogColors()
    ) {
        DatePicker(state = datePickerState, colors = myDatePickerColors())
    }
}