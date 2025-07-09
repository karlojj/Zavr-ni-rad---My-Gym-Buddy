package com.example.mygymbuddy.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import com.example.mygymbuddy.R
import com.example.mygymbuddy.bodybuildingizbornik
import com.example.mygymbuddy.hiittreninzi

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [WorkoutFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class WorkoutFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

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
    )
    : View? {
        return inflater.inflate(R.layout.fragment_workout, container, false)



    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val bodybuildingbutton= getView()?.findViewById<Button>(R.id.bodybuilding)
        val hiitbutton=getView()?.findViewById<Button>(R.id.hiittrening)
        bodybuildingbutton?.setOnClickListener {
            val intent = Intent(activity, bodybuildingizbornik::class.java)
            startActivity(intent)
        }
        hiitbutton?.setOnClickListener {
            val intent2= Intent(activity,hiittreninzi::class.java)
            startActivity(intent2)
        }
    }
}