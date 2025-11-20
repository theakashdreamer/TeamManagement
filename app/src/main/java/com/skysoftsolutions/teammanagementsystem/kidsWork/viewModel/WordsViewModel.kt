package com.skysoftsolutions.teammanagementsystem.kidswords.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.skysoftsolutions.teammanagementsystem.kidsWork.model.BilingualWord
import com.skysoftsolutions.teammanagementsystem.kidsWork.model.WordCategory

class WordsViewModel : ViewModel() {

    // All words by category
    private val allWordsByCategory: Map<WordCategory, List<BilingualWord>> = mapOf(
        WordCategory.ANIMALS to listOf(
            BilingualWord(1, "Ant", "चींटी", "https://cdn.pixabay.com/photo/2017/02/13/17/27/ant-2063055_640.jpg"),
            BilingualWord(2, "Bear", "भालू", "https://cdn.pixabay.com/photo/2020/05/25/17/10/teddy-bear-5219373_640.jpg"),
            BilingualWord(3, "Cat", "बिल्ली", "https://cdn.pixabay.com/photo/2017/07/25/01/22/cat-2536662_640.jpg"),
            BilingualWord(4, "Dog", "कुत्ता", "https://cdn.pixabay.com/photo/2016/12/13/05/15/puppy-1903313_640.jpg"),
            BilingualWord(5, "Elephant", "हाथी", "https://cdn.pixabay.com/photo/2017/10/06/13/42/elephant-2822857_640.jpg"),
            BilingualWord(6, "Fox", "लोमड़ी", "https://cdn.pixabay.com/photo/2020/05/11/12/40/fox-5157894_640.jpg"),
            BilingualWord(7, "Giraffe", "जिराफ", "https://cdn.pixabay.com/photo/2019/07/21/11/28/giraffe-4352535_640.jpg"),
            BilingualWord(8, "Horse", "घोड़ा", "https://cdn.pixabay.com/photo/2016/11/21/12/17/horse-1844838_640.jpg"),
            BilingualWord(9, "Iguana", "इगुआना", "https://cdn.pixabay.com/photo/2017/06/21/15/06/iguana-2427628_640.jpg"),
            BilingualWord(10, "Jaguar", "जैगुआर", "https://cdn.pixabay.com/photo/2023/01/31/05/59/jaguar-7757171_640.jpg"),
            BilingualWord(11, "Kangaroo", "कंगारू", "https://cdn.pixabay.com/photo/2016/11/21/15/10/kangaroo-1845221_640.jpg"),
            BilingualWord(12, "Lion", "शेर", "https://cdn.pixabay.com/photo/2017/10/25/12/33/lion-2888518_640.jpg"),
            BilingualWord(13, "Monkey", "बंदर", "https://cdn.pixabay.com/photo/2017/09/25/13/14/monkey-2785706_640.jpg"),
            BilingualWord(14, "Newt", "न्यूट", "https://cdn.pixabay.com/photo/2017/06/21/15/06/newt-2427629_640.jpg"),
            BilingualWord(15, "Owl", "उल्लू", "https://cdn.pixabay.com/photo/2017/02/07/16/47/owl-2045759_640.jpg"),
            BilingualWord(16, "Penguin", "पेंगुइन", "https://cdn.pixabay.com/photo/2016/11/21/12/15/penguin-1844841_640.jpg"),
            BilingualWord(17, "Quail", "बटेर", "https://cdn.pixabay.com/photo/2017/03/13/22/39/quail-2140679_640.jpg"),
            BilingualWord(18, "Rabbit", "खरगोश", "https://cdn.pixabay.com/photo/2017/04/02/22/36/easter-2197043_640.jpg"),
            BilingualWord(19, "Snake", "साँप", "https://cdn.pixabay.com/photo/2017/06/28/08/50/snake-2450230_640.jpg"),
            BilingualWord(20, "Tiger", "बाघ", "https://cdn.pixabay.com/photo/2017/07/24/19/57/tiger-2535888_640.jpg"),
            BilingualWord(21, "Urchin", "साही", "https://cdn.pixabay.com/photo/2016/11/14/05/21/hedgehog-1822924_640.jpg"),
            BilingualWord(22, "Vulture", "गिद्ध", "https://cdn.pixabay.com/photo/2017/03/13/12/16/vulture-2139377_640.jpg"),
            BilingualWord(23, "Whale", "व्हेल", "https://cdn.pixabay.com/photo/2016/11/14/12/39/whale-1823407_640.jpg"),
            BilingualWord(24, "X-ray Fish", "एक्स-रे फिश", "https://cdn.pixabay.com/photo/2016/12/31/21/22/discus-fish-1943755_640.jpg"),
            BilingualWord(25, "Yak", "याक", "https://cdn.pixabay.com/photo/2020/02/10/17/12/yak-4837293_640.jpg"),
            BilingualWord(26, "Zebra", "ज़ेबरा", "https://cdn.pixabay.com/photo/2017/01/11/15/34/zebra-1971727_640.jpg")
        ),
        WordCategory.FRUITS to listOf(
            BilingualWord(101, "Apple", "सेब", "https://cdn.pixabay.com/photo/2017/09/26/13/42/apple-2788662_640.jpg"),
            BilingualWord(102, "Banana", "केला", "https://cdn.pixabay.com/photo/2017/06/27/22/21/banana-2449019_640.jpg"),
            BilingualWord(103, "Cherry", "चेरी", "https://cdn.pixabay.com/photo/2017/01/27/15/13/cherry-2013467_640.jpg"),
            BilingualWord(104, "Dates", "खजूर", "https://cdn.pixabay.com/photo/2016/03/05/19/30/date-1238339_640.jpg"),
            BilingualWord(105, "Elderberry", "एल्डरबेरी", "https://cdn.pixabay.com/photo/2017/08/02/10/53/elderberry-2571216_640.jpg"),
            BilingualWord(106, "Fig", "अंजीर", "https://cdn.pixabay.com/photo/2017/06/30/22/21/fig-2461001_640.jpg"),
            BilingualWord(107, "Grapes", "अंगूर", "https://cdn.pixabay.com/photo/2017/05/31/17/47/grapes-2361750_640.jpg"),
            BilingualWord(108, "Honeydew", "हनीड्यू", "https://cdn.pixabay.com/photo/2016/03/05/19/30/honeydew-1238340_640.jpg"),
            BilingualWord(109, "Indian Gooseberry", "आंवला", "https://cdn.pixabay.com/photo/2017/10/13/13/42/gooseberry-2847095_640.jpg"),
            BilingualWord(110, "Jackfruit", "कटहल", "https://cdn.pixabay.com/photo/2017/06/02/14/32/jackfruit-2366855_640.jpg"),
            BilingualWord(111, "Kiwi", "कीवी", "https://cdn.pixabay.com/photo/2017/06/02/18/24/kiwi-2367128_640.jpg"),
            BilingualWord(112, "Lemon", "नींबू", "https://cdn.pixabay.com/photo/2017/02/05/12/31/lemons-2039830_640.jpg"),
            BilingualWord(113, "Mango", "आम", "https://cdn.pixabay.com/photo/2016/03/05/22/41/mango-1239347_640.jpg"),
            BilingualWord(114, "Nectarine", "नेक्टरिन", "https://cdn.pixabay.com/photo/2017/06/02/18/24/nectarine-2367129_640.jpg"),
            BilingualWord(115, "Orange", "संतरा", "https://cdn.pixabay.com/photo/2017/01/20/15/06/oranges-1995056_640.jpg"),
            BilingualWord(116, "Papaya", "पपीता", "https://cdn.pixabay.com/photo/2017/06/02/18/24/papaya-2367130_640.jpg"),
            BilingualWord(117, "Quince", "बिही", "https://cdn.pixabay.com/photo/2017/10/13/13/42/quince-2847094_640.jpg"),
            BilingualWord(118, "Raspberry", "रास्पबेरी", "https://cdn.pixabay.com/photo/2017/06/30/22/22/raspberry-2461002_640.jpg"),
            BilingualWord(119, "Strawberry", "स्ट्रॉबेरी", "https://cdn.pixabay.com/photo/2017/01/31/14/26/strawberry-2023406_640.jpg"),
            BilingualWord(120, "Tomato", "टमाटर", "https://cdn.pixabay.com/photo/2016/03/05/19/30/tomato-1238338_640.jpg"),
            BilingualWord(121, "Ugli", "उगली", "https://cdn.pixabay.com/photo/2017/06/02/18/24/fruit-2367131_640.jpg"),
            BilingualWord(122, "Voavanga", "वोवांगा", "https://cdn.pixabay.com/photo/2017/06/02/18/24/tropical-2367132_640.jpg"),
            BilingualWord(123, "Watermelon", "तरबूज", "https://cdn.pixabay.com/photo/2016/03/05/19/30/watermelon-1238337_640.jpg"),
            BilingualWord(124, "Xigua", "जल तरबूज", "https://cdn.pixabay.com/photo/2016/03/05/19/30/watermelon-1238337_640.jpg"),
            BilingualWord(125, "Yuzu", "युज़ू", "https://cdn.pixabay.com/photo/2017/06/02/18/24/citrus-2367133_640.jpg"),
            BilingualWord(126, "Zucchini", "ज़ुकीनी", "https://cdn.pixabay.com/photo/2017/06/02/18/24/zucchini-2367134_640.jpg")
        ),
        WordCategory.COLORS to listOf(
            BilingualWord(201, "Amber", "एम्बर", "https://cdn.pixabay.com/photo/2017/09/12/11/56/amber-2742494_640.jpg"),
            BilingualWord(202, "Blue", "नीला", "https://cdn.pixabay.com/photo/2016/11/29/05/45/blue-1867545_640.jpg"),
            BilingualWord(203, "Crimson", "क्रिमसन", "https://cdn.pixabay.com/photo/2017/08/30/16/18/red-2697597_640.jpg"),
            BilingualWord(204, "Dandelion", "डेंडेलायन", "https://cdn.pixabay.com/photo/2016/11/21/12/13/dandelion-1845147_640.jpg"),
            BilingualWord(205, "Emerald", "पन्ना", "https://cdn.pixabay.com/photo/2017/09/12/11/56/emerald-2742495_640.jpg"),
            BilingualWord(206, "Fuchsia", "फ्यूशिया", "https://cdn.pixabay.com/photo/2017/08/30/16/18/fuchsia-2697598_640.jpg"),
            BilingualWord(207, "Green", "हरा", "https://cdn.pixabay.com/photo/2016/11/29/05/45/green-1867546_640.jpg"),
            BilingualWord(208, "Hazel", "हेज़ल", "https://cdn.pixabay.com/photo/2017/09/12/11/56/hazel-2742496_640.jpg"),
            BilingualWord(209, "Indigo", "इंडिगो", "https://cdn.pixabay.com/photo/2016/11/29/05/45/indigo-1867547_640.jpg"),
            BilingualWord(210, "Jade", "जेड", "https://cdn.pixabay.com/photo/2017/09/12/11/56/jade-2742497_640.jpg"),
            BilingualWord(211, "Khaki", "खाकी", "https://cdn.pixabay.com/photo/2016/11/29/05/45/khaki-1867548_640.jpg"),
            BilingualWord(212, "Lavender", "लैवेंडर", "https://cdn.pixabay.com/photo/2017/08/30/16/18/lavender-2697599_640.jpg"),
            BilingualWord(213, "Magenta", "मैजेंटा", "https://cdn.pixabay.com/photo/2016/11/29/05/45/magenta-1867549_640.jpg"),
            BilingualWord(214, "Navy", "नेवी", "https://cdn.pixabay.com/photo/2016/11/29/05/45/navy-1867550_640.jpg"),
            BilingualWord(215, "Orange", "नारंगी", "https://cdn.pixabay.com/photo/2016/11/29/05/45/orange-1867551_640.jpg"),
            BilingualWord(216, "Pink", "गुलाबी", "https://cdn.pixabay.com/photo/2016/11/29/05/45/pink-1867552_640.jpg"),
            BilingualWord(217, "Quartz", "क्वार्ट्ज", "https://cdn.pixabay.com/photo/2017/09/12/11/56/quartz-2742498_640.jpg"),
            BilingualWord(218, "Red", "लाल", "https://cdn.pixabay.com/photo/2016/11/29/05/45/red-1867553_640.jpg"),
            BilingualWord(219, "Silver", "चांदी", "https://cdn.pixabay.com/photo/2017/09/12/11/56/silver-2742499_640.jpg"),
            BilingualWord(220, "Turquoise", "फ़िरोज़ा", "https://cdn.pixabay.com/photo/2016/11/29/05/45/turquoise-1867554_640.jpg"),
            BilingualWord(221, "Ultramarine", "अल्ट्रामरीन", "https://cdn.pixabay.com/photo/2016/11/29/05/45/blue-1867545_640.jpg"),
            BilingualWord(222, "Violet", "वायलेट", "https://cdn.pixabay.com/photo/2016/11/29/05/45/violet-1867555_640.jpg"),
            BilingualWord(223, "White", "सफेद", "https://cdn.pixabay.com/photo/2016/11/29/05/45/white-1867556_640.jpg"),
            BilingualWord(224, "Xanadu", "ज़ानाडू", "https://cdn.pixabay.com/photo/2016/11/29/05/45/green-1867546_640.jpg"),
            BilingualWord(225, "Yellow", "पीला", "https://cdn.pixabay.com/photo/2016/11/29/05/45/yellow-1867557_640.jpg"),
            BilingualWord(226, "Zaffre", "ज़ैफ़र", "https://cdn.pixabay.com/photo/2016/11/29/05/45/blue-1867545_640.jpg")
        ),
        WordCategory.TOYS to listOf(
            BilingualWord(301, "Airplane", "हवाई जहाज", "https://cdn.pixabay.com/photo/2017/01/11/18/33/airplane-1972675_640.jpg"),
            BilingualWord(302, "Ball", "गेंद", "https://cdn.pixabay.com/photo/2016/11/29/05/45/ball-1867558_640.jpg"),
            BilingualWord(303, "Car", "कार", "https://cdn.pixabay.com/photo/2017/01/11/18/33/car-1972676_640.jpg"),
            BilingualWord(304, "Doll", "गुड़िया", "https://cdn.pixabay.com/photo/2017/01/11/18/33/doll-1972677_640.jpg"),
            BilingualWord(305, "Engine", "इंजन", "https://cdn.pixabay.com/photo/2017/01/11/18/33/train-1972678_640.jpg"),
            BilingualWord(306, "Frisbee", "फ्रिसबी", "https://cdn.pixabay.com/photo/2017/01/11/18/33/frisbee-1972679_640.jpg"),
            BilingualWord(307, "Guitar", "गिटार", "https://cdn.pixabay.com/photo/2017/01/11/18/33/guitar-1972680_640.jpg"),
            BilingualWord(308, "Helicopter", "हेलिकॉप्टर", "https://cdn.pixabay.com/photo/2017/01/11/18/33/helicopter-1972681_640.jpg"),
            BilingualWord(309, "Igloo", "इग्लू", "https://cdn.pixabay.com/photo/2017/01/11/18/33/igloo-1972682_640.jpg"),
            BilingualWord(310, "Jack-in-the-box", "जैक-इन-द-बॉक्स", "https://cdn.pixabay.com/photo/2017/01/11/18/33/jack-in-the-box-1972683_640.jpg"),
            BilingualWord(311, "Kite", "पतंग", "https://cdn.pixabay.com/photo/2017/01/11/18/33/kite-1972684_640.jpg"),
            BilingualWord(312, "Lego", "लेगो", "https://cdn.pixabay.com/photo/2017/01/11/18/33/lego-1972685_640.jpg"),
            BilingualWord(313, "Marble", "मार्बल", "https://cdn.pixabay.com/photo/2017/01/11/18/33/marble-1972686_640.jpg"),
            BilingualWord(314, "Notepad", "नोटपैड", "https://cdn.pixabay.com/photo/2017/01/11/18/33/notepad-1972687_640.jpg"),
            BilingualWord(315, "Octopus", "ऑक्टोपस", "https://cdn.pixabay.com/photo/2017/01/11/18/33/octopus-1972688_640.jpg"),
            BilingualWord(316, "Puzzle", "पज़ल", "https://cdn.pixabay.com/photo/2017/01/11/18/33/puzzle-1972689_640.jpg"),
            BilingualWord(317, "Quoits", "क्वॉइट्स", "https://cdn.pixabay.com/photo/2017/01/11/18/33/quoits-1972690_640.jpg"),
            BilingualWord(318, "Robot", "रोबोट", "https://cdn.pixabay.com/photo/2017/01/11/18/33/robot-1972691_640.jpg"),
            BilingualWord(319, "Swing", "झूला", "https://cdn.pixabay.com/photo/2017/01/11/18/33/swing-1972692_640.jpg"),
            BilingualWord(320, "Train", "ट्रेन", "https://cdn.pixabay.com/photo/2017/01/11/18/33/train-1972693_640.jpg"),
            BilingualWord(321, "Ukulele", "उकुलेले", "https://cdn.pixabay.com/photo/2017/01/11/18/33/ukulele-1972694_640.jpg"),
            BilingualWord(322, "Volleyball", "वॉलीबॉल", "https://cdn.pixabay.com/photo/2017/01/11/18/33/volleyball-1972695_640.jpg"),
            BilingualWord(323, "Whistle", "सीटी", "https://cdn.pixabay.com/photo/2017/01/11/18/33/whistle-1972696_640.jpg"),
            BilingualWord(324, "Xylophone", "जाइलोफोन", "https://cdn.pixabay.com/photo/2017/01/11/18/33/xylophone-1972697_640.jpg"),
            BilingualWord(325, "Yo-yo", "यो-यो", "https://cdn.pixabay.com/photo/2017/01/11/18/33/yo-yo-1972698_640.jpg"),
            BilingualWord(326, "Zoo", "चिड़ियाघर", "https://cdn.pixabay.com/photo/2017/01/11/18/33/zoo-1972699_640.jpg")
        ),
        WordCategory.BODY to listOf(
            BilingualWord(401, "Arm", "बांह", "https://cdn.pixabay.com/photo/2017/01/11/18/33/arm-1972700_640.jpg"),
            BilingualWord(402, "Back", "पीठ", "https://cdn.pixabay.com/photo/2017/01/11/18/33/back-1972701_640.jpg"),
            BilingualWord(403, "Chest", "छाती", "https://cdn.pixabay.com/photo/2017/01/11/18/33/chest-1972702_640.jpg"),
            BilingualWord(404, "Dorsum", "पृष्ठ", "https://cdn.pixabay.com/photo/2017/01/11/18/33/back-1972701_640.jpg"),
            BilingualWord(405, "Ear", "कान", "https://cdn.pixabay.com/photo/2017/01/11/18/33/ear-1972703_640.jpg"),
            BilingualWord(406, "Face", "चेहरा", "https://cdn.pixabay.com/photo/2017/01/11/18/33/face-1972704_640.jpg"),
            BilingualWord(407, "Gums", "मसूड़े", "https://cdn.pixabay.com/photo/2017/01/11/18/33/mouth-1972705_640.jpg"),
            BilingualWord(408, "Hand", "हाथ", "https://cdn.pixabay.com/photo/2017/01/11/18/33/hand-1972706_640.jpg"),
            BilingualWord(409, "Iris", "आइरिस", "https://cdn.pixabay.com/photo/2017/01/11/18/33/eye-1972707_640.jpg"),
            BilingualWord(410, "Jaw", "जबड़ा", "https://cdn.pixabay.com/photo/2017/01/11/18/33/jaw-1972708_640.jpg"),
            BilingualWord(411, "Knee", "घुटना", "https://cdn.pixabay.com/photo/2017/01/11/18/33/knee-1972709_640.jpg"),
            BilingualWord(412, "Leg", "पैर", "https://cdn.pixabay.com/photo/2017/01/11/18/33/leg-1972710_640.jpg"),
            BilingualWord(413, "Mouth", "मुंह", "https://cdn.pixabay.com/photo/2017/01/11/18/33/mouth-1972711_640.jpg"),
            BilingualWord(414, "Nose", "नाक", "https://cdn.pixabay.com/photo/2017/01/11/18/33/nose-1972712_640.jpg"),
            BilingualWord(415, "Organ", "अंग", "https://cdn.pixabay.com/photo/2017/01/11/18/33/heart-1972713_640.jpg"),
            BilingualWord(416, "Palm", "हथेली", "https://cdn.pixabay.com/photo/2017/01/11/18/33/palm-1972714_640.jpg"),
            BilingualWord(417, "Quads", "क्वाड्स", "https://cdn.pixabay.com/photo/2017/01/11/18/33/legs-1972715_640.jpg"),
            BilingualWord(418, "Ribs", "पसली", "https://cdn.pixabay.com/photo/2017/01/11/18/33/ribs-1972716_640.jpg"),
            BilingualWord(419, "Stomach", "पेट", "https://cdn.pixabay.com/photo/2017/01/11/18/33/stomach-1972717_640.jpg"),
            BilingualWord(420, "Teeth", "दांत", "https://cdn.pixabay.com/photo/2017/01/11/18/33/teeth-1972718_640.jpg"),
            BilingualWord(421, "Uvula", "अलिजिह्वा", "https://cdn.pixabay.com/photo/2017/01/11/18/33/throat-1972719_640.jpg"),
            BilingualWord(422, "Vein", "नस", "https://cdn.pixabay.com/photo/2017/01/11/18/33/vein-1972720_640.jpg"),
            BilingualWord(423, "Wrist", "कलाई", "https://cdn.pixabay.com/photo/2017/01/11/18/33/wrist-1972721_640.jpg"),
            BilingualWord(424, "Xiphoid", "तलवार", "https://cdn.pixabay.com/photo/2017/01/11/18/33/chest-1972702_640.jpg"),
            BilingualWord(425, "Yawn", "जम्हाई", "https://cdn.pixabay.com/photo/2017/01/11/18/33/yawn-1972722_640.jpg"),
            BilingualWord(426, "Zygote", "युग्मनज", "https://cdn.pixabay.com/photo/2017/01/11/18/33/cell-1972723_640.jpg")
        )
    )

