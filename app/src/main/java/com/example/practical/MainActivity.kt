package com.example.practical

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.Button
import android.widget.TextView
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup

class MainActivity : AppCompatActivity() {

    private lateinit var scheduleRecyclerView: RecyclerView
    private lateinit var speakersRecyclerView: RecyclerView
    private lateinit var reviewsRecyclerView: RecyclerView
    private lateinit var scheduleAdapter: ScheduleAdapter
    private lateinit var speakersAdapter: SpeakersAdapter
    private lateinit var reviewsAdapter: ReviewsAdapter
    private lateinit var chipGroup: ChipGroup

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupViews()
        setupData()
        setupChipFilters()
    }

    private fun setupViews() {
        scheduleRecyclerView = findViewById(R.id.scheduleRecyclerView)
        speakersRecyclerView = findViewById(R.id.speakersRecyclerView)
        reviewsRecyclerView = findViewById(R.id.reviewsRecyclerView)
        chipGroup = findViewById(R.id.chipGroup)

        scheduleRecyclerView.layoutManager = LinearLayoutManager(this)
        speakersRecyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        reviewsRecyclerView.layoutManager = LinearLayoutManager(this)

        findViewById<Button>(R.id.buyTicketsBtn).setOnClickListener {
            // Handle ticket purchase
        }

        findViewById<Button>(R.id.calendarBtn).setOnClickListener {
            // Handle calendar action
        }
    }

    private fun setupData() {
        // Expanded list of speakers for horizontal scrolling
        val speakers = listOf(
            Speaker("Dr. Emily Chen", "AI Researcher", R.drawable.ic_speaker),
            Speaker("Jake Wharton", "Android GDE", R.drawable.ic_speaker),
            Speaker("Sarah Connor", "Security Expert", R.drawable.ic_speaker),
            Speaker("Dr. Lisa Wang", "Cloud Architect", R.drawable.ic_speaker),
            Speaker("Michael Chen", "DevOps Lead", R.drawable.ic_speaker),
            Speaker("Anna Martinez", "UI/UX Designer", R.drawable.ic_speaker),
            Speaker("David Kumar", "Blockchain Dev", R.drawable.ic_speaker),
            Speaker("Sophie Taylor", "Data Scientist", R.drawable.ic_speaker),
            Speaker("Robert Lee", "ML Engineer", R.drawable.ic_speaker),
            Speaker("Emma Wilson", "Product Manager", R.drawable.ic_speaker)
        )

        // All schedule items now have detailed information
        val allSchedule = listOf(
            ScheduleItem(
                "9:00 AM",
                "Opening Ceremony",
                "ALL",
                false,
                "Welcome address by conference organizers. Get ready for an exciting day of learning and networking!\n\nMain Auditorium - Ground Floor"
            ),
            ScheduleItem(
                "10:00 AM",
                "The Future of AI",
                "KEYNOTE",
                false,
                "Exploring the latest trends in artificial intelligence and machine learning. Discover how AI is transforming industries.\n\nPresented by: Dr. Emily Chen\n\nMain Hall - 2nd Floor"
            ),
            ScheduleItem(
                "11:30 AM",
                "Kotlin Multiplatform",
                "WORKSHOP",
                false,
                "Hands-on workshop for building cross-platform apps with Kotlin Multiplatform. Bring your laptop!\n\nPresented by: Jake Wharton\n\nRoom 304 - East Wing"
            ),
            ScheduleItem(
                "1:00 PM",
                "Lunch & Connect",
                "NETWORKING",
                false,
                "Gourmet lunch provided for all attendees. Vegetarian and vegan options available.\n\nNetworking opportunity with speakers and fellow developers\n\nCafeteria - Ground Floor"
            ),
            ScheduleItem(
                "2:30 PM",
                "Cloud Scalability",
                "WORKSHOP",
                false,
                "Best practices for scaling applications in the cloud. Learn about microservices, containers, and orchestration.\n\nPresented by: Dr. Lisa Wang\n\nRoom 402 - West Wing"
            ),
            ScheduleItem(
                "4:00 PM",
                "Security in Modern Apps",
                "KEYNOTE",
                false,
                "Understanding security challenges and solutions in modern application development. Essential knowledge for all developers.\n\nPresented by: Sarah Connor\n\nMain Hall - 2nd Floor"
            ),
            ScheduleItem(
                "5:30 PM",
                "Evening Networking",
                "NETWORKING",
                false,
                "Casual networking session with refreshments and light snacks. Exchange ideas and make connections!\n\nTerrace Lounge - 3rd Floor"
            )
        )

        val reviews = listOf(
            Review("Alice Johnson", "Great event! Well-organized", 5),
            Review("Bob Smith", "Loved the keynote!", 4),
            Review("Charlie Davis", "Workshops were crowded", 3),
            Review("Diana Prince", "Amazing speakers and content", 5),
            Review("Ethan Hunt", "Very informative sessions", 4)
        )

        speakersAdapter = SpeakersAdapter(speakers)
        speakersRecyclerView.adapter = speakersAdapter

        scheduleAdapter = ScheduleAdapter(allSchedule)
        scheduleRecyclerView.adapter = scheduleAdapter

        reviewsAdapter = ReviewsAdapter(reviews)
        reviewsRecyclerView.adapter = reviewsAdapter
    }

    private fun setupChipFilters() {
        val filters = listOf("ALL", "KEYNOTE", "WORKSHOP", "NETWORKING")

        chipGroup.setOnCheckedStateChangeListener { group, checkedIds ->
            if (checkedIds.isNotEmpty()) {
                val chip = findViewById<Chip>(checkedIds[0])
                val filter = chip.text.toString()
                scheduleAdapter.filter(filter)
            }
        }
    }
}

data class Speaker(val name: String, val title: String, val imageRes: Int)
data class ScheduleItem(val time: String, val title: String, val category: String, val isExpanded: Boolean, val details: String = "")
data class Review(val name: String, val comment: String, val rating: Int)