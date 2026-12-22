package com.sportmate.desktop.core.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.core.theme.SportMateForest
import com.sportmate.desktop.core.theme.SportMatePorcelain
import org.jetbrains.compose.resources.painterResource
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.bg_hero_abstract

@Composable
internal fun SportMateBrandBanner(
    title: String,
    description: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = SportMateForest,
        contentColor = SportMatePorcelain,
    ) {
        Box(modifier = Modifier.heightIn(min = SportMateDimension.heroHeight)) {
            Image(
                painter = painterResource(Res.drawable.bg_hero_abstract),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                alignment = Alignment.CenterEnd,
                modifier = Modifier.matchParentSize(),
            )
            Column(
                modifier = Modifier.align(Alignment.CenterStart).padding(SportMateDimension.spacingExtraLarge),
                verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingSmall),
            ) {
                Text(text = title, style = MaterialTheme.typography.headlineLarge)
                Text(text = description, style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}
