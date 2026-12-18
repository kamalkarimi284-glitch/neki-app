package com.example.data

object LibraryCatalog {

    val filterCategories = listOf(
        "All",
        "Nahjul Balagha",
        "Hadith",
        "Ahlul Bayt",
        "History",
        "Beliefs",
        "Fiqh"
    )

    val languageOptions = listOf(
        "All",
        "Arabic",
        "Urdu",
        "English"
    )

    val categoryDetails = listOf(
        CategoryInfo(
            name = "Nahjul Balagha",
            subtitle = "Sermons, letters, and aphorisms attributed to Imam Ali (AS).",
            iconType = BookIconType.MENU_BOOK
        ),
        CategoryInfo(
            name = "Hadith",
            subtitle = "Classical Twelver Shia narration collections and references.",
            iconType = BookIconType.AUTO_STORIES
        ),
        CategoryInfo(
            name = "Ahlul Bayt",
            subtitle = "Biographies, ethics, and spiritual heritage of the Household.",
            iconType = BookIconType.FAVORITE
        ),
        CategoryInfo(
            name = "History",
            subtitle = "Verified historical narratives and pivotal eras of Islam.",
            iconType = BookIconType.HISTORY_EDU
        ),
        CategoryInfo(
            name = "Beliefs",
            subtitle = "Foundational principles of Islamic theology and reasoning.",
            iconType = BookIconType.LIGHTBULB
        ),
        CategoryInfo(
            name = "Fiqh",
            subtitle = "Structured Islamic jurisprudence and practical guidance.",
            iconType = BookIconType.BALANCE
        )
    )

