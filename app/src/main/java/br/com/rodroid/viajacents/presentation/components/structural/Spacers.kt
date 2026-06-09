package br.com.rodroid.viajacents.presentation.components.structural

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp

@Composable
fun ColumnScope.ColumnSpacer(size: Dp) {
    Spacer(Modifier.height(size))
}

@Composable
fun RowScope.RowSpacer(size: Dp) {
    Spacer(Modifier.width(size))
}

@Composable
fun ColumnScope.WeightSpacer(weight: Float) {
    Spacer(Modifier.weight(weight))
}

@Composable
fun RowScope.WeightSpacer(weight: Float) {
    Spacer(Modifier.weight(weight))
}