    private val batchSize = 6
    private var currentBatchStart = 0
    private var currentCategory: WordCategory = WordCategory.ANIMALS
    private var batches: List<List<BilingualWord>> = emptyList()
    private var currentBatchIndex = 0

    private val _currentBatch = MutableLiveData<List<BilingualWord>>()
    val currentBatch: LiveData<List<BilingualWord>> get() = _currentBatch

    private val _allDone = MutableLiveData<Boolean>(false)
    val allDone: LiveData<Boolean> get() = _allDone

    private val _categoryTitle = MutableLiveData<String>()
    val categoryTitle: LiveData<String> get() = _categoryTitle

    // Batch info for swipe navigation
    private val _batchInfo = MutableLiveData<Pair<Int, Int>>()
    val batchInfo: LiveData<Pair<Int, Int>> get() = _batchInfo

    // Track user progress
    private val _userProgress = mutableMapOf<Int, Boolean>()

    init {
        setCategory(WordCategory.ANIMALS)
    }

    fun setCategory(category: WordCategory) {
        currentCategory = category
        _allDone.value = false
        currentBatchStart = 0
        currentBatchIndex = 0
        loadBatches()
        updateBatchInfo()

        _categoryTitle.value = when (category) {
            WordCategory.ANIMALS -> "Animals / जानवर"
            WordCategory.FRUITS -> "Fruits / फल"
            WordCategory.COLORS -> "Colors / रंग"
            WordCategory.TOYS -> "Toys & Things / खिलौने"
            WordCategory.BODY -> "Body Parts / शरीर"
        }
    }

