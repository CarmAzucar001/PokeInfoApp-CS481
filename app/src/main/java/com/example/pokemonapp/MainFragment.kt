package com.example.pokemonapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.navigation.findNavController


class MainFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_main, container, false)

        // Get the reference to our get started button
        val getStarted = view.findViewById<Button>(R.id.GetStartedButton)

        val exit = view.findViewById<Button>(R.id.ExitButton)

        // Set a onclicklistener so when the user clicks get started it navigates to the
        // Pokemon fragment
        //Main fragment to pokemon fragment
        getStarted.setOnClickListener {
            view.findNavController()
                .navigate(R.id.action_mainFragment_to_pokemonFragment)
        }

        // Close the app once the exit button is clicked
        exit.setOnClickListener{
            requireActivity().finish()
        }
        // Return root fragment

        return view
    }
}