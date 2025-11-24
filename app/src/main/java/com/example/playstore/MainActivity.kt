package com.example.playstore

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.tabs.TabLayout

data class App(
    val name: String,
    val category: String,
    val rating: String,
    val size: String,
    val iconColor: String,
)

data class Section(
    val title: String,
    val subtitle: String = "",
    val apps: List<App>,
    val isHorizontal: Boolean = false,
    val isGrouped: Boolean = false
)

class MainActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: SectionAdapter
    private val sections = mutableListOf<Section>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportActionBar?.hide()

        // TabLayout
        val tabLayout: TabLayout = findViewById(R.id.tabLayout)
        tabLayout.addTab(tabLayout.newTab().setText("For you"))
        tabLayout.addTab(tabLayout.newTab().setText("Top charts"))
        tabLayout.addTab(tabLayout.newTab().setText("Other devices"))
        tabLayout.addTab(tabLayout.newTab().setText("Kids"))
        tabLayout.addTab(tabLayout.newTab().setText("Premium"))
        tabLayout.addTab(tabLayout.newTab().setText("Categories"))


        sections.add(
            Section(
                title = "Sponsored",
                subtitle = "Suggested for you",
                apps = listOf(
                    App("Clash of Clans", "Strategy • Build & battle • Casual • Evolution", "4.5★", "400MB" ,"#8B0000"),
                    App("EA SPORTS FC™ Mobile Soccer", "Sport • Soccer • Multiplayer", "4.6★", "800MB" ,"#B8860B"),
                    App("Angry Birds 2", "Puzzle • Physic", "4.2★", "300MB" ,"#228B22"),
                    App("Clash Royale", "Strategy • Tower defense", "4.4★","273MB" , "#8B0000"),
                    App("Star Wars™: Galaxy of Heroes", "Role Playing • Turn-based RPG", "4.0★", "75MB" ,"#8B0000"),
                    App("Brawl Stars", "Action • Shooter • Multiplayer", "4.2★", "831MB" ,"#8B0000"),
                    App("Candy Crush Saga", "Puzzle • Match 3 • Casual • Offline", "4.6★", "80MB" ,"#8B0000"),
                    App("Plants vs. Zombies™ 2", "Strategy • Tower defense • Single player", "3.9★", "0.99GB" ,"#8B0000"),
                ),
                isHorizontal = true,
                isGrouped = true

            )
        )

        sections.add(
            Section(
                title = "Recommended for you",
                apps = listOf(
                    App("Candy Crush Saga", "Puzzle • Match 3 • Casual • Offline", "4.6★", "80MB", "#FF69B4"),
                    App("Archero", "Action • Role Playing • Roguelike • Offline", "4.0★", "200MB", "#00BCD4"),
                    App("eFootball™", "Sports • Soccer", "4.4★", "2.33GB", "#D32F2F"),
                    App("8 Ball Pool", "Sports • Billiards", "4.8★", "100MB", "#2196F3"),
                    App("Subway Surfers", "Action • Runner", "4.6★", "139MB", "#FFEB3B"),
                    App("Shadow Fight 2", "Action • Fighting • Single player", "4.6★", "300MB", "#424242")
                ),
                isHorizontal = true
            )
        )

        // RecyclerView
        recyclerView = findViewById(R.id.recyclerView)
        adapter = SectionAdapter(sections)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }
}