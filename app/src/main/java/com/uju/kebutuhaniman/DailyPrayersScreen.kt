package com.uju.kebutuhaniman

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class DailyPrayerItem(
    val number: Int,
    val category: String,
    val title: String,
    val latin: String,
    val translation: String,
    val source: String
)

val part1Prayers = listOf(
    DailyPrayerItem(1, "Tidur & Bangun", "Doa Sebelum Tidur", "Bismikallaahumma ahyaa wa bismika amuut.", "Dengan menyebut nama-Mu ya Allah, aku hidup dan dengan menyebut nama-Mu aku mati.", "HR. Bukhari"),
    DailyPrayerItem(2, "Tidur & Bangun", "Doa Bangun Tidur", "Alhamdulillaahil ladzii ahyaanaa ba'da maa amaatanaa wa ilaihin nusyuur.", "Segala puji bagi Allah yang menghidupkan kami kembali setelah mematikan kami dan kepada-Nya kami dibangkitkan.", "HR. Bukhari"),
    DailyPrayerItem(3, "Tidur & Bangun", "Doa Mimpi Baik", "Alhamdulillaahi rabbil 'aalamiin.", "Segala puji bagi Allah, Tuhan semesta alam.", "HR. Bukhari"),
    DailyPrayerItem(4, "Tidur & Bangun", "Doa Mimpi Buruk", "A'uudzu bikalimaatillaahit taammaati min ghadhabihii wa syarri 'ibaadihii wa min hamazaatisy syayaathiini wa an yahdhuruun.", "Aku berlindung dengan kalimat Allah yang sempurna dari murka-Nya, kejahatan hamba-Nya, dan bisikan setan.", "HR. Abu Dawud"),
    DailyPrayerItem(5, "Kamar Mandi & Pakaian", "Doa Masuk Kamar Mandi", "Allaahumma innii a'uudzu bika minal khubutsi wal khabaa'its.", "Ya Allah, sesungguhnya aku berlindung kepada-Mu dari godaan setan laki-laki dan perempuan.", "HR. Bukhari & Muslim"),
    DailyPrayerItem(6, "Kamar Mandi & Pakaian", "Doa Keluar Kamar Mandi", "Ghufraanak. Alhamdulillaahil ladzii adzhaba 'annil adzaa wa 'aafaanii.", "Aku memohon ampunan-Mu. Segala puji bagi Allah yang telah menghilangkan kotoran dariku dan menyehatkanku.", "HR. Abu Dawud & Ibnu Majah"),
    DailyPrayerItem(7, "Kamar Mandi & Pakaian", "Doa Memakai Pakaian", "Alhamdulillaahil ladzii kasaanii haadzaa (ats-tsauba) wa razaqaniihi min ghairi haulin minnii wa laa quwwah.", "Segala puji bagi Allah yang memakaikan pakaian ini kepadaku dan mengaruniakannya tanpa daya dan kekuatan dariku.", "HR. Abu Dawud & Tirmidzi"),
    DailyPrayerItem(8, "Kamar Mandi & Pakaian", "Doa Melepas Pakaian", "Bismillaahil ladzii laa ilaaha illaa huwa.", "Dengan nama Allah yang tiada Tuhan selain Dia.", "HR. Ibnu Sunni"),
    DailyPrayerItem(9, "Kamar Mandi & Pakaian", "Doa Bercermin", "Allaahumma kamaa hassanta khalqii fahassin khuluqii.", "Ya Allah, sebagaimana Engkau telah memperindah rupaku, maka perindahlah akhlakku.", "HR. Ahmad"),
    DailyPrayerItem(10, "Makan & Minum", "Doa Sebelum Makan", "Bismillaah. Allaahumma baarik lanaa fiimaa razaqtanaa wa qinaa 'adzaaban naar.", "Dengan nama Allah. Ya Allah berkahilah rezeki yang Engkau berikan kepada kami dan peliharalah kami dari siksa neraka.", "HR. Abu Dawud"),
    DailyPrayerItem(11, "Makan & Minum", "Doa Lupa Membaca Bismillah", "Bismillaahi fii awwalihii wa aakhirih.", "Dengan menyebut nama Allah pada awal dan akhirnya.", "HR. Abu Dawud & Tirmidzi"),
    DailyPrayerItem(12, "Makan & Minum", "Doa Sesudah Makan", "Alhamdulillaahil ladzii ath'amanaa wa saqaanaa wa ja'alanaa muslimiin.", "Segala puji bagi Allah yang telah memberi kami makan dan minum serta menjadikan kami orang-orang muslim.", "HR. Abu Dawud & Tirmidzi"),
    DailyPrayerItem(13, "Makan & Minum", "Doa Berbuka Puasa", "Dzahabazh zhama'u wabtallatil 'uruuqu wa tsabatal ajru insyaa Allaah.", "Telah hilang rasa haus, urat-urat telah basah, dan pahala telah ditetapkan insya Allah.", "HR. Abu Dawud"),
    DailyPrayerItem(14, "Rumah & Perjalanan", "Doa Keluar Rumah", "Bismillaahi tawakkaltu 'alallaahi, laa haula wa laa quwwata illaa billaah.", "Dengan nama Allah aku bertawakal kepada Allah, tiada daya dan upaya kecuali dengan pertolongan Allah.", "HR. Abu Dawud & Tirmidzi"),
    DailyPrayerItem(15, "Rumah & Perjalanan", "Doa Masuk Rumah", "Bismillaahi walajnaa wa bismillaahi kharajnaa wa 'alallaahi rabbinaa tawakkalnaa.", "Dengan nama Allah kami masuk, dengan nama Allah kami keluar, dan kepada Tuhan kami bertawakal.", "HR. Abu Dawud"),
    DailyPrayerItem(16, "Rumah & Perjalanan", "Doa Naik Kendaraan", "Subhaanal ladzii sakhkhara lanaa haadzaa wa maa kunnaa lahuu muqriniin, wa innaa ilaa rabbinaa lamunqalibuun.", "Mahasuci Tuhan yang telah menundukkan semua ini bagi kami padahal kami sebelumnya tidak mampu menguasainya.", "QS. Az-Zukhruf: 13-14"),
    DailyPrayerItem(17, "Rumah & Perjalanan", "Doa Bepergian (Safar)", "Allaahumma hawwin 'alainaa safaranaa haadzaa wathwi 'annaa bu'dah.", "Ya Allah, mudahkanlah perjalanan kami ini dan dekatkanlah jaraknya yang jauh.", "HR. Muslim"),
    DailyPrayerItem(18, "Rumah & Perjalanan", "Doa Tiba di Tujuan", "Allaahumma innii as'aluka khairahaa wa khaira ahlihaa wa khaira maa fiihaa.", "Ya Allah, aku memohon kepada-Mu kebaikan tempat ini, kebaikan penduduknya, dan kebaikan yang ada di dalamnya.", "HR. An-Nasa'i"),
    DailyPrayerItem(19, "Wudhu & Masjid", "Doa Sesudah Wudhu", "Asyhadu allaa ilaaha illallaah wahdahuu laa syariika lah, wa asyhadu anna Muhammadan 'abduhuu wa rasuuluh.", "Aku bersaksi tiada Tuhan selain Allah Yang Maha Esa, dan aku bersaksi Muhammad adalah hamba dan utusan-Nya.", "HR. Muslim"),
    DailyPrayerItem(20, "Wudhu & Masjid", "Doa Menuju Masjid", "Allaahummaj'al fii qalbii nuuraa, wa fii lisaanii nuuraa, wa fii sam'ii nuuraa, wa fii basharii nuuraa.", "Ya Allah jadikanlah cahaya di hatiku, di lisanku, di pendengaranku, dan di penglihatanku.", "HR. Bukhari & Muslim"),
    DailyPrayerItem(21, "Wudhu & Masjid", "Doa Masuk Masjid", "Allaahummaftah lii abwaaba rahmatik.", "Ya Allah, bukakanlah untukku pintu-pintu rahmat-Mu.", "HR. Muslim"),
    DailyPrayerItem(22, "Wudhu & Masjid", "Doa Keluar Masjid", "Allaahumma innii as'aluka min fadhlika.", "Ya Allah, sesungguhnya aku memohon karunia dari-Mu.", "HR. Muslim"),
    DailyPrayerItem(23, "Wudhu & Masjid", "Doa Mendengar Adzan", "Allaahumma rabba haadzihid da'watit taammah wash-shalaatil qaa'imah, aati Muhammadanil wasiilata wal fadhiilah.", "Ya Allah pemilik seruan yang sempurna dan sholat yang ditegakkan, berikanlah kepada Nabi Muhammad wasilah dan keutamaan.", "HR. Bukhari"),
    DailyPrayerItem(24, "Sholat & Dzikir", "Doa Iftitah", "Allaahu akbar kabiiraa walhamdulillaahi katsiiraa wa subhaanallaahi bukrataw wa ashiilaa.", "Allah Mahabesar dengan sebesar-besarnya, segala puji bagi Allah dengan pujian yang banyak, Mahasuci Allah pagi dan petang.", "HR. Muslim")
)

