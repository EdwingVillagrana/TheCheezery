package gamez.elizalde.thecheezery.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import gamez.elizalde.thecheezery.R
import gamez.elizalde.thecheezery.ui.theme.Brighter_Pink
import gamez.elizalde.thecheezery.ui.theme.Dusty_white
import gamez.elizalde.thecheezery.ui.theme.Less_Purple
import gamez.elizalde.thecheezery.ui.theme.Pinky
import gamez.elizalde.thecheezery.ui.theme.TheCheezeryTheme
import gamez.elizalde.thecheezery.ui.theme.Very_purple

@Composable
fun MenuScreen(
    modifier: Modifier = Modifier,
    onHotDrinksClick: () -> Unit = {},
    onColdDrinksClick: () -> Unit = {},
    onSaltiesClick: () -> Unit = {},
    onSweetsClick: () -> Unit = {},
    onCombosClick: () -> Unit = {},
    onAddProductClick: () -> Unit = {}
) {
    val firstGradient = Brush.verticalGradient(
        listOf(Brighter_Pink, Pinky)
    )

    val secondGradient = Brush.verticalGradient(
        listOf(Pinky, Less_Purple)
    )

    val thirdGradient = Brush.verticalGradient(
        listOf(Less_Purple, Very_purple)
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Dusty_white)
            .padding(horizontal = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(45.dp))

        Image(
            painter = painterResource(id = R.drawable.grupo2),
            contentDescription = "The Cheezery logo",
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
        )

        Spacer(modifier = Modifier.height(35.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                MenuOption(
                    text = "Hot drinks",
                    gradient = firstGradient,
                    onClick = onHotDrinksClick
                )

                MenuOption(
                    text = "Salties",
                    gradient = secondGradient,
                    onClick = onSaltiesClick
                )

                MenuOption(
                    text = "Combos",
                    gradient = thirdGradient,
                    onClick = onCombosClick
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                MenuOption(
                    text = "Cold drinks",
                    gradient = firstGradient,
                    onClick = onColdDrinksClick
                )

                MenuOption(
                    text = "Sweets",
                    gradient = secondGradient,
                    onClick = onSweetsClick
                )

                MenuOption(
                    text = "Add new product",
                    gradient = thirdGradient,
                    onClick = onAddProductClick
                )
            }
        }
    }
}

@Composable
fun MenuOption(
    text: String,
    gradient: Brush,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp)
            .background(gradient)
            .border(
                width = 0.5.dp,
                color = Color.White.copy(alpha = 0.35f)
            )
            .clickable {
                onClick()
            },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}