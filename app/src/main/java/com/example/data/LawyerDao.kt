package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface LawyerDao {

    @Query("SELECT * FROM lawyers ORDER BY rating DESC, experienceYears DESC")
    fun getAllLawyers(): Flow<List<LawyerEntity>>

    @Query("SELECT * FROM lawyers WHERE id = :id LIMIT 1")
    fun getLawyerById(id: Int): Flow<LawyerEntity?>

    @Query("""
        SELECT * FROM lawyers 
        WHERE (:specialty = 'All' OR specialty = :specialty) 
          AND fees <= :maxFee 
          AND (name LIKE '%' || :query || '%' OR location LIKE '%' || :query || '%')
        ORDER BY rating DESC
    """)
    fun searchLawyers(specialty: String, maxFee: Double, query: String): Flow<List<LawyerEntity>>

    @Query("SELECT DISTINCT specialty FROM lawyers ORDER BY specialty ASC")
    fun getSpecialties(): Flow<List<String>>

    @Query("SELECT * FROM lawyers WHERE isSaved = 1 ORDER BY rating DESC")
    fun getBookmarkedLawyers(): Flow<List<LawyerEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLawyers(lawyers: List<LawyerEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLawyer(lawyer: LawyerEntity)

    @Update
    suspend fun updateLawyer(lawyer: LawyerEntity)

    @Query("DELETE FROM lawyers WHERE id = :id")
    suspend fun deleteLawyerById(id: Int)

    @Query("UPDATE lawyers SET isSaved = :isSaved WHERE id = :lawyerId")
    suspend fun updateSavedStatus(lawyerId: Int, isSaved: Boolean)

    // Consultations
    @Query("SELECT * FROM consultations ORDER BY timestamp DESC")
    fun getAllConsultations(): Flow<List<ConsultationEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertConsultation(consultation: ConsultationEntity)

    @Query("DELETE FROM consultations WHERE id = :id")
    suspend fun cancelConsultation(id: Int)

    @Query("UPDATE consultations SET status = :status WHERE id = :id")
    suspend fun updateConsultationStatus(id: Int, status: String)
}
