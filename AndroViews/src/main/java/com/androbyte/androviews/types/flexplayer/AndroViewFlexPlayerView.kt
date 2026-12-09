package com.androbyte.androviews.types.flexplayer

import androidx.media3.ui.PlayerView
import com.androbyte.androviews.AndroViewGroup
import com.androbyte.flexplayer.FlexPlayer

class AndroViewFlexPlayerView(override val view: PlayerView,val flexPlayer: FlexPlayer): AndroViewGroup(view) {}