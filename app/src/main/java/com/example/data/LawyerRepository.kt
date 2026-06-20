package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.onStart

class LawyerRepository(private val lawyerDao: LawyerDao) {

    val allLawyers: Flow<List<LawyerEntity>> = lawyerDao.getAllLawyers()
        .onStart {
            checkAndPopulateDefaultLawyers()
        }

    val bookmarkedLawyers: Flow<List<LawyerEntity>> = lawyerDao.getBookmarkedLawyers()
    val allConsultations: Flow<List<ConsultationEntity>> = lawyerDao.getAllConsultations()
    val specialties: Flow<List<String>> = lawyerDao.getSpecialties()

    fun getLawyerById(id: Int): Flow<LawyerEntity?> = lawyerDao.getLawyerById(id)

    fun searchLawyers(specialty: String, maxFee: Double, query: String): Flow<List<LawyerEntity>> {
        return lawyerDao.searchLawyers(specialty, maxFee, query)
    }

    suspend fun toggleBookmark(lawyerId: Int, currentSaved: Boolean) {
        lawyerDao.updateSavedStatus(lawyerId, !currentSaved)
    }

    suspend fun bookConsultation(consultation: ConsultationEntity) {
        lawyerDao.insertConsultation(consultation)
    }

    suspend fun cancelConsultation(id: Int) {
        lawyerDao.cancelConsultation(id)
    }

    suspend fun confirmConsultation(id: Int) {
        lawyerDao.updateConsultationStatus(id, "Confirmed")
    }

    suspend fun updateConsultationStatus(id: Int, status: String) {
        lawyerDao.updateConsultationStatus(id, status)
    }

