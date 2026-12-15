package pl.powder.fbmanager.data

data class PlannerPost(
    val id: Long,
    val title: String,
    val body: String,
    val plannedFor: String
)
