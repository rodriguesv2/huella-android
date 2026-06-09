package br.com.rodroid.viajacents.presentation.components.atomic.templates

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.rodroid.viajacents.R
import br.com.rodroid.viajacents.presentation.components.atomic.atom.ButtonAtom
import br.com.rodroid.viajacents.presentation.components.atomic.molecule.TextFieldMolecule
import br.com.rodroid.viajacents.presentation.components.structural.ColumnSpacer
import br.com.rodroid.viajacents.presentation.ui.theme.Dimens
import br.com.rodroid.viajacents.presentation.ui.theme.ViajaCentsTheme

@Composable
fun LoginTemplate(
    email: String,
    onEmailChange: (String) -> Unit,
    password: String,
    onPasswordChange: (String) -> Unit,
    isLoading: Boolean,
    onButtonClicked: () -> Unit,
    onCreateAccountClicked: () -> Unit,
) {
    Scaffold {
        Column(
            Modifier
                .padding(it)
                .fillMaxSize()
                .padding(Dimens.defaultMargin),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_logo),
                contentDescription = null,
            )
            ColumnSpacer(size = 16.dp)
            Text(
                text = stringResource(R.string.login_title),
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
            ColumnSpacer(size = 12.dp)
            Text(
                text = stringResource(R.string.login_subtitle)
            )
            ColumnSpacer(size = 24.dp)
            TextFieldMolecule(
                modifier = Modifier.fillMaxWidth(),
                value = email,
                onValueChange = onEmailChange,
                label = stringResource(R.string.login_email_hint),
            )
            ColumnSpacer(size = 12.dp)
            TextFieldMolecule(
                modifier = Modifier.fillMaxWidth(),
                value = password,
                onValueChange = onPasswordChange,
                label = stringResource(R.string.login_password_hint),
            )
            TextButton(
                modifier = Modifier.align(Alignment.End),
                onClick = {},
                content = {
                    Text(text = stringResource(R.string.login_forgot_password))
                }
            )
            ColumnSpacer(size = 16.dp)
            ButtonAtom(
                modifier = Modifier.fillMaxWidth(),
                title = stringResource(R.string.login_button),
                onClick = onButtonClicked,
                isLoading = isLoading,
            )
            TextButton(
                onClick = onCreateAccountClicked,
            ) {
                Text(text = stringResource(R.string.login_register_button))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun Preview() {
    ViajaCentsTheme {
        LoginTemplate(
            email = "",
            onEmailChange = {},
            password = "",
            onPasswordChange = {},
            isLoading = false,
            onButtonClicked = {},
            onCreateAccountClicked = {}
        )
    }
}