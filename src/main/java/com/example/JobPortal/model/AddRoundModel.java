package com.example.JobPortal.model;

import com.example.JobPortal.entity.Round;
import lombok.Data;

@Data
public class AddRoundModel {
    private long candidateId;
    private String roundName;
    private String note;
    public Round dissemble(){
        Round round=new Round();
        round.setRoundName(this.roundName);
        round.setNote(this.note);
        return round;
    }
}
