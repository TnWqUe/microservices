package com.example.service;

import com.example.dto.OlympicRoundsDto;

public interface IOlympicRoundsService {

    /**
     *
     * @param mobileNumber входной номер телефона
     */
    void createOlympicRounds(String mobileNumber);

    /**
     *
     * @param mobileNumber входной номер телефона
     * @return данные олимпиадного тура
     */
    OlympicRoundsDto fetchOlympicRounds(String mobileNumber);

    /**
     *
     * @param olympicRoundsDto OlympicRoundsDto Object
     * @return boolean указывающее успешно ли обновлены данные
     */
    boolean updateOlympicRounds(OlympicRoundsDto olympicRoundsDto);

    /**
     *
     * @param mobileNumber входной номер телефона
     * @return boolean указывающее успешно ли удалены данные
     */
    boolean deleteOlympicRounds(String mobileNumber);
}
