package com.androbyte.androviews.types

import com.androbyte.androviews.FloatValue
import com.androbyte.androviews.IntegerValue

enum class FadeTo { Hide, Show }

enum class Visibility { Visible, Gone, Invisible }

internal enum class IntType { Px, Dp }

internal enum class FloatType { Px, Sp, Dp }

enum class LayParams { MatchParent, MatchConstraint, WrapContent }

enum class ConstraintsVertical { Top, Bottom }

enum class ConstraintsHorizontal { Start, End }

enum class TextAlignments { Center, Gravity, Inherit, TextStart, TextEnd, ViewStart, ViewEnd }
