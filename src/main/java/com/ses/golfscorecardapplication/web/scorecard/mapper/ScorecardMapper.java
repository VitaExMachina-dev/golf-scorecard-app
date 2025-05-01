package com.ses.golfscorecardapplication.web.scorecard.mapper;

import com.ses.golfscorecardapplication.domain.scorecard.Scorecard;
import com.ses.golfscorecardapplication.web.scorecard.dto.ScorecardDTO;

public class ScorecardMapper {

    public static ScorecardDTO toDTO(Scorecard scorecard) {
        return new ScorecardDTO(
                scorecard.getId(),
                scorecard.getPlayerId(),
                scorecard.getGolfClubId(),
                scorecard.getCreatedAt()
        );
    }
}
