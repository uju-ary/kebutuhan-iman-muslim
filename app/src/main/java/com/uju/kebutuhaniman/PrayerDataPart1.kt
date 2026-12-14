package com.uju.kebutuhaniman

val prayersPart1 = listOf(
    // 1. Tidur dan Bangun (4 doa)
    DailyPrayerItem(
        uniqueId = "doa_tidur_sebelum",
        categoryId = "cat_tidur",
        title = "Doa Sebelum Tidur",
        arabic = "بِسْمِكَ اللّٰهُمَّ أَحْيَا وَبِسْمِكَ أَمُوْتُ",
        latin = "Bismikallaahumma ahyaa wa bismika amuut.",
        translation = "Dengan menyebut nama-Mu ya Allah, aku hidup dan dengan menyebut nama-Mu aku mati.",
        source = "HR. Bukhari",
        referenceNumber = "No. 6324",
        hadithGrade = "Sahih",
        whenToRead = "Dibaca saat hendak berbaring tidur dalam keadaan berwudu."
    ),
    DailyPrayerItem(
        uniqueId = "doa_tidur_bangun",
        categoryId = "cat_tidur",
        title = "Doa Bangun Tidur",
        arabic = "اَلْحَمْدُ لِلّٰهِ الَّذِيْ أَحْيَانَا بَعْدَ مَا أَمَاتَنَا وَإِلَيْهِ النُّشُوْرُ",
        latin = "Alhamdulillaahil ladzii ahyaanaa ba'da maa amaatanaa wa ilaihin nusyuur.",
        translation = "Segala puji bagi Allah yang telah menghidupkan kami kembali setelah mematikan kami dan kepada-Nya kami akan dibangkitkan.",
        source = "HR. Bukhari",
        referenceNumber = "No. 6312",
        hadithGrade = "Sahih",
        whenToRead = "Dibaca segera setelah terbangun dari tidur."
    ),
    DailyPrayerItem(
        uniqueId = "doa_tidur_mimpi_baik",
        categoryId = "cat_tidur",
        title = "Doa Mimpi Baik",
        arabic = "اَلْحَمْدُ لِلّٰهِ رَبِّ الْعَالَمِيْنَ",
        latin = "Alhamdulillaahi rabbil 'aalamiin.",
        translation = "Segala puji bagi Allah, Tuhan semesta alam.",
        source = "HR. Bukhari",
        referenceNumber = "No. 6985",
        hadithGrade = "Sahih",
        whenToRead = "Dibaca ketika terbangun setelah mengalami mimpi yang baik dan menyenangkan."
    ),
    DailyPrayerItem(
        uniqueId = "doa_tidur_mimpi_buruk",
        categoryId = "cat_tidur",
        title = "Doa Mimpi Buruk",
        arabic = "أَعُوْذُ بِكَلِمَاتِ اللّٰهِ التَّامَّاتِ مِنْ غَضَبِهِ وَعِقَابِهِ وَشَرِّ عِبَادِهِ وَمِنْ هَمَزَاتِ الشَّيَاطِيْنِ وَأَنْ يَحْضُرُوْنِ",
        latin = "A'uudzu bikalimaatillaahit taammaati min ghadhabihii wa 'iqaabihii wa syarri 'ibaadihii wa min hamazaatisy syayaathiini wa an yahdhuruun.",
        translation = "Aku berlindung dengan kalimat-kalimat Allah yang sempurna dari murka-Nya, siksa-Nya, kejahatan hamba-hamba-Nya, serta dari bisikan setan dan kedatangan mereka kepadaku.",
        source = "HR. Abu Dawud dan Tirmidzi",
        referenceNumber = "Abu Dawud No. 3893, Tirmidzi No. 3528",
        hadithGrade = "Hasan",
        whenToRead = "Dibaca saat terbangun karena mimpi buruk atau rasa terkejut saat tidur, disertai meludah ringan ke kiri 3 kali."
    ),

    // 2. Kamar Mandi dan Pakaian (5 doa)
    DailyPrayerItem(
        uniqueId = "doa_km_masuk",
        categoryId = "cat_mandi",
        title = "Doa Masuk Kamar Mandi",
        arabic = "اَللّٰهُمَّ إِنِّيْ أَعُوْذُ بِكَ مِنَ الْخُبُثِ وَالْخَبَائِثِ",
        latin = "Allaahumma innii a'uudzu bika minal khubutsi wal khabaa'its.",
        translation = "Ya Allah, sesungguhnya aku berlindung kepada-Mu dari godaan setan laki-laki dan setan perempuan.",
        source = "HR. Bukhari dan Muslim",
        referenceNumber = "Bukhari No. 142, Muslim No. 375",
        hadithGrade = "Sahih",
        whenToRead = "Dibaca sebelum melangkahkan kaki kiri masuk ke dalam kamar mandi atau WC."
    ),
    DailyPrayerItem(
        uniqueId = "doa_km_keluar",
        categoryId = "cat_mandi",
        title = "Doa Keluar Kamar Mandi",
        arabic = "غُفْرَانَكَ الْحَمْدُ لِلّٰهِ الَّذِيْ أَذْهَبَ عَنِّى الْأَذَى وَعَافَانِيْ",
        latin = "Ghufraanak. Alhamdulillaahil ladzii adzhaba 'annil adzaa wa 'aafaanii.",
        translation = "Aku memohon ampunan-Mu. Segala puji bagi Allah yang telah menghilangkan kotoran dariku dan menyehatkanku.",
        source = "HR. Abu Dawud dan Ibnu Majah",
        referenceNumber = "Abu Dawud No. 30, Ibnu Majah No. 301",
        hadithGrade = "Sahih (Ghufraanak)",
        whenToRead = "Dibaca setelah melangkahkan kaki kanan keluar dari kamar mandi."
    ),
    DailyPrayerItem(
        uniqueId = "doa_pakaian_memakai",
        categoryId = "cat_mandi",
        title = "Doa Memakai Pakaian",
        arabic = "اَلْحَمْدُ لِلّٰهِ الَّذِيْ كَسَانِيْ هٰذَا وَرَزَقَنِيْهِ مِنْ غَيْرِ حَوْلٍ مِنِّيْ وَلَا قُوَّةٍ",
        latin = "Alhamdulillaahil ladzii kasaanii haadzaa wa razaqaniihi min ghairi haulin minnii wa laa quwwah.",
        translation = "Segala puji bagi Allah yang telah memakaikan pakaian ini kepadaku dan mengaruniakannya kepadaku tanpa daya dan kekuatan dariku.",
        source = "HR. Abu Dawud dan Tirmidzi",
        referenceNumber = "Abu Dawud No. 4023, Tirmidzi No. 3458",
        hadithGrade = "Hasan",
        whenToRead = "Dibaca ketika mengenakan pakaian dimulai dari anggota badan sebelah kanan."
    ),
    DailyPrayerItem(
        uniqueId = "doa_pakaian_melepas",
        categoryId = "cat_mandi",
        title = "Doa Melepas Pakaian",
        arabic = "بِسْمِ اللّٰهِ الَّذِيْ لَا إِلٰهَ إِلَّا هُوَ",
        latin = "Bismillaahil ladzii laa ilaaha illaa huwa.",
        translation = "Dengan menyebut nama Allah yang tiada Tuhan selain Dia.",
        source = "HR. Ibnu Sunni",
        referenceNumber = "Amalul Yaumi wal Lailah No. 274",
        hadithGrade = "",
        whenToRead = "Dibaca saat hendak menanggalkan pakaian."
    ),
    DailyPrayerItem(
        uniqueId = "doa_pakaian_bercermin",
        categoryId = "cat_mandi",
        title = "Doa Bercermin",
        arabic = "اَللّٰهُمَّ كَمَا حَسَّنْتَ خَلْقِيْ فَحَسِّنْ خُلُقِيْ",
        latin = "Allaahumma kamaa hassanta khalqii fahassin khuluqii.",
        translation = "Ya Allah, sebagaimana Engkau telah memperindah penciptaan rupaku, maka perindahlah pula akhlakku.",
        source = "HR. Ahmad",
        referenceNumber = "Musnad Ahmad No. 24392",
        hadithGrade = "Hasan",
        whenToRead = "Dibaca saat melihat wajah di depan cermin."
    ),

    // 3. Makan dan Minum (4 doa)
    DailyPrayerItem(
        uniqueId = "doa_makan_sebelum",
        categoryId = "cat_makan",
        title = "Doa Sebelum Makan",
        arabic = "بِسْمِ اللّٰهِ اَللّٰهُمَّ بَارِكْ لَنَا فِيْمَا رَزَقْتَنَا وَقِنَا عَذَابَ النَّارِ",
        latin = "Bismillaah. Allaahumma baarik lanaa fiimaa razaqtanaa wa qinaa 'adzaaban naar.",
        translation = "Dengan menyebut nama Allah. Ya Allah berkahilah rezeki yang telah Engkau berikan kepada kami dan peliharalah kami dari siksa api neraka.",
        source = "HR. Abu Dawud",
        referenceNumber = "No. 3767",
        hadithGrade = "Sahih (Basmalah)",
        whenToRead = "Dibaca sebelum menyantap makanan atau minuman dengan tangan kanan."
    ),
    DailyPrayerItem(
        uniqueId = "doa_makan_lupa_bismillah",
        categoryId = "cat_makan",
        title = "Doa Lupa Membaca Bismillah",
        arabic = "بِسْمِ اللّٰهِ فِيْ أَوَّلِهِ وَآخِرِهِ",
        latin = "Bismillaahi fii awwalihii wa aakhirih.",
        translation = "Dengan menyebut nama Allah pada awal dan akhirnya.",
        source = "HR. Abu Dawud dan Tirmidzi",
        referenceNumber = "Abu Dawud No. 3767, Tirmidzi No. 1858",
        hadithGrade = "Sahih",
        whenToRead = "Dibaca ketika baru teringat di tengah-tengah makan bahwa belum membaca basmalah."
    ),
    DailyPrayerItem(
        uniqueId = "doa_makan_sesudah",
        categoryId = "cat_makan",
        title = "Doa Sesudah Makan",
        arabic = "اَلْحَمْدُ لِلّٰهِ الَّذِيْ أَطْعَمَنَا وَسَقَانَا وَجَعَلَنَا مُسْلِمِيْنَ",
        latin = "Alhamdulillaahil ladzii ath'amanaa wa saqaanaa wa ja'alanaa muslimiin.",
        translation = "Segala puji bagi Allah yang telah memberi kami makan dan minum serta menjadikan kami termasuk orang-orang muslim.",
        source = "HR. Abu Dawud dan Tirmidzi",
        referenceNumber = "Abu Dawud No. 3850, Tirmidzi No. 3457",
        hadithGrade = "Hasan",
        whenToRead = "Dibaca setelah selesai makan dan minum."
    ),
    DailyPrayerItem(
        uniqueId = "doa_makan_berbuka",
        categoryId = "cat_makan",
        title = "Doa Berbuka Puasa",
        arabic = "ذَهَبَ الظَّمَأُ وَابْتَلَّتِ الْعُرُوْقُ وَثَبَتَ الْأَجْرُ إِنْ شَاءَ اللّٰهُ",
        latin = "Dzahabazh zhama'u wabtallatil 'uruuqu wa tsabatal ajru insyaa Allaah.",
        translation = "Telah hilang rasa haus, urat-urat telah basah, dan pahala telah ditetapkan insya Allah.",
        source = "HR. Abu Dawud",
        referenceNumber = "No. 2357",
        hadithGrade = "Hasan",
        whenToRead = "Dibaca setelah membatalkan puasa dengan kurma atau air saat masuk waktu Maghrib."
    ),

    // 4. Rumah dan Perjalanan (6 doa)
    DailyPrayerItem(
        uniqueId = "doa_rumah_keluar",
        categoryId = "cat_rumah",
        title = "Doa Keluar Rumah",
        arabic = "بِسْمِ اللّٰهِ تَوَكَّلْتُ عَلَى اللّٰهِ لَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللّٰهِ",
        latin = "Bismillaahi tawakkaltu 'alallaahi, laa haula wa laa quwwata illaa billaah.",
        translation = "Dengan menyebut nama Allah aku bertawakal kepada Allah, tiada daya dan upaya kecuali dengan pertolongan Allah.",
        source = "HR. Abu Dawud dan Tirmidzi",
        referenceNumber = "Abu Dawud No. 5095, Tirmidzi No. 3426",
        hadithGrade = "Sahih",
        whenToRead = "Dibaca saat melangkahkan kaki keluar pintu rumah."
    ),
    DailyPrayerItem(
        uniqueId = "doa_rumah_masuk",
        categoryId = "cat_rumah",
        title = "Doa Masuk Rumah",
        arabic = "بِسْمِ اللّٰهِ وَلَجْنَا وَبِسْمِ اللّٰهِ خَرَجْنَا وَعَلَى اللّٰهِ رَبِّنَا تَوَكَّلْنَا",
        latin = "Bismillaahi walajnaa wa bismillaahi kharajnaa wa 'alallaahi rabbinaa tawakkalnaa.",
        translation = "Dengan nama Allah kami masuk, dengan nama Allah kami keluar, dan kepada Tuhan kami bertawakal.",
        source = "HR. Abu Dawud",
        referenceNumber = "No. 5096",
        hadithGrade = "",
        whenToRead = "Dibaca saat hendak masuk ke dalam rumah, kemudian mengucapkan salam kepada penghuni rumah."
    ),
    DailyPrayerItem(
        uniqueId = "doa_perjalanan_kendaraan",
        categoryId = "cat_rumah",
        title = "Doa Naik Kendaraan",
        arabic = "سُبْحَانَ الَّذِيْ سَخَّرَ لَنَا هٰذَا وَمَا كُنَّا لَهُ مُقْرِنِيْنَ وَإِنَّا إِلَى رَبِّنَا لَمُنْقَلِبُوْنَ",
        latin = "Subhaanal ladzii sakhkhara lanaa haadzaa wa maa kunnaa lahuu muqriniin, wa innaa ilaa rabbinaa lamunqalibuun.",
        translation = "Mahasuci Tuhan yang telah menundukkan semua ini bagi kami padahal kami sebelumnya tidak mampu menguasainya, dan sesungguhnya kami akan kembali kepada Tuhan kami.",
        source = "QS. Az-Zukhruf",
        referenceNumber = "Ayat 13–14",
        hadithGrade = "",
        whenToRead = "Dibaca saat naik ke atas kendaraan darat, laut, maupun udara setelah membaca Bismillah."
    ),
    DailyPrayerItem(
        uniqueId = "doa_perjalanan_safar",
        categoryId = "cat_rumah",
        title = "Doa Bepergian atau Safar",
        arabic = "اَللّٰهُمَّ هَوِّنْ عَلَيْنَا سَفَرَنَا هٰذَا وَاطْوِ عَنَّا بُعْدَهُ اَللّٰهُمَّ أَنْتَ الصَّاحِبُ فِي السَّفَرِ وَالْخَلِيْفَةُ فِي الْأَهْلِ",
        latin = "Allaahumma hawwin 'alainaa safaranaa haadzaa wathwi 'annaa bu'dah. Allaahumma antash shaahibu fis safari wal khaliifatu fil ahl.",
        translation = "Ya Allah, mudahkanlah perjalanan kami ini dan dekatkanlah jaraknya yang jauh. Ya Allah, Engkau adalah pendamping dalam perjalanan dan penjaga bagi keluarga yang ditinggalkan.",
        source = "HR. Muslim",
        referenceNumber = "No. 1342",
        hadithGrade = "Sahih",
        whenToRead = "Dibaca ketika memulai perjalanan jauh (safar)."
    ),
    DailyPrayerItem(
        uniqueId = "doa_perjalanan_tiba",
        categoryId = "cat_rumah",
        title = "Doa Tiba di Tujuan",
        arabic = "اَللّٰهُمَّ إِنِّيْ أَسْأَلُكَ خَيْرَهَا وَخَيْرَ أَهْلِهَا وَخَيْرَ مَا فِيْهَا وَأَعُوْذُ بِكَ مِنْ شَرِّهَا وَشَرِّ أَهْلِهَا وَشَرِّ مَا فِيْهَا",
        latin = "Allaahumma innii as'aluka khairahaa wa khaira ahlihaa wa khaira maa fiihaa wa a'uudzu bika min syarrihaa wa syarri ahlihaa wa syarri maa fiihaa.",
        translation = "Ya Allah, aku memohon kepada-Mu kebaikan negeri/tempat ini, kebaikan penduduknya, dan kebaikan yang ada di dalamnya, serta aku berlindung kepada-Mu dari keburukannya, keburukan penduduknya, dan keburukan yang ada di dalamnya.",
        source = "HR. An-Nasa'i",
        referenceNumber = "As-Sunan Al-Kubra No. 8810",
        hadithGrade = "Sahih",
        whenToRead = "Dibaca ketika tiba di daerah atau kota tujuan."
    ),
    DailyPrayerItem(
        uniqueId = "doa_perjalanan_pasar",
        categoryId = "cat_rumah",
        title = "Doa Masuk Pasar",
        arabic = "لَا إِلٰهَ إِلَّا اللّٰهُ وَحْدَهُ لَا شَرِيْكَ لَهُ لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ يُحْيِيْ وَيُمِيْتُ وَهُوَ حَيٌّ لَا يَمُوْتُ بِيَدِهِ الْخَيْرُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيْرٌ",
        latin = "Laa ilaaha illallaahu wahdahuu laa syariika lah, lahul mulku wa lahul hamdu yuhyii wa yumiitu wa huwa hayyun laa yamuutu biyadihil khairu wa huwa 'alaa kulli syai'in qadiir.",
        translation = "Tiada Tuhan selain Allah Yang Maha Esa, tiada sekutu bagi-Nya, bagi-Nya kerajaan dan segala pujian, Dialah yang menghidupkan dan mematikan, Dialah Yang Maha Hidup tidak akan mati, di tangan-Nya segala kebaikan dan Dia Mahakuasa atas segala sesuatu.",
        source = "HR. Tirmidzi dan Ibnu Majah",
        referenceNumber = "Tirmidzi No. 3428, Ibnu Majah No. 2235",
        hadithGrade = "Hasan",
        whenToRead = "Dibaca ketika memasuki pasar atau pusat perbelanjaan."
    ),

    // 5. Wudu dan Masjid (6 doa - urutan wajib dimulai dari Doa Menuju Masjid)
    DailyPrayerItem(
        uniqueId = "doa_masjid_menuju",
        categoryId = "cat_wudu",
        title = "Doa Menuju Masjid",
        arabic = "اَللّٰهُمَّ اجْعَلْ فِيْ قَلْبِيْ نُوْرًا وَفِيْ لِسَانِيْ نُوْرًا وَفِيْ سَمْعِيْ نُوْرًا وَفِيْ بَصَرِيْ نُوْرًا وَمِنْ فَوْقِيْ نُوْرًا وَمِنْ تَحْتِيْ نُوْرًا وَعَنْ يَمِيْنِيْ نُوْرًا وَعَنْ شِمَالِيْ نُوْرًا",
        latin = "Allaahummaj'al fii qalbii nuuraa, wa fii lisaanii nuuraa, wa fii sam'ii nuuraa, wa fii basharii nuuraa, wa min fauqii nuuraa, wa min tahtii nuuraa, wa 'an yamiinii nuuraa, wa 'an syimaalii nuuraa.",
        translation = "Ya Allah, jadikanlah cahaya di hatiku, cahaya di lisanku, cahaya di pendengaranku, cahaya di penglihatanku, cahaya dari atasku, cahaya dari bawahku, cahaya dari kananku, dan cahaya dari kiriku.",
        source = "HR. Bukhari dan Muslim",
        referenceNumber = "Bukhari No. 6316, Muslim No. 763",
        hadithGrade = "Sahih",
        whenToRead = "Dibaca saat berjalan menuju masjid untuk menunaikan salat."
    ),
    DailyPrayerItem(
        uniqueId = "doa_wudu_sebelum",
        categoryId = "cat_wudu",
        title = "Doa Sebelum Wudu (Basmalah)",
        arabic = "بِسْمِ اللّٰهِ",
        latin = "Bismillaah.",
        translation = "Dengan menyebut nama Allah.",
        source = "HR. Abu Dawud dan Tirmidzi",
        referenceNumber = "Abu Dawud No. 101, Tirmidzi No. 25",
        hadithGrade = "Hasan",
        whenToRead = "Dibaca sebelum memulai membasuh kedua telapak tangan saat hendak berwudu."
    ),
    DailyPrayerItem(
        uniqueId = "doa_wudu_sesudah",
        categoryId = "cat_wudu",
        title = "Doa Sesudah Wudu",
        arabic = "أَشْهَدُ أَنْ لَا إِلٰهَ إِلَّا اللّٰهُ وَحْدَهُ لَا شَرِيْكَ لَهُ وَأَشْهَدُ أَنَّ مُحَمَّدًا عَبْدُهُ وَرَسُوْلُهُ اَللّٰهُمَّ اجْعَلْنِيْ مِنَ التَّوَّابِيْنَ وَاجْعَلْنِيْ مِنَ الْمُتَطَهِّرِيْنَ",
        latin = "Asyhadu allaa ilaaha illallaahu wahdahuu laa syariika lah, wa asyhadu anna Muhammadan 'abduhuu wa rasuuluh. Allaahummaj'alnii minat tawwaabiina waj'alnii minal mutathahhiriin.",
        translation = "Aku bersaksi bahwa tiada Tuhan selain Allah Yang Maha Esa tiada sekutu bagi-Nya, dan aku bersaksi bahwa Nabi Muhammad adalah hamba dan utusan-Nya. Ya Allah jadikanlah aku termasuk orang-orang yang bertaubat dan jadikanlah aku termasuk orang-orang yang menyucikan diri.",
        source = "HR. Muslim dan Tirmidzi",
        referenceNumber = "Muslim No. 234, Tirmidzi No. 55",
        hadithGrade = "Sahih",
        whenToRead = "Dibaca setelah selesai berwudu menghadap kiblat."
    ),
    DailyPrayerItem(
        uniqueId = "doa_masjid_masuk",
        categoryId = "cat_wudu",
        title = "Doa Masuk Masjid",
        arabic = "اَللّٰهُمَّ افْتَحْ لِيْ أَبْوَابَ رَحْمَتِكَ",
        latin = "Allaahummaftah lii abwaaba rahmatik.",
        translation = "Ya Allah, bukakanlah untukku pintu-pintu rahmat-Mu.",
        source = "HR. Muslim",
        referenceNumber = "No. 713",
        hadithGrade = "Sahih",
        whenToRead = "Dibaca ketika melangkahkan kaki kanan memasuki pintu masjid setelah membaca selawat."
    ),
    DailyPrayerItem(
        uniqueId = "doa_masjid_keluar",
        categoryId = "cat_wudu",
        title = "Doa Keluar Masjid",
        arabic = "اَللّٰهُمَّ إِنِّيْ أَسْأَلُكَ مِنْ فَضْلِكَ",
        latin = "Allaahumma innii as'aluka min fadhlika.",
        translation = "Ya Allah, sesungguhnya aku memohon karunia dari-Mu.",
        source = "HR. Muslim",
        referenceNumber = "No. 713",
        hadithGrade = "Sahih",
        whenToRead = "Dibaca ketika melangkahkan kaki kiri keluar dari pintu masjid."
    ),
    DailyPrayerItem(
        uniqueId = "doa_masjid_azan",
        categoryId = "cat_wudu",
        title = "Doa Sesudah Mendengar Azan",
        arabic = "اَللّٰهُمَّ رَبَّ هٰذِهِ الدَّعْوَةِ التَّامَّةِ وَالصَّلَاةِ الْقَائِمَةِ آتِ مُحَمَّدًا الْوَسِيْلَةَ وَالْفَضِيْلَةَ وَابْعَثْهُ مَقَامًا مَحْمُوْدًا الَّذِيْ وَعَدْتَهُ",
        latin = "Allaahumma rabba haadzihid da'watit taammah wash-shalaatil qaa'imah, aati Muhammadanil wasiilata wal fadhiilah, wab'atshu maqaamam mahmuudanil ladzii wa'adtah.",
        translation = "Ya Allah, Tuhan pemilik seruan yang sempurna ini dan salat yang ditegakkan, berikanlah kepada Nabi Muhammad wasilah (kedudukan tinggi di surga) dan keutamaan, serta bangkitkanlah beliau pada tempat terpuji yang telah Engkau janjikan.",
        source = "HR. Bukhari",
        referenceNumber = "No. 614",
        hadithGrade = "Sahih",
        whenToRead = "Dibaca setelah menjawab azan dan membaca selawat kepada Nabi Muhammad ﷺ."
    )
)
