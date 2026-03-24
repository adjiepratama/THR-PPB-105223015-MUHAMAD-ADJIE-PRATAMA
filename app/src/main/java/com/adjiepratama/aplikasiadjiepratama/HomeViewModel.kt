package com.adjiepratama.aplikasiadjiepratama

import androidx.lifecycle.ViewModel

class HomeViewModel : ViewModel() {
    val announcements = listOf(
        Announcement(1, "Libur Idul Fitri 1446 H", "25 Mar 2026", "Akademik", "Seluruh kegiatan perkuliahan ditiadakan..."),
        Announcement(2, "Jadwal KRS Semester Ganjil", "10 Apr 2026", "Penting", "Mahasiswa diharap mengisi KRS..."),
        Announcement(3, "Lomba Pemrograman Mahasiswa", "15 Apr 2026", "Event", "Ikuti lomba algoritma tingkat universitas!"),
        Announcement(4, "Pemeliharaan Server E-Learning", "18 Apr 2026", "IT", "Sistem e-learning akan offline selama 2 jam."),
        Announcement(5, "Seminar Karir IT", "20 Apr 2026", "Karir", "Seminar persiapan karir bagi calon lulusan.")
    )
}