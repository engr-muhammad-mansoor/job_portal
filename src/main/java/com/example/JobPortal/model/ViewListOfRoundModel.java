package com.example.JobPortal.model;

import com.example.JobPortal.entity.Round;
import lombok.Data;

@Data
public class ViewListOfRoundModel {
    private long id;
    private String roundName;
    private String note;
    public ViewListOfRoundModel assemble(Round round){
        ViewListOfRoundModel viewListOfRoundModel=new ViewListOfRoundModel();
        viewListOfRoundModel.setId(round.getId());
        viewListOfRoundModel.setRoundName(round.getRoundName());
        viewListOfRoundModel.setNote(round.getNote());
        return viewListOfRoundModel;
    }
}
