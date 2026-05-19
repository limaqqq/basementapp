package com.example.basementapp.dcl

import androidx.compose.runtime.Composable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class Clothing(
    val id : Long? = null,
    val color : Color,
val size: Size,
    val material: Material,
    val fit: Fit,
    val gender: Gender,
    val seasonality: Seasonality,
    val type: Type,
    val photoId: Long? = null,
    val degree : Long,


)

@Serializable
data class ClothingIdResponse(
    @SerialName("id") val id: Long
)

@Serializable
enum class Color{
    blue,
    lightblue,
    red,
    green,
    white,
    black,
    yellow,
    purple,
    milkwhite,
    ivory,
    Ecru,
    Beige,
    Sand,
    Grey,
    LightGrey,
    DarkGrey,
    Graphite,
    Anthracite,
    Brown,
    Chocolate,
    Coffee,
    Scarlet, Crimson, Burgundy, Wine, Carmine, Terracotta, BrickRed, Coral, Salmon, Fuchsia, Magenta, DustyRose, PowderPink, Cyclamen, Berry, Orange, Apricot, Peach, Tangerine, Copper, Mustard, Saffron, Lemon, CanaryYellow, Straw, Amber, Gold, Banana, EggYolk, Ochre, GrassGreen, Emerald, Jade, Mint, Pistachio, Olive, Khaki, Moss, Lime, Chartreuse, PineGreen, Seafoam, Viridian, Avocado, LeafGreen, ForestGreen, Ultramarine, Cobalt, Sapphire, Indigo, InkBlue, CornflowerBlue, ElectricBlue, SkyBlue, Azure, Turquoise, Cyan, Aquamarine, DustyBlue, Teal, IceBlue, Purple, RoyalPurple, Amethyst, Lilac, Lavender, Mauve, Eggplant, Plum, Violet, Orchid, Heather, Camel, Marengo, Taupe, Bronze, Silver, Platinum, Champagne, CrèmeBrûlée, OldRose, Blush
}

@Serializable
enum class Size{
    xs, s, m, l, xl, xxl
}

@Serializable
enum class Material{
    Cotton, Wool, Silk, Leather, Synthetic, Denim
}

@Serializable
enum class Fit{
    slim, regular, oversize
}

@Serializable
enum class Gender{
    male, female, kidsmale, kidsfemale
}

@Serializable
enum class Seasonality{
    Summer, Winter, Demi
}

@Serializable
enum class Type{
    western, punk, OldMoney, Y2K, CoquetteCore, BlockCore, OpiumStyle, CleanGirl, TechWear, GorpCore, Streetwear, SkateCore, Vintage, IndieSleaze, Grunge, Casual, BusinessCasual, Athleisure, Minimalism, CyberPunk, DarkAcademia, SoftBoy
}

