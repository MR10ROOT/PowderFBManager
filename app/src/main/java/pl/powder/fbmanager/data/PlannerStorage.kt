package pl.powder.fbmanager.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

/** Stores only the user's local planning notes. No Facebook credentials or tokens are stored here. */
class PlannerStorage(context: Context) {
    private val preferences = context.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)

    fun load(): List<PlannerPost> {
        val raw = preferences.getString(KEY_PLANNER_POSTS, null) ?: return emptyList()
        return runCatching {
            val array = JSONArray(raw)
            buildList {
                for (index in 0 until array.length()) {
                    val item = array.optJSONObject(index) ?: continue
                    val title = item.optString("title").trim()
                    if (title.isNotEmpty()) {
                        add(
                            PlannerPost(
                                id = item.optLong("id", System.currentTimeMillis() + index),
                                title = title,
                                body = item.optString("body"),
                                plannedFor = item.optString("plannedFor", "Do ustalenia")
                            )
                        )
                    }
                }
            }
        }.getOrDefault(emptyList())
    }

    fun save(posts: List<PlannerPost>) {
        val array = JSONArray()
        posts.forEach { post ->
            array.put(
                JSONObject()
                    .put("id", post.id)
                    .put("title", post.title)
                    .put("body", post.body)
                    .put("plannedFor", post.plannedFor)
            )
        }
        preferences.edit().putString(KEY_PLANNER_POSTS, array.toString()).apply()
    }

    fun clear() {
        preferences.edit().remove(KEY_PLANNER_POSTS).apply()
    }

    fun loadThemeMode(): String = preferences.getString(KEY_THEME_MODE, "SYSTEM") ?: "SYSTEM"

    fun saveThemeMode(mode: String) {
        preferences.edit().putString(KEY_THEME_MODE, mode).apply()
    }

    private companion object {
        const val PREFERENCES_NAME = "powder_fb_manager_local"
        const val KEY_PLANNER_POSTS = "planner_posts"
        const val KEY_THEME_MODE = "theme_mode"
    }
}
