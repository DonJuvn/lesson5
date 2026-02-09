package com.example.recyclerview_lesson5.dialogs

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.DialogFragment
import com.example.recyclerview_lesson5.R
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class ItemDetailDialog : DialogFragment() {

    companion object {
        private const val ARG_ID = "id"
        private const val ARG_TITLE = "title"
        private const val ARG_DESCRIPTION = "description"
        private const val ARG_TYPE = "type"

        fun newInstance(id: Int, title: String, description: String, type: String): ItemDetailDialog {
            val fragment = ItemDetailDialog()
            val args = Bundle()
            args.putInt(ARG_ID, id)
            args.putString(ARG_TITLE, title)
            args.putString(ARG_DESCRIPTION, description)
            args.putString(ARG_TYPE, type)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val view = LayoutInflater.from(context).inflate(R.layout.dialog_item_detail, null)

        val tvDialogId = view.findViewById<TextView>(R.id.tvDialogId)
        val tvDialogTitle = view.findViewById<TextView>(R.id.tvDialogTitle)
        val tvDialogDescription = view.findViewById<TextView>(R.id.tvDialogDescription)

        val id = arguments?.getInt(ARG_ID) ?: 0
        val title = arguments?.getString(ARG_TITLE) ?: ""
        val description = arguments?.getString(ARG_DESCRIPTION) ?: ""
        val type = arguments?.getString(ARG_TYPE) ?: "Item"

        tvDialogId.text = "ID: $id"
        tvDialogTitle.text = title
        tvDialogDescription.text = description

        return MaterialAlertDialogBuilder(requireContext())
            .setTitle("$type Details")
            .setView(view)
            .setPositiveButton("OK") { dialog, _ ->
                dialog.dismiss()
            }
            .create()
    }
}