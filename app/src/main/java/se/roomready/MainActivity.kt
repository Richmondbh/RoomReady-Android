package se.roomready

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import se.roomready.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.screen_container, RoomsFragment())
                .commit()
        }
    }

    fun showChecklist(room: Room) {
        openScreen(ChecklistFragment.newInstance(room))
    }

    fun showHistory(room: Room) {
        openScreen(HistoryFragment.newInstance(room))
    }

    private fun openScreen(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.screen_container, fragment)
            .addToBackStack(null)
            .commit()
    }
}
