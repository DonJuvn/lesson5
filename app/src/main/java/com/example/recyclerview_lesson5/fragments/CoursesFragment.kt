package com.example.recyclerview_lesson5.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerview_lesson5.R
import com.example.recyclerview_lesson5.adapters.CourseAdapter
import com.example.recyclerview_lesson5.dialogs.ItemDetailDialog
import com.example.recyclerview_lesson5.models.Course

class CoursesFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CourseAdapter
    private val courses = mutableListOf<Course>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_courses, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.recyclerView)
        setupRecyclerView()
        loadCourses()
    }

    private fun setupRecyclerView() {
        adapter = CourseAdapter(courses) { course ->
            showDetailDialog(course)
        }
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
    }

    private fun loadCourses() {
        courses.clear()
        courses.addAll(
            listOf(
                Course(1, "Основы программирования", "Изучение базовых концепций программирования на Python"),
                Course(2, "Android разработка", "Создание мобильных приложений на Kotlin"),
                Course(3, "Веб-дизайн", "Основы HTML, CSS и современного веб-дизайна"),
                Course(4, "Машинное обучение", "Введение в ML и нейронные сети"),
                Course(5, "Базы данных SQL", "Работа с реляционными базами данных"),
                Course(6, "JavaScript для начинающих", "Современный JavaScript и веб-разработка"),
                Course(7, "UI/UX Дизайн", "Принципы создания пользовательских интерфейсов"),
                Course(8, "Docker и контейнеризация", "Управление контейнерами и оркестрация"),
                Course(9, "Git и GitHub", "Система контроля версий для разработчиков"),
                Course(10, "Тестирование ПО", "Автоматизированное тестирование приложений")
            )
        )
        adapter.updateData(courses)
    }

    private fun showDetailDialog(course: Course) {
        val dialog = ItemDetailDialog.newInstance(
            course.id,
            course.title,
            course.description,
            "Course"
        )
        dialog.show(parentFragmentManager, "CourseDetailDialog")
    }
}