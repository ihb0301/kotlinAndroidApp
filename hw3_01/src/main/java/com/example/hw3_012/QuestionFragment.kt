package com.example.hw3_012

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.navigation.Navigation

/**
 * A simple [Fragment] subclass.
 * Use the [QuestionFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class QuestionFragment : Fragment() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val questionLists=listOf<Button>(
            view.findViewById(R.id.questionButton1),
            view.findViewById(R.id.questionButton2),
            view.findViewById(R.id.questionButton3)
        )
        questionLists.forEach{ button ->
            val fragmentBundle = Bundle()
            when (button){
                questionLists[0] -> {
                    fragmentBundle.putInt("QUESTIONS_ID",0)
                }
                questionLists[1] -> {
                    fragmentBundle.putInt("QUESTIONS_ID", 1)
                }
                questionLists[2] -> {
                    fragmentBundle.putInt("QUESTIONS_ID",2)
                }
            }
            button.setOnClickListener(Navigation.createNavigateOnClickListener(R.id.question_action,fragmentBundle))
        }

        super.onViewCreated(view, savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_question, container, false)
    }
}