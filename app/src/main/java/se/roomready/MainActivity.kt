package se.roomready

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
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
        supportFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.screen_container, ChecklistFragment.newInstance(room))
            .addToBackStack(null)
            .commit()
    }
}
