package se.roomready

import android.database.sqlite.SQLiteException
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import se.roomready.databinding.FragmentChecklistBinding

class ChecklistFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = FragmentChecklistBinding.inflate(inflater, container, false)
        val room = Room.valueOf(requireNotNull(requireArguments().getString(ROOM_KEY)))
        binding.roomName.setText(room.label)
        binding.backButton.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
        binding.saveButton.setOnClickListener {
            val inspection = Inspection(
                room,
                System.currentTimeMillis(),
                checkStatus(binding.displayStatus.checkedRadioButtonId, R.id.display_passed, R.id.display_failed),
                checkStatus(binding.soundStatus.checkedRadioButtonId, R.id.sound_passed, R.id.sound_failed),
                checkStatus(binding.networkStatus.checkedRadioButtonId, R.id.network_passed, R.id.network_failed)
            )
            saveInspection(inspection, binding)
        }
        return binding.root
    }

    private fun checkStatus(selectedId: Int, passId: Int, failId: Int): CheckStatus =
        when (selectedId) {
            passId -> CheckStatus.PASS
            failId -> CheckStatus.FAIL
            else -> CheckStatus.NOT_CHECKED
        }

    private fun saveInspection(inspection: Inspection, binding: FragmentChecklistBinding) {
        if (listOf(inspection.display, inspection.sound, inspection.network)
                .all { it == CheckStatus.NOT_CHECKED }
        ) {
            Toast.makeText(requireContext(), R.string.check_one_item, Toast.LENGTH_SHORT).show()
            return
        }

        try {
            InspectionDatabase(requireContext()).use { it.save(inspection) }
        } catch (_: SQLiteException) {
            Toast.makeText(requireContext(), R.string.save_failed, Toast.LENGTH_SHORT).show()
            return
        }

        binding.saveButton.isEnabled = false
        Toast.makeText(requireContext(), R.string.inspection_saved, Toast.LENGTH_SHORT).show()
        parentFragmentManager.popBackStack()
    }

    companion object {
        private const val ROOM_KEY = "room"

        fun newInstance(room: Room) = ChecklistFragment().apply {
            arguments = bundleOf(ROOM_KEY to room.name)
        }
    }
}
