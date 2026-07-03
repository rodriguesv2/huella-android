package br.com.rodroid.huella.presentation.components.atomic.molecule

import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import br.com.rodroid.huella.presentation.ui.theme.HuellaTheme

@Composable
fun TextFieldMolecule(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = { onValueChange(it) },
        label = {
            Text(text = label)
        },
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
private fun Preview() {
    HuellaTheme {
        TextFieldMolecule(
            value = "",
            onValueChange = {},
            label = "Text Field Molecule"
        )
    }
}