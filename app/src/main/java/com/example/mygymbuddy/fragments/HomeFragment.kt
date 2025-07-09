package com.example.mygymbuddy.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.mygymbuddy.DatabaseHandler
import com.example.mygymbuddy.R
import java.text.SimpleDateFormat
import java.util.*

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [HomeFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class HomeFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    private lateinit var databaseHandler: DatabaseHandler

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_home, container, false)
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        databaseHandler = DatabaseHandler(requireContext())

        val saveButton = getView()?.findViewById<Button>(R.id.btn_save)
        val numberEditText = getView()?.findViewById<EditText>(R.id.edit_number)
        val resultTextView = getView()?.findViewById<TextView>(R.id.text_view_numbers)
        val numbers = databaseHandler.getNumbers()
        val stringBuilder = StringBuilder()
        if (numbers.isNotEmpty()) {
            val mostRecentNumber = numbers[numbers.size - 1]
            stringBuilder.append("Posljednje unešena masa: \n${mostRecentNumber.number} kg - ${mostRecentNumber.date}\n\n")
            stringBuilder.append("Prethodno unesene vrijednosti:\n")
            for (i in numbers.size - 2 downTo 0) {
                stringBuilder.append("${numbers[i].number} kg - ${numbers[i].date}\n")
            }
            resultTextView?.text = stringBuilder.toString()
        } else {
            resultTextView?.text = "Nema unešenih vrijednosti."
        }
        saveButton?.setOnClickListener {
            if (numberEditText?.text.toString().trim().isNotEmpty()) {
                val number = numberEditText?.text.toString().toInt()
                val date = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date())
                val result = databaseHandler.addNumber(com.example.mygymbuddy.Number(number,date))
                if (result) {
                    Toast.makeText(activity, "Uspješan unos!", Toast.LENGTH_SHORT)
                        .show()
                    val numbers = databaseHandler.getNumbers()
                    val stringBuilder = StringBuilder()
                    if (numbers.isNotEmpty()) {
                        val mostRecentNumber = numbers[numbers.size - 1]
                        stringBuilder.append("Posljednje unešena masa: \n${mostRecentNumber.number} kg - ${mostRecentNumber.date}\n\n")
                        stringBuilder.append("Prethodno unesene vrijednosti:\n")
                        for (i in numbers.size - 2 downTo 0) {
                            stringBuilder.append("${numbers[i].number} kg - ${numbers[i].date}\n")
                        }
                        resultTextView?.text = stringBuilder.toString()
                    } else {
                        resultTextView?.text = "No numbers found."
                    }
                } else {
                    Toast.makeText(activity, "Neuspješno spremanje", Toast.LENGTH_SHORT).show()
                }
                numberEditText?.text?.clear()
            } else {
                Toast.makeText(activity, "Molim unesite broj!", Toast.LENGTH_SHORT).show()
            }

        }
    }
}