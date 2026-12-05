package se.roomready

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import androidx.fragment.app.Fragment
import se.roomready.databinding.FragmentRoomsBinding
import se.roomready.databinding.RowRoomBinding

enum class Room(val label: Int) {
    CLASSROOM_101(R.string.classroom_101),
    CLASSROOM_204(R.string.classroom_204),
    MEETING_ROOM(R.string.meeting_room)
}

class RoomsFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = FragmentRoomsBinding.inflate(inflater, container, false)
        for (room in Room.entries) {
            val row = RowRoomBinding.inflate(inflater, binding.roomList, false)
            row.roomName.setText(room.label)
            row.roomButton.setOnClickListener {
                (requireActivity() as MainActivity).showChecklist(room)
            }
            row.roomButton.contentDescription = getString(R.string.start_for_room, getString(room.label))
            row.historyButton.contentDescription = getString(R.string.history_for_room, getString(room.label))
            row.historyButton.setOnClickListener {
                (requireActivity() as MainActivity).showHistory(room)
            }
            binding.roomList.addView(row.root)
        }
        binding.language.setOnClickListener {
            val languageTags = arrayOf("en", "sv")
            AlertDialog.Builder(requireContext())
                .setTitle(R.string.language)
                .setItems(R.array.languages) { _, selected ->
                    AppCompatDelegate.setApplicationLocales(
                        LocaleListCompat.forLanguageTags(languageTags[selected])
                    )
                }
                .show()
        }
        return binding.root
    }
}
