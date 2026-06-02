package com.example.ccajc.ui.design_system

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.ccajc.ui.theme.AppFonts
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import com.example.ccajc.ui.theme.AppColors

object AppTextStyles {

    val ScreenTitle = TextStyle(
        fontFamily = AppFonts.IbmPlexSans,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp
    )

    val loginAppBarTitle = TextStyle(
        fontFamily = AppFonts.IbmPlexMono,
        fontWeight = FontWeight.W600,
        color = AppColors.White,
        fontSize = AppFontSize.TextSize12
    )

    val style12Bold = TextStyle(
        fontFamily = AppFonts.IbmPlexMono,
        fontWeight = FontWeight.W600,
        color = AppColors.White,
        fontSize = AppFontSize.TextSize12
    )

    val style12SemiBoldInkTertiary = TextStyle(
        fontFamily = AppFonts.IbmPlexSans,
        fontWeight = FontWeight.W600,
        color = AppColors.InkTertiary,
        fontSize = AppFontSize.TextSize12
    )
    val TextStyleBlack22 = TextStyle(
        fontFamily = AppFonts.IbmPlexSans,
        fontWeight = FontWeight.W600,
        fontSize = AppFontSize.TextSize22,
        color = AppColors.Black
    )
    val style14MediumBlocked = TextStyle(
        fontFamily = AppFonts.IbmPlexSans,
        fontWeight = FontWeight.Medium,
        fontSize = AppFontSize.TextSize14,
        color = AppColors.Blocked
    )
    val style14SemiBoldInkTertiary = TextStyle(
        fontFamily = AppFonts.IbmPlexSans,
        fontWeight = FontWeight.W600,
        color = AppColors.InkTertiary,
        fontSize = AppFontSize.TextSize14
    )
    val style12SemiBoldInkMuted = TextStyle(
        fontFamily = AppFonts.IbmPlexSans,
        fontWeight = FontWeight.W400,
        color = AppColors.InkMuted,
        letterSpacing = AppFontSize.TextSpacingTight,
        fontSize = AppFontSize.TextSize12
    )

    val TextStyleBlack40 = TextStyle(
        fontFamily = AppFonts.IbmPlexSans,
        fontWeight = FontWeight.SemiBold,
        fontSize = AppFontSize.TextSize36,
        color = AppColors.Black
    )
    val TextStyleGrey14 = TextStyle(
        fontFamily = AppFonts.IbmPlexSans,
        fontWeight = FontWeight.W400,
        fontSize = AppFontSize.TextSize16,
        color = AppColors.Blocked
    )
    val TextStyleInkSecondary14 = TextStyle(
        fontFamily = AppFonts.IbmPlexSans,
        fontWeight = FontWeight.W400,
        fontSize = AppFontSize.TextSize14,
        color = AppColors.InkSecondary
    )

    val TextStyleSurface18SemiBold = TextStyle(
        fontFamily = AppFonts.IbmPlexSans,
        fontWeight = FontWeight.W500,
        letterSpacing = AppFontSize.TextSpacing001,
        fontSize = AppFontSize.TextSize18,
        color = AppColors.Ink
    )

    val Body = TextStyle(
        fontFamily = AppFonts.IbmPlexSans,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp
    )

    val Button = TextStyle(
        fontFamily = AppFonts.IbmPlexSans,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp

    )
}

fun TextStyle.ibmMono(): TextStyle {
    return this.copy(
        fontFamily = AppFonts.IbmPlexMono
    )
}

fun TextStyle.ibmSans(): TextStyle {
    return this.copy(
        fontFamily = AppFonts.IbmPlexSans
    )
}

fun TextStyle.withFontFamily(
    fontFamily: FontFamily
): TextStyle {
    return this.copy(
        fontFamily = fontFamily
    )
}