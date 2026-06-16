package com.example.projektna6

import android.app.AlertDialog
import android.os.Bundle
import android.text.InputType
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.navigation.fragment.findNavController
import com.example.projektna6.databinding.FragmentSklepBinding
import com.example.projektna6.databinding.FragmentStartowyBinding

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [Sklep.newInstance] factory method to
 * create an instance of this fragment.
 */
class Sklep : Fragment() {
    private lateinit var binding: FragmentSklepBinding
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

        binding = FragmentSklepBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        wyswietlProdukty()

        binding.doPoczatkuS.setOnClickListener {
            findNavController().navigate(R.id.action_sklep_to_startowy)
        }
    }

    private fun wyswietlProdukty() {

        binding.produktySContainer.removeAllViews()

        for (produkt in MagazynProduktow.produkty) {

            val row = LinearLayout(requireContext()).apply {
                orientation = LinearLayout.HORIZONTAL
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
            }

            val ile = if (produkt.ilosc == 1) "sztuka" else if(produkt.ilosc >1 && produkt.ilosc < 4) "sztuki" else "sztuk"

            val textView = TextView(requireContext()).apply {
                text = "${produkt.nazwa} - ${produkt.ilosc} ${ile}."
                textSize = 18f

                layoutParams = LinearLayout.LayoutParams(
                    0,
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    1f
                )
            }

            val button = Button(requireContext()).apply {
                text = "Kup"

                setOnClickListener {
                        produkt.ilosc--

                        if (produkt.ilosc <= 0) {
                            MagazynProduktow.produkty.remove(produkt)
                        }

                        wyswietlProdukty()
                }
            }

            row.addView(textView)
            row.addView(button)

            binding.produktySContainer.addView(row)
        }
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment Sklep.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            Sklep().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}