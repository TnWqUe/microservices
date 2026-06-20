package com.example.service;

import com.example.dto.CustomerDto;

public interface IAccountsService {

    /**
     *
     * @param customerDto CustomerDto Object
     */
    void createAccount(CustomerDto customerDto);

    /**
     *
     * @param mobileNumber входной номер телефона
     * @return данные аккаунта на основе входного номера телефона
     */
    CustomerDto fetchAccount(String mobileNumber);

    /**
     *
     * @param customerDto CustomerDto Object
     * @return boolean указывающее успешно ли прошло изменение данных аккаунта
     */
    boolean updateAccount(CustomerDto customerDto);

    /**
     *
     * @param mobileNumber входной номер телефона
     * @return boolean указывающее успешно ли прошло удаление данных аккаунта
     */
    boolean deleteAccount(String mobileNumber);
}