    val books = listOf(
        Book(
            id = "nahjul_balagha",
            title = "Nahjul Balagha",
            author = "Attributed compilation: Sharif al-Radi",
            category = "Nahjul Balagha",
            language = "Arabic",
            iconType = BookIconType.MENU_BOOK,
            description = "A collection of sermons, letters and sayings attributed to Imam Ali (AS). Compiled in the 4th century AH by al-Sharif al-Radi, it remains a foundational monument of Arabic eloquence, governance, ethics, and spiritual reflection.",
            editionNote = "Study overview · Consult a verified Arabic/English scholarly edition for complete chains and commentary.",
            accentStyle = 0,
            chapters = listOf(
                BookChapter(
                    number = 1,
                    title = "Introduction to the Peak of Eloquence",
                    subtitle = "Structure of the Compilation",
                    arabicHeader = "نَهْجُ الْبَلَاغَةِ",
                    bodyParagraphs = listOf(
                        "Nahjul Balagha brings together three distinct literary forms: eloquent sermons delivered on public occasions, reflective letters addressed to governors and companions, and concise sayings rich with ethical insight.",
                        "Compiled by Sayyid al-Sharif al-Radi (d. 406 AH), the work was gathered for its extraordinary rhetorical beauty and spiritual depth. Students of classical Islamic thought return to it across centuries for counsel on justice, humility, patience, and self-mastery.",
                        "Readers approaching the text are encouraged to study alongside reliable commentaries and cross-referenced editions that document historical context and transmission."
                    ),
                    referenceNote = "Overview · Literary & Thematic Guide"
                ),
                BookChapter(
                    number = 2,
                    title = "On Mercy and Justice in Governance",
                    subtitle = "Reflections from the Letter to Malik al-Ashtar",
                    arabicHeader = "أَمَّا بَعْدُ، فَإِنَّهُمَا صِنْفَانِ",
                    bodyParagraphs = listOf(
                        "One of the most celebrated passages in Nahjul Balagha counsels a newly appointed governor to treat every person with mercy, fairness, and dignity—recognizing people as either siblings in faith or equals in creation.",
                        "The letter emphasizes that true leadership requires listening to ordinary citizens, guarding against arrogance, upholding impartial justice, and keeping one's inner conscience accountable before God.",
                        "Its enduring message speaks directly to ethical responsibility in every era: power is a trust entrusted to protect the vulnerable rather than a privilege for personal gain."
                    ),
                    referenceNote = "Theme inspired by Letter 53 · Verify wording in printed edition"
                ),
                BookChapter(
                    number = 3,
                    title = "Selected Short Sayings",
                    subtitle = "Wisdom for Daily Self-Reflection",
                    arabicHeader = "قِيمَةُ كُلِّ امْرِئٍ مَا يُحْسِنُهُ",
                    bodyParagraphs = listOf(
                        "A person's true worth lies in what they do well and the excellence they cultivate in character, knowledge, and service.",
                        "Silence often guards dignity better than hasty speech, and patience paired with thoughtful restraint turns hardship into quiet strength.",
                        "Begin each day by examining your own intentions before judging the shortcomings of others."
                    ),
                    referenceNote = "Thematic summary · Consult Saying 81 and nearby aphorisms"
                )
            )
        ),
        Book(
            id = "al_kafi",
            title = "Al-Kafi",
            author = "Muhammad ibn Yaqub al-Kulayni",
            category = "Hadith",
            language = "Arabic",
            iconType = BookIconType.AUTO_STORIES,
            description = "A major collection of Twelver Shia hadith compiled by Shaykh Muhammad ibn Yaqub al-Kulayni (d. 329 AH). Organized into Usul (foundational beliefs and ethics), Furu' (practical law), and Rawdah (miscellaneous sermons and narratives), it should always be studied with scholarly references.",
            editionNote = "Study overview · Always verify narration chains (isnad) with a reliable scholarly commentary.",
            accentStyle = 1,
            chapters = listOf(
                BookChapter(
                    number = 1,
                    title = "The Architecture of Al-Kafi",
                    subtitle = "Usul, Furu', and Rawdah",
                    arabicHeader = "كِتَابُ الْكَافِي",
                    bodyParagraphs = listOf(
                        "Al-Kafi is traditionally divided into three broad sections: Usul al-Kafi explores intellect, knowledge, monotheism, prophethood, imamate, and supplication; Furu' al-Kafi arranges narrations on worship and daily conduct; and Rawdat al-Kafi gathers sermons, letters, and moral accounts.",
                        "Opening the work with the Book of Intellect and Ignorance signals the centrality of reasoned understanding and sincere inquiry in spiritual life.",
                        "Because hadith scholarship examines every chain of transmission carefully, readers should consult authoritative commentaries rather than treating individual narrations in isolation."
                    ),
                    referenceNote = "Overview · Traditional Three-Part Structure"
                ),
                BookChapter(
                    number = 2,
                    title = "On the Virtue of Seeking Knowledge",
                    subtitle = "Insights from Kitab Fadl al-Ilm",
                    arabicHeader = "طَلَبُ الْعِلْمِ فَرِيضَةٌ",
                    bodyParagraphs = listOf(
                        "Knowledge is portrayed in classical narrations as a luminous trust that elevates humility, nurtures compassion, and guides action toward lasting benefit.",
                        "The sincere seeker pairs study with practice, ensuring that learning softens the heart instead of fueling pride or contention.",
                        "Reflection and honest questioning are treated as vital companions on the path of wisdom."
                    ),
                    referenceNote = "Theme from Usul al-Kafi, Book of the Virtue of Knowledge"
                ),
                BookChapter(
                    number = 3,
                    title = "Character and Inner Composure",
                    subtitle = "Notes from Kitab al-Iman wa al-Kufr",
                    arabicHeader = "حُسْنُ الْخُلُقِ نِصْفُ الدِّينِ",
                    bodyParagraphs = listOf(
                        "Good character is described across numerous reports as a cornerstone of sincere faith: gentleness in speech, loyalty to promises, forgiveness when capable of anger, and generosity toward neighbors.",
                        "Spiritual growth is measured not solely by outward ritual, but by consistency of honesty, patience, and kindness when interacting with others.",
                        "Readers are invited to pair every reading session with one small, practical commitment to better conduct."
                    ),
                    referenceNote = "Theme from Usul al-Kafi, Book of Faith and Ethics"
                )
            )
        ),
        Book(
            id = "islamic_history",
            title = "Islamic History",
            author = "Library collection",
            category = "History",
            language = "Urdu",
            iconType = BookIconType.HISTORY_EDU,
            description = "A curated category guide for verified Islamic history books covering the early community in Mecca and Medina, scholarly centers of learning, and the preservation of knowledge across generations.",
            editionNote = "Curated reading guide · Cross-check dates and accounts with peer-reviewed historical sources.",
            accentStyle = 2,
            chapters = listOf(
                BookChapter(
                    number = 1,
                    title = "Reading History with Critical Care",
                    subtitle = "Principles of Historical Study",
                    arabicHeader = "تَارِيخُ الْإِسْلَامِ وَالْعِبَرُ",
                    bodyParagraphs = listOf(
                        "Islamic historiography values source verification, awareness of context, and distinguishing between primary chronicles and later interpretations.",
                        "Studying history thoughtfully allows readers to appreciate how communities navigated adversity through courage, scholarship, and ethical steadfastness.",
                        "When comparing accounts from different centuries, always note the author's timeframe, methodology, and cited witnesses."
                    ),
                    referenceNote = "Study Guide · Historical Methodology"
                ),
                BookChapter(
                    number = 2,
                    title = "Centers of Learning & Preservation",
                    subtitle = "Libraries, Scholars, and Manuscripts",
                    arabicHeader = "مَجَالِسُ الْعِلْمِ وَالْحِكْمَةِ",
                    bodyParagraphs = listOf(
                        "From Medina and Kufa to Baghdad, Qom, Najaf, and Isfahan, generations of scholars dedicated their lives to copying manuscripts, debating jurisprudence, and preserving poetry, medicine, astronomy, and theology.",
                        "These thriving circles of knowledge relied on mentorship, careful note-taking, and hospitality toward traveling students seeking reliable texts.",
                        "This digital library honors that enduring tradition by making study resources calm, organized, and accessible to all."
                    ),
                    referenceNote = "Curated Essay · Heritage of Scholarship"
                )
            )
        ),
        Book(
            id = "ahlul_bayt",
            title = "Ahlul Bayt",
            author = "Library collection",
            category = "Ahlul Bayt",
            language = "Urdu",
            iconType = BookIconType.FAVORITE,
            description = "Books and study notes about the life, spiritual legacy, and ethical teachings of the Ahlul Bayt (AS)—emphasizing mercy, truthfulness, perseverance, devotion, and service to humanity.",
            editionNote = "Curated collection overview · Urdu & English bilingual reading guide.",
            accentStyle = 0,
            chapters = listOf(
                BookChapter(
                    number = 1,
                    title = "Living Examples of Mercy and Integrity",
                    subtitle = "Foundational Teachings of the Household",
                    arabicHeader = "أَهْلُ الْبَيْتِ عَلَيْهِمُ السَّلَامُ",
                    bodyParagraphs = listOf(
                        "Across generations, admirers and students of the Ahlul Bayt (AS) have looked to their lives as living portraits of prophetic mercy, unshakeable truthfulness, and steadfastness under trial.",
                        "Their teachings repeatedly remind believers that devotion is inseparable from honesty in trade, gentleness toward family, care for the needy, and moral courage.",
                        "Studying their biographies invites quiet reflection on how timeless virtues can shape everyday choices."
                    ),
                    referenceNote = "Curated Overview · Ethical Legacy"
                ),
                BookChapter(
                    number = 2,
                    title = "The Culture of Gratitude and Supplication",
                    subtitle = "Spiritual Reflection in Daily Life",
                    arabicHeader = "الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ",
                    bodyParagraphs = listOf(
                        "Classical collections of supplication preserved from the Ahlul Bayt (AS) weave deep humility together with gratitude, self-examination, and concern for the wider community.",
                        "Rather than hurried requests, these prayers teach the heart to recognize blessing in adversity, seek wisdom before judgment, and hold hope with dignity.",
                        "Reading slowly—even a single paragraph each evening—nurtures stillness and clarity."
                    ),
                    referenceNote = "Reflection · Traditions of Supplication"
                )
            )
        ),
        Book(
            id = "islamic_beliefs",
            title = "Islamic Beliefs",
            author = "Library collection",
            category = "Beliefs",
            language = "Urdu",
            iconType = BookIconType.LIGHTBULB,
            description = "A collection of books and study primers exploring Islamic beliefs and theology (Aqidah & Kalam), including monotheism, divine justice, prophethood, guidance, and the hereafter.",
            editionNote = "Foundational primer · Study with structured theological texts for deeper analysis.",
            accentStyle = 1,
            chapters = listOf(
                BookChapter(
                    number = 1,
                    title = "Five Foundational Principles",
                    subtitle = "An Overview of Usul al-Din",
                    arabicHeader = "أُصُولُ الدِّينِ",
                    bodyParagraphs = listOf(
                        "Classical Twelver Shia theology highlights five core pillars of reasoned conviction: Tawhid (Divine Oneness), Adl (Divine Justice), Nubuwwah (Prophethood), Imamah (Spiritual Guidance), and Ma'ad (the Hereafter).",
                        "Because these foundations are matters of personal understanding, learners are encouraged to reflect sincerely, ask honest questions, and build conviction through sound reasoning rather than blind imitation.",
                        "Each principle shapes how a believer views the cosmos, moral accountability, and human purpose."
                    ),
                    referenceNote = "Primer · Usul al-Din Overview"
                ),
                BookChapter(
                    number = 2,
                    title = "Harmony of Faith and Reason",
                    subtitle = "Reflection as an Act of Worship",
                    arabicHeader = "تَفَكُّرُ سَاعَةٍ خَيْرٌ مِنْ عِبَادَةِ سَنَةٍ",
                    bodyParagraphs = listOf(
                        "Islamic theology treats sound reason and authentic revelation as harmonious guides pointing toward truth.",
                        "Contemplating the order of the natural world, the demands of conscience, and the lessons of human history deepens both intellectual humility and spiritual gratitude.",
                        "True belief brings inner tranquility, open-minded patience, and steady moral responsibility."
                    ),
                    referenceNote = "Thematic Essay · Theology & Inquiry"
                )
            )
        ),
        Book(
            id = "fiqh_library",
            title = "Fiqh Library",
            author = "Library collection",
            category = "Fiqh",
            language = "Urdu",
            iconType = BookIconType.BALANCE,
            description = "A collection of Islamic jurisprudence resources introducing how practical rulings are thoughtfully derived to guide worship, family life, ethics, and fair transactions.",
            editionNote = "Educational overview · For personal religious rulings, always consult your chosen qualified marja'.",
            accentStyle = 2,
            chapters = listOf(
                BookChapter(
                    number = 1,
                    title = "Purpose of Islamic Jurisprudence",
                    subtitle = "Understanding Fiqh in Everyday Life",
                    arabicHeader = "الْفِقْهُ فِي الدِّينِ",
                    bodyParagraphs = listOf(
                        "In classical usage, fiqh means deep, thoughtful understanding. Islamic jurisprudence organizes practical guidance covering worship (ibadat) as well as interpersonal responsibilities and fair dealings (mu'amalat).",
                        "Its overarching aim is to protect human dignity, preserve fairness, cultivate mindfulness of God, and bring harmony between spiritual devotion and social ethics.",
                        "Because scholars carefully review primary sources and changing circumstances, readers seeking specific personal rulings should always refer to current verified treatises."
                    ),
                    referenceNote = "Educational Guide · Introductory Overview"
                ),
                BookChapter(
                    number = 2,
                    title = "Worship, Balance, and Responsibility",
                    subtitle = "Key Areas of Study",
                    arabicHeader = "وَمَا أُمِرُوا إِلَّا لِيَعْبُدُوا اللَّهَ",
                    bodyParagraphs = listOf(
                        "Practical manuals generally begin with purification and daily prayer, move to fasting, charity, and pilgrimage, and then address contracts, trusts, inheritance, and community duties.",
                        "This sequence underscores an enduring balance: inner clarity in worship is designed to strengthen honesty, generosity, and fairness throughout the rest of life.",
                        "Approach legal studies calmly, focusing on both accuracy and compassion."
                    ),
                    referenceNote = "Study Map · Practical Jurisprudence"
                )
            )
        )
    )

    val dailyWisdomList = listOf(
        DailyWisdom(
            arabic = "قِيمَةُ كُلِّ امْرِئٍ مَا يُحْسِنُهُ",
            translation = "The worth of every person lies in what they excel at and do with sincerity.",
            source = "Nahjul Balagha · Saying 81",
            reflection = "Focus today on mastering one worthy habit or act of quiet service."
        ),
        DailyWisdom(
            arabic = "الْعِلْمُ خَيْرٌ مِنَ الْمَالِ",
            translation = "Knowledge is better than wealth: knowledge guards you, while you must guard wealth.",
            source = "Attributed to Imam Ali (AS)",
            reflection = "Every moment spent reflecting on verified knowledge enriches what cannot be lost."
        ),
        DailyWisdom(
            arabic = "خَالِطُوا النَّاسَ مُخَالَطَةً إِنْ مِتُّمْ مَعَهَا بَكَوْا عَلَيْكُمْ",
            translation = "Live among people in such a manner that if you pass away they weep for you, and if you live they long for your company.",
            source = "Nahjul Balagha · Saying 10",
            reflection = "Let gentleness, fairness, and dependability define every conversation."
        )
    )

    fun bookById(id: String): Book? = books.firstOrNull { it.id == id }
}
