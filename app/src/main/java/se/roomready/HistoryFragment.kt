package se.roomready

import android.database.sqlite.SQLiteException
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import se.roomready.databinding.FragmentHistoryBinding
import se.roomready.databinding.RowInspectionBinding
import java.text.DateFormat

class HistoryFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = FragmentHistoryBinding.inflate(inflater, container, false)
        val room = Room.valueOf(requireNotNull(requireArguments().getString(ROOM_KEY)))
        binding.roomName.setText(room.label)
        binding.backButton.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        val inspections = try {
            InspectionDatabase(requireContext()).use { it.forRoom(room) }
        } catch (_: SQLiteException) {
            binding.historyMessage.setText(R.string.history_failed)
            return binding.root
        }

        if (inspections.isNotEmpty()) {
            binding.historyMessage.visibility = View.GONE
        }

        val locale = resources.configuration.locales[0]
        val dateFormat = DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT, locale)
        for (inspection in inspections) {
            val row = RowInspectionBinding.inflate(inflater, binding.inspectionList, false)
            val date = dateFormat.format(inspection.checkedAt)
            val failedCount = listOf(inspection.display, inspection.sound, inspection.network)
                .count { it == CheckStatus.FAIL }
            row.root.text = resources.getQuantityString(R.plurals.history_row, failedCount, date, failedCount)
            row.root.setOnClickListener {
                AlertDialog.Builder(requireContext())
                    .setTitle(date)
                    .setMessage(
                        getString(
                            R.string.inspection_details,
                            getString(inspection.display.label),
                            getString(inspection.sound.label),
                            getString(inspection.network.label)
                        )
                    )
                    .setPositiveButton(R.string.close, null)
                    .show()
            }
            binding.inspectionList.addView(row.root)
        }
        return binding.root
    }

    companion object {
        private const val ROOM_KEY = "room"

        fun newInstance(room: Room) = HistoryFragment().apply {
            arguments = bundleOf(ROOM_KEY to room.name)
        }
    }
}