    private fun loadBatches() {
        val allWords = allWordsByCategory[currentCategory] ?: emptyList()
        batches = allWords.chunked(batchSize)
        _currentBatch.value = batches.getOrElse(currentBatchIndex) { emptyList() }
        updateBatchInfo()
    }

    private fun updateBatchInfo() {
        _batchInfo.value = Pair(currentBatchIndex, batches.size)
    }

    fun onWordClicked(word: BilingualWord) {
        if (!word.completed) {
            // Mark as completed in user progress
            _userProgress[word.id] = true

            // Update the word in current batch
            _currentBatch.value = _currentBatch.value?.map {
                if (it.id == word.id) it.copy(completed = true) else it
            }

            // Check if batch is completed
            checkBatchCompleted()
        }
    }

    // New function to mark word completed without auto-batch change
// In your WordsViewModel
    fun markWordCompleted(word: BilingualWord) {
        if (!word.completed) {
            // Mark as completed in user progress
            _userProgress[word.id] = true

            // Update the word in current batch
            _currentBatch.value = _currentBatch.value?.map {
                if (it.id == word.id) it.copy(completed = true) else it
            }

            // Check if batch is completed
            checkBatchCompleted()
        }
    }

    private fun checkBatchCompleted() {
        val batch = _currentBatch.value ?: return
        if (batch.all { it.completed }) {
            // Auto-advance to next batch if all words are completed
            if (hasNextBatch()) {
                loadNextBatch()
            } else {
                _allDone.value = true
            }
        }
    }

    // Batch navigation functions for swipe
    fun loadNextBatch() {
        if (currentBatchIndex < batches.size - 1) {
            currentBatchIndex++
            _currentBatch.value = batches[currentBatchIndex]
            updateBatchInfo()
        }
    }

    fun loadPreviousBatch() {
        if (currentBatchIndex > 0) {
            currentBatchIndex--
            _currentBatch.value = batches[currentBatchIndex]
            updateBatchInfo()
        }
    }

    fun hasNextBatch(): Boolean {
        return currentBatchIndex < batches.size - 1
    }

    fun hasPreviousBatch(): Boolean {
        return currentBatchIndex > 0
    }

    // Force batch refresh
    fun forceBatchRefresh() {
        checkBatchCompleted()
    }
}