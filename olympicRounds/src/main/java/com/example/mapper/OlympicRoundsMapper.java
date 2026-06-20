package com.example.mapper;


import com.example.dto.OlympicRoundsDto;
import com.example.entity.OlympicRounds;

public class OlympicRoundsMapper {

    public static OlympicRoundsDto mapToOlympicRoundsDto(OlympicRounds olympicRounds, OlympicRoundsDto olympicRoundsDto) {
        olympicRoundsDto.setRoundEnd(olympicRounds.getRoundEnd());
        olympicRoundsDto.setRoundLevel(olympicRounds.getRoundLevel());
        olympicRoundsDto.setRoundNumber(olympicRounds.getRoundNumber());
        olympicRoundsDto.setComment(olympicRounds.getComment());
        olympicRoundsDto.setName(olympicRounds.getName());
        olympicRoundsDto.setMainLang(olympicRounds.getMainLang());
        olympicRoundsDto.setUrl(olympicRounds.getUrl());
        olympicRoundsDto.setFormat(olympicRounds.getFormat());
        olympicRoundsDto.setMobileNumber(olympicRounds.getMobileNumber());
        olympicRoundsDto.setRoundStart(olympicRounds.getRoundStart());
        olympicRoundsDto.setRoundQuantity(olympicRounds.getRoundQuantity());
        olympicRoundsDto.setOlympicRoundNumber(olympicRounds.getOlympicRoundNumber());
        olympicRoundsDto.setRegistrationStart(olympicRounds.getRegistrationStart());
        olympicRoundsDto.setRegistrationEnd(olympicRounds.getRegistrationEnd());

        return olympicRoundsDto;
    }

    public static OlympicRounds mapToOlympicRounds(OlympicRoundsDto olympicRoundsDto, OlympicRounds olympicRounds) {
        olympicRounds.setRoundEnd(olympicRoundsDto.getRoundEnd());
        olympicRounds.setRoundLevel(olympicRoundsDto.getRoundLevel());
        olympicRounds.setRoundNumber(olympicRoundsDto.getRoundNumber());
        olympicRounds.setComment(olympicRoundsDto.getComment());
        olympicRounds.setName(olympicRoundsDto.getName());
        olympicRounds.setMainLang(olympicRoundsDto.getMainLang());
        olympicRounds.setUrl(olympicRoundsDto.getUrl());
        olympicRounds.setFormat(olympicRoundsDto.getFormat());
        olympicRounds.setMobileNumber(olympicRoundsDto.getMobileNumber());
        olympicRounds.setRoundStart(olympicRoundsDto.getRoundStart());
        olympicRounds.setRoundQuantity(olympicRoundsDto.getRoundQuantity());
        olympicRounds.setOlympicRoundNumber(olympicRoundsDto.getOlympicRoundNumber());
        olympicRounds.setRegistrationStart(olympicRoundsDto.getRegistrationStart());
        olympicRounds.setRegistrationEnd(olympicRoundsDto.getRegistrationEnd());

        return olympicRounds;
    }
}
