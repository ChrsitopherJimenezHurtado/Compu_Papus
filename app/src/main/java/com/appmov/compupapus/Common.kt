package com.appmov.compupapus

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.ui.unit.sp

@Composable
fun AppTextField(
    label: String,
    placeholder: String,
    value: String? = null,
    onValueChange: (String) -> Unit = {},
    keyboard: KeyboardType = KeyboardType.Text,
    secure: Boolean = false
) {
    var internalValue by remember { mutableStateOf("") }
    val fieldValue = value ?: internalValue
    var passwordVisible by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxWidth().padding(bottom = 10.dp)) {
        Text(
            label,
            color = White, fontSize = 11.sp, fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(bottom = 5.dp)
        )
        OutlinedTextField(
            value = fieldValue,
            onValueChange = { if (value == null) internalValue = it; onValueChange(it) },
            modifier = Modifier.fillMaxWidth().height(54.dp),
            placeholder = { Text(placeholder, color = Muted, fontSize = 12.sp) },
            singleLine = true,
            visualTransformation = if (secure && !passwordVisible) PasswordVisualTransformation() else VisualTransformation.None,
            keyboardOptions = KeyboardOptions(keyboardType = keyboard),
            shape = RoundedCornerShape(12.dp),
            trailingIcon = {
                if (secure) {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                            contentDescription = if (passwordVisible) "Ocultar contraseña" else "Ver contraseña",
                            tint = Muted
                        )
                    }
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Cyan, unfocusedBorderColor = Border,
                focusedContainerColor = Panel, unfocusedContainerColor = Panel,
                focusedTextColor = White, unfocusedTextColor = White,
                cursorColor = Cyan
            )
        )
    }
}

@Composable
fun PrimaryButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().height(49.dp),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Blue, contentColor = White)
    ) {
        Text(text, fontWeight = FontWeight.Bold, fontSize = 13.sp)
    }
}

@Composable
fun SectionCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(16.dp), border = BorderStroke(1.dp, Border)) {
        Column(Modifier.fillMaxWidth().padding(14.dp)) {
            Text(
                title,
                color = Cyan, fontSize = 14.sp, fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            content()
        }
    }
}

@Composable
fun SnackbarMessage(message: String, modifier: Modifier = Modifier) {
    Surface(
        modifier.padding(12.dp),
        shape = RoundedCornerShape(12.dp),
        color = Panel2,
        border = BorderStroke(1.dp, Cyan)
    ) {
        Text(
            message,
            color = White, fontSize = 11.sp,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
        )
    }
}

@Composable
fun SummaryLineRow(label: String, amount: String, highlight: Boolean) {
    Row(Modifier.fillMaxWidth().padding(vertical = 3.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = if (highlight) White else Muted, fontSize = if (highlight) 14.sp else 11.sp, fontWeight = if (highlight) FontWeight.Bold else FontWeight.Normal)
        Text(amount, color = if (highlight) Cyan else White, fontSize = if (highlight) 16.sp else 11.sp, fontWeight = FontWeight.Bold)
    }
}
