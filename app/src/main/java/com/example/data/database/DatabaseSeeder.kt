package com.example.data.database

import com.example.data.model.QuizQuestion

object DatabaseSeeder {
    fun getQuestions(): List<QuizQuestion> {
        val list = mutableListOf<QuizQuestion>()

        // 1. INFORMATIKA (30 Questions)
        val infoQuestions = listOf(
            "Apa kepanjangan dari CPU?" to listOf("Central Processing Unit", "Central Program Unit", "Control Processing Unit", "Computer Personal Unit", "Core Processing Unit") to "A",
            "Protokol default untuk transfer halaman web secara aman adalah?" to listOf("HTTP", "FTP", "HTTPS", "SMTP", "SSH") to "C",
            "Bahasa pemrograman yang menggunakan logo ular piton adalah?" to listOf("Java", "C++", "JavaScript", "Python", "Ruby") to "D",
            "Apa fungsi utama dari RAM pada komputer?" to listOf("Menyimpan data secara permanen", "Menyimpan data sementara untuk diproses CPU", "Memproses grafis game", "Mengalirkan daya listrik", "Menghubungkan ke internet") to "B",
            "Siapakah yang dikenal sebagai Bapak Komputer?" to listOf("Bill Gates", "Charles Babbage", "Alan Turing", "Steve Jobs", "Ada Lovelace") to "B",
            "Berapa jumlah byte dalam 1 Kilobyte (KB)?" to listOf("1000", "1024", "1000000", "512", "2048") to "B",
            "Sistem operasi dengan maskot robot hijau bernama Bugdroid adalah?" to listOf("iOS", "Windows", "Linux", "Android", "macOS") to "D",
            "Apa kepanjangan dari HTML?" to listOf("Hyper Text Markup Language", "Hyper Tech Media Language", "High Text Machine Language", "Hyperlinks Text Markup Language", "Hyper Transfer Markup Language") to "A",
            "Manakah database berikut yang berbasis NoSQL?" to listOf("MySQL", "PostgreSQL", "SQLite", "MongoDB", "Oracle") to "D",
            "Alat yang berfungsi menghubungkan beberapa jaringan komputer berbeda adalah?" to listOf("Switch", "Hub", "Router", "Modem", "Repeater") to "C",
            "Apa kepanjangan dari IP dalam alamat IP?" to listOf("Internet Protocol", "Intranet Protocol", "Information Path", "Internal Process", "Instant Port") to "A",
            "Bahasa pemrograman yang berjalan secara native di browser web adalah?" to listOf("Python", "Java", "C#", "Kotlin", "JavaScript") to "E",
            "Ekstensi file standar untuk dokumen Microsoft Word versi baru adalah?" to listOf(".txt", ".docx", ".pdf", ".xlsx", ".pptx") to "B",
            "Manakah media penyimpanan yang tidak memiliki komponen bergerak di dalamnya?" to listOf("Hard Disk Drive (HDD)", "Floppy Disk", "Solid State Drive (SSD)", "CD-ROM", "Magnetic Tape") to "C",
            "Tag HTML yang digunakan untuk membuat link atau tautan adalah?" to listOf("<link>", "<a>", "<href>", "<url>", "<connect>") to "B",
            "Apa kepanjangan dari SQL?" to listOf("Simple Query Language", "Structured Query Language", "Sequential Query Language", "Standard Query Language", "System Query Language") to "B",
            "Proses mencari dan memperbaiki kesalahan/error dalam kode program disebut?" to listOf("Compiling", "Running", "Debugging", "Parsing", "Executing") to "C",
            "Sistem bilangan yang mendasari cara kerja komputer hanya terdiri dari 0 dan 1 disebut?" to listOf("Desimal", "Oktal", "Heksadesimal", "Biner", "Duodesimal") to "D",
            "Manakah sistem operasi berikut yang bersifat Open Source?" to listOf("Windows", "macOS", "Linux", "iOS", "MS-DOS") to "C",
            "Apa kepanjangan dari URL?" to listOf("Uniform Resource Locator", "Universal Resource Link", "Unified Resource Line", "Unique Resource Location", "User Resource Link") to "A",
            "Dinding keamanan virtual yang menyaring lalu lintas jaringan komputer disebut?" to listOf("Anti-virus", "Firewall", "Gateway", "Proxy", "VPN") to "B",
            "Manakah yang merupakan CSS Framework populer untuk styling web?" to listOf("React", "Angular", "Tailwind CSS", "Laravel", "Spring Boot") to "C",
            "Seni mengamankan informasi dengan menyandikannya menjadi teks rahasia disebut?" to listOf("Kriptografi", "Steganografi", "Enkripsi", "Dekripsi", "Hacking") to "A",
            "Siapakah pendiri utama perusahaan Microsoft?" to listOf("Steve Jobs", "Mark Zuckerberg", "Bill Gates", "Jeff Bezos", "Elon Musk") to "C",
            "Port standar yang digunakan oleh protokol HTTPS adalah?" to listOf("80", "21", "22", "443", "8080") to "D",
            "Perintah Git yang digunakan untuk mengunduh repositori dari internet ke komputer lokal adalah?" to listOf("git push", "git pull", "git clone", "git fork", "git init") to "C",
            "Kejahatan cyber berupa penipuan untuk mencuri data pribadi (seperti password) disebut?" to listOf("DDoS", "Malware", "Ransomware", "Phishing", "Spamming") to "D",
            "Struktur data yang menggunakan prinsip LIFO (Last In First Out) adalah?" to listOf("Queue", "Stack", "Array", "Linked List", "Tree") to "B",
            "Nama search engine buatan Google yang sangat populer saat ini adalah?" to listOf("Yahoo", "Bing", "DuckDuckGo", "Baidu", "Google Search") to "E",
            "Apa kepanjangan dari RAM?" to listOf("Random Access Memory", "Read Access Memory", "Run Active Memory", "Read Active Module", "Random Action Memory") to "A"
        )
        for (i in infoQuestions.indices) {
            val q = infoQuestions[i]
            list.add(QuizQuestion(
                kategori = "Informatika",
                pertanyaan = q.first.first,
                pilihan_a = q.first.second[0],
                pilihan_b = q.first.second[1],
                pilihan_c = q.first.second[2],
                pilihan_d = q.first.second[3],
                pilihan_e = q.first.second[4],
                jawaban_benar = q.second
            ))
        }

        // 2. IPA (30 Questions)
        val ipaQuestions = listOf(
            "Gas apa yang paling banyak dihirup manusia saat bernapas untuk metabolisme?" to listOf("Nitrogen", "Karbon dioksida", "Oksigen", "Hidrogen", "Helium") to "C",
            "Organel sel yang berfungsi sebagai tempat respirasi sel dan menghasilkan energi adalah?" to listOf("Mitokondria", "Ribosom", "Lisosom", "Kloroplas", "Badan Golgi") to "A",
            "Planet terdekat dari Matahari dalam sistem tata surya kita adalah?" to listOf("Venus", "Bumi", "Mars", "Merkurius", "Yupiter") to "D",
            "Zat hijau daun pada tumbuhan yang berperan penting dalam fotosintesis disebut?" to listOf("Klorofil", "Karotenoid", "Sitoplasma", "Kutikula", "Stomata") to "A",
            "Satuan internasional untuk gaya adalah?" to listOf("Watt", "Joule", "Pascal", "Newton", "Kelvin") to "D",
            "Hewan yang memakan tumbuhan saja disebut?" to listOf("Karnivora", "Herbivora", "Omnivora", "Insektivora", "Detritivora") to "B",
            "Pencernaan kimiawi protein pertama kali terjadi di dalam organ?" to listOf("Mulut", "Kerongkongan", "Lambung", "Usus Halus", "Usus Besar") to "C",
            "Alat untuk mengukur kekuatan arus listrik adalah?" to listOf("Voltmeter", "Termometer", "Amperemeter", "Barometer", "Higrometer") to "C",
            "Proses perubahan zat gas menjadi cair disebut?" to listOf("Mencair", "Menguap", "Menyublim", "Mengembun", "Membeku") to "D",
            "Kumpulan dari jaringan yang bekerja bersama untuk melakukan fungsi tertentu disebut?" to listOf("Sel", "Organ", "Sistem Organ", "Organisme", "Populasi") to "B",
            "Cahaya merambat lurus. Peristiwa terbentuknya bayangan bumi di bulan disebut?" to listOf("Gerhana Matahari", "Gerhana Bulan", "Fase Bulan", "Pasang Surut", "Aurora") to "B",
            "Logam cair berwarna perak yang sering digunakan dalam termometer manual adalah?" to listOf("Air", "Alkohol", "Raksa (Merkuri)", "Minyak", "Tembaga") to "C",
            "Hubungan timbal balik yang saling menguntungkan antara dua makhluk hidup disebut?" to listOf("Simbiosis Mutualisme", "Simbiosis Parasitisme", "Simbiosis Komensalisme", "Predasi", "Kompetisi") to "A",
            "Lapisan bumi yang paling luar dan merupakan tempat tinggal makhluk hidup adalah?" to listOf("Inti Dalam", "Inti Luar", "Mantel Bumi", "Kerak Bumi", "Atmosfer") to "D",
            "Manakah gas rumah kaca utama yang menyebabkan pemanasan global?" to listOf("Oksigen", "Nitrogen", "Karbon Dioksida", "Helium", "Argon") to "C",
            "Gaya tarik menarik bumi yang menyebabkan benda jatuh ke bawah disebut gaya?" to listOf("Magnet", "Gesek", "Pegas", "Gravitasi", "Otot") to "D",
            "Kekurangan sel darah merah dalam tubuh manusia menyebabkan penyakit?" to listOf("Hipertensi", "Leukemia", "Anemia", "Hemofilia", "Diabetes") to "C",
            "Suhu di mana air murni membeku pada tekanan standar adalah?" to listOf("100°C", "50°C", "0°C", "-10°C", "273°C") to "C",
            "Tumbuhan hijau dapat membuat makanannya sendiri melalui proses?" to listOf("Respirasi", "Fotosintesis", "Transpirasi", "Osmosis", "Fermentasi") to "B",
            "Bagian mata yang berfungsi mengatur jumlah cahaya yang masuk ke mata adalah?" to listOf("Retina", "Kornea", "Iris/Pupil", "Lensa", "Saraf Optik") to "C",
            "Bunyi pantul yang terdengar setelah bunyi asli selesai diucapkan disebut?" to listOf("Gema", "Gaung", "Desah", "Resonansi", "Frekuensi") to "A",
            "Penyakit paru-paru yang disebabkan oleh infeksi bakteri Mycobacterium tuberculosis adalah?" to listOf("Asma", "Bronkitis", "TBC", "Influenza", "Pneumonia") to "C",
            "Zat murni yang tidak dapat diuraikan lagi menjadi zat lain yang lebih sederhana disebut?" to listOf("Unsur", "Senyawa", "Campuran Homogen", "Campuran Heterogen", "Larutan") to "A",
            "Planet terbesar dalam tata surya kita adalah?" to listOf("Bumi", "Saturnus", "Yupiter", "Neptunus", "Uranus") to "C",
            "Alat pernapasan pada ikan dewasa adalah?" to listOf("Paru-paru", "Trakea", "Kulit", "Insang", "Stomata") to "D",
            "Zat asam memiliki rentang nilai pH sebesar?" to listOf("Kurang dari 7", "Sama dengan 7", "Lebih dari 7", "Antara 7 sampai 14", "Sama dengan 14") to "A",
            "Vitamin yang larut dalam lemak adalah vitamin?" to listOf("B dan C", "A, D, E, dan K", "C dan D", "B1 dan B12", "C saja") to "B",
            "Tulang rusuk berfungsi melindungi organ vital manusia yaitu?" to listOf("Lambung dan Usus", "Hati dan Ginjal", "Jantung dan Paru-paru", "Otak dan Saraf", "Mata dan Telinga") to "C",
            "Perpindahan panas melalui aliran zat perantara di mana partikelnya ikut berpindah disebut?" to listOf("Konduksi", "Konveksi", "Radiasi", "Evaporasi", "Sublimasi") to "B",
            "Asam amino merupakan unit penyusun dasar dari zat gizi?" to listOf("Karbohidrat", "Lemak", "Protein", "Mineral", "Air") to "C"
        )
        for (i in ipaQuestions.indices) {
            val q = ipaQuestions[i]
            list.add(QuizQuestion(
                kategori = "IPA",
                pertanyaan = q.first.first,
                pilihan_a = q.first.second[0],
                pilihan_b = q.first.second[1],
                pilihan_c = q.first.second[2],
                pilihan_d = q.first.second[3],
                pilihan_e = q.first.second[4],
                jawaban_benar = q.second
            ))
        }

        // 3. IPS (30 Questions)
        val ipsQuestions = listOf(
            "Benua terbesar di dunia berdasarkan luas wilayahnya adalah?" to listOf("Afrika", "Amerika", "Eropa", "Asia", "Australia") to "D",
            "Negara kepulauan terbesar di dunia adalah?" to listOf("Filipina", "Jepang", "Indonesia", "Maladewa", "Inggris") to "C",
            "Mata uang resmi negara Singapura adalah?" to listOf("Ringgit", "Rupiah", "Dolar Singapura", "Peso", "Baht") to "C",
            "Kegiatan menghasilkan barang atau jasa untuk memenuhi kebutuhan manusia disebut?" to listOf("Konsumsi", "Distribusi", "Produksi", "Investasi", "Eksploitasi") to "C",
            "Garis khayal bumi yang membagi bumi menjadi belahan utara dan selatan disebut?" to listOf("Garis Bujur", "Garis Lintang", "Garis Khatulistiwa (Ekuator)", "Garis Meridiand", "Garis Datum") to "C",
            "Negara yang dikenal sebagai 'Negeri Gajah Putih' adalah?" to listOf("Vietnam", "Kamboja", "Thailand", "Laos", "Myanmar") to "C",
            "Benua terkecil di dunia adalah?" to listOf("Eropa", "Asia", "Afrika", "Australia", "Antartika") to "D",
            "Selat yang menghubungkan Pulau Sumatera dan Pulau Jawa adalah Selat?" to listOf("Sunda", "Malaka", "Bali", "Madura", "Lombok") to "A",
            "Organisasi kerjasama negara-negara di kawasan Asia Tenggara disebut?" to listOf("PBB", "NATO", "OPEC", "ASEAN", "APEC") to "D",
            "Samudra terluas di dunia adalah?" to listOf("Samudra Hindia", "Samudra Atlantik", "Samudra Pasifik", "Samudra Arktik", "Samudra Antartika") to "C",
            "Ibu kota negara Australia adalah?" to listOf("Sydney", "Melbourne", "Canberra", "Brisbane", "Perth") to "C",
            "Batas wilayah geografis Indonesia sebelah utara berbatasan langsung di darat dengan negara?" to listOf("Malaysia", "Papua Nugini", "Timor Leste", "Singapura", "Filipina") to "A",
            "Gunung tertinggi di dunia yang berada di pegunungan Himalaya adalah?" to listOf("Gunung Fuji", "Gunung Kilimanjaro", "Gunung Everest", "Gunung Elbrus", "Gunung Jayawijaya") to "C",
            "Zaman pra-aksara di mana manusia belum mengenal?" to listOf("Alat batu", "Api", "Tulisan", "Bahasa isyarat", "Pertanian") to "C",
            "Kegiatan menyalurkan barang atau jasa dari produsen ke konsumen disebut?" to listOf("Konsumsi", "Produksi", "Distribusi", "Eksportir", "Importir") to "C",
            "Kerajaan Hindu tertua di Indonesia yang terletak di Kalimantan Timur adalah?" to listOf("Kutai", "Tarumanegara", "Sriwijaya", "Majapahit", "Singasari") to "A",
            "Jenis angin yang berhembus dari darat ke laut pada malam hari disebut?" to listOf("Angin Darat", "Angin Laut", "Angin Lembah", "Angin Gunung", "Angin Fohn") to "A",
            "Sistem kasta dalam masyarakat Hindu membagi golongan pemuka agama/pendeta ke dalam kasta?" to listOf("Ksatria", "Waisya", "Sudra", "Brahmana", "Paria") to "D",
            "Ibu kota dari provinsi Jawa Timur adalah?" to listOf("Malang", "Surabaya", "Sidoarjo", "Gresik", "Kediri") to "B",
            "Badan PBB yang khusus menangani masalah kesehatan dunia adalah?" to listOf("UNESCO", "UNICEF", "WHO", "ILO", "FAO") to "C",
            "Negara terkecil di dunia berdasarkan luas wilayahnya adalah?" to listOf("Monako", "Vatikan", "San Marino", "Nauru", "Tuvalu") to "B",
            "Danau vulkanik terbesar di Indonesia yang di tengahnya terdapat Pulau Samosir adalah?" to listOf("Danau Singkarak", "Danau Toba", "Danau Poso", "Danau Sentani", "Danau Batur") to "B",
            "Dokumen tertulis yang berisi batas wilayah negara disebut?" to listOf("Peta", "Atlas", "Globe", "Traktat", "Deklarasi") to "D",
            "Suku asli yang terkenal mendiami pedalaman hutan di Pulau Kalimantan adalah?" to listOf("Suku Dayak", "Suku Baduy", "Suku Asmat", "Suku Bugis", "Suku Sunda") to "A",
            "Letak astronomis Indonesia berada di daerah beriklim?" to listOf("Subtropis", "Tropis", "Sedang", "Dingin", "Gurun") to "B",
            "Kerajaan Buddha terbesar di Indonesia yang membangun Candi Borobudur adalah?" to listOf("Majapahit", "Tarumanegara", "Kalingga", "Syailendra/Mataram Kuno", "Kutai") to "D",
            "Pihak yang mengonsumsi atau memakai barang dan jasa disebut?" to listOf("Produsen", "Distributor", "Konsumen", "Investor", "Kreditur") to "C",
            "Pegunungan terpanjang di dunia yang terletak di benua Amerika Selatan adalah?" to listOf("Pegunungan Rocky", "Pegunungan Andes", "Pegunungan Alpen", "Pegunungan Ural", "Pegunungan Atlas") to "B",
            "Negara anggota ASEAN yang tidak pernah dijajah oleh bangsa asing adalah?" to listOf("Filipina", "Vietnam", "Malaysia", "Thailand", "Kamboja") to "D",
            "Negara penghasil kopi terbesar di dunia saat ini adalah?" to listOf("Indonesia", "Brasil", "Vietnam", "Kolombia", "Ethiopia") to "B"
        )
        for (i in ipsQuestions.indices) {
            val q = ipsQuestions[i]
            list.add(QuizQuestion(
                kategori = "IPS",
                pertanyaan = q.first.first,
                pilihan_a = q.first.second[0],
                pilihan_b = q.first.second[1],
                pilihan_c = q.first.second[2],
                pilihan_d = q.first.second[3],
                pilihan_e = q.first.second[4],
                jawaban_benar = q.second
            ))
        }

        // 4. BAHASA INDONESIA (30 Questions)
        val indoQuestions = listOf(
            "Manakah kata baku yang benar menurut KBBI?" to listOf("Apotik", "Apotek", "Apoteck", "Apotex", "Apotika") to "B",
            "Lawan kata (antonim) dari kata 'Progresif' adalah?" to listOf("Modern", "Aktif", "Regresif", "Inovatif", "Positif") to "C",
            "Kalimat yang memiliki subjek dan predikat yang jelas serta logis disebut kalimat?" to listOf("Majemuk", "Pasif", "Efektif", "Tanya", "Perintah") to "C",
            "Persamaan kata (sinonim) dari kata 'Imbuhan' adalah?" to listOf("Prefiks", "Sufiks", "Afiks", "Infiks", "Konfiks") to "C",
            "Kata 'mereka' termasuk dalam kata ganti?" to listOf("Orang pertama tunggal", "Orang kedua jamak", "Orang ketiga jamak", "Orang pertama jamak", "Penunjuk") to "C",
            "Gaya bahasa yang membandingkan dua hal secara langsung tanpa kata penghubung disebut?" to listOf("Hiperbola", "Metafora", "Personifikasi", "Asosiasi", "Sinekdoke") to "B",
            "Manakah kalimat berikut yang menggunakan tanda baca secara benar?" to listOf("Ibu membeli sayur, buah dan susu.", "Ibu membeli sayur, buah, dan susu.", "Ibu membeli, sayur, buah dan susu.", "Ibu membeli sayur buah, dan susu.", "Ibu membeli sayur buah dan susu.") to "B",
            "Ide pokok yang menjadi dasar pengembangan sebuah paragraf disebut?" to listOf("Kalimat Penjelas", "Gagasan Utama", "Kesimpulan", "Latar belakang", "Ringkasan") to "B",
            "Manakah penulisan judul karangan yang tepat?" to listOf("Laskar pelangi", "Laskar Pelangi", "laskar Pelangi", "LASKAR pelangi", "laskar pelangi") to "B",
            "Jenis paragraf yang kalimat utamanya terletak di awal paragraf disebut paragraf?" to listOf("Deduktif", "Induktif", "Campuran", "Naratif", "Deskriptif") to "A",
            "Kata 'melihat' memiliki kata dasar yaitu?" to listOf("Lihat", "Meliat", "Keliat", "Pelihat", "Terlihat") to "A",
            "Bagian akhir dari sebuah cerita drama yang berisi penyelesaian konflik disebut?" to listOf("Prolog", "Dialog", "Epilog", "Monolog", "Orientasi") to "C",
            "Peribahasa 'Ada udang di balik batu' memiliki arti?" to listOf("Menemukan makanan berharga", "Ada maksud tersembunyi", "Bekerja sangat keras", "Menyimpan rahasia kecil", "Menghadapi bahaya besar") to "B",
            "Manakah kalimat yang menggunakan majas personifikasi?" to listOf("Suaranya menggelegar membelah angkasa.", "Pena menari-nari di atas kertas putih.", "Hatinya selembut sutra.", "Wajahnya bagaikan bulan kesiangan.", "Saya sudah menasihatinya sejuta kali.") to "B",
            "Penulisan kata depan 'di' yang tepat untuk menunjukkan arah/tempat adalah?" to listOf("dirumah", "di rumah", "di-rumah", "dirumahku", "di_rumah") to "B",
            "Karya sastra melayu lama berbentuk puisi berima a-a-a-a yang berisi nasihat disebut?" to listOf("Pantun", "Syair", "Gurindam", "Karmina", "Talibun") to "B",
            "Manakah kata berikut yang merupakan kata serapan dari bahasa Inggris?" to listOf("Buku", "Sekolah", "Komputer", "Meja", "Sabun") to "C",
            "Gagasan atau sudut pandang penulis dalam sebuah cerita fiksi disebut?" to listOf("Alur", "Latar", "Tema", "Amanat", "Tokoh") to "C",
            "Manakah kalimat berikut yang termasuk kalimat pasif?" to listOf("Adit memakan nasi goreng.", "Nasi goreng dimakan oleh Adit.", "Adit suka makan nasi goreng.", "Adit membuat nasi goreng.", "Adit memesan nasi goreng.") to "B",
            "Kata penghubung (konjungsi) yang menyatakan hubungan sebab-akibat adalah?" to listOf("Dan", "Atau", "Tetapi", "Karena", "Lalu") to "D",
            "Karya tulis yang menyajikan hasil penelitian objektif secara ilmiah disebut?" to listOf("Cerpen", "Novel", "Karya Ilmiah", "Puisi", "Opini") to "C",
            "Kata tanya yang digunakan untuk menanyakan alasan terjadinya sesuatu adalah?" to listOf("Apa", "Kapan", "Bagaimana", "Mengapa", "Di mana") to "D",
            "Sinonim dari kata 'Konsekuensi' adalah?" to listOf("Sebab", "Tujuan", "Akibat", "Proses", "Rencana") to "C",
            "Manakah kata gabung berikut yang penulisannya dipisah?" to listOf("Kerjasama", "Tanggungjawab", "Kacamata", "Olahraga", "Seni budaya") to "E",
            "Paragraf yang bertujuan meyakinkan pembaca agar mempercayai pendapat penulis disebut paragraf?" to listOf("Argumentasi", "Persuasi", "Eksposisi", "Deskripsi", "Narasi") to "A",
            "Puisi rakyat lama yang terdiri dari empat baris dengan pola rima a-b-a-b disebut?" to listOf("Syair", "Pantun", "Gurindam", "Talibun", "Karmina") to "B",
            "Kalimat yang langsung diucapkan oleh seorang tokoh dalam cerita disebut kalimat?" to listOf("Langsung", "Tidak langsung", "Aktif", "Pasif", "Tanya") to "A",
            "Ejaan yang Disempurnakan (EYD) saat ini telah diperbarui menjadi?" to listOf("PUEBI", "KBBI", "Ejaan Melindo", "EYD Edisi V", "Ejaan Republik") to "D",
            "Latar dalam sebuah cerita pendek meliputi unsur?" to listOf("Tokoh dan watak", "Tempat, waktu, dan suasana", "Alur dan tema", "Amanat dan pesan", "Sudut pandang penulis") to "B",
            "Manakah kata berikut yang bermakna konotatif (makna kiasan)?" to listOf("Meja hijau", "Bunga mawar", "Kambing hitam", "Anak emas", "Semua benar") to "E"
        )
        for (i in indoQuestions.indices) {
            val q = indoQuestions[i]
            list.add(QuizQuestion(
                kategori = "Bahasa Indonesia",
                pertanyaan = q.first.first,
                pilihan_a = q.first.second[0],
                pilihan_b = q.first.second[1],
                pilihan_c = q.first.second[2],
                pilihan_d = q.first.second[3],
                pilihan_e = q.first.second[4],
                jawaban_benar = q.second
            ))
        }

        // 5. SEJARAH (30 Questions)
        val sejarahQuestions = listOf(
            "Kapan proklamasi kemerdekaan Republik Indonesia dibacakan?" to listOf("15 Agustus 1945", "17 Agustus 1945", "18 Agustus 1945", "20 Agustus 1945", "1 Juni 1945") to "B",
            "Siapakah tokoh yang membacakan teks proklamasi kemerdekaan Indonesia?" to listOf("Moh. Hatta", "Soekarno", "Sutan Syahrir", "Ki Hajar Dewantara", "Ahmad Soebardjo") to "B",
            "Candi Buddha terbesar di Indonesia yang dibangun pada masa dinasti Syailendra adalah?" to listOf("Candi Prambanan", "Candi Kalasan", "Candi Borobudur", "Candi Mendut", "Candi Dieng") to "C",
            "Siapakah penjelajah asal Italia yang terkenal melakukan perjalanan ke Tiongkok dan Singgah di Sumatera?" to listOf("Christopher Columbus", "Vasco da Gama", "Marco Polo", "Ferdinand Magellan", "Cornelis de Houtman") to "C",
            "Perang Dunia I resmi dimulai pada tahun berapa?" to listOf("1914", "1918", "1939", "1945", "1900") to "A",
            "Kerajaan Islam pertama di nusantara Indonesia adalah?" to listOf("Demak", "Samudera Pasai", "Aceh Darussalam", "Gowa Tallo", "Banten") to "B",
            "Siapakah pahlawan nasional yang memimpin perang Diponegoro melawan Belanda?" to listOf("Pangeran Diponegoro", "Tuanku Imam Bonjol", "Sultan Hasanuddin", "Sultan Agung", "Kapitan Pattimura") to "A",
            "Siapakah patih Majapahit yang terkenal dengan Sumpah Palapa untuk menyatukan Nusantara?" to listOf("Raden Wijaya", "Hayam Wuruk", "Gajah Mada", "Kertanegara", "Ken Arok") to "C",
            "Peristiwa penculikan Soekarno dan Moh. Hatta sebelum proklamasi dikenal dengan peristiwa?" to listOf("Peristiwa Tiga Maret", "Peristiwa Rengasdengklok", "Peristiwa 10 November", "Peristiwa Ambarawa", "Peristiwa Bandung Lautan Api") to "B",
            "Siapa bupati Jepara yang merupakan tokoh pejuang emansipasi wanita Indonesia?" to listOf("Cut Nyak Dien", "R.A. Kartini", "Dewi Sartika", "Christina Martha Tiahahu", "Rasuna Said") to "B",
            "Organisasi pergerakan nasional pertama di Indonesia yang berdiri pada 20 Mei 1908 adalah?" to listOf("Sarekat Islam", "Budi Utomo", "Indische Partij", "Muhammadiyah", "PNI") to "B",
            "Kapan Kongres Pemuda II yang menghasilkan keputusan 'Sumpah Pemuda' diselenggarakan?" to listOf("28 Oktober 1928", "17 Agustus 1945", "20 Mei 1908", "1 Juni 1945", "10 November 1945") to "A",
            "Negara eropa pertama yang berhasil mendarat di Maluku untuk mencari rempah-rempah adalah?" to listOf("Belanda", "Inggris", "Spanyol", "Portugis", "Prancis") to "D",
            "Siapakah presiden pertama Amerika Serikat?" to listOf("Abraham Lincoln", "George Washington", "Thomas Jefferson", "John F. Kennedy", "Franklin D. Roosevelt") to "B",
            "Kota di Jepang yang dijatuhi bom atom pertama kali oleh Amerika Serikat pada 6 Agustus 1945 adalah?" to listOf("Nagasaki", "Tokyo", "Hiroshima", "Osaka", "Kyoto") to "C",
            "Perjanjian yang mengakhiri konflik Indonesia-Belanda dan menghasilkan kedaulatan RIS tahun 1949 adalah?" to listOf("Perjanjian Linggarjati", "Perjanjian Renville", "Perjanjian Roem-Royen", "Konferensi Meja Bundar (KMB)", "Perjanjian Bongaya") to "D",
            "Kerajaan Hindu-Buddha terbesar di Indonesia yang berpusat di Jawa Timur adalah?" to listOf("Sriwijaya", "Singasari", "Majapahit", "Kediri", "Tarumanegara") to "C",
            "Siapakah jenderal besar Indonesia yang memimpin perang gerilya dalam keadaan sakit?" to listOf("Jenderal Sudirman", "Jenderal Ahmad Yani", "Jenderal Nasution", "Jenderal Gatot Subroto", "Jenderal Suharto") to "A",
            "Siapakah tokoh penemu benua Amerika pada tahun 1492?" to listOf("Vasco da Gama", "Marco Polo", "Christopher Columbus", "Ferdinand Magellan", "James Cook") to "C",
            "Kerajaan maritim Buddha terbesar yang berpusat di Sumatera Selatan adalah?" to listOf("Kutai", "Sriwijaya", "Tarumanegara", "Majapahit", "Demak") to "B",
            "Konferensi Asia Afrika (KAA) pertama diselenggarakan pada tahun 1955 di kota?" to listOf("Jakarta", "Surabaya", "Bandung", "Yogyakarta", "Semarang") to "C",
            "Siapakah bapak Proklamator Indonesia?" to listOf("Soekarno dan Moh. Hatta", "Soekarno dan Sutan Syahrir", "Moh. Hatta dan Ki Hajar Dewantara", "Ahmad Soebardjo", "Sayuti Melik") to "A",
            "Perang dingin (Cold War) terjadi antara blok barat dipimpin AS dengan blok timur dipimpin oleh?" to listOf("Tiongkok", "Uni Soviet", "Jerman", "Jepang", "Korea Utara") to "B",
            "Pahlawan nasional yang dijuluki 'Ayam Jantan dari Timur' dari kerajaan Gowa-Tallo adalah?" to listOf("Sultan Agung", "Sultan Hasanuddin", "Pangeran Antasari", "Kapitan Pattimura", "Sultan Baabullah") to "B",
            "Siapakah yang menjahit Bendera Pusaka Merah Putih pertama kali?" to listOf("Fatmawati", "Kartini", "Sayuti Melik", "Sukarni", "Megawati") to "A",
            "Siapakah penemu mesin cetak pertama yang memicu revolusi ilmiah di Eropa?" to listOf("Johannes Gutenberg", "Isaac Newton", "Galileo Galilei", "Leonardo da Vinci", "Albert Einstein") to "A",
            "Peristiwa pertempuran hebat di Surabaya yang diperingati sebagai Hari Pahlawan terjadi tanggal?" to listOf("17 Agustus 1945", "28 Oktober 1928", "10 November 1945", "1 Juni 1945", "20 Mei 1908") to "C",
            "Siapakah pencipta lagu kebangsaan Indonesia Raya?" to listOf("W.R. Supratman", "Ismail Marzuki", "Ibu Sud", "Kusbini", "C. Simanjuntak") to "A",
            "Revolusi Perancis yang meruntuhkan monarki absolut terjadi pada tahun?" to listOf("1789", "1804", "1917", "1492", "1945") to "A",
            "Nama kapal dagang milik Belanda yang pertama kali berlabuh di Banten tahun 1596 dipimpin oleh?" to listOf("Jan Pieterszoon Coen", "Cornelis de Houtman", "Thomas Stamford Raffles", "Alfonso de Albuquerque", "Willem Barentsz") to "B"
        )
        for (i in sejarahQuestions.indices) {
            val q = sejarahQuestions[i]
            list.add(QuizQuestion(
                kategori = "Sejarah",
                pertanyaan = q.first.first,
                pilihan_a = q.first.second[0],
                pilihan_b = q.first.second[1],
                pilihan_c = q.first.second[2],
                pilihan_d = q.first.second[3],
                pilihan_e = q.first.second[4],
                jawaban_benar = q.second
            ))
        }

        return list
    }
}