val part2Prayers = listOf(
    DailyPrayerItem(25, "Sholat & Dzikir", "Doa Rukuk", "Subhaana rabbiyal 'azhiimi wa bihamdih (3x).", "Mahasuci Tuhanku Yang Maha Agung dan dengan memuji-Nya.", "HR. Abu Dawud"),
    DailyPrayerItem(26, "Sholat & Dzikir", "Doa I'tidal", "Rabbanaa lakal hamdu mil'us samaawaati wa mil'ul ardhi wa mil'u maa syi'ta min syai'in ba'du.", "Ya Tuhan kami, bagi-Mu segala puji sepenuh langit, sepenuh bumi, dan sepenuh apa yang Engkau kehendaki sesudahnya.", "HR. Muslim"),
    DailyPrayerItem(27, "Sholat & Dzikir", "Doa Sujud", "Subhaana rabbiyal a'laa wa bihamdih (3x).", "Mahasuci Tuhanku Yang Maha Tinggi dan dengan memuji-Nya.", "HR. Abu Dawud"),
    DailyPrayerItem(28, "Sholat & Dzikir", "Doa Duduk di Antara Dua Sujud", "Rabbighfirlii warhamnii wajburnii warfa'nii warzuqnii wahdinii wa 'aafinii wa'fu 'annii.", "Ya Tuhanku ampunilah aku, rahmatilah aku, cukupkanlah aku, angkatlah derajatku, berilah aku rezeki, tunjukilah aku, sehatkanlah aku, dan maafkanlah aku.", "HR. Abu Dawud & Tirmidzi"),
    DailyPrayerItem(29, "Sholat & Dzikir", "Doa Qunut Subuh", "Allaahummahdinii fiiman hadait, wa 'aafinii fiiman 'aafait, wa tawallanii fiiman tawallait.", "Ya Allah berilah aku petunjuk sebagaimana orang yang telah Engkau beri petunjuk, sehatkanlah aku sebagaimana orang yang Engkau sehatkan.", "HR. Abu Dawud"),
    DailyPrayerItem(30, "Sholat & Dzikir", "Doa Sesudah Sholat Fardhu", "Allaahumma antas salaam wa minkas salaam tabaarakta yaa dzal jalaali wal ikraam.", "Ya Allah Engkaulah sumber keselamatan dan dari-Mu keselamatan, Mahasuci Engkau wahai Pemilik keagungan dan kemuliaan.", "HR. Muslim"),
    DailyPrayerItem(31, "Sholat & Dzikir", "Sayyidul Istighfar", "Allaahumma anta rabbii laa ilaaha illaa anta, khalaqtanii wa anaa 'abduka...", "Ya Allah Engkaulah Tuhanku tiada Tuhan selain Engkau, Engkau menciptakanku dan aku adalah hamba-Mu...", "HR. Bukhari"),
    DailyPrayerItem(32, "Sholat & Dzikir", "Dzikir Pagi & Petang", "Subhaanallaahi wa bihamdihii 'adada khalqihii wa ridhaa nafsihii wa zinata 'arsyihii wa midaada kalimaatih.", "Mahasuci Allah dan segala puji bagi-Nya sebanyak bilangan makhluk-Nya, keridhaan-Nya, berat Arsy-Nya, dan tinta kalimat-Nya.", "HR. Muslim"),
    DailyPrayerItem(33, "Keluarga & Rezeki", "Doa untuk Kedua Orang Tua", "Rabbighfir lii wa liwaalidayya warhamhumaa kamaa rabbayaanii shaghiiraa.", "Ya Tuhanku ampunilah dosaku dan dosa kedua orang tuaku, sayangilah mereka sebagaimana mereka menyayangiku di waktu kecil.", "QS. Al-Isra: 24"),
    DailyPrayerItem(34, "Keluarga & Rezeki", "Doa Memohon Keturunan Shaleh", "Rabbi hab lii minash shaalihiin.", "Ya Tuhanku, anugerahkanlah kepadaku anak yang termasuk orang-orang yang shaleh.", "QS. As-Saffat: 100"),
    DailyPrayerItem(35, "Keluarga & Rezeki", "Doa Keluarga Sakinah", "Rabbanaa hab lanaa min azwaajinaa wa dzurriyyaatinaa qurrata a'yuniw waj'alnaa lilmuttaqiina imaamaa.", "Ya Tuhan kami, anugerahkanlah kepada kami pasangan dan keturunan sebagai penyenang hati, dan jadikanlah kami pemimpin bagi orang bertakwa.", "QS. Al-Furqan: 74"),
    DailyPrayerItem(36, "Keluarga & Rezeki", "Doa Memohon Ilmu & Rezeki Halal", "Allaahumma innii as'aluka 'ilman naafi'an wa rizqan thayyiban wa 'amalan mutaqabbalaa.", "Ya Allah, aku memohon kepada-Mu ilmu yang bermanfaat, rezeki yang baik (halal), dan amal yang diterima.", "HR. Ibnu Majah"),
    DailyPrayerItem(37, "Keluarga & Rezeki", "Doa Terhindar dari Hutang", "Allaahummakfinii bihalaalika 'an haraamika wa aghninii bifadhlika 'amman siwaak.", "Ya Allah, cukupkanlah aku dengan rezeki halal-Mu dari yang haram, dan kayakanlah aku dengan karunia-Mu dari selain-Mu.", "HR. Tirmidzi"),
    DailyPrayerItem(38, "Ilmu & Hati", "Doa Sebelum Belajar", "Rabbi zidnii 'ilmaa warzuqnii fahmaa.", "Ya Tuhanku, tambahkanlah ilmu kepadaku dan berilah aku pemahaman yang baik.", "QS. Thaha: 114"),
    DailyPrayerItem(39, "Ilmu & Hati", "Doa Kelancaran Lisan & Urusan", "Rabbisyrah lii shadrii wa yassir lii amrii wahlul 'uqdatam mil lisaanii yafqahuu qaulii.", "Ya Tuhanku lapangkanlah dadaku, mudahkanlah urusanku, dan lepaskanlah kekakuan lidahku agar mereka mengerti perkataanku.", "QS. Thaha: 25-28"),
    DailyPrayerItem(40, "Ilmu & Hati", "Doa Keteguhan Hati", "Yaa muqallibal quluub tsabbit qalbii 'alaa diinik.", "Wahai Dzat yang membolak-balikkan hati, teguhkanlah hatiku di atas agama-Mu.", "HR. Tirmidzi"),
    DailyPrayerItem(41, "Ilmu & Hati", "Doa Menghilangkan Kesedihan", "Allaahumma innii a'uudzu bika minal hammi wal hazan, wal 'ajzi wal kasal.", "Ya Allah aku berlindung kepada-Mu dari rasa gelisah dan sedih, dari kelemahan dan kemalasan.", "HR. Bukhari"),
    DailyPrayerItem(42, "Kesehatan & Alam", "Doa Menjenguk Orang Sakit", "Laa ba'sa thahuurun insyaa Allaah.", "Tidak mengapa, semoga sakitmu ini menjadi pembersih dosa-dosa insya Allah.", "HR. Bukhari"),
    DailyPrayerItem(43, "Kesehatan & Alam", "Doa Memohon Kesembuhan", "Allaahumma rabban naas adzhibil ba'sa isyfi antasy syaafii laa syifaa'a illaa syifaa'uk.", "Ya Allah Tuhan manusia, hilangkanlah penyakit ini, sembuhkanlah karena Engkaulah Maha Penyembuh.", "HR. Bukhari & Muslim"),
    DailyPrayerItem(44, "Kesehatan & Alam", "Doa Ketika Turun Hujan", "Allaahumma shayyiban naafi'aa.", "Ya Allah, turunkanlah hujan yang bermanfaat.", "HR. Bukhari"),
    DailyPrayerItem(45, "Kesehatan & Alam", "Doa Ketika Angin Kencang", "Allaahumma innii as'aluka khairahaa wa a'uudzu bika min syarrihaa.", "Ya Allah aku memohon kepada-Mu kebaikannya dan berlindung kepada-Mu dari keburukannya.", "HR. Muslim"),
    DailyPrayerItem(46, "Ayat Pilihan Al-Qur'an", "Doa Sapu Jagat (Al-Baqarah: 201)", "Rabbanaa aatinaa fid dunyaa hasanataw wa fil aakhirati hasanataw wa qinaa 'adzaaban naar.", "Ya Tuhan kami, berilah kami kebaikan di dunia dan kebaikan di akhirat, serta lindungilah kami dari siksa neraka.", "QS. Al-Baqarah: 201"),
    DailyPrayerItem(47, "Ayat Pilihan Al-Qur'an", "Ayat Kursi (Al-Baqarah: 255)", "Allaahu laa ilaaha illaa huwal hayyul qayyuum, laa ta'khudzuhuu sinatuw wa laa nauum...", "Allah, tidak ada Tuhan selain Dia Yang Maha Hidup lagi terus-menerus mengurus makhluk-Nya, tidak mengantuk dan tidak tidur...", "QS. Al-Baqarah: 255"),
    DailyPrayerItem(48, "Ayat Pilihan Al-Qur'an", "Doa Nabi Yunus (Al-Anbiya: 87)", "Laa ilaaha illaa anta subhaanaka innii kuntu minazh zhaalimiin.", "Tidak ada Tuhan selain Engkau, Mahasuci Engkau, sungguh aku termasuk orang-orang yang zalim.", "QS. Al-Anbiya: 87")
)

@Composable
fun DailyPrayersScreen() {
    val allPrayers = remember { part1Prayers + part2Prayers }
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Semua") }

    val categories = remember {
        listOf("Semua") + allPrayers.map { it.category }.distinct()
    }

    val filteredList = remember(searchQuery, selectedCategory) {
        allPrayers.filter { item ->
            val matchCat = selectedCategory == "Semua" || item.category == selectedCategory
            val matchText = searchQuery.isBlank() ||
                item.title.contains(searchQuery, ignoreCase = true) ||
                item.latin.contains(searchQuery, ignoreCase = true) ||
                item.translation.contains(searchQuery, ignoreCase = true)
            matchCat && matchText
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("Cari doa atau ayat pilihan...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(Icons.Default.Clear, contentDescription = "Hapus")
                    }
                }
            },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
        )

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(bottom = 8.dp)
        ) {
            items(categories) { cat ->
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = cat },
                    label = { Text(cat) }
                )
            }
        }

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(filteredList) { item ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "${item.number}. ${item.title}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = item.latin,
                            style = MaterialTheme.typography.bodyMedium,
                            fontStyle = FontStyle.Italic,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "\"${item.translation}\"",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            text = "Sumber: ${item.source} • Kategori: ${item.category}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
