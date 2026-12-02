
package com.ande.pubquizzz.database.repositories;

import com.ande.pubquizzz.database.entities.Team;
import com.ande.pubquizzz.dto.ParticipatingTeamDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long> {
    Optional<Team> findByTeamName(String teamName);
    boolean existsByTeamName(String teamName);

    @Query("""
            SELECT new com.ande.pubquizzz.dto.ParticipatingTeamDTO(t.teamsId, t.teamName, COUNT(DISTINCT r.quiz.quizId))
            FROM Result r
            JOIN r.team t
            WHERE r.quiz IS NOT NULL
            GROUP BY t.teamsId, t.teamName
            """)
    List<ParticipatingTeamDTO> findTeamsWithParticipations();
}
