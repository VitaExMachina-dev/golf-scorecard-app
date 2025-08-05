package com.ses.golfscorecardapplication.service.scorecard;

import com.ses.golfscorecardapplication.domain.core.golfclub.GolfClub;
import com.ses.golfscorecardapplication.domain.core.player.Player;
import com.ses.golfscorecardapplication.domain.scorecard.Scorecard;
import com.ses.golfscorecardapplication.domain.scorecard.ScorecardFactory;
import com.ses.golfscorecardapplication.repository.ScorecardRepository;
import com.ses.golfscorecardapplication.service.shared.LookUpService;
import com.ses.golfscorecardapplication.web.scorecard.dto.ScorecardDTO;
import com.ses.golfscorecardapplication.web.scorecard.mapper.ScorecardMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ScorecardService {

    private final LookUpService lookUpService;
    private final ScorecardRepository scorecardRepo;
    private final ScorecardFactory factory;

    public ScorecardService(LookUpService lookUpService,
                            ScorecardRepository scorecardRepo,
                            ScorecardFactory factory) {
        this.lookUpService = lookUpService;
        this.scorecardRepo = scorecardRepo;
        this.factory = factory;
    }

    public ScorecardDTO requestScorecard(UUID playerId, UUID golfClubId) {
        Player player = lookUpService.findByPlayerId(playerId);
        GolfClub golfClub = lookUpService.findByGolfClubId(golfClubId);

        Scorecard scorecard = factory.createScorecard(player, golfClub);

        return ScorecardMapper.toDTO(scorecard);
    }

    public ScorecardDTO getScorecard(UUID scorecardId) {
        Scorecard scorecard = lookUpService.findScorecardById(scorecardId);
        return ScorecardMapper.toDTO(scorecard);
    }

    public List<ScorecardDTO> getAllScorecardsForPlayer(UUID playerId) {
        Player player = lookUpService.findByPlayerId(playerId);
        return player.getScorecards().stream()
                .map(ScorecardMapper::toDTO)
                .toList();
    }

    public void submitScorecard(UUID scorecardId) {
        Scorecard scorecard = lookUpService.findScorecardById(scorecardId);

        if(scorecard.isFinalised()) {
            throw new IllegalStateException("Scorecard is already finalised");
        }

        if(scorecard.isComplete()) {
            throw new IllegalStateException("Cannot finalise scorecard. Some holes are missing scores");
        }

        scorecard.finaliseScore();
        scorecardRepo.save(scorecard);
    }

    public void addScore(UUID scorecardId, int holeNumber, int strokes, String comment) {
        Scorecard scorecard = lookUpService.findScorecardById(scorecardId);

        if(scorecard.isFinalised()) {
            throw new IllegalStateException("Cannot add score to a submitted scorecard");
        }

        scorecard.addScore(holeNumber, strokes);
        scorecard.addComment(holeNumber, comment);
        scorecardRepo.save(scorecard);
    }

    public void deleteScorecard(UUID scorecardId) {
        Scorecard scorecard = lookUpService.findScorecardById(scorecardId);

        if(scorecard.isFinalised()) {
            throw new IllegalStateException("Cannot delete a submitted scorecard");
        }

        scorecardRepo.delete(scorecard);
    }
}
