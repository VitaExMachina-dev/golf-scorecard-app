package com.ses.golfscorecardapplication.web.golfclub.mapper;

import com.ses.golfscorecardapplication.domain.core.golfclub.HoleInterface;
import com.ses.golfscorecardapplication.web.golfclub.dto.HoleDTO;

public class HoleMapper {

    public static HoleDTO toDTO(HoleInterface hole) {
        return new HoleDTO(
                hole.getNumber(),
                hole.getPar(),
                hole.getDistance(),
                hole.getDescription()
        );
    }
}
