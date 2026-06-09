package br.com.rodroid.viajacents.presentation.components.atomic.atom

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.rodroid.viajacents.presentation.ui.theme.ViajaCentsTheme

@Composable
fun ButtonAtom(
    title: String,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    isLoading: Boolean = false,
) {
    Button(
        modifier = modifier.height(48.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
        ),
        onClick = { onClick?.invoke() }
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                color = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier
                    .then(Modifier)
                    .size(ButtonDefaults.IconSize),
                strokeWidth = 2.dp
            )
            return@Button
        }
        Text(text = title)
    }
}

@Preview
@Composable
private fun Preview() {
    ViajaCentsTheme {
        ButtonAtom(
            title = "Bottom Atom",
        )
    }
}

@Preview
@Composable
private fun PreviewLoading() {
    ViajaCentsTheme {
        ButtonAtom(
            title = "Bottom Atom",
            isLoading = true
        )
    }
}