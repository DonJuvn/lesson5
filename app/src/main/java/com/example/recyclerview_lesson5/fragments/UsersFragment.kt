package com.example.recyclerview_lesson5.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerview_lesson5.R
import com.example.recyclerview_lesson5.adapters.UserAdapter
import com.example.recyclerview_lesson5.dialogs.ItemDetailDialog
import com.example.recyclerview_lesson5.models.User

class UsersFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: UserAdapter
    private val users = mutableListOf<User>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_users, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.recyclerView)
        setupRecyclerView()
        loadUsers()
    }

    private fun setupRecyclerView() {
        adapter = UserAdapter(users) { user ->
            showDetailDialog(user)
        }
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
    }

    private fun loadUsers() {
        users.clear()
        users.addAll(
            listOf(
                User(1, "Иван Иванов", "Старший разработчик с опытом работы 5+ лет"),
                User(2, "Мария Петрова", "UX/UI дизайнер, специалист по мобильным интерфейсам"),
                User(3, "Алексей Сидоров", "Backend разработчик, эксперт по микросервисам"),
                User(4, "Елена Смирнова", "Project Manager с сертификацией Scrum Master"),
                User(5, "Дмитрий Козлов", "DevOps инженер, специалист по AWS и Kubernetes"),
                User(6, "Анна Волкова", "QA Engineer, автоматизация тестирования"),
                User(7, "Сергей Морозов", "Data Scientist, специалист по ML моделям"),
                User(8, "Ольга Новикова", "Frontend разработчик, React и Vue.js эксперт"),
                User(9, "Павел Соколов", "Full Stack разработчик на JavaScript"),
                User(10, "Наталья Лебедева", "Технический писатель и документалист")
            )
        )
        adapter.updateData(users)
    }

    private fun showDetailDialog(user: User) {
        val dialog = ItemDetailDialog.newInstance(
            user.id,
            user.title,
            user.description,
            "User"
        )
        dialog.show(parentFragmentManager, "UserDetailDialog")
    }
}