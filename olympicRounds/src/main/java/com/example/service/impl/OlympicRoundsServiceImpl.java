package com.example.service.impl;

import com.example.constants.OlympicRoundsConstants;
import com.example.dto.OlympicRoundsDto;
import com.example.entity.OlympicRounds;
import com.example.exception.OlympicRoundsAlreadyExistsException;
import com.example.exception.ResourceNotFoundException;
import com.example.mapper.OlympicRoundsMapper;
import com.example.repository.OlympicRoundsRepository;
import com.example.service.IOlympicRoundsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class OlympicRoundsServiceImpl implements IOlympicRoundsService {

    private final OlympicRoundsRepository olympicRoundsRepository;

    /**
     *
     * @param mobileNumber входной номер телефона
     */
    @Override
    public void createOlympicRounds(String mobileNumber) {
        Optional<OlympicRounds> olympicRounds = olympicRoundsRepository.findByMobileNumber(mobileNumber);
        if (olympicRounds.isPresent()) {
            throw new OlympicRoundsAlreadyExistsException("Олимпиадный тур уже зарегистрирован с указанным номером телефона " + mobileNumber);
        }
        olympicRoundsRepository.saveAndFlush(createNewOlympicRound(mobileNumber));
    }

    /**
     *
     * @param mobileNumber входной номер телефона
     * @return данные нового олимпиадного тура
     */
    private OlympicRounds createNewOlympicRound(String mobileNumber) {
        OlympicRounds olympicRounds = new OlympicRounds();
        long randomOlympicRoundNumber = 100000000000L + new Random().nextInt(900000000);
        olympicRounds.setOlympicRoundNumber(randomOlympicRoundNumber);

        olympicRounds.setRoundEnd(OlympicRoundsConstants.ROUND_END);
        olympicRounds.setRoundNumber(OlympicRoundsConstants.ROUND_NUMBER);
        olympicRounds.setRoundLevel(OlympicRoundsConstants.ROUND_LEVEL);
        olympicRounds.setRoundQuantity(OlympicRoundsConstants.ROUND_QUANTITY);
        olympicRounds.setRoundStart(OlympicRoundsConstants.ROUND_START);
        olympicRounds.setFormat(OlympicRoundsConstants.FORMAT);
        olympicRounds.setMainLang(OlympicRoundsConstants.MAIN_LANG);
        olympicRounds.setName(OlympicRoundsConstants.NAME);
        olympicRounds.setComment(OlympicRoundsConstants.COMMENT);
        olympicRounds.setRegistrationStart(OlympicRoundsConstants.REGISTRATION_START);
        olympicRounds.setRegistrationEnd(OlympicRoundsConstants.REGISTRATION_END);
        olympicRounds.setMobileNumber(mobileNumber);

        return olympicRounds;
    }

    /**
     *
     * @param mobileNumber входной номер телефона
     * @return данные олимпиадного тура по номеру телефона
     */
    @Override
    public OlympicRoundsDto fetchOlympicRounds(String mobileNumber) {
        OlympicRounds courses = olympicRoundsRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Course", "mobileNumber", mobileNumber)
        );
        return OlympicRoundsMapper.mapToOlympicRoundsDto(courses, new OlympicRoundsDto());
    }

    /**
     *
     * @param olympicRoundsDto OlympicRoundsDto Object
     * @return boolean указывающее успешно ли обновлены данные
     */
    @Override
    public boolean updateOlympicRounds(OlympicRoundsDto olympicRoundsDto) {
        OlympicRounds olympicRounds = olympicRoundsRepository.findByOlympicRoundNumber(olympicRoundsDto.getOlympicRoundNumber()).orElseThrow(
                () -> new ResourceNotFoundException("OlympicRound", "OlympicNumber", olympicRoundsDto.getOlympicRoundNumber().toString()));
        OlympicRoundsMapper.mapToOlympicRounds(olympicRoundsDto, olympicRounds);
        olympicRoundsRepository.save(olympicRounds);
        return  true;
    }

    /**
     *
     * @param mobileNumber входной номер телефона
     * @return boolean указывающее успешно ли удалены данные
     */
    @Override
    public boolean deleteOlympicRounds(String mobileNumber) {
        OlympicRounds olympicRounds = olympicRoundsRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("OlympicRound", "mobileNumber", mobileNumber)
        );
        olympicRoundsRepository.deleteById(olympicRounds.getOlympicRoundId());
        return true;
    }
}
