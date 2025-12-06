package com.example.agrisetu.ui

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.fragment.app.Fragment
import com.example.agrisetu.R

class ProfileFragment : Fragment() {

    private lateinit var edtName: EditText
    private lateinit var edtEmail: EditText
    private lateinit var edtPhone: EditText
    private lateinit var btnEdit: Button
    private lateinit var btnSave: Button
    private lateinit var imgProfile: ImageView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_profile, container, false)

        // Initialize views
        edtName = view.findViewById(R.id.edtName)
        edtEmail = view.findViewById(R.id.edtEmail)
        edtPhone = view.findViewById(R.id.edtPhone)
        btnEdit = view.findViewById(R.id.btnEdit)
        btnSave = view.findViewById(R.id.btnSave)
        imgProfile = view.findViewById(R.id.imgProfile)

        val sharedPref = requireActivity().getSharedPreferences("UserData", Context.MODE_PRIVATE)

        // Load user data from SharedPreferences
        loadUserData(sharedPref)

        // Initially not editable
        setEditable(false)

        // Enable editing
        btnEdit.setOnClickListener {
            setEditable(true)
        }

        // Save updated data
        btnSave.setOnClickListener {
            val editor = sharedPref.edit()
            editor.putString("name", edtName.text.toString().trim())
            editor.putString("email", edtEmail.text.toString().trim())
            editor.putString("phone", edtPhone.text.toString().trim())
            editor.apply()

            setEditable(false)
        }

        // Placeholder image
        imgProfile.setImageResource(R.drawable.ic_profile_placeholder)

        return view
    }

    private fun loadUserData(sharedPref: android.content.SharedPreferences) {
        edtName.setText(sharedPref.getString("name", "Guest User"))
        edtEmail.setText(sharedPref.getString("email", "Not Provided"))
        edtPhone.setText(sharedPref.getString("phone", "Not Provided"))
    }

    private fun setEditable(enabled: Boolean) {
        edtName.isEnabled = enabled
        edtEmail.isEnabled = enabled
        edtPhone.isEnabled = enabled
        btnSave.visibility = if (enabled) View.VISIBLE else View.GONE
        btnEdit.visibility = if (!enabled) View.VISIBLE else View.GONE
    }

    override fun onResume() {
        super.onResume()
        val sharedPref = requireActivity().getSharedPreferences("UserData", Context.MODE_PRIVATE)
        loadUserData(sharedPref)
    }
}
