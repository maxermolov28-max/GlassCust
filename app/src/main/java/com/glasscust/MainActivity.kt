package com.glasscust

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {

        private val bg = Color.rgb(7, 7, 13)
            private val purple = Color.rgb(157, 105, 255)
                private var selectedCategory = "Все"
                    private var searchText = ""

                        private val apps = listOf(
                                    App("Telegram", "Мессенджер", "Общение и каналы"),
                                            App("Spotify", "Музыка", "Музыкальная платформа"),
                                                    App("Firefox", "Браузеры", "Открытый браузер"),
                                                            App("VLC", "Мультимедиа", "Видео и аудио"),
                                                                    App("Proton Mail", "Инструменты", "Защищённая почта"),
                                                                            App("NewPipe", "Мультимедиа", "Открытый видеоплеер")
                        )

                            data class App(
                                        val name: String,
                                                val category: String,
                                                        val description: String
                            )

                                private lateinit var list: LinearLayout
                                    private lateinit var search: EditText

                                        override fun onCreate(savedInstanceState: Bundle?) {
                                                    super.onCreate(savedInstanceState)
                                                            window.statusBarColor = bg
                                                                    window.navigationBarColor = bg
                                                                            window.decorView.systemUiVisibility = 0
                                                                                    buildUI()
                                        }
                                        }
                        )
}

    private fun buildUI() {
                val root = LinearLayout(this).apply {
                                orientation = LinearLayout.VERTICAL
                                            setPadding(20, 18, 20, 12)
                                                        setBackgroundColor(bg)
                }
                
                        val scroll = ScrollView(this)
                                val content = LinearLayout(this).apply {
                                                orientation = LinearLayout.VERTICAL
                                }
                                
                                        val header = LinearLayout(this).apply {
                                                        gravity = Gravity.CENTER_VERTICAL
                                        }
                                        
                                                val logo = TextView(this).apply {
                                                                text = "G"
                                                                            textSize = 28f
                                                                                        setTextColor(purple)
                                                                                                    typeface = Typeface.DEFAULT_BOLD
                                                }
                                                
                                                        val title = TextView(this).apply {
                                                                        text = "GlassCust"
                                                                                    textSize = 24f
                                                                                                setTextColor(Color.WHITE)
                                                                                                            typeface = Typeface.DEFAULT_BOLD
                                                                                                                        setPadding(10, 0, 0, 0)
                                                        }
                                                        
                                                                header.addView(logo)
                                                                        header.addView(title)
                                                                                content.addView(header)
                                                                                
                                                                                        val subtitle = TextView(this).apply {
                                                                                                        text = "Твой мир приложений."
                                                                                                                    textSize = 14f
                                                                                                                                setTextColor(Color.LTGRAY)
                                                                                                                                            setPadding(0, 5, 0, 20)
                                                                                        }
                                                                                                content.addView(subtitle)
                                                                                                
                                                                                                        search = EditText(this).apply {
                                                                                                                        hint = "Поиск приложений..."
                                                                                                                                    setHintTextColor(Color.GRAY)
                                                                                                                                                setTextColor(Color.WHITE)
                                                                                                                                                            textSize = 15f
                                                                                                                                                                        singleLine = true
                                                                                                                                                                                    setPadding(16, 12, 16, 12)
                                                                                                                                                                                                background = panel()
                                                                                                        }
                                                                                                                val feature = TextView(this).apply {
                                                                                                                                text = "NIGHT GLASS\n\nОткрывай новые приложения.\nИзучай интересные проекты."
                                                                                                                                            textSize = 17f
                                                                                                                                                        setTextColor(Color.WHITE)
                                                                                                                                                                    setPadding(20, 24, 20, 24)
                                                                                                                                                                                background = GradientDrawable(
                                                                                                                                                                                                    GradientDrawable.Orientation.TL_BR,
                                                                                                                                                                                                                    intArrayOf(
                                                                                                                                                                                                                                            Color.rgb(57, 35, 91),
                                                                                                                                                                                                                                                                Color.rgb(22, 18, 38),
                                                                                                                                                                                                                                                                                    Color.rgb(13, 13, 22)
                                                                                                                                                                                                                    )
                                                                                                                                                                                ).apply {
                                                                                                                                                                                                    cornerRadius = 28f
                                                                                                                                                                                                                    setStroke(1, Color.rgb(100, 76, 145))
                                                                                                                                                                                }
                                                                                                                }

                                                                                                                        val featureParams = LinearLayout.LayoutParams(
                                                                                                                                        ViewGroup.LayoutParams.MATCH_PARENT, 175
                                                                                                                        )
                                                                                                                                featureParams.setMargins(0, 20, 0, 24)
                                                                                                                                        content.addView(feature, featureParams)

                                                                                                                                                val categoryTitle = TextView(this).apply {
                                                                                                                                                                text = "Категории"
                                                                                                                                                                            textSize = 20f
                                                                                                                                                                                        setTextColor(Color.WHITE)
                                                                                                                                                                                                    typeface = Typeface.DEFAULT_BOLD
                                                                                                                                                }
                                                                                                                                                        content.addView(categoryTitle)

                                                                                                                                                                val categories = listOf(
                                                                                                                                                                                "Все", "Мессенджеры", "Музыка",
                                                                                                                                                                                            "Браузеры", "Мультимедиа", "Инструменты"
                                                                                                                                                                )

                                                                                                                                                                        val categoryRow = LinearLayout(this).apply {
                                                                                                                                                                                        orientation = LinearLayout.HORIZONTAL
                                                                                                                                                                                                    setPadding(0, 12, 0, 20)
                                                                                                                                                                        }

                                                                                                                                                                                categories.forEach { category ->
                                                                                                                                                                                            val chip = TextView(this).apply {
                                                                                                                                                                                                                text = category
                                                                                                                                                                                                                                textSize = 12f
                                                                                                                                                                                                                                                setTextColor(Color.WHITE)
                                                                                                                                                                                                                                                                setPadding(14, 10, 14, 10)
                                                                                                                                                                                                                                                                                background = panel()
                                                                                                                                                                                                                                                                                                setOnClickListener {
                                                                                                                                                                                                                                                                                                                        selectedCategory = category
                                                                                                                                                                                                                                                                                                                                            renderApps()
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                            }

                                                                                                                                                                                                        val params = LinearLayout.LayoutParams(
                                                                                                                                                                                                                            ViewGroup.LayoutParams.WRAP_CONTENT,
                                                                                                                                                                                                                                            ViewGroup.LayoutParams.WRAP_CONTENT
                                                                                                                                                                                                        )
                                                                                                                                                                                                                    params.setMargins(0, 0, 8, 0)
                                                                                                                                                                                                                                categoryRow.addView(chip, params)
                                                                                                                                                                                }

                                                                                                                                                                                        content.addView(categoryRow)
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                }
                                                                                                                                                                                                                    )
                                                                                                                                                                                )
                                                                                                                }
                val appsTitle = TextView(this).apply {
                                text = "Популярные приложения"
                                            textSize = 20f
                                                        setTextColor(Color.WHITE)
                                                                    typeface = Typeface.DEFAULT_BOLD
                                                                                setPadding(0, 0, 0, 12)
                }
                        content.addView(appsTitle)

                                list = LinearLayout(this).apply {
                                                orientation = LinearLayout.VERTICAL
                                }
                                        content.addView(list)

                                                search.addTextChangedListener(object :
                                                            android.text.TextWatcher {
                                                                            override fun beforeTextChanged(
                                                                                                s: CharSequence?, start: Int,
                                                                                                                count: Int, after: Int
                                                                            ) {}

                                                                                        override fun onTextChanged(
                                                                                                            s: CharSequence?, start: Int,
                                                                                                                            before: Int, count: Int
                                                                                        ) {
                                                                                                            searchText = s.toString()
                                                                                                                            renderApps()
                                                                                        }

                                                                                                    override fun afterTextChanged(
                                                                                                                        s: android.text.Editable?
                                                                                                    ) {}
                                                            })

                                                                    renderApps()
                                                                            scroll.addView(content)
                                                                                    root.addView(
                                                                                                    scroll,
                                                                                                                LinearLayout.LayoutParams(
                                                                                                                                    ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f
                                                                                                                )
                                                                                    )

                                                                                            val bottom = TextView(this).apply {
                                                                                                            text = "⌂     Каталог          ◇     Избранное          ○"
                                                                                                                        textSize = 14f
                                                                                                                                    gravity = Gravity.CENTER
                                                                                                                                                setTextColor(Color.LTGRAY)
                                                                                                                                                            setPadding(0, 18, 0, 12)
                                                                                            }
                                                                                                    root.addView(bottom)
                                                                                                            setContentView(root)
                                                                                                                }xtSize
                                                                            ))xtSize
                }                                                                                              
                    private fun renderApps() {
        list.removeAllViews()

        val filtered = apps.filter {
            val categoryMatches =
                selectedCategory == "Все" ||
                it.category == selectedCategory.removeSuffix("ы") ||
                it.category == selectedCategory

            val searchMatches =
                it.name.contains(searchText, true) ||
                it.description.contains(searchText, true)

            categoryMatches && searchMatches
        }

        filtered.forEach { app ->
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(18, 16, 18, 16)
                background = panel()
                setOnClickListener {
                    android.app.AlertDialog.Builder(this@MainActivity)
                        .setTitle(app.name)
                        .setMessage(
                            "${app.description}\n\nЭто демонстрационный каталог. Загрузка пока не подключена."
                        )
                        .setPositiveButton("Понятно", null)
                        .show()
                }
            }

            val name = TextView(this).apply {
                text = app.name
                textSize = 18f
                setTextColor(Color.WHITE)
                typeface = Typeface.DEFAULT_BOLD
            }

            val description = TextView(this).apply {
                text = "${app.category} • ${app.description}"
                textSize = 13f
                setTextColor(Color.LTGRAY)
                setPadding(0, 6, 0, 0)
            }

            card.addView(name)
            card.addView(description)

            val params = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            params.setMargins(0, 0, 0, 12)
            list.addView(card, params)
        }
    }

    private fun panel(): GradientDrawable {
        return GradientDrawable().apply {
            setColor(Color.rgb(24, 22, 34))
            cornerRadius = 22f
            setStroke(1, Color.rgb(65, 54, 86))
        }
    }

    private fun matchWidth(): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
    }
}