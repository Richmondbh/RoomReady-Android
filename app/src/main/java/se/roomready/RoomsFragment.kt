package se.roomready

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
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
            row.root.setText(room.label)
            row.root.setOnClickListener {
                (requireActivity() as MainActivity).showChecklist(room)
            }
            binding.roomList.addView(row.root)
        }
        return binding.root
    }
}
