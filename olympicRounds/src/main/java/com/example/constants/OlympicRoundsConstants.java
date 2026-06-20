package com.example.constants;

import java.time.LocalDate;

public final class OlympicRoundsConstants {
    private OlympicRoundsConstants() {
        // restrict instantiation
    }

    public static final String NAME = "Олимпиада по математике";
    public static final Integer ROUND_QUANTITY = 3;
    public static final Integer ROUND_NUMBER = 1;
    public static final LocalDate REGISTRATION_START = LocalDate.parse("2027-01-16");
    public static final LocalDate REGISTRATION_END = LocalDate.parse("2027-01-26");
    public static final LocalDate ROUND_START =  LocalDate.parse("2027-03-28");
    public static final LocalDate ROUND_END =  LocalDate.parse("2027-03-28");
    public static final String FORMAT = "Очный";
    public static final String ROUND_LEVEL = "Внутривузовский";
    public static final String MAIN_LANG = "Русский";
    public static final String COMMENT = "Повторить дифференциальные уравнения и математический анализ.";

    public static final String  STATUS_201 = "201";
    public static final String  MESSAGE_201 = "Олимпиадый тур успешно создан";
    public static final String  STATUS_200 = "200";
    public static final String  MESSAGE_200 = "Запрос обработан успешно";
    public static final String  STATUS_417 = "417";
    public static final String  MESSAGE_417_UPDATE= "Операция обновления не удалась. Пожалуйста, повторите попытку или свяжитесь с командой разработчиков";
    public static final String  MESSAGE_417_DELETE= "Операция удаления не удалась. Пожалуйста, повторите попытку или свяжитесь с командой разработчиков";
}
