package com.example.firstcomposeproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val contact = Contact(
            name = "Дмитрий",
            email = "mail@mail.ru",
            phone = "89825116800",
            imageRes = null,
            address = "Москва",
            surname = "Вадимович",
            familyName = "Иванов",
            isFavorite = false
        )

        setContent {
            ContactDetails(contact)
        }
    }
}

@Composable
fun Avatar(contact: Contact) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .padding(bottom = 16.dp)
            .size(48.dp, 48.dp)
    ) {
        if (contact.imageRes != null) {
            Image(
                painter = painterResource(id = R.drawable.avatar),
                contentDescription = null,
            )
        } else {
            RoundInitials(
                contact.name.take(1) + contact.familyName.take(1)
            )
        }
    }
}

@Composable
fun RoundInitials(initials: String) {

    Image(
        painter = painterResource(id = R.drawable.circle),
        contentDescription = null,
    )
    Text(
        text = initials
    )
}

@Composable
fun ContactDetails(contact: Contact) {
    Column(
        modifier = Modifier.padding(16.dp).fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Avatar(contact)
        Head(contact)
        ContactInfo(contact)
    }

}

@Composable
fun Head(contact: Contact) {
    Text(
        style = TextStyle(
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium
        ),
        text = listOfNotNull(contact.name, contact.surname).joinToString(" ").trim()
    )
    Row(
        modifier = Modifier.padding(bottom = 64.dp),
    ) {
        Text(
            style = TextStyle(
                fontSize = 22.sp
            ),
            text = contact.familyName
        )
        if (contact.isFavorite)
            Image(
                modifier = Modifier
                    .padding(horizontal = 8.dp)
                    .size(22.dp, 22.dp)
                    .align(Alignment.CenterVertically),
                painter = painterResource(id = android.R.drawable.star_big_on),
                contentDescription = null
            )
    }
}

@Composable
fun ContactInfo(contact: Contact) {
    InfoRow(stringResource(id = R.string.phone), contact.phone)
    InfoRow(stringResource(id = R.string.address), contact.address)
    contact.email?.let {
        InfoRow(stringResource(id = R.string.email), contact.email)
    }

}

@Composable
fun InfoRow(infoName: String, infoData: String) {
    Row(
        modifier = Modifier.padding(bottom = 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            modifier = Modifier.padding(end = 4.dp).weight(0.5F),
            style = TextStyle(
                textAlign = TextAlign.End,
                fontStyle = FontStyle.Italic
            ),
            text = "$infoName:"
        )
        Text(
            modifier = Modifier.padding(start = 4.dp).weight(0.5F),
            text = infoData
        )
    }
}

@Preview(showBackground = true, device = "id:Nexus 4", showSystemUi = true)
@Composable
fun ProfileWithoutPhotoPreview() {
    ContactDetails(
        Contact(
            name = "Евгений",
            email = "mail@mail.ru",
            phone = "+ 7 495 495 95 95",
            imageRes = null,
            address = "г. Москва, 3-я улица, строителей, д. 25, кв. 12",
            surname = "Андреевич",
            familyName = "Лукашин",
            isFavorite = true
        )
    )
}

@Preview(showBackground = true, device = "id:Nexus 4", showSystemUi = true)
@Composable
fun ProfileWithPhotoPreview() {
    ContactDetails(
        Contact(
            name = "Василий",
            phone = "-",
            imageRes = 3,
            address = "Ивановская область, дер. Крутово, д. 4",
            familyName = "Кузякин",
            surname = "",
            isFavorite = false
        )
    )
}