    private suspend fun checkAndPopulateDefaultLawyers() {
        val currentList = lawyerDao.getAllLawyers().first()
        if (currentList.isEmpty()) {
            val defaults = listOf(
                LawyerEntity(
                    id = 1,
                    name = "Alexandra Vance",
                    specialty = "Family & Divorce",
                    fees = 150.0,
                    rating = 4.9,
                    reviewCount = 84,
                    experienceYears = 14,
                    location = "Downtown Judicial Plaza",
                    bio = "Yale Law graduate specializing in high-asset family disputes, custody litigation, and peaceful prenuptial mediations. Proudly serving the community with dedicated advocacy.",
                    phone = "(555) 724-1011",
                    email = "a.vance@judicialplaza.com",
                    isVerified = true,
                    isSaved = false,
                    availableDays = "Mon, Jun 22, Wed, Jun 24, Fri, Jun 26",
                    availableTimes = "09:00 AM, 10:30 AM, 01:00 PM, 03:30 PM"
                ),
                LawyerEntity(
                    id = 2,
                    name = "Marcus K. Sterling",
                    specialty = "Criminal Defense",
                    fees = 220.0,
                    rating = 4.8,
                    reviewCount = 112,
                    experienceYears = 18,
                    location = "Civic Center Professional Suites",
                    bio = "Former district prosecutor with deep insider knowledge. Specializes in federal defense, white-collar cases, and major litigation. Unwavering protection of your rights.",
                    phone = "(555) 831-9022",
                    email = "m.sterling@sterlingdefense.com",
                    isVerified = true,
                    isSaved = false,
                    availableDays = "Tue, Jun 23, Thu, Jun 25",
                    availableTimes = "10:00 AM, 02:00 PM, 04:30 PM"
                ),
                LawyerEntity(
                    id = 3,
                    name = "Sophia Chen",
                    specialty = "Intellectual Property",
                    fees = 250.0,
                    rating = 4.7,
                    reviewCount = 42,
                    experienceYears = 8,
                    location = "Silicon Valley Tech Hub",
                    bio = "Passionate tech attorney focusing on patent prosecution, brand copyrights, software licensing, and tech startup protection packages.",
                    phone = "(555) 432-8877",
                    email = "s.chen@techhublegal.com",
                    isVerified = true,
                    isSaved = false,
                    availableDays = "Mon, Jun 22, Tue, Jun 23, Wed, Jun 24",
                    availableTimes = "11:00 AM, 01:30 PM, 03:00 PM, 04:30 PM"
                ),
                LawyerEntity(
                    id = 4,
                    name = "Elena Rostova",
                    specialty = "Corporate & Tax",
                    fees = 320.0,
                    rating = 4.9,
                    reviewCount = 95,
                    experienceYears = 16,
                    location = "Financial District Tower B",
                    bio = "Providing comprehensive mergers, tax structure optimization, corporate governance, and multi-national trade compliance services for scaling ventures.",
                    phone = "(555) 901-3434",
                    email = "elena.r@rostovatax.com",
                    isVerified = true,
                    isSaved = false,
                    availableDays = "Wed, Jun 24, Thu, Jun 25, Fri, Jun 26",
                    availableTimes = "08:30 AM, 10:00 AM, 01:30 PM"
                ),
                LawyerEntity(
                    id = 5,
                    name = "Devon L. Cole",
                    specialty = "Immigration Law",
                    fees = 120.0,
                    rating = 4.8,
                    reviewCount = 141,
                    experienceYears = 11,
                    location = "Metro Plaza East",
                    bio = "Dedicated advocate for permanent residency, employment visas, family sponsorships, and asylum cases. Fluent in Spanish, English, and French.",
                    phone = "(555) 123-4560",
                    email = "d.cole@metroimmigration.org",
                    isVerified = true,
                    isSaved = false,
                    availableDays = "Mon, Jun 22, Tue, Jun 23, Thu, Jun 25",
                    availableTimes = "09:30 AM, 11:00 AM, 02:30 PM, 04:00 PM"
                ),
                LawyerEntity(
                    id = 6,
                    name = "Aisha Rahman",
                    specialty = "Immigration Law",
                    fees = 140.0,
                    rating = 4.9,
                    reviewCount = 76,
                    experienceYears = 9,
                    location = "Northside Global Offices",
                    bio = "Specializing in corporate relocation visas, investor visas, citizenship paths, and standard work permits. Providing empathetic, detail-oriented legal counsel.",
                    phone = "(555) 544-3232",
                    email = "aisha.rahman@globalvisas.com",
                    isVerified = true,
                    isSaved = false,
                    availableDays = "Tue, Jun 23, Wed, Jun 24, Fri, Jun 26",
                    availableTimes = "10:30 AM, 01:00 PM, 03:30 PM"
                ),
                LawyerEntity(
                    id = 7,
                    name = "Hiroshi Tanaka",
                    specialty = "Corporate & Tax",
                    fees = 280.0,
                    rating = 4.7,
                    reviewCount = 53,
                    experienceYears = 12,
                    location = "Financial District Tower A",
                    bio = "Advising startups, joint ventures, and venture capitalists on initial structuring, Series raises, internal compliance, and commercial agreements.",
                    phone = "(555) 303-9090",
                    email = "h.tanaka@westpacificlaw.com",
                    isVerified = true,
                    isSaved = false,
                    availableDays = "Mon, Jun 22, Thu, Jun 25, Fri, Jun 26",
                    availableTimes = "09:00 AM, 02:30 PM, 04:00 PM"
                ),
                LawyerEntity(
                    id = 8,
                    name = "Clara Bennett",
                    specialty = "Family & Divorce",
                    fees = 180.0,
                    rating = 4.8,
                    reviewCount = 61,
                    experienceYears = 10,
                    location = "Lakeview Meditations",
                    bio = "Certified collaborative divorce specialist focused on minimizing psychological stress and financial burden through effective out-of-court dispute resolution.",
                    phone = "(555) 441-2133",
                    email = "clara@bennettmediation.com",
                    isVerified = true,
                    isSaved = false,
                    availableDays = "Tue, Jun 23, Wed, Jun 24, Thu, Jun 25",
                    availableTimes = "09:00 AM, 11:30 AM, 03:00 PM"
                )
            )
            lawyerDao.insertLawyers(defaults)
        }
    }

    suspend fun addLawyer(lawyer: LawyerEntity) {
        lawyerDao.insertLawyer(lawyer)
    }

    suspend fun deleteLawyer(id: Int) {
        lawyerDao.deleteLawyerById(id)
    }
}
