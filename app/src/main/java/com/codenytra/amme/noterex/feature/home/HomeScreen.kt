package com.codenytra.amme.noterex.feature.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.codenytra.amme.noterex.ui.components.NoteCard

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues()
) {
    val notes = listOf(
        Note(
            title = "Shopping List",
            content = "Milk\nBread\nEggs\nCoffee\nSugar\nSalt\nPepper",
            color = Color(0xFFFFF8B8)
        ),
        Note(
            title = "Android Project",
            content = "Finish the NoteRex home screen\n• Navigation\n• Top bar\n• Search",
            color = Color(0xFFD7F9E9)
        ),
        Note(
            title = "Ideas 💡",
            content = "Build a simple productivity app with notes, folders and projects.",
            color = Color(0xFFE8DDFD)
        ),
        Note(
            title = "Books to Read",
            content = "• Clean Architecture\n• Kotlin in Action   \n• Java is \"Super\"\n• OOP Fundamentals\n• Designing Data-Intensive Applications",
            color = Color(0xFFE1F0CB)
        ),
        Note(
            title = "Shopping List",
            content = "Milk\nBread\nEggs\nCoffee\nSugar\nSalt\nPepper",
            color = Color(0xFFFFF8B8)
        ),
        Note(
            title = "Android Project",
            content = "Finish the NoteRex home screen\n• Navigation\n• Top bar\n• Search",
            color = Color(0xFFD7F9E9)
        ),
        Note(
            title = "Important",
            content = "Don't forget to push the latest changes to GitHub.",
            color = Color(0xFFFFDAD6)
        ),
        Note(
            title = "Workout",
            content = "Monday — Chest\nWednesday — Back\nFriday — Legs",
            color = Color(0xFFDDEBFF)
        ),
        Note(
            title = "Meeting",
            content = "Discuss the new project structure and API integration.",
            color = Color(0xFFFFE4C4)
        ),
        Note(
            title = "Quick Note",
            content = "Remember this idea!",
            color = Color(0xFFF5D6E6)
        )
    )

    Spacer(modifier = Modifier.height(4.dp))
    LazyVerticalStaggeredGrid(
        columns = StaggeredGridCells.Fixed(2),
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            top = 12.dp,
            bottom = contentPadding.calculateBottomPadding() + 12.dp,
            start = 12.dp,
            end = 12.dp
        ),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalItemSpacing = 12.dp
    ) {
        items(notes) { note ->
            NoteCard(note)
        }
    }
}

data class Note(
    val title: String,
    val content: String,
    val color: Color
)