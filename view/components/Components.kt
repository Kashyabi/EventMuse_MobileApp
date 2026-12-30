package com.example.eventmuseindividual.view.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.eventmuseindividual.R
import com.example.eventmuseindividual.ui.theme.*

@Composable
private fun Bubble(size: Int, color: Color, alpha: Float, modifier: Modifier) {
    Image(
        painter = painterResource(R.drawable.ic_bubble),
        contentDescription = null,
        colorFilter = ColorFilter.tint(color),
        modifier = modifier.size(size.dp).alpha(alpha)
    )
}

/** Purple header with logo, headline and decorative bubbles. */
@Composable
fun AuthHeader(headline: String, headlineSize: Int, subtitle: String) {
    Box(
        Modifier
            .fillMaxWidth()
            .background(Purple)
            .clipToBounds()
    ) {
        Bubble(44, BubbleYellow, 1f, Modifier.align(Alignment.TopEnd).offset(x = (-26).dp, y = 28.dp))
        Bubble(30, BubbleSoftPink, 1f, Modifier.align(Alignment.TopEnd).offset(x = (-62).dp, y = (-8).dp))
        Bubble(40, BubblePink, 1f, Modifier.align(Alignment.CenterEnd).offset(x = 14.dp, y = (-4).dp))
        Bubble(80, BubbleLavender, 0.7f, Modifier.align(Alignment.BottomEnd).offset(x = (-18).dp, y = 10.dp))
        Bubble(30, BubbleMint, 1f, Modifier.align(Alignment.BottomEnd).offset(x = (-110).dp, y = (-50).dp))

        Column(Modifier.padding(start = 22.dp, end = 22.dp, top = 28.dp, bottom = 56.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.size(32.dp).background(Color.White, RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painterResource(R.drawable.ic_event), null,
                        colorFilter = ColorFilter.tint(PurpleDark),
                        modifier = Modifier.size(18.dp)
                    )
                }
                Spacer(Modifier.width(8.dp))
                Text("EventMuse", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Ink)
            }
            Spacer(Modifier.height(22.dp))
            Text(headline, fontSize = headlineSize.sp, lineHeight = (headlineSize + 4).sp,
                fontWeight = FontWeight.ExtraBold, color = Ink)
            Spacer(Modifier.height(6.dp))
            Text(subtitle, fontSize = 12.sp, lineHeight = 16.sp, color = Ink,
                modifier = Modifier.fillMaxWidth(0.8f))
        }
    }
}

/** White rounded sheet that overlaps the header. */
@Composable
fun AuthSheet(content: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier
            .fillMaxWidth()
            .offset(y = (-28).dp)
            .background(Color.White, RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
            .padding(horizontal = 22.dp, vertical = 24.dp),
        content = content
    )
}

@Composable
fun RoleToggle(selected: Int, onSelect: (Int) -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .background(PurpleLight, RoundedCornerShape(8.dp))
            .padding(4.dp)
    ) {
        listOf("User", "Admin").forEachIndexed { i, label ->
            val isSel = i == selected
            Box(
                Modifier
                    .weight(1f)
                    .height(38.dp)
                    .background(if (isSel) Purple else Color.Transparent, RoundedCornerShape(8.dp))
                    .clickable { onSelect(i) },
                contentAlignment = Alignment.Center
            ) {
                Text(label, fontWeight = FontWeight.Bold, fontSize = 14.sp,
                    color = if (isSel) Ink else InkSoft)
            }
        }
    }
}

@Composable
fun LabeledField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    keyboardType: KeyboardType = KeyboardType.Text,
    isPassword: Boolean = false
) {
    var visible by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxWidth()) {
        Text(label, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = InkSoft)
        Spacer(Modifier.height(4.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            keyboardOptions = KeyboardOptions(keyboardType = if (isPassword) KeyboardType.Password else keyboardType),
            visualTransformation = if (isPassword && !visible) PasswordVisualTransformation() else VisualTransformation.None,
            trailingIcon = if (isPassword) {
                {
                    Image(
                        painterResource(if (visible) R.drawable.ic_visibility_off else R.drawable.ic_visibility),
                        contentDescription = "Toggle password",
                        colorFilter = ColorFilter.tint(InkSoft),
                        modifier = Modifier.size(20.dp).clickable { visible = !visible }
                    )
                }
            } else null,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Purple,
                unfocusedBorderColor = FieldBorder,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                cursorColor = PurpleDark
            )
        )
    }
}

@Composable
fun PrimaryButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().height(50.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Purple, contentColor = Ink),
        elevation = ButtonDefaults.buttonElevation(0.dp)
    ) {
        Text(text, fontWeight = FontWeight.Bold, fontSize = 15.sp)
    }
}

@Composable
fun BottomLink(prefix: String, action: String, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("$prefix ", fontSize = 12.sp, color = InkSoft, textAlign = TextAlign.Center)
        Text(action, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = PurpleDark,
            modifier = Modifier.clickable { onClick() })
    }
}