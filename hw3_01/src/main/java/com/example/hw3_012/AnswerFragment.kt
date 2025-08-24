package com.example.hw3_012

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

/**
 * A simple [Fragment] subclass.
 * Use the [AnswerFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class AnswerFragment : Fragment() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_answer, container, false)
    }

    fun setQuestion(questionsId: Int){
        val title=view?.findViewById<TextView>(R.id.answer_title)
        val buttonList=listOf<Button?>(
            view?.findViewById(R.id.answer_mercury),
            view?.findViewById(R.id.answer_venus),
            view?.findViewById(R.id.answer_earth),
            view?.findViewById(R.id.answer_mars),
            view?.findViewById(R.id.answer_jupiter),
            view?.findViewById(R.id.answer_saturn),
            view?.findViewById(R.id.answer_uranus),
            view?.findViewById(R.id.answer_neptune)

        )

        val result=view?.findViewById<TextView>(R.id.answer_result)

        when(questionsId){
            0->{
                title?.setText(R.string.q1)
                buttonList.forEach{
                    if(it==buttonList[4]){
                        buttonList[4]?.setOnClickListener {
                            result?.setText(R.string.jupiter_answer)
                        }
                    }else{
                        it?.setOnClickListener {
                            result?.setText(R.string.fail)
                        }
                    }
                }
            }
            1->{
                title?.setText(R.string.q2)
                buttonList.forEach{
                    if(it==buttonList[5]){
                        buttonList[5]?.setOnClickListener {
                            result?.setText(R.string.saturn_answer)
                        }
                    }else{
                        it?.setOnClickListener {
                            result?.setText(R.string.fail)
                        }
                    }
                }
            }
            2->{
                title?.setText(R.string.q3)
                buttonList.forEach{
                    if(it==buttonList[6]){
                        buttonList[6]?.setOnClickListener {
                            result?.setText(R.string.uranus_answer)
                        }
                    }else{
                        it?.setOnClickListener {
                            result?.setText(R.string.fail)
                        }
                    }
                }
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val questionsId = arguments?.getInt(QUESTIONS_ID) ?: 0
        setQuestion(questionsId)
        super.onViewCreated(view, savedInstanceState)
    }

    companion object {
        private const val QUESTIONS_ID = "QUESTIONS_ID"
        fun newInstance(questionsId: Int) = AnswerFragment().apply{
            arguments = Bundle().apply {
                putInt(QUESTIONS_ID,questionsId)
            }
        }
    }
}