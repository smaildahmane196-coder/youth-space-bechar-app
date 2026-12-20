package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.Biotech
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Hotel
import androidx.compose.material.icons.rounded.SportsSoccer
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.Facility
import com.example.data.model.FacilityDomain
import com.example.ui.theme.DesertGold
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.EmeraldLight
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.EmeraldSecondary

/**
 * Vector emblem modeled after the official Youth Space brand mark
 * (dynamic deep-teal/emerald figure sweeping upward with a bright green orbital arc).
 */
@Composable
fun YouthSpaceEmblem(
    modifier: Modifier = Modifier,
    size: Dp = 40.dp,
    lightVariant: Boolean = false
) {
    val figurePrimary = if (lightVariant) Color.White else Color(0xFF004C4F)
    val figureAccent = if (lightVariant) Color(0xFFE0F7EE) else EmeraldPrimary
    val arcColor = if (lightVariant) DesertGold else Color(0xFF7BC142)

    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(
                if (lightVariant) Color.White.copy(alpha = 0.16f)
                else EmeraldPrimary.copy(alpha = 0.08f)
            )
            .border(
                width = 1.dp,
                color = if (lightVariant) Color.White.copy(alpha = 0.28f)
                else EmeraldPrimary.copy(alpha = 0.18f),
                shape = CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize(0.76f)) {
            val w = this.size.width
            val h = this.size.height

            // Stylized youth head
            drawCircle(
                brush = Brush.linearGradient(
                    colors = listOf(figureAccent, figurePrimary),
                    start = Offset(w * 0.35f, h * 0.15f),
                    end = Offset(w * 0.65f, h * 0.4f)
                ),
                radius = w * 0.125f,
                center = Offset(w * 0.48f, h * 0.26f)
            )

            // Stylized Y-shaped dynamic body with outstretched arms
            val bodyPath = Path().apply {
                moveTo(w * 0.12f, h * 0.30f)
                quadraticTo(w * 0.38f, h * 0.38f, w * 0.47f, h * 0.56f)
                quadraticTo(w * 0.54f, h * 0.37f, w * 0.80f, h * 0.26f)
                quadraticTo(w * 0.62f, h * 0.46f, w * 0.52f, h * 0.64f)
                quadraticTo(w * 0.44f, h * 0.78f, w * 0.32f, h * 0.88f)
                quadraticTo(w * 0.41f, h * 0.72f, w * 0.40f, h * 0.60f)
                quadraticTo(w * 0.32f, h * 0.44f, w * 0.12f, h * 0.30f)
                close()
            }
            drawPath(
                path = bodyPath,
                brush = Brush.verticalGradient(
                    colors = listOf(figureAccent, figurePrimary)
                )
            )

            // Sweeping orbital arc
            val arcPath = Path().apply {
                moveTo(w * 0.10f, h * 0.70f)
                quadraticTo(w * 0.48f, h * 0.74f, w * 0.88f, h * 0.24f)
                quadraticTo(w * 0.94f, h * 0.32f, w * 0.84f, h * 0.44f)
                quadraticTo(w * 0.54f, h * 0.79f, w * 0.14f, h * 0.79f)
                quadraticTo(w * 0.04f, h * 0.77f, w * 0.10f, h * 0.70f)
                close()
            }
            drawPath(
                path = arcPath,
                color = arcColor
            )
        }
    }
}

@Composable
fun YouthSpaceAppLogoHeader(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Surface(
            shape = CircleShape,
            color = Color.White,
            shadowElevation = 2.dp,
            border = androidx.compose.foundation.BorderStroke(1.5.dp, DesertGold.copy(alpha = 0.7f))
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_bechar_emblem),
                contentDescription = stringResource(R.string.cd_youth_space_logo),
                modifier = Modifier
                    .size(40.dp)
                    .padding(2.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Fit
            )
        }
        Column {
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = EmeraldPrimary,
                maxLines = 1
            )
            Text(
                text = "Youth Space • ولاية بشار",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
        }
    }
}

@Composable
fun YouthSpaceFooterBadge(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 8.dp, bottom = 12.dp),
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        shadowElevation = 1.dp,
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = EmeraldPrimary.copy(alpha = 0.12f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = Color.White,
                shadowElevation = 1.dp,
                border = androidx.compose.foundation.BorderStroke(1.dp, EmeraldPrimary.copy(alpha = 0.14f))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_youth_space_logo),
                    contentDescription = stringResource(R.string.cd_youth_space_logo),
                    modifier = Modifier
                        .size(42.dp)
                        .padding(3.dp),
                    contentScale = ContentScale.Fit
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = stringResource(R.string.brand_credit),
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    ),
                    color = EmeraldPrimary
                )
                Text(
                    text = "بشار 08 • الجزائر — Techouse Initiative",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

fun domainIcon(domain: FacilityDomain): ImageVector = when (domain) {
    FacilityDomain.ALL -> Icons.Rounded.AccountBalance
    FacilityDomain.MULTIPURPOSE -> Icons.Rounded.Groups
    FacilityDomain.SPORTS -> Icons.Rounded.SportsSoccer
    FacilityDomain.SCIENTIFIC -> Icons.Rounded.Biotech
    FacilityDomain.TOURISM -> Icons.Rounded.Hotel
}

fun domainAccentColor(domain: FacilityDomain): Color = when (domain) {
    FacilityDomain.ALL -> EmeraldPrimary
    FacilityDomain.MULTIPURPOSE -> EmeraldSecondary
    FacilityDomain.SPORTS -> EmeraldDark
    FacilityDomain.SCIENTIFIC -> Color(0xFF0A6C74)
    FacilityDomain.TOURISM -> Color(0xFFB57208)
}

@Composable
fun FacilityPhotoHeader(
    facility: Facility,
    height: Dp,
    modifier: Modifier = Modifier
) {
    val accent = domainAccentColor(facility.domain)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .background(
                Brush.linearGradient(
                    colors = listOf(accent.copy(alpha = 0.15f), EmeraldLight.copy(alpha = 0.08f))
                )
            )
    ) {
        // Fallback icon behind the photo in case of any resource issue
        Icon(
            imageVector = domainIcon(facility.domain),
            contentDescription = null,
            tint = accent.copy(alpha = 0.35f),
            modifier = Modifier
                .size(44.dp)
                .align(Alignment.Center)
        )
        Image(
            painter = painterResource(id = facility.visualCategory.imageRes),
            contentDescription = "${stringResource(R.string.cd_facility_image)} ${facility.name}",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        // Subtle gradient scrim for crisp badge legibility
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.08f),
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.34f)
                        )
                    )
                )
        )
        Surface(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(8.dp),
            shape = RoundedCornerShape(50),
            color = EmeraldPrimary.copy(alpha = 0.92f)
        ) {
            Text(
                text = facility.subtype,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = Color.White,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                maxLines = 1
            )
        }
        Surface(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(8.dp),
            shape = RoundedCornerShape(50),
            color = Color.White.copy(alpha = 0.92f)
        ) {
            Text(
                text = "#${facility.id}",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = EmeraldPrimary,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
            )
        }
    }
}
