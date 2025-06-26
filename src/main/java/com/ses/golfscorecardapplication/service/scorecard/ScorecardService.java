package com.ses.golfscorecardapplication.service.scorecard;

import com.ses.golfscorecardapplication.domain.core.golfclub.GolfClub;
import com.ses.golfscorecardapplication.domain.core.player.Player;
import com.ses.golfscorecardapplication.domain.scorecard.Scorecard;
import com.ses.golfscorecardapplication.repository.ScorecardRepository;
import com.ses.golfscorecardapplication.service.shared.LookUpService;
import com.ses.golfscorecardapplication.web.scorecard.dto.ScorecardDTO;
import com.ses.golfscorecardapplication.web.scorecard.mapper.ScorecardMapper;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ScorecardService {

    private final LookUpService lookUpService;
    private final ScorecardRepository scorecardRepo;

    public ScorecardService(LookUpService lookUpService,
                            ScorecardRepository scorecardRepo) {
        this.lookUpService = lookUpService;
        this.scorecardRepo = scorecardRepo;
    }

    public ScorecardDTO requestScorecard(UUID playerId, UUID golfClubId) {
        Player player = lookUpService.findByPlayerId(playerId);
        GolfClub golfClub = lookUpService.findByGolfClubId(golfClubId);

        Scorecard scorecard = player.requestScorecard(golfClub);

        return ScorecardMapper.toDTO(scorecard);
    }

    public ScorecardDTO getScorecard(UUID scorecardId) {
        Scorecard scorecard = lookUpService.findScorecardById(scorecardId);
        return ScorecardMapper.toDTO(scorecard);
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
