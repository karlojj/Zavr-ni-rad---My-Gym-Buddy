package com.example.mygymbuddy.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import com.example.mygymbuddy.R
import com.example.mygymbuddy.hrana.*

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [MealsFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class MealsFragment : Fragment() {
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
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_meals, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val bademibutton= getView()?.findViewById<Button>(R.id.bademi)
        val govedinabutton=getView()?.findViewById<Button>(R.id.govedina)
        val grckijogurtbutton=getView()?.findViewById<Button>(R.id.grcki_jogurt)
        val jajabutton=getView()?.findViewById<Button>(R.id.jaja)
        val kikirikibutton=getView()?.findViewById<Button>(R.id.kikiriki)
        val kreatinbutton=getView()?.findViewById<Button>(R.id.kreatin)
        val mlijekobutton=getView()?.findViewById<Button>(R.id.mlijeko)
        val piletinabutton=getView()?.findViewById<Button>(R.id.piletina)
        val ribabutton=getView()?.findViewById<Button>(R.id.riba)
        val wheyproteinbutton=getView()?.findViewById<Button>(R.id.whey_protein)
        val zobenepahuljicebutton=getView()?.findViewById<Button>(R.id.zobene_pahuljice)
        val chiabutton=getView()?.findViewById<Button>(R.id.chia)

        bademibutton?.setOnClickListener {
            val intent1 = Intent(activity, bademi::class.java)
            startActivity(intent1)
        }
        govedinabutton?.setOnClickListener {
            val intent2= Intent(activity, govedina::class.java)
            startActivity(intent2)
        }
        grckijogurtbutton?.setOnClickListener {
            val intent3= Intent(activity, grckijogurt::class.java)
            startActivity(intent3)
        }
        jajabutton?.setOnClickListener {
            val intent4= Intent(activity, jaja::class.java)
            startActivity(intent4)
        }
        kikirikibutton?.setOnClickListener {
            val intent5= Intent(activity, kikiriki::class.java)
            startActivity(intent5)
        }
        kreatinbutton?.setOnClickListener {
            val intent6= Intent(activity, kreatin::class.java)
            startActivity(intent6)
        }
        mlijekobutton?.setOnClickListener {
            val intent7= Intent(activity, mlijeko::class.java)
            startActivity(intent7)
        }
        piletinabutton?.setOnClickListener {
            val intent8= Intent(activity, piletina::class.java)
            startActivity(intent8)
        }
        ribabutton?.setOnClickListener {
            val intent9= Intent(activity, riba::class.java)
            startActivity(intent9)
        }
        wheyproteinbutton?.setOnClickListener {
            val intent10= Intent(activity, wheyprotein::class.java)
            startActivity(intent10)
        }
        zobenepahuljicebutton?.setOnClickListener {
            val intent11= Intent(activity, zobenepahuljice::class.java)
            startActivity(intent11)
        }
        chiabutton?.setOnClickListener {
            val intent12= Intent(activity, chia::class.java)
            startActivity(intent12)
        }
    }
}